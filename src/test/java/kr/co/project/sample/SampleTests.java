package kr.co.project.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SampleTests {
	// 모든 테스트 전 실행
//	@BeforeAll
//	static void beforeAll() {
//		System.out.println("BeforeAll");
//	}
//	
//	// 각 테스트 전 실행
//	@BeforeEach
//	void beforeEach() {
//		System.out.println("BeforeEach");
//	}
//	
//	// 모든 테스트 후 실행
//	@AfterAll
//	static void afterAll() {
//		System.out.println("AfterAll");
//	}
//	
//	// 각 테스트 후 실행
//	@AfterEach
//	void afterEach() {
//		System.out.println("AfterEach");
//	}
//	
//	@Test
//	void test() {
//		System.out.println("test");
//	}
//	
//	@Test
//	void test2() {
//		System.out.println("test2");
//	}
	@Test
	public void testEaxm() {
		
		
		
	    System.out.println("1");
	    String name = "홍길동";
	    System.out.println("2");
	    assertEquals(name, "김길동");
	    System.out.println("3");
	    assertEquals(name, "홍길동");
	    System.out.println("4");
	}
	
}