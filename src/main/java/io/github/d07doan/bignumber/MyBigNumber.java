package io.github.d07doan.bignumber;

import java.nio.CharBuffer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyBigNumber {

    private static final Logger LOGGER = LoggerFactory.getLogger(MyBigNumber.class);

    /**
     * Returns stn1 + stn2.
     *
     * @param stn1 first number, digits only
     * @param stn2 second number, digits only
     * @return the sum as a string
     */

    public String sum(String stn1, String stn2) {
        LOGGER.info("sum(\"{}\", \"{}\")", stn1, stn2);

        int i = stn1.length() - 1;
        int j = stn2.length() - 1;

        char[] result = new char[Math.max(stn1.length(), stn2.length()) + 1];
        int pos = result.length;
        int carry = 0;
        int step = 1;

        while (i >= 0 || j >= 0) {
            int d1 = i >= 0 ? stn1.charAt(i--) - '0' : 0;
            int d2 = j >= 0 ? stn2.charAt(j--) - '0' : 0;
            int total = d1 + d2 + carry;
            int digit = total % 10;
            result[--pos] = (char) ('0' + digit);

            LOGGER.info("Step {}: {} + {} = {}, plus carry {} = {}. Write {}, result so far \"{}\". Carry {}.",
                    step, d1, d2, d1 + d2, carry, total,
                    digit, CharBuffer.wrap(result, pos, result.length - pos), total / 10);
            carry = total / 10;
            step++;
        }

        if (carry > 0) {
            result[--pos] = (char) ('0' + carry);
            LOGGER.info("Step {}: write the remaining carry {} in front.", step, carry);
        }

        String answer = new String(result, pos, result.length - pos);
        LOGGER.info("Result: {} + {} = {}", stn1, stn2, answer);
        return answer;
    }
}
