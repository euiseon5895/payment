package kr.co.project.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.junit.jupiter.api.Assumptions.assumingThat;

import org.junit.jupiter.api.Test;

public class SampleTests2 {
	/*
	 Assertions : 성공/실패 검증
	 assertEquals(a,b) : 같은지 검증
	 assertTrue(a) : true인지 검증
	 assertFalse(a) : false인지 검증
	 assertNull(a) : null인지 검증
	 assertNotNull(a) : null이 아닌지 검증
	 assertArrayEquals(a,b) : 배열이 같은지 검증
	 */
	@Test
	void test1() {
		String a = "홍길동";
		String b = "홍길동1";
		assertEquals(a, b);
	}
	
	/*
	 Assumptions : 성공한 경우에만 테스트 실행
	 assumeTrue() : true인지 (false이면 실패)
	 assumeFalse() : false인지 (true이면 실패)
	 assumeEquals() : 같은지
	 assumingThat(boolean, executable) : 첫 번째 인자가 True면 두 번째 인자로 들어온 함수 실행
	 */
	@Test
	void test2() {
		assumeTrue(1==2);
		assertEquals("a", "a"); // 미실행
	}
	
	@Test
	void test3() {
		assumingThat(1==1, ()->{
			System.out.println("성공");
		});
	}
}
