package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nHexExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1249:1\n1198#1,7:1251\n1198#1,7:1258\n1198#1,7:1265\n1198#1,7:1272\n1198#1,7:1279\n1198#1,7:1286\n1198#1,7:1293\n1198#1,7:1300\n1209#1,5:1307\n1209#1,5:1312\n1198#1,7:1317\n1198#1,7:1324\n1209#1,5:1331\n1218#1,5:1336\n1#2:1250\n1188#3,3:1341\n1188#3,3:1344\n1188#3,3:1347\n1188#3,3:1350\n*S KotlinDebug\n*F\n+ 1 HexExtensions.kt\nkotlin/text/HexExtensionsKt\n*L\n457#1:1251,7\n490#1:1258,7\n494#1:1265,7\n497#1:1272,7\n538#1:1279,7\n541#1:1286,7\n546#1:1293,7\n551#1:1300,7\n558#1:1307,5\n559#1:1312,5\n1153#1:1317,7\n1155#1:1324,7\n1183#1:1331,5\n1191#1:1336,5\n43#1:1341,3\n44#1:1344,3\n55#1:1347,3\n56#1:1350,3\n*E\n"})
public final class i77 {

    @dza
    public static final String a = "0123456789abcdef";

    @dza
    public static final String b = "0123456789ABCDEF";

    @dza
    public static final int[] c;

    @dza
    public static final int[] d;

    @dza
    public static final int[] e;

