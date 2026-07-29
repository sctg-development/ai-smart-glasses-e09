package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.iflytek.aikit.core.AiHelper;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.8")
@r55
public class co0 {
    public static final int e = 8;
    public static final int f = 6;
    public static final int g = 3;
    public static final int h = 4;
    public static final byte i = 61;
    public static final int j = 76;
    public static final int k = 19;

    @dza
    public static final co0 m;

    @dza
    public static final co0 n;
    public final boolean a;
    public final boolean b;

    @dza
    public final b c;

    @dza
    public static final a d = new a(null);

    @dza
    public static final byte[] l = {13, 10};

    public static final class a extends co0 {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final co0 getMime() {
            return co0.n;
        }

        @dza
        public final byte[] getMimeLineSeparatorSymbols$kotlin_stdlib() {
            return co0.l;
        }

        @dza
        public final co0 getUrlSafe() {
            return co0.m;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private a() {
            boolean z = false;
            super(z, z, b.PRESENT, null);
        }
    }

    @nxe(version = AiHelper.i)
    public enum b {
        PRESENT,
        ABSENT,
        PRESENT_OPTIONAL,
        ABSENT_OPTIONAL;

        public static final /* synthetic */ qv4 f = sv4.enumEntries(values());

        @dza
        public static qv4<b> getEntries() {
            return f;
        }
    }

    static {
        b bVar = b.PRESENT;
        m = new co0(true, false, bVar);
        n = new co0(false, true, bVar);
    }

    public /* synthetic */ co0(boolean z, boolean z2, b bVar, oo3 oo3Var) {
        this(z, z2, bVar);
    }

