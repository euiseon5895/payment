package kr.co.project.toss;

import javax.servlet.http.HttpServletRequest;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired; // ★ 추가
import org.springframework.stereotype.Controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

@Controller
public class WidgetController {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // ★ [1] 서비스 연결 (의존성 주입)
    @Autowired
    private PaymentService paymentService;

    // ... (checkout, success, fail 메서드는 기존과 동일) ...
    @RequestMapping(value = "/checkout", method = RequestMethod.GET)
    public String checkout(Model model) {
        PaymentDTO payInfo = new PaymentDTO();
        String uniqueId = "ORDER_" + UUID.randomUUID().toString();
        payInfo.setOrderId(uniqueId);
        payInfo.setOrderName("토스 티셔츠 외 1건");
        payInfo.setAmount(50000);
        payInfo.setCustomerName("김토스");
        payInfo.setCustomerEmail("customer@test.com");
        model.addAttribute("payInfo", payInfo);
        return "checkout";
    }

    @RequestMapping(value = "/success", method = RequestMethod.GET)
    public String success() { return "success"; }

    @RequestMapping(value = "/fail", method = RequestMethod.GET)
    public String fail() { return "fail"; }


    // ★ [2] confirm 메서드 수정 (DB 저장 로직 추가)
    @RequestMapping(value = "/confirm", method = RequestMethod.POST)
    public ResponseEntity<JSONObject> confirmPayment(@RequestBody String jsonBody) throws Exception {

        JSONParser parser = new JSONParser();
        String orderId;
        String amount;
        String paymentKey;
        try {
            JSONObject requestData = (JSONObject) parser.parse(jsonBody);
            paymentKey = (String) requestData.get("paymentKey");
            orderId = (String) requestData.get("orderId");
            amount = (String) requestData.get("amount");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

        JSONObject obj = new JSONObject();
        obj.put("orderId", orderId);
        obj.put("amount", amount);
        obj.put("paymentKey", paymentKey);

        String widgetSecretKey = "test_gsk_docs_OaPz8L5KdmQXkzRz3y47BMw6";
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] encodedBytes = encoder.encode((widgetSecretKey + ":").getBytes(StandardCharsets.UTF_8));
        String authorizations = "Basic " + new String(encodedBytes);

        URL url = new URL("https://api.tosspayments.com/v1/payments/confirm");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestProperty("Authorization", authorizations);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);

        OutputStream outputStream = connection.getOutputStream();
        outputStream.write(obj.toString().getBytes("UTF-8"));

        int code = connection.getResponseCode();
        boolean isSuccess = code == 200;

        InputStream responseStream = isSuccess ? connection.getInputStream() : connection.getErrorStream();

        Reader reader = new InputStreamReader(responseStream, StandardCharsets.UTF_8);
        JSONObject jsonObject = (JSONObject) parser.parse(reader);
        responseStream.close();

        // ★★★ [여기서부터 DB 저장 로직 시작] ★★★
        if (isSuccess) {
            PaymentVO vo = new PaymentVO();
            
            // 1. 기본 정보 담기
            vo.setPaymentKey((String) jsonObject.get("paymentKey"));
            vo.setOrderId((String) jsonObject.get("orderId"));
            vo.setMethod((String) jsonObject.get("method"));
            vo.setOrderName((String) jsonObject.get("orderName"));
            vo.setStatus((String) jsonObject.get("status")); // "DONE"
            vo.setApprovedAt((String) jsonObject.get("approvedAt"));

            // 2. 금액 처리 (JSON 숫자는 Long으로 변환)
            vo.setAmount(((Number) jsonObject.get("totalAmount")).longValue());

            // 3. 영수증 정보 (객체 안에 객체)
            JSONObject receipt = (JSONObject) jsonObject.get("receipt");
            if (receipt != null) {
                vo.setReceiptUrl((String) receipt.get("url"));
            }

            // 4. 카드 정보 (카드 결제일 때만 존재)
            JSONObject card = (JSONObject) jsonObject.get("card");
            if (card != null) {
                vo.setCardCompany((String) card.get("company"));
                vo.setCardNumber((String) card.get("number"));
            }

            // 5. 서비스 호출 -> DB 저장!
            paymentService.insert(vo);
            
            System.out.println("✅ DB 저장 성공! 주문번호: " + vo.getOrderId());
        }
        // ★★★ [DB 저장 로직 끝] ★★★

        return ResponseEntity.status(code).body(jsonObject);
    }
}