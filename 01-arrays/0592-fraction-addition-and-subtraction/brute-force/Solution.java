import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Solution {
    public String fractionAddition(String expression) {
        List<BigInteger> tops = new ArrayList<>();
        List<BigInteger> bottoms = new ArrayList<>();
        Matcher fractions = Pattern.compile("([+-]?\\d+)/(\\d+)").matcher(expression);
        BigInteger common = BigInteger.ONE;
        while (fractions.find()) {
            BigInteger bottom = new BigInteger(fractions.group(2));
            tops.add(new BigInteger(fractions.group(1)));
            bottoms.add(bottom);
            // Multiplying denominators is simple but can create a large product.
            common = common.multiply(bottom);
        }
        BigInteger sum = BigInteger.ZERO;
        for (int i = 0; i < tops.size(); i++) {
            sum = sum.add(tops.get(i).multiply(common.divide(bottoms.get(i))));
        }
        BigInteger gcd = sum.gcd(common);
        return sum.divide(gcd) + "/" + common.divide(gcd);
    }
}
