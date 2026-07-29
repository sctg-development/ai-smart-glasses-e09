package defpackage;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes7.dex */
public class i2b {
    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal dec(BigDecimal bigDecimal) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(BigDecimal.ONE);
        t08.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @bq7
    private static final BigDecimal div(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        t08.checkNotNullParameter(bigDecimal2, "other");
        BigDecimal bigDecimalDivide = bigDecimal.divide(bigDecimal2, RoundingMode.HALF_EVEN);
        t08.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
        return bigDecimalDivide;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal inc(BigDecimal bigDecimal) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        BigDecimal bigDecimalAdd = bigDecimal.add(BigDecimal.ONE);
        t08.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @bq7
    private static final BigDecimal minus(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        t08.checkNotNullParameter(bigDecimal2, "other");
        BigDecimal bigDecimalSubtract = bigDecimal.subtract(bigDecimal2);
        t08.checkNotNullExpressionValue(bigDecimalSubtract, "subtract(...)");
        return bigDecimalSubtract;
    }

    @bq7
    private static final BigDecimal plus(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        t08.checkNotNullParameter(bigDecimal2, "other");
        BigDecimal bigDecimalAdd = bigDecimal.add(bigDecimal2);
        t08.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        return bigDecimalAdd;
    }

    @bq7
    private static final BigDecimal rem(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        t08.checkNotNullParameter(bigDecimal2, "other");
        BigDecimal bigDecimalRemainder = bigDecimal.remainder(bigDecimal2);
        t08.checkNotNullExpressionValue(bigDecimalRemainder, "remainder(...)");
        return bigDecimalRemainder;
    }

    @bq7
    private static final BigDecimal times(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        t08.checkNotNullParameter(bigDecimal2, "other");
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(bigDecimal2);
        t08.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        return bigDecimalMultiply;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(int i) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    @bq7
    private static final BigDecimal unaryMinus(BigDecimal bigDecimal) {
        t08.checkNotNullParameter(bigDecimal, "<this>");
        BigDecimal bigDecimalNegate = bigDecimal.negate();
        t08.checkNotNullExpressionValue(bigDecimalNegate, "negate(...)");
        return bigDecimalNegate;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(int i, MathContext mathContext) {
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(i, mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(long j) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(j);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        return bigDecimalValueOf;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(long j, MathContext mathContext) {
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(j, mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(float f) {
        return new BigDecimal(String.valueOf(f));
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(float f, MathContext mathContext) {
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(f), mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(double d) {
        return new BigDecimal(String.valueOf(d));
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(double d, MathContext mathContext) {
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(String.valueOf(d), mathContext);
    }
}
