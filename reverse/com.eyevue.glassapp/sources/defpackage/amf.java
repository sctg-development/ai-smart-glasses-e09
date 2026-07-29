package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_StringsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,108:1\n1244#2,14:109\n1526#2,14:123\n*S KotlinDebug\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n*L\n45#1:109,14\n66#1:123,14\n*E\n"})
public class amf extends zlf {
    @bq7
    private static final char elementAt(CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.charAt(i);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character max(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return gmf.maxOrNull(charSequence);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character maxBy(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character maxWith(CharSequence charSequence, Comparator comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return gmf.maxWithOrNull(charSequence, comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character min(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return gmf.minOrNull(charSequence);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character minBy(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character minWith(CharSequence charSequence, Comparator comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return gmf.minWithOrNull(charSequence, comparator);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(CharSequence charSequence, gm6<? super Character, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (int i = 0; i < charSequence.length(); i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(CharSequence charSequence, gm6<? super Character, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (int i = 0; i < charSequence.length(); i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final SortedSet<Character> toSortedSet(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return (SortedSet) gmf.toCollection(charSequence, new TreeSet());
    }
}
