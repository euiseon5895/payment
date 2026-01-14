<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
  <head>
    <meta charset="utf-8" />
    <title>결제 성공</title>
  </head>
  <body>
    <h2>결제 성공! 🎉</h2>
    
    <p><strong>주문번호:</strong> <span id="orderId"></span></p>
    <p><strong>주문명:</strong> <span id="orderName"></span></p> 
    <p><strong>결제금액:</strong> <span id="totalAmount"></span></p>
    <p><strong>결제수단:</strong> <span id="method"></span></p>
    <p><strong>승인일시:</strong> <span id="approvedAt"></span></p>
    <p><strong>PaymentKey:</strong> <span id="paymentKey"></span></p>

    <script>
      // 1. 주소창 파라미터 가져오기 (이건 그대로 둡니다)
      const urlParams = new URLSearchParams(window.location.search);
      const paymentKey = urlParams.get("paymentKey");
      const orderId = urlParams.get("orderId");
      const amount = urlParams.get("amount");

      async function confirm() {
        const requestData = {
          paymentKey: paymentKey,
          orderId: orderId,
          amount: amount,
        };

        const response = await fetch("/project/confirm", {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(requestData),
        });

        const json = await response.json();

        if (!response.ok) {
          console.log(json);
          window.location.href = `/fail?message=${json.message}&code=${json.code}`;
          return;
        }

        // ======= [★ 여기가 수정 포인트입니다] =======
        
        console.log("토스 응답 데이터:", json); // F12 콘솔에서 확인해보세요!

        // 1. HTML 태그 찾기
        const orderIdElement = document.getElementById("orderId");
        const orderNameElement = document.getElementById("orderName"); // 추가됨
        const amountElement = document.getElementById("totalAmount");  // id 수정됨
        const methodElement = document.getElementById("method");       // 추가됨
        const approvedAtElement = document.getElementById("approvedAt"); // 추가됨
        const paymentKeyElement = document.getElementById("paymentKey");

        // 2. 데이터 채워 넣기 (토스 JSON 필드명 기준)
        orderIdElement.textContent = json.orderId;
        
        // ★ 중요: 토스는 응답 줄 때 'totalAmount'라고 줍니다!
        amountElement.textContent = json.totalAmount.toLocaleString() + "원"; 
        
        // 주문명 (Toss 티셔츠 외 1건 등)
        orderNameElement.textContent = json.orderName; 
        
        // 결제 수단 (카드, 가상계좌 등)
        methodElement.textContent = json.method;
        
        // 승인 시간 (보기 좋게 자르기)
        // 토스 시간 포맷: 2024-01-14T12:34:56+09:00
        approvedAtElement.textContent = json.approvedAt.substring(0, 19).replace('T', ' ');

        paymentKeyElement.textContent = json.paymentKey;
      }
      
      confirm();
    </script>
  </body>
</html>