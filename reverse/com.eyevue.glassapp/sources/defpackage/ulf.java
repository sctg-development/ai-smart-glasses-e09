package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import com.blankj.utilcode.util.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStringsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,817:1\n1179#2,2:818\n1#3:820\n*S KotlinDebug\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n*L\n73#1:818,2\n*E\n"})
public class ulf extends tlf {
    @bq7
    private static final String String(byte[] bArr, int i, int i2, Charset charset) {
        t08.checkNotNullParameter(bArr, "bytes");
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(bArr, i, i2, charset);
    }

    @qz3(message = "Use replaceFirstChar instead.", replaceWith = @bkd(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }", imports = {"java.util.Locale"}))
    @dza
    @tz3(warningSince = "1.5")
    public static final String capitalize(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        Locale locale = Locale.getDefault();
        t08.checkNotNullExpressionValue(locale, "getDefault(...)");
        return capitalize(str, locale);
    }

    @bq7
    private static final int codePointAt(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return str.codePointAt(i);
    }

    @bq7
    private static final int codePointBefore(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return str.codePointBefore(i);
    }

    @bq7
    private static final int codePointCount(String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        return str.codePointCount(i, i2);
    }

    public static final int compareTo(@dza String str, @dza String str2, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "other");
        return z ? str.compareToIgnoreCase(str2) : str.compareTo(str2);
    }

