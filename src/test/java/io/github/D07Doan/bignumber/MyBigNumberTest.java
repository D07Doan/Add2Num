package io.github.d07doan.bignumber;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigInteger;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class MyBigNumberTest {

    private final MyBigNumber myBigNumber = new MyBigNumber();

    @Test
    @DisplayName("Ví dụ trong requirement: 1234 + 897 = 2131")
    void exampleFromRequirement() {
        assertEquals("2131", myBigNumber.sum("1234", "897"));
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
        // một chữ số, không nhớ / có nhớ
        "0, 0, 0",
        "1, 2, 3",
        "5, 5, 10",
        "9, 9, 18",
        // độ dài khác nhau, cả 2 chiều
        "897, 1234, 2131",
        "1, 999, 1000",
        "999, 1, 1000",
        // nhớ suốt chuỗi và tràn thêm 1 chữ số
        "99999999999999999999, 1, 100000000000000000000",
        "99, 99, 198",
        // không nhớ
        "123, 456, 579",
        // cộng với 0
        "0, 123456789, 123456789",
        // số 0 ở đầu được giữ nguyên độ dài
        "007, 5, 012",
        // vượt quá long (Long.MAX_VALUE = 9223372036854775807)
        "9223372036854775807, 9223372036854775807, 18446744073709551614",
    })
    void sumCases(String a, String b, String expected) {
        assertEquals(expected, myBigNumber.sum(a, b));
    }

    @Test
    @DisplayName("Phép cộng giao hoán: sum(a, b) == sum(b, a)")
    void commutative() {
        assertEquals(myBigNumber.sum("123456789", "987"), myBigNumber.sum("987", "123456789"));
    }

    @Test
    @DisplayName("So sánh với BigInteger trên 20 cặp số ngẫu nhiên (tới ~60 chữ số)")
    void randomAgainstBigInteger() {
        Random random = new Random(42); // seed cố định để test lặp lại được
        for (int n = 0; n < 20; n++) {
            BigInteger a = new BigInteger(random.nextInt(200) + 1, random);
            BigInteger b = new BigInteger(random.nextInt(200) + 1, random);
            assertEquals(a.add(b).toString(), myBigNumber.sum(a.toString(), b.toString()));
        }
    }
}
