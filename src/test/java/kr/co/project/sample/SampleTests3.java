package kr.co.project.sample;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class SampleTests3 {
	@ParameterizedTest
    @DisplayName("이메일 유효성 검증 - 잘못된 형식")
    @ValueSource(strings = {
        "invalid",
        "invalid@",
        "@invalid.com",
        "invalid@.com",
        "invalid@com."
    })
    void invalidEmailTest(String email) {
        assertTrue(email.indexOf("@") > -1);
    }
}