    @dza
    public static final long[] f;

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = a.charAt(i2 & 15) | (a.charAt(i2 >> 4) << '\b');
        }
        c = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        d = iArr2;
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < a.length()) {
            iArr3[a.charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        e = iArr3;
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < a.length()) {
            jArr[a.charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        f = jArr;
    }

    public static /* synthetic */ byte a(String str, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToByte(str, i, i2, j77Var);
    }

    public static /* synthetic */ byte[] b(String str, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToByteArray(str, i, i2, j77Var);
    }

    public static /* synthetic */ int c(String str, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToInt(str, i, i2, j77Var);
    }

    private static final long charsPerSet(long j, int i, int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j2 = i;
        return (j * j2) + (((long) i2) * (j2 - 1));
    }

    private static final int checkContainsAt(String str, int i, int i2, String str2, boolean z, String str3) {
        if (str2.length() == 0) {
            return i;
        }
        int length = str2.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!qu1.equals(str2.charAt(i3), str.charAt(i + i3), z)) {
                throwNotContainedAt(str, i, i2, str2, str3);
            }
        }
        return i + str2.length();
    }

    private static final int checkFormatLength(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) iyg.m2393toStringimpl(iyg.m2347constructorimpl(j))));
    }

    private static final int checkNewLineAt(String str, int i, int i2) {
        if (str.charAt(i) == '\r') {
            int i3 = i + 1;
            return (i3 >= i2 || str.charAt(i3) != '\n') ? i3 : i + 2;
        }
        if (str.charAt(i) == '\n') {
            return i + 1;
        }
        throw new NumberFormatException("Expected a new line at index " + i + ", but was " + str.charAt(i));
    }

    private static final void checkNumberOfDigits(String str, int i, int i2, int i3) {
        int i4 = i2 - i;
        if (i4 < 1) {
            throwInvalidNumberOfDigits(str, i, i2, "at least", 1);
        } else if (i4 > i3) {
            checkZeroDigits(str, i, (i4 + i) - i3);
        }
    }

    private static final void checkPrefixSuffixNumberOfDigits(String str, int i, int i2, String str2, String str3, boolean z, int i3) {
        if ((i2 - i) - str2.length() <= str3.length()) {
            throwInvalidPrefixSuffix(str, i, i2, str2, str3);
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i4 = 0; i4 < length; i4++) {
                if (!qu1.equals(str2.charAt(i4), str.charAt(i + i4), z)) {
                    throwNotContainedAt(str, i, i2, str2, "prefix");
                }
            }
            i += str2.length();
        }
        int length2 = i2 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i5 = 0; i5 < length3; i5++) {
                if (!qu1.equals(str3.charAt(i5), str.charAt(length2 + i5), z)) {
                    throwNotContainedAt(str, length2, i2, str3, "suffix");
                }
            }
        }
        checkNumberOfDigits(str, i, length2, i3);
    }

    private static final void checkZeroDigits(String str, int i, int i2) {
        while (i < i2) {
            if (str.charAt(i) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + i + ", but was '" + str.charAt(i) + "'.\nThe result won't fit the type being parsed.");
            }
            i++;
        }
    }

    public static /* synthetic */ short d(String str, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToShort(str, i, i2, j77Var);
    }

    private static final int decimalFromHexDigitAt(String str, int i) {
        int i2;
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') == 0 && (i2 = e[cCharAt]) >= 0) {
            return i2;
        }
        throwInvalidDigitAt(str, i);
        throw new bg8();
    }

    private static final int formatByteAt(byte[] bArr, int i, String str, String str2, int[] iArr, char[] cArr, int i2) {
        return toCharArrayIfNotEmpty(str2, cArr, formatByteAt(bArr, i, iArr, cArr, toCharArrayIfNotEmpty(str, cArr, i2)));
    }

    private static final int formattedStringLength(int i, int i2, int i3, int i4) {
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j = i2;
        return checkFormatLength((((long) i) * (((((long) i3) + 2) + ((long) i4)) + j)) - j);
    }

    @dza
    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
        return c;
    }

    @l65
    public static /* synthetic */ void getBYTE_TO_LOWER_CASE_HEX_DIGITS$annotations() {
    }

    @l65
    @nxe(version = "1.9")
    public static final byte hexToByte(@dza String str, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToByte(str, 0, str.length(), j77Var);
    }

    public static /* synthetic */ byte hexToByte$default(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToByte(str, j77Var);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final byte[] hexToByteArray(@dza String str, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToByteArray(str, 0, str.length(), j77Var);
    }

    public static /* synthetic */ byte[] hexToByteArray$default(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToByteArray(str, j77Var);
    }

    @l65
    private static final byte[] hexToByteArrayNoLineAndGroupSeparator(String str, int i, int i2, j77.b bVar) {
        return bVar.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() ? hexToByteArrayShortByteSeparatorNoPrefixAndSuffix(str, i, i2, bVar) : hexToByteArrayNoLineAndGroupSeparatorSlowPath(str, i, i2, bVar);
    }

    @l65
    private static final byte[] hexToByteArrayNoLineAndGroupSeparatorSlowPath(String str, int i, int i2, j77.b bVar) {
        String bytePrefix = bVar.getBytePrefix();
        String byteSuffix = bVar.getByteSuffix();
        String byteSeparator = bVar.getByteSeparator();
        long length = byteSeparator.length();
        long length2 = ((long) bytePrefix.length()) + 2 + ((long) byteSuffix.length()) + length;
        long j = i2 - i;
        int i3 = (int) ((j + length) / length2);
        if ((((long) i3) * length2) - length != j) {
            return null;
        }
        boolean ignoreCase$kotlin_stdlib = bVar.getIgnoreCase$kotlin_stdlib();
        byte[] bArr = new byte[i3];
        if (bytePrefix.length() != 0) {
            int length3 = bytePrefix.length();
            for (int i4 = 0; i4 < length3; i4++) {
                if (!qu1.equals(bytePrefix.charAt(i4), str.charAt(i + i4), ignoreCase$kotlin_stdlib)) {
                    throwNotContainedAt(str, i, i2, bytePrefix, "byte prefix");
                }
            }
            i += bytePrefix.length();
        }
        String str2 = byteSuffix + byteSeparator + bytePrefix;
        int i5 = i3 - 1;
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i6] = parseByteAt(str, i);
            i += 2;
            if (str2.length() != 0) {
                int length4 = str2.length();
                for (int i7 = 0; i7 < length4; i7++) {
                    if (!qu1.equals(str2.charAt(i7), str.charAt(i + i7), ignoreCase$kotlin_stdlib)) {
                        throwNotContainedAt(str, i, i2, str2, "byte suffix + byte separator + byte prefix");
                    }
                }
                i += str2.length();
            }
        }
        bArr[i5] = parseByteAt(str, i);
        int i8 = i + 2;
        if (byteSuffix.length() != 0) {
            int length5 = byteSuffix.length();
            for (int i9 = 0; i9 < length5; i9++) {
                if (!qu1.equals(byteSuffix.charAt(i9), str.charAt(i8 + i9), ignoreCase$kotlin_stdlib)) {
                    throwNotContainedAt(str, i8, i2, byteSuffix, "byte suffix");
                }
            }
        }
        return bArr;
    }

    @l65
    private static final byte[] hexToByteArrayShortByteSeparatorNoPrefixAndSuffix(String str, int i, int i2, j77.b bVar) {
        int length = bVar.getByteSeparator().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i3 = i2 - i;
        int i4 = 2;
        if (length == 0) {
            if ((i3 & 1) != 0) {
                return null;
            }
            int i5 = i3 >> 1;
            byte[] bArr = new byte[i5];
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                bArr[i7] = parseByteAt(str, i6);
                i6 += 2;
            }
            return bArr;
        }
        if (i3 % 3 != 2) {
            return null;
        }
        int i8 = (i3 / 3) + 1;
        byte[] bArr2 = new byte[i8];
        char cCharAt = bVar.getByteSeparator().charAt(0);
        bArr2[0] = parseByteAt(str, 0);
        for (int i9 = 1; i9 < i8; i9++) {
            if (str.charAt(i4) != cCharAt) {
                String byteSeparator = bVar.getByteSeparator();
                boolean ignoreCase$kotlin_stdlib = bVar.getIgnoreCase$kotlin_stdlib();
                if (byteSeparator.length() != 0) {
                    int length2 = byteSeparator.length();
                    for (int i10 = 0; i10 < length2; i10++) {
                        if (!qu1.equals(byteSeparator.charAt(i10), str.charAt(i4 + i10), ignoreCase$kotlin_stdlib)) {
                            throwNotContainedAt(str, i4, i2, byteSeparator, "byte separator");
                        }
                    }
                    byteSeparator.length();
                }
            }
            bArr2[i9] = parseByteAt(str, i4 + 1);
            i4 += 3;
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc A[SYNTHETIC] */
    @l65
    private static final byte[] hexToByteArraySlowPath(String str, int i, int i2, j77.b bVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int length;
        int i7;
        int i8;
        int i9;
        int length2;
        int i10;
        int i11;
        int bytesPerLine = bVar.getBytesPerLine();
        int bytesPerGroup = bVar.getBytesPerGroup();
        String bytePrefix = bVar.getBytePrefix();
        String byteSuffix = bVar.getByteSuffix();
        String byteSeparator = bVar.getByteSeparator();
        String groupSeparator = bVar.getGroupSeparator();
        boolean ignoreCase$kotlin_stdlib = bVar.getIgnoreCase$kotlin_stdlib();
        int i12 = parsedByteArrayMaxSize(i2 - i, bytesPerLine, bytesPerGroup, groupSeparator.length(), byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        byte[] bArr = new byte[i12];
        int length3 = i;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (length3 < i2) {
            if (i14 == bytesPerLine) {
                length3 = checkNewLineAt(str, length3, i2);
                i3 = 0;
            } else {
                if (i15 == bytesPerGroup) {
                    if (groupSeparator.length() == 0) {
                        i5 = i14;
                    } else {
                        int length4 = groupSeparator.length();
                        int i16 = 0;
                        while (i16 < length4) {
                            int i17 = i14;
                            int i18 = length4;
                            if (!qu1.equals(groupSeparator.charAt(i16), str.charAt(length3 + i16), ignoreCase$kotlin_stdlib)) {
                                throwNotContainedAt(str, length3, i2, groupSeparator, "group separator");
                            }
                            i16++;
                            i14 = i17;
                            length4 = i18;
                        }
                        i5 = i14;
                        length3 += groupSeparator.length();
                    }
                    i3 = i5;
                } else {
                    int i19 = i14;
                    if (i15 != 0) {
                        if (byteSeparator.length() == 0) {
                            i4 = i15;
                        } else {
                            int length5 = byteSeparator.length();
                            int i20 = 0;
                            while (i20 < length5) {
                                int i21 = length5;
                                int i22 = i15;
                                if (!qu1.equals(byteSeparator.charAt(i20), str.charAt(length3 + i20), ignoreCase$kotlin_stdlib)) {
                                    throwNotContainedAt(str, length3, i2, byteSeparator, "byte separator");
                                }
                                i20++;
                                length5 = i21;
                                i15 = i22;
                            }
                            i4 = i15;
                            length3 += byteSeparator.length();
                        }
                        i3 = i19;
                        i15 = i4;
                    } else {
                        i3 = i19;
                    }
                }
                int i23 = i3 + 1;
                i6 = i15 + 1;
                if (bytePrefix.length() == 0) {
                    i8 = i6;
                } else {
                    length = bytePrefix.length();
                    i7 = 0;
                    while (i7 < length) {
                        int i24 = length;
                        int i25 = i6;
                        if (!qu1.equals(bytePrefix.charAt(i7), str.charAt(length3 + i7), ignoreCase$kotlin_stdlib)) {
                            throwNotContainedAt(str, length3, i2, bytePrefix, "byte prefix");
                        }
                        i7++;
                        length = i24;
                        i6 = i25;
                    }
                    i8 = i6;
                    length3 += bytePrefix.length();
                }
                if (i2 - 2 < length3) {
                    throwInvalidNumberOfDigits(str, length3, i2, "exactly", 2);
                }
                i9 = i13 + 1;
                bArr[i13] = parseByteAt(str, length3);
                length3 += 2;
                if (byteSuffix.length() == 0) {
                    i11 = i9;
                } else {
                    length2 = byteSuffix.length();
                    i10 = 0;
                    while (i10 < length2) {
                        int i26 = i9;
                        if (!qu1.equals(byteSuffix.charAt(i10), str.charAt(length3 + i10), ignoreCase$kotlin_stdlib)) {
                            throwNotContainedAt(str, length3, i2, byteSuffix, "byte suffix");
                        }
                        i10++;
                        i9 = i26;
                    }
                    i11 = i9;
                    length3 += byteSuffix.length();
                }
                i14 = i23;
                i13 = i11;
                i15 = i8;
            }
            i15 = 0;
            int i27 = i3 + 1;
            i6 = i15 + 1;
            if (bytePrefix.length() == 0) {
                i8 = i6;
            } else {
                length = bytePrefix.length();
                i7 = 0;
                while (i7 < length) {
                    int i28 = length;
                    int i29 = i6;
                    if (!qu1.equals(bytePrefix.charAt(i7), str.charAt(length3 + i7), ignoreCase$kotlin_stdlib)) {
                        throwNotContainedAt(str, length3, i2, bytePrefix, "byte prefix");
                    }
                    i7++;
                    length = i28;
                    i6 = i29;
                }
                i8 = i6;
                length3 += bytePrefix.length();
            }
            if (i2 - 2 < length3) {
                throwInvalidNumberOfDigits(str, length3, i2, "exactly", 2);
            }
            i9 = i13 + 1;
            bArr[i13] = parseByteAt(str, length3);
            length3 += 2;
            if (byteSuffix.length() == 0) {
                i11 = i9;
            } else {
                length2 = byteSuffix.length();
                i10 = 0;
                while (i10 < length2) {
                    int i210 = i9;
                    if (!qu1.equals(byteSuffix.charAt(i10), str.charAt(length3 + i10), ignoreCase$kotlin_stdlib)) {
                        throwNotContainedAt(str, length3, i2, byteSuffix, "byte suffix");
                    }
                    i10++;
                    i9 = i210;
                }
                i11 = i9;
                length3 += byteSuffix.length();
            }
            i14 = i27;
            i13 = i11;
            i15 = i8;
        }
        if (i13 == i12) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i13);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @l65
    @nxe(version = "1.9")
    public static final int hexToInt(@dza String str, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToInt(str, 0, str.length(), j77Var);
    }

    public static /* synthetic */ int hexToInt$default(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToInt(str, j77Var);
    }

    @l65
    private static final int hexToIntImpl(String str, int i, int i2, j77 j77Var, int i3) {
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, str.length());
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnly$kotlin_stdlib()) {
            checkNumberOfDigits(str, i, i2, i3);
            return parseInt(str, i, i2);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        checkPrefixSuffixNumberOfDigits(str, i, i2, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), i3);
        return parseInt(str, i + prefix.length(), i2 - suffix.length());
    }

    @l65
    @nxe(version = "1.9")
    public static final long hexToLong(@dza String str, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToLong(str, 0, str.length(), j77Var);
    }

    public static /* synthetic */ long hexToLong$default(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToLong(str, j77Var);
    }

    @l65
    private static final long hexToLongImpl(String str, int i, int i2, j77 j77Var, int i3) {
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, str.length());
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnly$kotlin_stdlib()) {
            checkNumberOfDigits(str, i, i2, i3);
            return parseLong(str, i, i2);
        }
        String prefix = number.getPrefix();
        String suffix = number.getSuffix();
        checkPrefixSuffixNumberOfDigits(str, i, i2, prefix, suffix, number.getIgnoreCase$kotlin_stdlib(), i3);
        return parseLong(str, i + prefix.length(), i2 - suffix.length());
    }

    @l65
    @nxe(version = "1.9")
    public static final short hexToShort(@dza String str, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToShort(str, 0, str.length(), j77Var);
    }

    public static /* synthetic */ short hexToShort$default(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToShort(str, j77Var);
    }

    private static final long longDecimalFromHexDigitAt(String str, int i) {
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') == 0) {
            long j = f[cCharAt];
            if (j >= 0) {
                return j;
            }
        }
        throwInvalidDigitAt(str, i);
        throw new bg8();
    }

    private static final byte parseByteAt(String str, int i) {
        int[] iArr;
        int i2;
        int i3;
        char cCharAt = str.charAt(i);
        if ((cCharAt >>> '\b') != 0 || (i2 = (iArr = e)[cCharAt]) < 0) {
            throwInvalidDigitAt(str, i);
            throw new bg8();
        }
        int i4 = i + 1;
        char cCharAt2 = str.charAt(i4);
        if ((cCharAt2 >>> '\b') == 0 && (i3 = iArr[cCharAt2]) >= 0) {
            return (byte) ((i2 << 4) | i3);
        }
        throwInvalidDigitAt(str, i4);
        throw new bg8();
    }

    private static final int parseInt(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        while (i < i2) {
            int i5 = i4 << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') != 0 || (i3 = e[cCharAt]) < 0) {
                throwInvalidDigitAt(str, i);
                throw new bg8();
            }
            i4 = i5 | i3;
            i++;
        }
        return i4;
    }

    private static final long parseLong(String str, int i, int i2) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char cCharAt = str.charAt(i);
            if ((cCharAt >>> '\b') == 0) {
                long j3 = f[cCharAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            throwInvalidDigitAt(str, i);
            throw new bg8();
        }
        return j;
    }

    public static final int parsedByteArrayMaxSize(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        long jCharsPerSet;
        if (i <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long j = ((long) i6) + 2 + ((long) i7);
        long jCharsPerSet2 = charsPerSet(j, i3, i5);
        if (i2 <= i3) {
            jCharsPerSet = charsPerSet(j, i2, i5);
        } else {
            jCharsPerSet = charsPerSet(jCharsPerSet2, i2 / i3, i4);
            int i8 = i2 % i3;
            if (i8 != 0) {
                jCharsPerSet = jCharsPerSet + ((long) i4) + charsPerSet(j, i8, i5);
            }
        }
        long j2 = i;
        long jWholeElementsPerSet = wholeElementsPerSet(j2, jCharsPerSet, 1);
        long j3 = j2 - ((jCharsPerSet + 1) * jWholeElementsPerSet);
        long jWholeElementsPerSet2 = wholeElementsPerSet(j3, jCharsPerSet2, i4);
        long j4 = j3 - ((jCharsPerSet2 + ((long) i4)) * jWholeElementsPerSet2);
        long jWholeElementsPerSet3 = wholeElementsPerSet(j4, j, i5);
        return (int) ((jWholeElementsPerSet * ((long) i2)) + (jWholeElementsPerSet2 * ((long) i3)) + jWholeElementsPerSet3 + ((long) (j4 - ((j + ((long) i5)) * jWholeElementsPerSet3) > 0 ? 1 : 0)));
    }

    private static final Void throwInvalidDigitAt(String str, int i) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i + ", but was " + str.charAt(i));
    }

    private static final void throwInvalidNumberOfDigits(String str, int i, int i2, String str2, int i3) {
        t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i3 + " hexadecimal digits at index " + i + ", but was \"" + strSubstring + "\" of length " + (i2 - i));
    }

    private static final void throwInvalidPrefixSuffix(String str, int i, int i2, String str2, String str3) {
        t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, i2);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + str2 + "\" and suffix \"" + str3 + "\", but was " + strSubstring);
    }

    private static final void throwNotContainedAt(String str, int i, int i2, String str2, String str3) {
        int iCoerceAtMost = y6d.coerceAtMost(str2.length() + i, i2);
        t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i, iCoerceAtMost);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i + ", but was " + strSubstring);
    }

    private static final int toCharArrayIfNotEmpty(String str, char[] cArr, int i) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                int length2 = str.length();
                t08.checkNotNull(str, "null cannot be cast to non-null type java.lang.String");
                str.getChars(0, length2, cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return i + str.length();
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(@dza byte[] bArr, @dza j77 j77Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return toHexString(bArr, 0, bArr.length, j77Var);
    }

    public static /* synthetic */ String toHexString$default(byte[] bArr, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(bArr, j77Var);
    }

    @l65
    private static final String toHexStringImpl(long j, j77.d dVar, String str, int i) {
        if ((i & 3) != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i2 = i >> 2;
        int minLength = dVar.getMinLength();
        int iCoerceAtLeast = y6d.coerceAtLeast(minLength - i2, 0);
        String prefix = dVar.getPrefix();
        String suffix = dVar.getSuffix();
        boolean removeLeadingZeros = dVar.getRemoveLeadingZeros();
        int iCheckFormatLength = checkFormatLength(((long) prefix.length()) + ((long) iCoerceAtLeast) + ((long) i2) + ((long) suffix.length()));
        char[] cArr = new char[iCheckFormatLength];
        int charArrayIfNotEmpty = toCharArrayIfNotEmpty(prefix, cArr, 0);
        if (iCoerceAtLeast > 0) {
            int i3 = iCoerceAtLeast + charArrayIfNotEmpty;
            q70.fill(cArr, str.charAt(0), charArrayIfNotEmpty, i3);
            charArrayIfNotEmpty = i3;
        }
        int i4 = i;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 -= 4;
            int i6 = (int) ((j >> i4) & 15);
            removeLeadingZeros = removeLeadingZeros && i6 == 0 && (i4 >> 2) >= minLength;
            if (!removeLeadingZeros) {
                cArr[charArrayIfNotEmpty] = str.charAt(i6);
                charArrayIfNotEmpty++;
            }
        }
        int charArrayIfNotEmpty2 = toCharArrayIfNotEmpty(suffix, cArr, charArrayIfNotEmpty);
        return charArrayIfNotEmpty2 == iCheckFormatLength ? ulf.concatToString(cArr) : ulf.concatToString$default(cArr, 0, charArrayIfNotEmpty2, 1, null);
    }

    @l65
    private static final String toHexStringNoLineAndGroupSeparator(byte[] bArr, int i, int i2, j77.b bVar, int[] iArr) {
        return bVar.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() ? toHexStringShortByteSeparatorNoPrefixAndSuffix(bArr, i, i2, bVar, iArr) : toHexStringNoLineAndGroupSeparatorSlowPath(bArr, i, i2, bVar, iArr);
    }

    @l65
    private static final String toHexStringNoLineAndGroupSeparatorSlowPath(byte[] bArr, int i, int i2, j77.b bVar, int[] iArr) {
        String bytePrefix = bVar.getBytePrefix();
        String byteSuffix = bVar.getByteSuffix();
        String byteSeparator = bVar.getByteSeparator();
        char[] cArr = new char[formattedStringLength(i2 - i, byteSeparator.length(), bytePrefix.length(), byteSuffix.length())];
        int byteAt = formatByteAt(bArr, i, bytePrefix, byteSuffix, iArr, cArr, 0);
        while (true) {
            i++;
            if (i >= i2) {
                return ulf.concatToString(cArr);
            }
            byteAt = formatByteAt(bArr, i, bytePrefix, byteSuffix, iArr, cArr, toCharArrayIfNotEmpty(byteSeparator, cArr, byteAt));
        }
    }

    @l65
    private static final String toHexStringShortByteSeparatorNoPrefixAndSuffix(byte[] bArr, int i, int i2, j77.b bVar, int[] iArr) {
        int length = bVar.getByteSeparator().length();
        if (length > 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i3 = i2 - i;
        int byteAt = 0;
        if (length == 0) {
            char[] cArr = new char[checkFormatLength(((long) i3) * 2)];
            while (i < i2) {
                byteAt = formatByteAt(bArr, i, iArr, cArr, byteAt);
                i++;
            }
            return ulf.concatToString(cArr);
        }
        char[] cArr2 = new char[checkFormatLength((((long) i3) * 3) - 1)];
        char cCharAt = bVar.getByteSeparator().charAt(0);
        int byteAt2 = formatByteAt(bArr, i, iArr, cArr2, 0);
        for (int i4 = i + 1; i4 < i2; i4++) {
            cArr2[byteAt2] = cCharAt;
            byteAt2 = formatByteAt(bArr, i4, iArr, cArr2, byteAt2 + 1);
        }
        return ulf.concatToString(cArr2);
    }

    @l65
    private static final String toHexStringSlowPath(byte[] bArr, int i, int i2, j77.b bVar, int[] iArr) {
        int i3;
        int i4;
        int bytesPerLine = bVar.getBytesPerLine();
        int bytesPerGroup = bVar.getBytesPerGroup();
        String bytePrefix = bVar.getBytePrefix();
        String byteSuffix = bVar.getByteSuffix();
        String byteSeparator = bVar.getByteSeparator();
        String groupSeparator = bVar.getGroupSeparator();
        int i5 = formattedStringLength(i2 - i, bytesPerLine, bytesPerGroup, groupSeparator.length(), byteSeparator.length(), bytePrefix.length(), byteSuffix.length());
        char[] cArr = new char[i5];
        int charArrayIfNotEmpty = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = i; i8 < i2; i8++) {
            if (i6 == bytesPerLine) {
                cArr[charArrayIfNotEmpty] = '\n';
                charArrayIfNotEmpty++;
                i3 = 0;
                i4 = 0;
            } else if (i7 == bytesPerGroup) {
                charArrayIfNotEmpty = toCharArrayIfNotEmpty(groupSeparator, cArr, charArrayIfNotEmpty);
                i3 = i6;
                i4 = 0;
            } else {
                i3 = i6;
                i4 = i7;
            }
            if (i4 != 0) {
                charArrayIfNotEmpty = toCharArrayIfNotEmpty(byteSeparator, cArr, charArrayIfNotEmpty);
            }
            charArrayIfNotEmpty = formatByteAt(bArr, i8, bytePrefix, byteSuffix, iArr, cArr, charArrayIfNotEmpty);
            i7 = i4 + 1;
            i6 = i3 + 1;
        }
        if (charArrayIfNotEmpty == i5) {
            return ulf.concatToString(cArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    private static final long wholeElementsPerSet(long j, long j2, int i) {
        if (j <= 0 || j2 <= 0) {
            return 0L;
        }
        long j3 = i;
        return (j + j3) / (j2 + j3);
    }

    @l65
    private static final byte hexToByte(String str, int i, int i2, j77 j77Var) {
        return (byte) hexToIntImpl(str, i, i2, j77Var, 2);
    }

    @l65
    private static final byte[] hexToByteArray(String str, int i, int i2, j77 j77Var) {
        byte[] bArrHexToByteArrayNoLineAndGroupSeparator;
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, str.length());
        if (i == i2) {
            return new byte[0];
        }
        j77.b bytes = j77Var.getBytes();
        return (!bytes.getNoLineAndGroupSeparator$kotlin_stdlib() || (bArrHexToByteArrayNoLineAndGroupSeparator = hexToByteArrayNoLineAndGroupSeparator(str, i, i2, bytes)) == null) ? hexToByteArraySlowPath(str, i, i2, bytes) : bArrHexToByteArrayNoLineAndGroupSeparator;
    }

    @l65
    private static final int hexToInt(String str, int i, int i2, j77 j77Var) {
        return hexToIntImpl(str, i, i2, j77Var, 8);
    }

    @l65
    public static final long hexToLong(@dza String str, int i, int i2, @dza j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return hexToLongImpl(str, i, i2, j77Var, 16);
    }

    @l65
    private static final short hexToShort(String str, int i, int i2, j77 j77Var) {
        return (short) hexToIntImpl(str, i, i2, j77Var, 4);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(@dza byte[] bArr, int i, int i2, @dza j77 j77Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i, i2, bArr.length);
        if (i == i2) {
            return "";
        }
        int[] iArr = j77Var.getUpperCase() ? d : c;
        j77.b bytes = j77Var.getBytes();
        return bytes.getNoLineAndGroupSeparator$kotlin_stdlib() ? toHexStringNoLineAndGroupSeparator(bArr, i, i2, bytes, iArr) : toHexStringSlowPath(bArr, i, i2, bytes, iArr);
    }

    public static final int formattedStringLength(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i > 0) {
            int i8 = i - 1;
            int i9 = i8 / i2;
            int i10 = (i2 - 1) / i3;
            int i11 = i % i2;
            if (i11 != 0) {
                i2 = i11;
            }
            int i12 = (i10 * i9) + ((i2 - 1) / i3);
            return checkFormatLength(((long) i9) + (((long) i12) * ((long) i4)) + (((long) ((i8 - i9) - i12)) * ((long) i5)) + (((long) i) * (((long) i6) + 2 + ((long) i7))));
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static /* synthetic */ long hexToLong$default(String str, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return hexToLong(str, i, i2, j77Var);
    }

    public static /* synthetic */ String toHexString$default(byte[] bArr, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(bArr, i, i2, j77Var);
    }

    private static final int formatByteAt(byte[] bArr, int i, int[] iArr, char[] cArr, int i2) {
        int i3 = iArr[bArr[i] & 255];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & 255);
        return i2 + 2;
    }

    public static /* synthetic */ String toHexString$default(byte b2, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(b2, j77Var);
    }

    public static /* synthetic */ String toHexString$default(short s, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(s, j77Var);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(byte b2, @dza j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        String str = j77Var.getUpperCase() ? "0123456789ABCDEF" : a;
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((b2 >> 4) & 15), str.charAt(b2 & 15)};
            if (number.getRemoveLeadingZeros()) {
                return ulf.concatToString$default(cArr, y6d.coerceAtMost((Integer.numberOfLeadingZeros(b2 & 255) - 24) >> 2, 1), 0, 2, null);
            }
            return ulf.concatToString(cArr);
        }
        return toHexStringImpl(b2, number, str, 8);
    }

    public static /* synthetic */ String toHexString$default(int i, j77 j77Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(i, j77Var);
    }

    public static /* synthetic */ String toHexString$default(long j, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        return toHexString(j, j77Var);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(short s, @dza j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        String str = j77Var.getUpperCase() ? "0123456789ABCDEF" : a;
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((s >> 12) & 15), str.charAt((s >> 8) & 15), str.charAt((s >> 4) & 15), str.charAt(s & 15)};
            if (number.getRemoveLeadingZeros()) {
                return ulf.concatToString$default(cArr, y6d.coerceAtMost((Integer.numberOfLeadingZeros(s & czg.d) - 16) >> 2, 3), 0, 2, null);
            }
            return ulf.concatToString(cArr);
        }
        return toHexStringImpl(s, number, str, 16);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(int i, @dza j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        String str = j77Var.getUpperCase() ? "0123456789ABCDEF" : a;
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((i >> 28) & 15), str.charAt((i >> 24) & 15), str.charAt((i >> 20) & 15), str.charAt((i >> 16) & 15), str.charAt((i >> 12) & 15), str.charAt((i >> 8) & 15), str.charAt((i >> 4) & 15), str.charAt(i & 15)};
            if (number.getRemoveLeadingZeros()) {
                return ulf.concatToString$default(cArr, y6d.coerceAtMost(Integer.numberOfLeadingZeros(i) >> 2, 7), 0, 2, null);
            }
            return ulf.concatToString(cArr);
        }
        return toHexStringImpl(i, number, str, 32);
    }

    @l65
    @dza
    @nxe(version = "1.9")
    public static final String toHexString(long j, @dza j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        String str = j77Var.getUpperCase() ? "0123456789ABCDEF" : a;
        j77.d number = j77Var.getNumber();
        if (number.isDigitsOnlyAndNoPadding$kotlin_stdlib()) {
            char[] cArr = {str.charAt((int) ((j >> 60) & 15)), str.charAt((int) ((j >> 56) & 15)), str.charAt((int) ((j >> 52) & 15)), str.charAt((int) ((j >> 48) & 15)), str.charAt((int) ((j >> 44) & 15)), str.charAt((int) ((j >> 40) & 15)), str.charAt((int) ((j >> 36) & 15)), str.charAt((int) ((j >> 32) & 15)), str.charAt((int) ((j >> 28) & 15)), str.charAt((int) ((j >> 24) & 15)), str.charAt((int) ((j >> 20) & 15)), str.charAt((int) ((j >> 16) & 15)), str.charAt((int) ((j >> 12) & 15)), str.charAt((int) ((j >> 8) & 15)), str.charAt((int) ((j >> 4) & 15)), str.charAt((int) (15 & j))};
            if (number.getRemoveLeadingZeros()) {
                return ulf.concatToString$default(cArr, y6d.coerceAtMost(Long.numberOfLeadingZeros(j) >> 2, 15), 0, 2, null);
            }
            return ulf.concatToString(cArr);
        }
        return toHexStringImpl(j, number, str, 64);
    }
}
