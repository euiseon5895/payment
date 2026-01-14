package kr.co.project;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import kr.co.project.reply.ReplyMapper;
import kr.co.project.reply.ReplyServiceImpl;
import kr.co.project.reply.ReplyVO;

@ExtendWith(MockitoExtension.class)
public class ServiceLayerTest {

	@Mock
    ReplyMapper replyMapper;
    
    @InjectMocks  // @Mock으로 생성된 replyMapper를 주입받음
    ReplyServiceImpl replyService; // ReplyServiceImpl 안에서 사용하는 replyMapper는 실제가 아니라 Mockito가 만든 가짜 객체가 됨.
    
    @Test
    @DisplayName("게시판 목록 조회 테스트")
    public void mockList() {
        // given (테스트 조건 및 Mock 동작 설정)
    	ReplyVO vo1 = new ReplyVO();
    	vo1.setTitle("제목1");
    	ReplyVO vo2 = new ReplyVO();
    	vo2.setTitle("제목2");
    	ReplyVO vo3 = new ReplyVO();
    	vo3.setTitle("제목3");
        List<ReplyVO> mockList = Arrays.asList(
            vo1,
            vo2,
            vo3
        );
        
        // when (실제 테스트 수행)
        // replyMapper.count() 실행시 항상 3을 반환하도록 설정.
        when(replyMapper.count(any(ReplyVO.class)))
            .thenReturn(mockList.size());
        when(replyMapper.list(any(ReplyVO.class)))
        	.thenReturn(mockList);
        
        // 내부적으로 replyMapper.count()와 replyMapper.list()를 호출하고, 결과를 map으로 묶어 반환한다고 가정.
        Map<String, Object> result = replyService.list(new ReplyVO());
        
        // then (검증)
        assertAll(
            () -> assertNotNull(result), // 결과가 null이 아닌지 확인
            () -> assertEquals(3, result.get("count")), // count 값이 3인지 확인
            () -> assertEquals(mockList, result.get("list")) // 리스트 내용이 mockList와 동일한지 확인
        );
        
        // 메서드 호출 검증
        // replyMapper.count()와 replyMapper.list()가 테스트 중 한 번 이상 호출되었는지를 체크함.
        verify(replyMapper).count(any(ReplyVO.class));
        verify(replyMapper).list(any(ReplyVO.class));
    }
	
}