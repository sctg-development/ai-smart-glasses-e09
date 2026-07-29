package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class pu1 {
    @o1d
    public static int checkRadix(int i) {
        if (2 <= i && i < 37) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new lu7(2, 36));
    }

    public static final int digitOf(char c, int i) {
        return Character.digit((int) c, i);
    }

    @dza
    public static final kt1 getCategory(char c) {
        return kt1.c.valueOf(Character.getType(c));
    }

    @dza
    public static final pt1 getDirectionality(char c) {
        return pt1.b.valueOf(Character.getDirectionality(c));
    }

    @bq7
    private static final boolean isDefined(char c) {
        return Character.isDefined(c);
    }

    @bq7
    private static final boolean isDigit(char c) {
        return Character.isDigit(c);
    }

    @bq7
    private static final boolean isHighSurrogate(char c) {
        return Character.isHighSurrogate(c);
    }

    @bq7
    private static final boolean isISOControl(char c) {
        return Character.isISOControl(c);
    }

    @bq7
    private static final boolean isIdentifierIgnorable(char c) {
        return Character.isIdentifierIgnorable(c);
    }

    @bq7
    private static final boolean isJavaIdentifierPart(char c) {
        return Character.isJavaIdentifierPart(c);
    }

    @bq7
    private static final boolean isJavaIdentifierStart(char c) {
        return Character.isJavaIdentifierStart(c);
    }

    @bq7
    private static final boolean isLetter(char c) {
        return Character.isLetter(c);
    }

    @bq7
    private static final boolean isLetterOrDigit(char c) {
        return Character.isLetterOrDigit(c);
    }

    @bq7
    private static final boolean isLowSurrogate(char c) {
        return Character.isLowSurrogate(c);
    }

    @bq7
    private static final boolean isLowerCase(char c) {
        return Character.isLowerCase(c);
    }

    @bq7
    private static final boolean isTitleCase(char c) {
        return Character.isTitleCase(c);
    }

    @bq7
    private static final boolean isUpperCase(char c) {
        return Character.isUpperCase(c);
    }

    public static boolean isWhitespace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String lowercase(char c) {
        String strValueOf = String.valueOf(c);
        t08.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final char lowercaseChar(char c) {
        return Character.toLowerCase(c);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    public static String titlecase(char c, @dza Locale locale) {
        t08.checkNotNullParameter(locale, dr1.B);
        String strUppercase = uppercase(c, locale);
        if (strUppercase.length() <= 1) {
            String strValueOf = String.valueOf(c);
            t08.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return !t08.areEqual(strUppercase, upperCase) ? strUppercase : String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return strUppercase;
        }
        char cCharAt = strUppercase.charAt(0);
        t08.checkNotNull(strUppercase, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = strUppercase.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return cCharAt + lowerCase;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final char titlecaseChar(char c) {
        return Character.toTitleCase(c);
    }

    @qz3(message = "Use lowercaseChar() instead.", replaceWith = @bkd(expression = "lowercaseChar()", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final char toLowerCase(char c) {
        return Character.toLowerCase(c);
    }

    @qz3(message = "Use titlecaseChar() instead.", replaceWith = @bkd(expression = "titlecaseChar()", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final char toTitleCase(char c) {
        return Character.toTitleCase(c);
    }

    @qz3(message = "Use uppercaseChar() instead.", replaceWith = @bkd(expression = "uppercaseChar()", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final char toUpperCase(char c) {
        return Character.toUpperCase(c);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String uppercase(char c) {
        String strValueOf = String.valueOf(c);
        t08.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final char uppercaseChar(char c) {
        return Character.toUpperCase(c);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    public static String lowercase(char c, @dza Locale locale) {
        t08.checkNotNullParameter(locale, dr1.B);
        String strValueOf = String.valueOf(c);
        t08.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    public static final String uppercase(char c, @dza Locale locale) {
        t08.checkNotNullParameter(locale, dr1.B);
        String strValueOf = String.valueOf(c);
        t08.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
