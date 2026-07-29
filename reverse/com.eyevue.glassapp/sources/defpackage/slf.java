package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStringNumberConversionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n1#1,274:1\n265#1,7:275\n265#1,7:282\n265#1,7:289\n265#1,7:296\n*S KotlinDebug\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n142#1:275,7\n149#1:282,7\n229#1:289,7\n240#1:296,7\n*E\n"})
public class slf extends rlf {
    private static final <T> T screenFloatValue$StringsKt__StringNumberConversionsJVMKt(String str, gm6<? super String, ? extends T> gm6Var) {
        try {
            if (l8e.b.matches(str)) {
                return gm6Var.invoke(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return new BigDecimal(str);
    }

    @nxe(version = "1.2")
    @k1b
    public static final BigDecimal toBigDecimalOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        try {
            if (l8e.b.matches(str)) {
                return new BigDecimal(str);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger toBigInteger(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return new BigInteger(str);
    }

    @nxe(version = "1.2")
    @k1b
    public static final BigInteger toBigIntegerOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return toBigIntegerOrNull(str, 10);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean toBoolean(String str) {
        return Boolean.parseBoolean(str);
    }

    @bq7
    private static final byte toByte(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Byte.parseByte(str);
    }

    @bq7
    private static final double toDouble(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Double.parseDouble(str);
    }

    @nxe(version = "1.1")
    @k1b
    public static Double toDoubleOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        try {
            if (l8e.b.matches(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @bq7
    private static final float toFloat(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Float.parseFloat(str);
    }

    @nxe(version = "1.1")
    @k1b
    public static Float toFloatOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        try {
            if (l8e.b.matches(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @bq7
    private static final int toInt(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Integer.parseInt(str);
    }

    @bq7
    private static final long toLong(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Long.parseLong(str);
    }

    @bq7
    private static final short toShort(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return Short.parseShort(str);
    }

    @bq7
    @nxe(version = "1.1")
    private static final String toString(byte b, int i) {
        String string = Integer.toString(b, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigDecimal toBigDecimal(String str, MathContext mathContext) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    @bq7
    @nxe(version = "1.2")
    private static final BigInteger toBigInteger(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return new BigInteger(str, pu1.checkRadix(i));
    }

    @nxe(version = "1.2")
    @k1b
    public static final BigInteger toBigIntegerOrNull(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        pu1.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i2 = str.charAt(0) == '-' ? 1 : 0; i2 < length; i2++) {
                if (pu1.digitOf(str.charAt(i2), i) < 0) {
                    return null;
                }
            }
        } else if (pu1.digitOf(str.charAt(0), i) < 0) {
            return null;
        }
        return new BigInteger(str, pu1.checkRadix(i));
    }

    @bq7
    @nxe(version = "1.1")
    private static final byte toByte(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return Byte.parseByte(str, pu1.checkRadix(i));
    }

    @bq7
    @nxe(version = "1.1")
    private static final int toInt(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return Integer.parseInt(str, pu1.checkRadix(i));
    }

    @bq7
    @nxe(version = "1.1")
    private static final long toLong(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return Long.parseLong(str, pu1.checkRadix(i));
    }

    @bq7
    @nxe(version = "1.1")
    private static final short toShort(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return Short.parseShort(str, pu1.checkRadix(i));
    }

    @bq7
    @nxe(version = "1.1")
    private static final String toString(short s, int i) {
        String string = Integer.toString(s, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @bq7
    @nxe(version = "1.1")
    private static final String toString(int i, int i2) {
        String string = Integer.toString(i, pu1.checkRadix(i2));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @nxe(version = "1.2")
    @k1b
    public static final BigDecimal toBigDecimalOrNull(@dza String str, @dza MathContext mathContext) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(mathContext, "mathContext");
        try {
            if (l8e.b.matches(str)) {
                return new BigDecimal(str, mathContext);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @bq7
    @nxe(version = "1.1")
    private static final String toString(long j, int i) {
        String string = Long.toString(j, pu1.checkRadix(i));
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
