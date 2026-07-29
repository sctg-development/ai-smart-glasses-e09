package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* JADX INFO: loaded from: classes7.dex */
public class j2b extends i2b {
    public static /* synthetic */ BigDecimal a(BigInteger bigInteger, int i, MathContext mathContext, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            mathContext = MathContext.UNLIMITED;
        }
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(bigInteger, i, mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger and(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerAnd = bigInteger.and(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerAnd, "and(...)");
        return bigIntegerAnd;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger dec(BigInteger bigInteger) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerSubtract = bigInteger.subtract(BigInteger.ONE);
        t08.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        return bigIntegerSubtract;
    }

    @bq7
    private static final BigInteger div(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerDivide = bigInteger.divide(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerDivide, "divide(...)");
        return bigIntegerDivide;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger inc(BigInteger bigInteger) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerAdd = bigInteger.add(BigInteger.ONE);
        t08.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        return bigIntegerAdd;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger inv(BigInteger bigInteger) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerNot = bigInteger.not();
        t08.checkNotNullExpressionValue(bigIntegerNot, "not(...)");
        return bigIntegerNot;
    }

    @bq7
    private static final BigInteger minus(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        return bigIntegerSubtract;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger or(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerOr = bigInteger.or(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerOr, "or(...)");
        return bigIntegerOr;
    }

    @bq7
    private static final BigInteger plus(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        return bigIntegerAdd;
    }

    @bq7
    @nxe(version = "1.1")
    private static final BigInteger rem(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerRemainder = bigInteger.remainder(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        return bigIntegerRemainder;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger shl(BigInteger bigInteger, int i) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(i);
        t08.checkNotNullExpressionValue(bigIntegerShiftLeft, "shiftLeft(...)");
        return bigIntegerShiftLeft;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger shr(BigInteger bigInteger, int i) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(i);
        t08.checkNotNullExpressionValue(bigIntegerShiftRight, "shiftRight(...)");
        return bigIntegerShiftRight;
    }

    @bq7
    private static final BigInteger times(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        return bigIntegerMultiply;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(BigInteger bigInteger) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        return new BigDecimal(bigInteger);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger toBigInteger(int i) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(i);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        return bigIntegerValueOf;
    }

    @bq7
    private static final BigInteger unaryMinus(BigInteger bigInteger) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        BigInteger bigIntegerNegate = bigInteger.negate();
        t08.checkNotNullExpressionValue(bigIntegerNegate, "negate(...)");
        return bigIntegerNegate;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger xor(BigInteger bigInteger, BigInteger bigInteger2) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(bigInteger2, "other");
        BigInteger bigIntegerXor = bigInteger.xor(bigInteger2);
        t08.checkNotNullExpressionValue(bigIntegerXor, "xor(...)");
        return bigIntegerXor;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(BigInteger bigInteger, int i, MathContext mathContext) {
        t08.checkNotNullParameter(bigInteger, "<this>");
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(bigInteger, i, mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger toBigInteger(long j) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        return bigIntegerValueOf;
    }
}