    private final void checkDestinationBounds(int i2, int i3, int i4) {
        if (i3 < 0 || i3 > i2) {
            throw new IndexOutOfBoundsException("destination offset: " + i3 + ", destination size: " + i2);
        }
        int i5 = i3 + i4;
        if (i5 < 0 || i5 > i2) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + i3 + ", destination size: " + i2 + ", capacity needed: " + i4);
        }
    }

    private final void checkPaddingIsAllowed(int i2) {
        if (this.c != b.ABSENT) {
            return;
        }
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + i2);
    }

    public static /* synthetic */ byte[] decode$default(co0 co0Var, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        return co0Var.decode(bArr, i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0082 A[SYNTHETIC] */
    private final int decodeImpl(byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int[] iArr = this.a ? fo0.d : fo0.b;
        int i8 = -8;
        int i9 = i2;
        int iHandlePaddingSymbol = i3;
        int i10 = -8;
        int i11 = 0;
        while (true) {
            if (iHandlePaddingSymbol >= i4) {
                z = false;
                break;
            }
            if (i10 != i8 || iHandlePaddingSymbol + 3 >= i4) {
                i5 = bArr[iHandlePaddingSymbol] & 255;
                i6 = iArr[i5];
                if (i6 < 0) {
                    iHandlePaddingSymbol++;
                    i11 = (i11 << 6) | i6;
                    i7 = i10 + 6;
                    if (i7 >= 0) {
                        bArr2[i9] = (byte) (i11 >>> i7);
                        i11 &= (1 << i7) - 1;
                        i10 -= 2;
                        i9++;
                    } else {
                        i10 = i7;
                    }
                } else {
                    if (i6 == -2) {
                        iHandlePaddingSymbol = handlePaddingSymbol(bArr, iHandlePaddingSymbol, i4, i10);
                        z = true;
                        break;
                    }
                    if (this.b) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid symbol '");
                        sb.append((char) i5);
                        sb.append("'(");
                        String string = Integer.toString(i5, pu1.checkRadix(8));
                        t08.checkNotNullExpressionValue(string, "toString(...)");
                        sb.append(string);
                        sb.append(") at index ");
                        sb.append(iHandlePaddingSymbol);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    iHandlePaddingSymbol++;
                }
            } else {
                int i12 = iHandlePaddingSymbol + 4;
                int i13 = (iArr[bArr[iHandlePaddingSymbol + 1] & 255] << 12) | (iArr[bArr[iHandlePaddingSymbol] & 255] << 18) | (iArr[bArr[iHandlePaddingSymbol + 2] & 255] << 6) | iArr[bArr[iHandlePaddingSymbol + 3] & 255];
                if (i13 >= 0) {
                    bArr2[i9] = (byte) (i13 >> 16);
                    int i14 = i9 + 2;
                    bArr2[i9 + 1] = (byte) (i13 >> 8);
                    i9 += 3;
                    bArr2[i14] = (byte) i13;
                    iHandlePaddingSymbol = i12;
                } else {
                    i5 = bArr[iHandlePaddingSymbol] & 255;
                    i6 = iArr[i5];
                    if (i6 < 0) {
                        iHandlePaddingSymbol++;
                        i11 = (i11 << 6) | i6;
                        i7 = i10 + 6;
                        if (i7 >= 0) {
                            bArr2[i9] = (byte) (i11 >>> i7);
                            i11 &= (1 << i7) - 1;
                            i10 -= 2;
                            i9++;
                        } else {
                            i10 = i7;
                        }
                    } else {
                        if (i6 == -2) {
                            iHandlePaddingSymbol = handlePaddingSymbol(bArr, iHandlePaddingSymbol, i4, i10);
                            z = true;
                            break;
                        }
                        if (this.b) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid symbol '");
                            sb2.append((char) i5);
                            sb2.append("'(");
                            String string2 = Integer.toString(i5, pu1.checkRadix(8));
                            t08.checkNotNullExpressionValue(string2, "toString(...)");
                            sb2.append(string2);
                            sb2.append(") at index ");
                            sb2.append(iHandlePaddingSymbol);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        iHandlePaddingSymbol++;
                    }
                }
            }
            i8 = -8;
        }
        if (i10 == -2) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        if (i10 != -8 && !z && this.c == b.PRESENT) {
            throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
        }
        if (i11 != 0) {
            throw new IllegalArgumentException("The pad bits must be zeros");
        }
        int iSkipIllegalSymbolsIfMime = skipIllegalSymbolsIfMime(bArr, iHandlePaddingSymbol, i4);
        if (iSkipIllegalSymbolsIfMime >= i4) {
            return i9 - i2;
        }
        int i15 = bArr[iSkipIllegalSymbolsIfMime] & 255;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Symbol '");
        sb3.append((char) i15);
        sb3.append("'(");
        String string3 = Integer.toString(i15, pu1.checkRadix(8));
        t08.checkNotNullExpressionValue(string3, "toString(...)");
        sb3.append(string3);
        sb3.append(") at index ");
        sb3.append(iSkipIllegalSymbolsIfMime - 1);
        sb3.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(sb3.toString());
    }

    public static /* synthetic */ int decodeIntoByteArray$default(co0 co0Var, byte[] bArr, byte[] bArr2, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        int i6 = (i5 & 4) != 0 ? 0 : i2;
        int i7 = (i5 & 8) != 0 ? 0 : i3;
        if ((i5 & 16) != 0) {
            i4 = bArr.length;
        }
        return co0Var.decodeIntoByteArray(bArr, bArr2, i6, i7, i4);
    }

    public static /* synthetic */ String encode$default(co0 co0Var, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        return co0Var.encode(bArr, i2, i3);
    }

    public static /* synthetic */ int encodeIntoByteArray$default(co0 co0Var, byte[] bArr, byte[] bArr2, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeIntoByteArray");
        }
        int i6 = (i5 & 4) != 0 ? 0 : i2;
        int i7 = (i5 & 8) != 0 ? 0 : i3;
        if ((i5 & 16) != 0) {
            i4 = bArr.length;
        }
        return co0Var.encodeIntoByteArray(bArr, bArr2, i6, i7, i4);
    }

    public static /* synthetic */ Appendable encodeToAppendable$default(co0 co0Var, byte[] bArr, Appendable appendable, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToAppendable");
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return co0Var.encodeToAppendable(bArr, appendable, i2, i3);
    }

    public static /* synthetic */ byte[] encodeToByteArray$default(co0 co0Var, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encodeToByteArray");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        return co0Var.encodeToByteArray(bArr, i2, i3);
    }

    private final int handlePaddingSymbol(byte[] bArr, int i2, int i3, int i4) {
        if (i4 == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + i2);
        }
        if (i4 == -6) {
            checkPaddingIsAllowed(i2);
        } else if (i4 == -4) {
            checkPaddingIsAllowed(i2);
            i2 = skipIllegalSymbolsIfMime(bArr, i2 + 1, i3);
            if (i2 == i3 || bArr[i2] != 61) {
                throw new IllegalArgumentException("Missing one pad character at index " + i2);
            }
        } else if (i4 != -2) {
            throw new IllegalStateException("Unreachable");
        }
        return i2 + 1;
    }

    private final boolean shouldPadOnEncode() {
        b bVar = this.c;
        return bVar == b.PRESENT || bVar == b.PRESENT_OPTIONAL;
    }

    private final int skipIllegalSymbolsIfMime(byte[] bArr, int i2, int i3) {
        if (!this.b) {
            return i2;
        }
        while (i2 < i3) {
            if (fo0.b[bArr[i2] & 255] != -1) {
                return i2;
            }
            i2++;
        }
        return i2;
    }

    @dza
    public final String bytesToStringImpl$kotlin_stdlib(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "source");
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            sb.append((char) b2);
        }
        return sb.toString();
    }

    @dza
    public final byte[] charsToBytesImpl$kotlin_stdlib(@dza CharSequence charSequence, int i2, int i3) {
        t08.checkNotNullParameter(charSequence, "source");
        checkSourceBounds$kotlin_stdlib(charSequence.length(), i2, i3);
        byte[] bArr = new byte[i3 - i2];
        int i4 = 0;
        while (i2 < i3) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt <= 255) {
                bArr[i4] = (byte) cCharAt;
                i4++;
            } else {
                bArr[i4] = 63;
                i4++;
            }
            i2++;
        }
        return bArr;
    }

    public final void checkSourceBounds$kotlin_stdlib(int i2, int i3, int i4) {
        l2.Companion.checkBoundsIndexes$kotlin_stdlib(i3, i4, i2);
    }

    @dza
    public final byte[] decode(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "source");
        checkSourceBounds$kotlin_stdlib(bArr.length, i2, i3);
        int iDecodeSize$kotlin_stdlib = decodeSize$kotlin_stdlib(bArr, i2, i3);
        byte[] bArr2 = new byte[iDecodeSize$kotlin_stdlib];
        if (decodeImpl(bArr, bArr2, 0, i2, i3) == iDecodeSize$kotlin_stdlib) {
            return bArr2;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int decodeIntoByteArray(@dza byte[] bArr, @dza byte[] bArr2, int i2, int i3, int i4) {
        t08.checkNotNullParameter(bArr, "source");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        checkSourceBounds$kotlin_stdlib(bArr.length, i3, i4);
        checkDestinationBounds(bArr2.length, i2, decodeSize$kotlin_stdlib(bArr, i3, i4));
        return decodeImpl(bArr, bArr2, i2, i3, i4);
    }

    public final int decodeSize$kotlin_stdlib(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "source");
        int i4 = i3 - i2;
        if (i4 == 0) {
            return 0;
        }
        if (i4 == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + i2 + ", endIndex: " + i3);
        }
        if (this.b) {
            while (i2 < i3) {
                int i5 = fo0.b[bArr[i2] & 255];
                if (i5 < 0) {
                    if (i5 == -2) {
                        i4 -= i3 - i2;
                        break;
                    }
                    i4--;
                }
                i2++;
            }
        } else if (bArr[i3 - 1] == 61) {
            i4 = bArr[i3 + (-2)] == 61 ? i4 - 2 : i4 - 1;
        }
        return (int) ((((long) i4) * ((long) 6)) / ((long) 8));
    }

    @dza
    public final String encode(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "source");
        return new String(encodeToByteArrayImpl$kotlin_stdlib(bArr, i2, i3), tu1.g);
    }

    public final int encodeIntoByteArray(@dza byte[] bArr, @dza byte[] bArr2, int i2, int i3, int i4) {
        t08.checkNotNullParameter(bArr, "source");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        return encodeIntoByteArrayImpl$kotlin_stdlib(bArr, bArr2, i2, i3, i4);
    }

    public final int encodeIntoByteArrayImpl$kotlin_stdlib(@dza byte[] bArr, @dza byte[] bArr2, int i2, int i3, int i4) {
        int i5 = i3;
        t08.checkNotNullParameter(bArr, "source");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        checkSourceBounds$kotlin_stdlib(bArr.length, i5, i4);
        checkDestinationBounds(bArr2.length, i2, encodeSize$kotlin_stdlib(i4 - i5));
        byte[] bArr3 = this.a ? fo0.c : fo0.a;
        int i6 = this.b ? 19 : Integer.MAX_VALUE;
        int i7 = i2;
        while (i5 + 2 < i4) {
            int iMin = Math.min((i4 - i5) / 3, i6);
            for (int i8 = 0; i8 < iMin; i8++) {
                int i9 = bArr[i5] & 255;
                int i10 = i5 + 2;
                int i11 = bArr[i5 + 1] & 255;
                i5 += 3;
                int i12 = (i11 << 8) | (i9 << 16) | (bArr[i10] & 255);
                bArr2[i7] = bArr3[i12 >>> 18];
                bArr2[i7 + 1] = bArr3[(i12 >>> 12) & 63];
                int i13 = i7 + 3;
                bArr2[i7 + 2] = bArr3[(i12 >>> 6) & 63];
                i7 += 4;
                bArr2[i13] = bArr3[i12 & 63];
            }
            if (iMin == i6 && i5 != i4) {
                int i14 = i7 + 1;
                byte[] bArr4 = l;
                bArr2[i7] = bArr4[0];
                i7 += 2;
                bArr2[i14] = bArr4[1];
            }
        }
        int i15 = i4 - i5;
        if (i15 == 1) {
            int i16 = i5 + 1;
            int i17 = (bArr[i5] & 255) << 4;
            bArr2[i7] = bArr3[i17 >>> 6];
            int i18 = i7 + 2;
            bArr2[i7 + 1] = bArr3[i17 & 63];
            if (shouldPadOnEncode()) {
                int i19 = i7 + 3;
                bArr2[i18] = 61;
                i7 += 4;
                bArr2[i19] = 61;
                i5 = i16;
            } else {
                i5 = i16;
                i7 = i18;
            }
        } else if (i15 == 2) {
            int i20 = i5 + 1;
            int i21 = bArr[i5] & 255;
            i5 += 2;
            int i22 = ((bArr[i20] & 255) << 2) | (i21 << 10);
            bArr2[i7] = bArr3[i22 >>> 12];
            bArr2[i7 + 1] = bArr3[(i22 >>> 6) & 63];
            int i23 = i7 + 3;
            bArr2[i7 + 2] = bArr3[i22 & 63];
            if (shouldPadOnEncode()) {
                i7 += 4;
                bArr2[i23] = 61;
            } else {
                i7 = i23;
            }
        }
        if (i5 == i4) {
            return i7 - i2;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int encodeSize$kotlin_stdlib(int i2) {
        int i3 = i2 / 3;
        int i4 = i2 % 3;
        int i5 = i3 * 4;
        if (i4 != 0) {
            i5 += shouldPadOnEncode() ? 4 : i4 + 1;
        }
        if (this.b) {
            i5 += ((i5 - 1) / 76) * 2;
        }
        if (i5 >= 0) {
            return i5;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    @dza
    public final <A extends Appendable> A encodeToAppendable(@dza byte[] bArr, @dza A a2, int i2, int i3) throws IOException {
        t08.checkNotNullParameter(bArr, "source");
        t08.checkNotNullParameter(a2, FirebaseAnalytics.d.z);
        a2.append(new String(encodeToByteArrayImpl$kotlin_stdlib(bArr, i2, i3), tu1.g));
        return a2;
    }

    @dza
    public final byte[] encodeToByteArray(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "source");
        return encodeToByteArrayImpl$kotlin_stdlib(bArr, i2, i3);
    }

    @dza
    public final byte[] encodeToByteArrayImpl$kotlin_stdlib(@dza byte[] bArr, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "source");
        checkSourceBounds$kotlin_stdlib(bArr.length, i2, i3);
        byte[] bArr2 = new byte[encodeSize$kotlin_stdlib(i3 - i2)];
        encodeIntoByteArrayImpl$kotlin_stdlib(bArr, bArr2, 0, i2, i3);
        return bArr2;
    }

    @dza
    public final b getPaddingOption$kotlin_stdlib() {
        return this.c;
    }

    public final boolean isMimeScheme$kotlin_stdlib() {
        return this.b;
    }

    public final boolean isUrlSafe$kotlin_stdlib() {
        return this.a;
    }

    @dza
    @nxe(version = AiHelper.i)
    public final co0 withPadding(@dza b bVar) {
        t08.checkNotNullParameter(bVar, "option");
        return this.c == bVar ? this : new co0(this.a, this.b, bVar);
    }

    private co0(boolean z, boolean z2, b bVar) {
        this.a = z;
        this.b = z2;
        this.c = bVar;
        if (z && z2) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public static /* synthetic */ byte[] decode$default(co0 co0Var, CharSequence charSequence, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = charSequence.length();
        }
        return co0Var.decode(charSequence, i2, i3);
    }

    public static /* synthetic */ int decodeIntoByteArray$default(co0 co0Var, CharSequence charSequence, byte[] bArr, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeIntoByteArray");
        }
        int i6 = (i5 & 4) != 0 ? 0 : i2;
        int i7 = (i5 & 8) != 0 ? 0 : i3;
        if ((i5 & 16) != 0) {
            i4 = charSequence.length();
        }
        return co0Var.decodeIntoByteArray(charSequence, bArr, i6, i7, i4);
    }

    public final int decodeIntoByteArray(@dza CharSequence charSequence, @dza byte[] bArr, int i2, int i3, int i4) {
        byte[] bArrCharsToBytesImpl$kotlin_stdlib;
        t08.checkNotNullParameter(charSequence, "source");
        t08.checkNotNullParameter(bArr, FirebaseAnalytics.d.z);
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            checkSourceBounds$kotlin_stdlib(str.length(), i3, i4);
            String strSubstring = str.substring(i3, i4);
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Charset charset = tu1.g;
            t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrCharsToBytesImpl$kotlin_stdlib = strSubstring.getBytes(charset);
            t08.checkNotNullExpressionValue(bArrCharsToBytesImpl$kotlin_stdlib, "getBytes(...)");
        } else {
            bArrCharsToBytesImpl$kotlin_stdlib = charsToBytesImpl$kotlin_stdlib(charSequence, i3, i4);
        }
        return decodeIntoByteArray$default(this, bArrCharsToBytesImpl$kotlin_stdlib, bArr, i2, 0, 0, 24, (Object) null);
    }

    @dza
    public final byte[] decode(@dza CharSequence charSequence, int i2, int i3) {
        byte[] bArrCharsToBytesImpl$kotlin_stdlib;
        t08.checkNotNullParameter(charSequence, "source");
        if (charSequence instanceof String) {
            String str = (String) charSequence;
            checkSourceBounds$kotlin_stdlib(str.length(), i2, i3);
            String strSubstring = str.substring(i2, i3);
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Charset charset = tu1.g;
            t08.checkNotNull(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrCharsToBytesImpl$kotlin_stdlib = strSubstring.getBytes(charset);
            t08.checkNotNullExpressionValue(bArrCharsToBytesImpl$kotlin_stdlib, "getBytes(...)");
        } else {
            bArrCharsToBytesImpl$kotlin_stdlib = charsToBytesImpl$kotlin_stdlib(charSequence, i2, i3);
        }
        return decode$default(this, bArrCharsToBytesImpl$kotlin_stdlib, 0, 0, 6, (Object) null);
    }
}
