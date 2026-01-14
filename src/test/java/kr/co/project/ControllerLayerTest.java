package kr.co.project;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import kr.co.project.reply.ReplyController;
import kr.co.project.reply.ReplyMapper;
import kr.co.project.reply.ReplyServiceImpl;

//Mockito의 기능을 JUnit5 테스트에 통합하여 사용할 수 있게 해주는 어노테이션
@ExtendWith(MockitoExtension.class)
public class ControllerLayerTest {

 // ReplyMapper를 Mock 객체로 생성 (실제 DB와 연결하지 않음)
 @Mock
 ReplyMapper replyMapper;
 
 // ReplyServiceImpl도 Mock 객체로 생성
 @Mock
 ReplyServiceImpl replyService;

 // 테스트 대상인 컨트롤러 객체를 생성하고, 위에서 만든 mock 객체들을 주입
 // 즉, replyService는 실제 구현이 아닌 가짜(Mock) 객체로 주입됨
 @InjectMocks
 ReplyController replyController;

 // Spring MVC 테스트를 위한 MockMvc 객체
 // 실제 WAS 없이 컨트롤러를 테스트할 수 있게 해주는 클래스
 MockMvc mockMvc;

 // 각 테스트 실행 전에 MockMvc 객체 초기화
 @BeforeEach
 void init() {
     // 단독 컨트롤러(replyController)만 주입해서 테스트하기 위한 설정
     mockMvc = MockMvcBuilders
             .standaloneSetup(replyController) // ReplyController만 테스트 대상
             .build();
 }

 @Test
 @DisplayName("게시판 목록 조회 테스트")
 public void mockList() throws Exception {
     // mockMvc를 통해 가상의 HTTP GET 요청 수행
     mockMvc.perform(get("/reply/index.do")) // /reply/index.do URL로 GET 요청
             .andExpect(status().isOk())     // HTTP 200 OK 응답을 기대함
             .andDo(print());                // 요청/응답 결과를 콘솔에 출력
 }
}