    public static /* synthetic */ int compareTo$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return compareTo(str, str2, z);
    }

    @dza
    @nxe(version = "1.4")
    public static String concatToString(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    public static /* synthetic */ String concatToString$default(char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = cArr.length;
        }
        return concatToString(cArr, i, i2);
    }

    @bq7
    private static final boolean contentEquals(String str, CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, "charSequence");
        return str.contentEquals(charSequence);
    }

    @qz3(message = "Use replaceFirstChar instead.", replaceWith = @bkd(expression = "replaceFirstChar { it.lowercase(Locale.getDefault()) }", imports = {"java.util.Locale"}))
    @dza
    @tz3(warningSince = "1.5")
    public static final String decapitalize(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Locale locale = Locale.getDefault();
        t08.checkNotNullExpressionValue(locale, "getDefault(...)");
        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        String strSubstring2 = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    @dza
    @nxe(version = "1.4")
    public static String decodeToString(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, tu1.b);
    }

    public static /* synthetic */ String decodeToString$default(byte[] bArr, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return decodeToString(bArr, i, i2, z);
    }

    public static /* synthetic */ byte[] e(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        byte[] bytes = str.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @dza
    @nxe(version = "1.4")
    public static byte[] encodeToByteArray(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static /* synthetic */ byte[] encodeToByteArray$default(String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return encodeToByteArray(str, i, i2, z);
    }

    public static boolean endsWith(@dza String str, @dza String str2, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "suffix");
        return !z ? str.endsWith(str2) : regionMatches(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean endsWith$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return endsWith(str, str2, z);
    }

    public static boolean equals(@k1b String str, @k1b String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean equals$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return equals(str, str2, z);
    }

    public static /* synthetic */ char[] f(String str, char[] cArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = str.length();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(cArr, FirebaseAnalytics.d.z);
        str.getChars(i2, i3, cArr, i);
        return cArr;
    }

    @bq7
    private static final String format(String str, Object... objArr) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(objArr, f.y);
        String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
        t08.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static /* synthetic */ Pattern g(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        t08.checkNotNullParameter(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i);
        t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
        return patternCompile;
    }

    @dza
    public static Comparator<String> getCASE_INSENSITIVE_ORDER(@dza yjf yjfVar) {
        t08.checkNotNullParameter(yjfVar, "<this>");
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        t08.checkNotNullExpressionValue(comparator, "CASE_INSENSITIVE_ORDER");
        return comparator;
    }

    @bq7
    private static final String intern(String str) {
        t08.checkNotNullParameter(str, "<this>");
        String strIntern = str.intern();
        t08.checkNotNullExpressionValue(strIntern, "intern(...)");
        return strIntern;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String lowercase(String str) {
        t08.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @bq7
    private static final int nativeIndexOf(String str, char c, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return str.indexOf(c, i);
    }

    @bq7
    private static final int nativeLastIndexOf(String str, char c, int i) {
        t08.checkNotNullParameter(str, "<this>");
        return str.lastIndexOf(c, i);
    }

    @bq7
    private static final int offsetByCodePoints(String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        return str.offsetByCodePoints(i, i2);
    }

    public static final boolean regionMatches(@dza CharSequence charSequence, int i, @dza CharSequence charSequence2, int i2, int i3, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? regionMatches((String) charSequence, i, (String) charSequence2, i2, i3, z) : zlf.regionMatchesImpl(charSequence, i, charSequence2, i2, i3, z);
    }

    public static /* synthetic */ boolean regionMatches$default(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        return regionMatches(charSequence, i, charSequence2, i2, i3, z);
    }

    @dza
    public static String repeat(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + jo7.c).toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append(charSequence);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        t08.checkNotNull(string);
        return string;
    }

    @dza
    public static final String replace(@dza String str, char c, char c2, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        if (!z) {
            String strReplace = str.replace(c, c2);
            t08.checkNotNullExpressionValue(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (qu1.equals(cCharAt, c, z)) {
                cCharAt = c2;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static /* synthetic */ String replace$default(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return replace(str, c, c2, z);
    }

    @dza
    public static final String replaceFirst(@dza String str, char c, char c2, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        int iIndexOf$default = zlf.indexOf$default(str, c, 0, z, 2, (Object) null);
        return iIndexOf$default < 0 ? str : zlf.replaceRange((CharSequence) str, iIndexOf$default, iIndexOf$default + 1, (CharSequence) String.valueOf(c2)).toString();
    }

    public static /* synthetic */ String replaceFirst$default(String str, char c, char c2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return replaceFirst(str, c, c2, z);
    }

    @dza
    public static final List<String> split(@dza CharSequence charSequence, @dza Pattern pattern, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(pattern, "regex");
        zlf.requireNonNegativeLimit(i);
        if (i == 0) {
            i = -1;
        }
        String[] strArrSplit = pattern.split(charSequence, i);
        t08.checkNotNullExpressionValue(strArrSplit, "split(...)");
        return q70.asList(strArrSplit);
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, Pattern pattern, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return split(charSequence, pattern, i);
    }

    public static boolean startsWith(@dza String str, @dza String str2, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "prefix");
        return !z ? str.startsWith(str2) : regionMatches(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean startsWith$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return startsWith(str, str2, z);
    }

    @bq7
    private static final String substring(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        String strSubstring = str.substring(i);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @bq7
    private static final byte[] toByteArray(String str, Charset charset) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        byte[] bytes = str.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    @dza
    @nxe(version = "1.4")
    public static final char[] toCharArray(@dza String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, str.length());
        char[] cArr = new char[i2 - i];
        str.getChars(i, i2, cArr, 0);
        return cArr;
    }

    public static /* synthetic */ char[] toCharArray$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return toCharArray(str, i, i2);
    }

    @qz3(message = "Use lowercase() instead.", replaceWith = @bkd(expression = "lowercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final String toLowerCase(String str) {
        t08.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase();
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @bq7
    private static final Pattern toPattern(String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        Pattern patternCompile = Pattern.compile(str, i);
        t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
        return patternCompile;
    }

    @qz3(message = "Use uppercase() instead.", replaceWith = @bkd(expression = "uppercase(Locale.getDefault())", imports = {"java.util.Locale"}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final String toUpperCase(String str) {
        t08.checkNotNullParameter(str, "<this>");
        String upperCase = str.toUpperCase();
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String uppercase(String str) {
        t08.checkNotNullParameter(str, "<this>");
        String upperCase = str.toUpperCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @bq7
    private static final String String(byte[] bArr, Charset charset) {
        t08.checkNotNullParameter(bArr, "bytes");
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(bArr, charset);
    }

    @qz3(message = "Use replaceFirstChar instead.", replaceWith = @bkd(expression = "replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }", imports = {}))
    @zb9
    @dza
    @nxe(version = "1.4")
    @tz3(warningSince = "1.5")
    public static final String capitalize(@dza String str, @dza Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String strSubstring = str.substring(0, 1);
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strSubstring.toUpperCase(locale);
            t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb.append(upperCase);
        }
        String strSubstring2 = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    @dza
    @nxe(version = "1.4")
    public static String concatToString(@dza char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, cArr.length);
        return new String(cArr, i, i2 - i);
    }

    @bq7
    private static final boolean contentEquals(String str, StringBuffer stringBuffer) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(stringBuffer, "stringBuilder");
        return str.contentEquals(stringBuffer);
    }

    @qz3(message = "Use replaceFirstChar instead.", replaceWith = @bkd(expression = "replaceFirstChar { it.lowercase(locale) }", imports = {}))
    @zb9
    @dza
    @nxe(version = "1.4")
    @tz3(warningSince = "1.5")
    public static final String decapitalize(@dza String str, @dza Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        if (str.length() <= 0 || Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(0, 1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strSubstring.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        String strSubstring2 = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    @dza
    @nxe(version = "1.4")
    public static final String decodeToString(@dza byte[] bArr, int i, int i2, boolean z) {
        t08.checkNotNullParameter(bArr, "<this>");
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, bArr.length);
        if (!z) {
            return new String(bArr, i, i2 - i, tu1.b);
        }
        CharsetDecoder charsetDecoderNewDecoder = tu1.b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i, i2 - i)).toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.4")
    public static final byte[] encodeToByteArray(@dza String str, int i, int i2, boolean z) throws CharacterCodingException {
        t08.checkNotNullParameter(str, "<this>");
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, str.length());
        if (!z) {
            String strSubstring = str.substring(i, i2);
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Charset charset = tu1.b;
            t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
            byte[] bytes = strSubstring.getBytes(charset);
            t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }
        CharsetEncoder charsetEncoderNewEncoder = tu1.b.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, i, i2));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            t08.checkNotNull(bArrArray);
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                t08.checkNotNull(bArrArray2);
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    @bq7
    private static final String format(yjf yjfVar, String str, Object... objArr) {
        t08.checkNotNullParameter(yjfVar, "<this>");
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
        t08.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String lowercase(String str, Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @bq7
    private static final int nativeIndexOf(String str, String str2, int i) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "str");
        return str.indexOf(str2, i);
    }

    @bq7
    private static final int nativeLastIndexOf(String str, String str2, int i) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "str");
        return str.lastIndexOf(str2, i);
    }

    public static /* synthetic */ boolean regionMatches$default(String str, int i, String str2, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            z = false;
        }
        return regionMatches(str, i, str2, i2, i3, z);
    }

    public static /* synthetic */ String replace$default(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return replace(str, str2, str3, z);
    }

    public static /* synthetic */ String replaceFirst$default(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return replaceFirst(str, str2, str3, z);
    }

    public static /* synthetic */ boolean startsWith$default(String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return startsWith(str, str2, i, z);
    }

    @bq7
    private static final String substring(String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        String strSubstring = str.substring(i, i2);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @qz3(message = "Use lowercase() instead.", replaceWith = @bkd(expression = "lowercase(locale)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final String toLowerCase(String str, Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @qz3(message = "Use uppercase() instead.", replaceWith = @bkd(expression = "uppercase(locale)", imports = {}))
    @bq7
    @tz3(errorSince = "2.1", warningSince = "1.5")
    private static final String toUpperCase(String str, Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        String upperCase = str.toUpperCase(locale);
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final String uppercase(String str, Locale locale) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(locale, dr1.B);
        String upperCase = str.toUpperCase(locale);
        t08.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @bq7
    private static final String String(byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "bytes");
        return new String(bArr, i, i2, tu1.b);
    }

    @nxe(version = "1.5")
    public static boolean contentEquals(@k1b CharSequence charSequence, @k1b CharSequence charSequence2) {
        if ((charSequence instanceof String) && charSequence2 != null) {
            return ((String) charSequence).contentEquals(charSequence2);
        }
        return zlf.contentEqualsImpl(charSequence, charSequence2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String format(String str, Locale locale, Object... objArr) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(objArr, f.y);
        String str2 = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        t08.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @dza
    public static final String replaceFirst(@dza String str, @dza String str2, @dza String str3, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "oldValue");
        t08.checkNotNullParameter(str3, "newValue");
        int iIndexOf$default = zlf.indexOf$default(str, str2, 0, z, 2, (Object) null);
        return iIndexOf$default < 0 ? str : zlf.replaceRange((CharSequence) str, iIndexOf$default, str2.length() + iIndexOf$default, (CharSequence) str3).toString();
    }

    public static boolean startsWith(@dza String str, @dza String str2, int i, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "prefix");
        if (!z) {
            return str.startsWith(str2, i);
        }
        return regionMatches(str, i, str2, 0, str2.length(), z);
    }

    @bq7
    private static final char[] toCharArray(String str) {
        t08.checkNotNullParameter(str, "<this>");
        char[] charArray = str.toCharArray();
        t08.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return charArray;
    }

    @bq7
    private static final String String(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "bytes");
        return new String(bArr, tu1.b);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String format(yjf yjfVar, Locale locale, String str, Object... objArr) {
        t08.checkNotNullParameter(yjfVar, "<this>");
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        String str2 = String.format(locale, str, Arrays.copyOf(objArr, objArr.length));
        t08.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static boolean regionMatches(@dza String str, int i, @dza String str2, int i2, int i3, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "other");
        if (!z) {
            return str.regionMatches(i, str2, i2, i3);
        }
        return str.regionMatches(z, i, str2, i2, i3);
    }

    @bq7
    private static final char[] toCharArray(String str, char[] cArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(cArr, FirebaseAnalytics.d.z);
        str.getChars(i2, i3, cArr, i);
        return cArr;
    }

    @bq7
    private static final String String(char[] cArr) {
        t08.checkNotNullParameter(cArr, "chars");
        return new String(cArr);
    }

    @bq7
    private static final String String(char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "chars");
        return new String(cArr, i, i2);
    }

    @nxe(version = "1.5")
    public static final boolean contentEquals(@k1b CharSequence charSequence, @k1b CharSequence charSequence2, boolean z) {
        if (z) {
            return zlf.contentEqualsIgnoreCaseImpl(charSequence, charSequence2);
        }
        return contentEquals(charSequence, charSequence2);
    }

    @dza
    public static final String replace(@dza String str, @dza String str2, @dza String str3, boolean z) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "oldValue");
        t08.checkNotNullParameter(str3, "newValue");
        int i = 0;
        int iIndexOf = zlf.indexOf(str, str2, 0, z);
        if (iIndexOf < 0) {
            return str;
        }
        int length = str2.length();
        int iCoerceAtLeast = y6d.coerceAtLeast(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i, iIndexOf);
                sb.append(str3);
                i = iIndexOf + length;
                if (iIndexOf >= str.length()) {
                    break;
                }
                iIndexOf = zlf.indexOf(str, str2, iIndexOf + iCoerceAtLeast, z);
            } while (iIndexOf > 0);
            sb.append((CharSequence) str, i, str.length());
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        throw new OutOfMemoryError();
    }

    @bq7
    private static final String String(int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "codePoints");
        return new String(iArr, i, i2);
    }

    @bq7
    private static final String String(StringBuffer stringBuffer) {
        t08.checkNotNullParameter(stringBuffer, "stringBuffer");
        return new String(stringBuffer);
    }

    @bq7
    private static final String String(StringBuilder sb) {
        t08.checkNotNullParameter(sb, "stringBuilder");
        return new String(sb);
    }
}
