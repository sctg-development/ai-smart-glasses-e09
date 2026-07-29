package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class kie extends Writer {
    public static final byte[] L;
    public static final byte[] M;
    public static final char[] Q;
    public char[] a;
    public int b;
    public int c;
    public final Writer d;
    public static final ThreadLocal<char[]> e = new ThreadLocal<>();
    public static final int[] f = {9, 99, 999, 9999, l04.d.m1, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    public static final char[] m = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', t2c.s, 'b', t2c.k, 'd', 'e', 'f', 'g', t2c.g, 'i', 'j', 'k', t2c.e, t2c.c, 'n', 'o', 'p', t2c.o, 'r', t2c.m, t2c.q, g2.p, t2c.i, 'w', 'x', 'y', t2c.a};
    public static final char[] C = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    public static final char[] F = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public static final char[] H = {'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', t2c.t, '0', 'B', '0', t2c.l, '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', t2c.t, '1', 'B', '1', t2c.l, '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', t2c.t, '2', 'B', '2', t2c.l, '2', 'D', '2', 'E', '2', 'F'};
    public static final char[] N = new char[93];

    static {
        byte[] bArr = new byte[161];
        L = bArr;
        byte[] bArr2 = new byte[161];
        M = bArr2;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i = 14; i <= 31; i++) {
            L[i] = 4;
            M[i] = 4;
        }
        for (int i2 = 127; i2 < 160; i2++) {
            L[i2] = 4;
            M[i2] = 4;
        }
        char[] cArr = N;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = t2c.q;
        cArr[10] = 'n';
        cArr[11] = t2c.i;
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = tqh.j;
        cArr[92] = '\\';
        Q = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', t2c.t, 'B', t2c.l, 'D', 'E', 'F'};
    }

    public kie() {
        this((Writer) null);
    }

    public static void b(long j, int i, char[] cArr) {
        char c;
        if (j < 0) {
            j = -j;
            c = '-';
        } else {
            c = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            cArr[i - 1] = F[i2];
            i -= 2;
            cArr[i] = C[i2];
            j = j2;
        }
        int i3 = (int) j;
        while (i3 >= 65536) {
            int i4 = i3 / 100;
            int i5 = i3 - (((i4 << 6) + (i4 << 5)) + (i4 << 2));
            cArr[i - 1] = F[i5];
            i -= 2;
            cArr[i] = C[i5];
            i3 = i4;
        }
        while (true) {
            int i6 = (52429 * i3) >>> 19;
            int i7 = i - 1;
            cArr[i7] = m[i3 - ((i6 << 3) + (i6 << 1))];
            if (i6 == 0) {
                break;
            }
            i3 = i6;
            i = i7;
        }
        if (c != 0) {
            cArr[i - 2] = c;
        }
    }

    private void writeKeyWithDoubleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.b + length + 1;
        if (i > this.a.length) {
            if (this.d != null) {
                if (length == 0) {
                    write(34);
                    write(34);
                    write(58);
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    char cCharAt = str.charAt(i2);
                    byte[] bArr = L;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    write(34);
                }
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt2 = str.charAt(i3);
                    byte[] bArr2 = L;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(N[cCharAt2]);
                    }
                }
                if (z) {
                    write(34);
                }
                write(58);
                return;
            }
            a(i);
        }
        if (length == 0) {
            int i4 = this.b;
            if (i4 + 3 > this.a.length) {
                a(i4 + 3);
            }
            char[] cArr = this.a;
            int i5 = this.b;
            int i6 = i5 + 1;
            this.b = i6;
            cArr[i5] = '\"';
            int i7 = i5 + 2;
            this.b = i7;
            cArr[i6] = '\"';
            this.b = i5 + 3;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.b;
        int i9 = i8 + length;
        str.getChars(0, length, this.a, i8);
        this.b = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.a;
            char c = cArr2[i10];
            byte[] bArr3 = L;
            if (c < bArr3.length && bArr3[c] != 0) {
                if (z2) {
                    i++;
                    if (i > cArr2.length) {
                        a(i);
                    }
                    this.b = i;
                    char[] cArr3 = this.a;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 2, i9 - i10);
                    char[] cArr4 = this.a;
                    cArr4[i10] = '\\';
                    cArr4[i11] = N[c];
                    i9++;
                    i10 = i11;
                } else {
                    i += 3;
                    if (i > cArr2.length) {
                        a(i);
                    }
                    this.b = i;
                    char[] cArr5 = this.a;
                    int i12 = i10 + 1;
                    System.arraycopy(cArr5, i12, cArr5, i10 + 3, (i9 - i10) - 1);
                    char[] cArr6 = this.a;
                    System.arraycopy(cArr6, 0, cArr6, 1, i10);
                    char[] cArr7 = this.a;
                    cArr7[i8] = '\"';
                    cArr7[i12] = '\\';
                    i10 += 2;
                    cArr7[i10] = N[c];
                    i9 += 2;
                    cArr7[this.b - 2] = '\"';
                    z2 = true;
                }
            }
            i10++;
        }
        this.a[this.b - 1] = ':';
    }

    private void writeKeyWithSingleQuoteIfHasSpecial(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.b + length + 1;
        if (i > this.a.length) {
            if (this.d != null) {
                if (length == 0) {
                    write(39);
                    write(39);
                    write(58);
                    return;
                }
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    char cCharAt = str.charAt(i2);
                    byte[] bArr = M;
                    if (cCharAt < bArr.length && bArr[cCharAt] != 0) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    write(39);
                }
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt2 = str.charAt(i3);
                    byte[] bArr2 = M;
                    if (cCharAt2 >= bArr2.length || bArr2[cCharAt2] == 0) {
                        write(cCharAt2);
                    } else {
                        write(92);
                        write(N[cCharAt2]);
                    }
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
            a(i);
        }
        if (length == 0) {
            int i4 = this.b;
            if (i4 + 3 > this.a.length) {
                a(i4 + 3);
            }
            char[] cArr = this.a;
            int i5 = this.b;
            int i6 = i5 + 1;
            this.b = i6;
            cArr[i5] = '\'';
            int i7 = i5 + 2;
            this.b = i7;
            cArr[i6] = '\'';
            this.b = i5 + 3;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.b;
        int i9 = i8 + length;
        str.getChars(0, length, this.a, i8);
        this.b = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.a;
            char c = cArr2[i10];
            byte[] bArr3 = M;
            if (c < bArr3.length && bArr3[c] != 0) {
                if (z2) {
                    i++;
                    if (i > cArr2.length) {
                        a(i);
                    }
                    this.b = i;
                    char[] cArr3 = this.a;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 2, i9 - i10);
                    char[] cArr4 = this.a;
                    cArr4[i10] = '\\';
                    cArr4[i11] = N[c];
                    i9++;
                    i10 = i11;
                } else {
                    i += 3;
                    if (i > cArr2.length) {
                        a(i);
                    }
                    this.b = i;
                    char[] cArr5 = this.a;
                    int i12 = i10 + 1;
                    System.arraycopy(cArr5, i12, cArr5, i10 + 3, (i9 - i10) - 1);
                    char[] cArr6 = this.a;
                    System.arraycopy(cArr6, 0, cArr6, 1, i10);
                    char[] cArr7 = this.a;
                    cArr7[i8] = '\'';
                    cArr7[i12] = '\\';
                    i10 += 2;
                    cArr7[i10] = N[c];
                    i9 += 2;
                    cArr7[this.b - 2] = '\'';
                    z2 = true;
                }
            }
            i10++;
        }
        this.a[i - 1] = ':';
    }

    public void a(int i) {
        char[] cArr = this.a;
        int length = ((cArr.length * 3) / 2) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr2 = new char[i];
        System.arraycopy(cArr, 0, cArr2, 0, this.b);
        this.a = cArr2;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x023c A[PHI: r5 r11
      0x023c: PHI (r5v26 int) = (r5v20 int), (r5v27 int) binds: [B:148:0x0286, B:114:0x023a] A[DONT_GENERATE, DONT_INLINE]
      0x023c: PHI (r11v13 int) = (r11v8 int), (r11v14 int) binds: [B:148:0x0286, B:114:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0240 A[PHI: r5 r7 r11
      0x0240: PHI (r5v23 int) = (r5v20 int), (r5v22 int), (r5v27 int) binds: [B:148:0x0286, B:126:0x0251, B:114:0x023a] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r7v18 int) = (r7v2 int), (r7v16 int), (r7v2 int) binds: [B:148:0x0286, B:126:0x0251, B:114:0x023a] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r11v10 int) = (r11v8 int), (r11v9 int), (r11v14 int) binds: [B:148:0x0286, B:126:0x0251, B:114:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:134:0x0267  */
    /* JADX WARN: Code duplicated, block: B:145:0x027f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    public void c(String str, char c, boolean z) {
        byte[] bArr;
        if (str == null) {
            writeNull();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = str.length();
        int i = this.b + length;
        int i2 = i + 2;
        if (c != 0) {
            i2 = i + 3;
        }
        int length2 = this.a.length;
        char c2 = '\r';
        char c3 = ' ';
        char c4 = tqh.j;
        if (i2 > length2) {
            if (this.d != null) {
                write(34);
                int i3 = 0;
                while (i3 < str.length()) {
                    char cCharAt = str.charAt(i3);
                    int i4 = this.c;
                    if ((cje.BrowserCompatible.a & i4) == 0) {
                        byte[] bArr2 = L;
                        if ((cCharAt >= bArr2.length || bArr2[cCharAt] == 0) && (cCharAt != '/' || (i4 & cje.WriteSlashAsSpecial.a) == 0)) {
                            write(cCharAt);
                        } else {
                            write(92);
                            write(N[cCharAt]);
                        }
                    } else if (cCharAt == '\b' || cCharAt == '\f' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\"' || cCharAt == '/' || cCharAt == '\\') {
                        write(92);
                        write(N[cCharAt]);
                    } else if (cCharAt < c3) {
                        write(92);
                        write(117);
                        write(48);
                        write(48);
                        char[] cArr = H;
                        int i5 = cCharAt * 2;
                        write(cArr[i5]);
                        write(cArr[i5 + 1]);
                    } else if (cCharAt >= 127) {
                        write(92);
                        write(117);
                        char[] cArr2 = Q;
                        write(cArr2[(cCharAt >>> '\f') & 15]);
                        write(cArr2[(cCharAt >>> '\b') & 15]);
                        write(cArr2[(cCharAt >>> 4) & 15]);
                        write(cArr2[cCharAt & 15]);
                    } else {
                        write(cCharAt);
                    }
                    i3++;
                    c3 = ' ';
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            a(i2);
        }
        int i6 = this.b;
        int i7 = i6 + 1;
        int i8 = i7 + length;
        char[] cArr3 = this.a;
        cArr3[i6] = '\"';
        char c5 = 0;
        str.getChars(0, length, cArr3, i7);
        this.b = i2;
        int i9 = -1;
        if ((this.c & cje.BrowserCompatible.a) != 0) {
            for (int i10 = i7; i10 < i8; i10++) {
                char c6 = this.a[i10];
                if (c6 == '\"' || c6 == '/' || c6 == '\\' || c6 == '\b' || c6 == '\f' || c6 == '\n' || c6 == '\r' || c6 == '\t') {
                    i2++;
                } else {
                    if (c6 < ' ' || c6 >= 127) {
                        i2 += 5;
                    }
                }
                i9 = i10;
            }
            if (i2 > this.a.length) {
                a(i2);
            }
            this.b = i2;
            while (i9 >= i7) {
                char[] cArr4 = this.a;
                char c7 = cArr4[i9];
                if (c7 == '\b' || c7 == '\f' || c7 == '\n' || c7 == c2 || c7 == '\t') {
                    int i11 = i9 + 1;
                    System.arraycopy(cArr4, i11, cArr4, i9 + 2, (i8 - i9) - 1);
                    char[] cArr5 = this.a;
                    cArr5[i9] = '\\';
                    cArr5[i11] = N[c7];
                } else {
                    if (c7 == '\"' || c7 == '/' || c7 == '\\') {
                        int i12 = i9 + 1;
                        System.arraycopy(cArr4, i12, cArr4, i9 + 2, (i8 - i9) - 1);
                        char[] cArr6 = this.a;
                        cArr6[i9] = '\\';
                        cArr6[i12] = c7;
                    } else {
                        if (c7 < ' ') {
                            int i13 = i9 + 1;
                            System.arraycopy(cArr4, i13, cArr4, i9 + 6, (i8 - i9) - 1);
                            char[] cArr7 = this.a;
                            cArr7[i9] = '\\';
                            cArr7[i13] = g2.p;
                            cArr7[i9 + 2] = '0';
                            cArr7[i9 + 3] = '0';
                            char[] cArr8 = H;
                            int i14 = c7 * 2;
                            cArr7[i9 + 4] = cArr8[i14];
                            cArr7[i9 + 5] = cArr8[i14 + 1];
                        } else if (c7 >= 127) {
                            int i15 = i9 + 1;
                            System.arraycopy(cArr4, i15, cArr4, i9 + 6, (i8 - i9) - 1);
                            char[] cArr9 = this.a;
                            cArr9[i9] = '\\';
                            cArr9[i15] = g2.p;
                            char[] cArr10 = Q;
                            cArr9[i9 + 2] = cArr10[(c7 >>> '\f') & 15];
                            cArr9[i9 + 3] = cArr10[(c7 >>> '\b') & 15];
                            cArr9[i9 + 4] = cArr10[(c7 >>> 4) & 15];
                            cArr9[i9 + 5] = cArr10[c7 & 15];
                        }
                        i8 += 5;
                    }
                    i9--;
                    c2 = '\r';
                }
                i8++;
                i9--;
                c2 = '\r';
            }
            if (c == 0) {
                this.a[this.b - 1] = '\"';
                return;
            }
            char[] cArr11 = this.a;
            int i16 = this.b;
            cArr11[i16 - 2] = '\"';
            cArr11[i16 - 1] = c;
            return;
        }
        if (z) {
            int i17 = 0;
            int i18 = -1;
            int i19 = -1;
            int i20 = i7;
            while (i20 < i8) {
                char c8 = this.a[i20];
                if (c8 == 8232) {
                    i17++;
                    i2 += 4;
                    if (i18 == -1) {
                        i18 = i20;
                        i19 = i18;
                    } else {
                        i19 = i20;
                    }
                    c5 = c8;
                } else if (c8 >= ']') {
                    if (c8 >= 127 && c8 < 160) {
                        if (i18 == -1) {
                            i18 = i20;
                        }
                        i17++;
                        i2 += 4;
                        i19 = i20;
                        c5 = c8;
                    }
                } else if (c8 != ' ') {
                    if (c8 == c4) {
                        if ((cje.WriteSlashAsSpecial.a & this.c) == 0) {
                            if ((c8 > '#' || c8 == '\\') && (c8 <= 31 || c8 == '\\' || c8 == '\"')) {
                            }
                        }
                        i17++;
                        bArr = L;
                        if (c8 < bArr.length && bArr[c8] == 4) {
                            i2 += 4;
                        }
                        if (i18 == -1) {
                            i18 = i20;
                            i19 = i18;
                        } else {
                            i19 = i20;
                        }
                        c5 = c8;
                    } else if (c8 > '#') {
                        i17++;
                        bArr = L;
                        if (c8 < bArr.length) {
                            i2 += 4;
                        }
                        if (i18 == -1) {
                            i18 = i20;
                            i19 = i18;
                        } else {
                            i19 = i20;
                        }
                        c5 = c8;
                    } else {
                        i17++;
                        bArr = L;
                        if (c8 < bArr.length) {
                            i2 += 4;
                        }
                        if (i18 == -1) {
                            i18 = i20;
                            i19 = i18;
                        } else {
                            i19 = i20;
                        }
                        c5 = c8;
                    }
                }
                i20++;
                c4 = tqh.j;
            }
            if (i17 > 0) {
                int i21 = i2 + i17;
                if (i21 > this.a.length) {
                    a(i21);
                }
                this.b = i21;
                if (i17 == 1) {
                    if (c5 == 8232) {
                        int i22 = i19 + 1;
                        char[] cArr12 = this.a;
                        System.arraycopy(cArr12, i22, cArr12, i19 + 6, (i8 - i19) - 1);
                        char[] cArr13 = this.a;
                        cArr13[i19] = '\\';
                        cArr13[i22] = g2.p;
                        cArr13[i19 + 2] = '2';
                        cArr13[i19 + 3] = '0';
                        cArr13[i19 + 4] = '2';
                        cArr13[i19 + 5] = '8';
                    } else {
                        byte[] bArr3 = L;
                        if (c5 >= bArr3.length || bArr3[c5] != 4) {
                            int i23 = i19 + 1;
                            char[] cArr14 = this.a;
                            System.arraycopy(cArr14, i23, cArr14, i19 + 2, (i8 - i19) - 1);
                            char[] cArr15 = this.a;
                            cArr15[i19] = '\\';
                            cArr15[i23] = N[c5];
                        } else {
                            int i24 = i19 + 1;
                            char[] cArr16 = this.a;
                            System.arraycopy(cArr16, i24, cArr16, i19 + 6, (i8 - i19) - 1);
                            char[] cArr17 = this.a;
                            cArr17[i19] = '\\';
                            cArr17[i24] = g2.p;
                            char[] cArr18 = Q;
                            cArr17[i19 + 2] = cArr18[(c5 >>> '\f') & 15];
                            cArr17[i19 + 3] = cArr18[(c5 >>> '\b') & 15];
                            cArr17[i19 + 4] = cArr18[(c5 >>> 4) & 15];
                            cArr17[i19 + 5] = cArr18[c5 & 15];
                        }
                    }
                } else if (i17 > 1) {
                    for (int i25 = i18 - i7; i25 < str.length(); i25++) {
                        char cCharAt2 = str.charAt(i25);
                        byte[] bArr4 = L;
                        if ((cCharAt2 < bArr4.length && bArr4[cCharAt2] != 0) || (cCharAt2 == '/' && (this.c & cje.WriteSlashAsSpecial.a) != 0)) {
                            char[] cArr19 = this.a;
                            int i26 = i18 + 1;
                            cArr19[i18] = '\\';
                            if (bArr4[cCharAt2] == 4) {
                                cArr19[i26] = g2.p;
                                char[] cArr20 = Q;
                                cArr19[i18 + 2] = cArr20[(cCharAt2 >>> '\f') & 15];
                                cArr19[i18 + 3] = cArr20[(cCharAt2 >>> '\b') & 15];
                                int i27 = i18 + 5;
                                cArr19[i18 + 4] = cArr20[(cCharAt2 >>> 4) & 15];
                                i18 += 6;
                                cArr19[i27] = cArr20[cCharAt2 & 15];
                            } else {
                                i18 += 2;
                                cArr19[i26] = N[cCharAt2];
                            }
                        } else if (cCharAt2 == 8232) {
                            char[] cArr21 = this.a;
                            cArr21[i18] = '\\';
                            cArr21[i18 + 1] = g2.p;
                            char[] cArr22 = Q;
                            cArr21[i18 + 2] = cArr22[(cCharAt2 >>> '\f') & 15];
                            cArr21[i18 + 3] = cArr22[(cCharAt2 >>> '\b') & 15];
                            int i28 = i18 + 5;
                            cArr21[i18 + 4] = cArr22[(cCharAt2 >>> 4) & 15];
                            i18 += 6;
                            cArr21[i28] = cArr22[cCharAt2 & 15];
                        } else {
                            this.a[i18] = cCharAt2;
                            i18++;
                        }
                    }
                }
            }
        }
        if (c == 0) {
            this.a[this.b - 1] = '\"';
            return;
        }
        char[] cArr23 = this.a;
        int i29 = this.b;
        cArr23[i29 - 2] = '\"';
        cArr23[i29 - 1] = c;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d != null && this.b > 0) {
            flush();
        }
        char[] cArr = this.a;
        if (cArr.length <= 8192) {
            e.set(cArr);
        }
        this.a = null;
    }

    public void config(cje cjeVar, boolean z) {
        if (z) {
            this.c = cjeVar.a | this.c;
        } else {
            this.c = (~cjeVar.a) & this.c;
        }
    }

    public void d(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.b + 4;
            if (i2 > this.a.length) {
                a(i2);
            }
            "null".getChars(0, 4, this.a, this.b);
            this.b = i2;
            return;
        }
        int length = str.length();
        int i3 = this.b + length + 2;
        if (i3 > this.a.length) {
            if (this.d != null) {
                write(39);
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= '\r' || cCharAt == '\\' || cCharAt == '\'' || (cCharAt == '/' && (this.c & cje.WriteSlashAsSpecial.a) != 0)) {
                        write(92);
                        write(N[cCharAt]);
                    } else {
                        write(cCharAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            a(i3);
        }
        int i4 = this.b;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.a;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.b = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.a[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && (this.c & cje.WriteSlashAsSpecial.a) != 0)) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.a.length) {
            a(i9);
        }
        this.b = i9;
        if (i == 1) {
            char[] cArr2 = this.a;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.a;
            cArr3[i7] = '\\';
            cArr3[i10] = N[c];
        } else if (i > 1) {
            char[] cArr4 = this.a;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.a;
            cArr5[i7] = '\\';
            cArr5[i11] = N[c];
            int i12 = i6 + 1;
            for (int i13 = i7 - 1; i13 >= i5; i13--) {
                char[] cArr6 = this.a;
                char c3 = cArr6[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && (this.c & cje.WriteSlashAsSpecial.a) != 0)) {
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.a;
                    cArr7[i13] = '\\';
                    cArr7[i14] = N[c3];
                    i12++;
                }
            }
        }
        this.a[this.b - 1] = '\'';
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.d;
        if (writer == null) {
            return;
        }
        try {
            writer.write(this.a, 0, this.b);
            this.d.flush();
            this.b = 0;
        } catch (IOException e2) {
            throw new t48(e2.getMessage(), e2);
        }
    }

    public boolean isEnabled(cje cjeVar) {
        return (cjeVar.a & this.c) != 0;
    }

    public byte[] toBytes(String str) {
        if (this.d != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        if (str == null) {
            str = "UTF-8";
        }
        try {
            return new String(this.a, 0, this.b).getBytes(str);
        } catch (UnsupportedEncodingException e2) {
            throw new t48("toBytes error", e2);
        }
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = 1;
        int i3 = this.b + 1;
        if (i3 <= this.a.length) {
            i2 = i3;
        } else if (this.d == null) {
            a(i3);
            i2 = i3;
        } else {
            flush();
        }
        this.a[this.b] = (char) i;
        this.b = i2;
    }

    public void writeByteArray(byte[] bArr) {
        int length = bArr.length;
        boolean z = (this.c & cje.UseSingleQuotes.a) != 0;
        char c = z ? '\'' : '\"';
        if (length == 0) {
            write(z ? "''" : "\"\"");
            return;
        }
        char[] cArr = v48.B;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.b;
        int i4 = (((i2 / 3) + 1) << 2) + i3;
        int i5 = i4 + 2;
        if (i5 > this.a.length) {
            if (this.d != null) {
                write(c);
                int i6 = 0;
                while (i6 < i) {
                    int i7 = i6 + 2;
                    int i8 = ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6] & 255) << 16);
                    i6 += 3;
                    int i9 = i8 | (bArr[i7] & 255);
                    write(cArr[(i9 >>> 18) & 63]);
                    write(cArr[(i9 >>> 12) & 63]);
                    write(cArr[(i9 >>> 6) & 63]);
                    write(cArr[i9 & 63]);
                }
                int i10 = length - i;
                if (i10 > 0) {
                    int i11 = ((bArr[i] & 255) << 10) | (i10 == 2 ? (bArr[i2] & 255) << 2 : 0);
                    write(cArr[i11 >> 12]);
                    write(cArr[(i11 >>> 6) & 63]);
                    write(i10 == 2 ? cArr[i11 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            a(i5);
        }
        this.b = i5;
        int i12 = i3 + 1;
        this.a[i3] = c;
        int i13 = 0;
        while (i13 < i) {
            int i14 = i13 + 2;
            int i15 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
            i13 += 3;
            int i16 = i15 | (bArr[i14] & 255);
            char[] cArr2 = this.a;
            cArr2[i12] = cArr[(i16 >>> 18) & 63];
            cArr2[i12 + 1] = cArr[(i16 >>> 12) & 63];
            int i17 = i12 + 3;
            cArr2[i12 + 2] = cArr[(i16 >>> 6) & 63];
            i12 += 4;
            cArr2[i17] = cArr[i16 & 63];
        }
        int i18 = length - i;
        if (i18 > 0) {
            int i19 = ((bArr[i] & 255) << 10) | (i18 == 2 ? (bArr[i2] & 255) << 2 : 0);
            char[] cArr3 = this.a;
            cArr3[i4 - 3] = cArr[i19 >> 12];
            cArr3[i4 - 2] = cArr[(i19 >>> 6) & 63];
            cArr3[i4 - 1] = i18 == 2 ? cArr[i19 & 63] : '=';
            cArr3[i4] = '=';
        }
        this.a[i4 + 1] = c;
    }

    public void writeFieldName(String str, boolean z) {
        int i = this.c;
        if ((cje.UseSingleQuotes.a & i) == 0) {
            if ((i & cje.QuoteFieldNames.a) != 0) {
                c(str, ':', z);
                return;
            } else {
                writeKeyWithDoubleQuoteIfHasSpecial(str);
                return;
            }
        }
        if ((cje.QuoteFieldNames.a & i) == 0) {
            writeKeyWithSingleQuoteIfHasSpecial(str);
        } else {
            d(str);
            write(58);
        }
    }

    public void writeInt(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int i2 = 0;
        while ((i < 0 ? -i : i) > f[i2]) {
            i2++;
        }
        int i3 = i2 + 1;
        if (i < 0) {
            i3 = i2 + 2;
        }
        int i4 = this.b + i3;
        if (i4 > this.a.length) {
            if (this.d != null) {
                char[] cArr = new char[i3];
                b(i, i3, cArr);
                write(cArr, 0, i3);
                return;
            }
            a(i4);
        }
        b(i, i4, this.a);
        this.b = i4;
    }

    public void writeLong(long j) {
        if (j == Long.MIN_VALUE) {
            write("-9223372036854775808");
            return;
        }
        long j2 = j < 0 ? -j : j;
        int i = 1;
        long j3 = 10;
        while (true) {
            if (i >= 19) {
                i = 0;
                break;
            } else {
                if (j2 < j3) {
                    break;
                }
                j3 *= 10;
                i++;
            }
        }
        int i2 = i != 0 ? i : 19;
        if (j < 0) {
            i2++;
        }
        int i3 = this.b + i2;
        if (i3 > this.a.length) {
            if (this.d != null) {
                char[] cArr = new char[i2];
                b(j, i2, cArr);
                write(cArr, 0, i2);
                return;
            }
            a(i3);
        }
        b(j, i3, this.a);
        this.b = i3;
    }

    public void writeNull() {
        write("null");
    }

    public void writeString(String str) {
        if ((this.c & cje.UseSingleQuotes.a) != 0) {
            d(str);
        } else {
            c(str, (char) 0, true);
        }
    }

    public void writeTo(Writer writer) throws IOException {
        if (this.d != null) {
            throw new UnsupportedOperationException("writer not null");
        }
        writer.write(this.a, 0, this.b);
    }

    public kie(Writer writer) {
        this.d = writer;
        this.c = p48.f;
        ThreadLocal<char[]> threadLocal = e;
        this.a = threadLocal.get();
        if (threadLocal != null) {
            threadLocal.set(null);
        }
        if (this.a == null) {
            this.a = new char[1024];
        }
    }

    public void writeTo(OutputStream outputStream, String str) throws IOException {
        writeTo(outputStream, Charset.forName(str));
    }

    public void writeTo(OutputStream outputStream, Charset charset) throws IOException {
        if (this.d == null) {
            outputStream.write(new String(this.a, 0, this.b).getBytes(charset.name()));
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public kie append(CharSequence charSequence) {
        String string = charSequence == null ? "null" : charSequence.toString();
        write(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            if (this.d == null) {
                a(i4);
            } else {
                do {
                    char[] cArr2 = this.a;
                    int length = cArr2.length;
                    int i5 = this.b;
                    int i6 = length - i5;
                    System.arraycopy(cArr, i, cArr2, i5, i6);
                    this.b = this.a.length;
                    flush();
                    i2 -= i6;
                    i += i6;
                } while (i2 > this.a.length);
                i4 = i2;
            }
        }
        System.arraycopy(cArr, i, this.a, this.b, i2);
        this.b = i4;
    }

    public kie(cje... cjeVarArr) {
        this(null, 0, cjeVarArr);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public kie append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String string = charSequence.subSequence(i, i2).toString();
        write(string, 0, string.length());
        return this;
    }

    public kie(Writer writer, int i, cje[] cjeVarArr) {
        this.d = writer;
        ThreadLocal<char[]> threadLocal = e;
        char[] cArr = threadLocal.get();
        this.a = cArr;
        if (cArr != null) {
            threadLocal.set(null);
        }
        if (this.a == null) {
            this.a = new char[1024];
        }
        for (cje cjeVar : cjeVarArr) {
            i |= cjeVar.a;
        }
        this.c = i;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public kie append(char c) {
        write(c);
        return this;
    }

    public kie(int i) {
        this(null, i);
    }

    public kie(Writer writer, int i) {
        this.d = writer;
        if (i > 0) {
            this.a = new char[i];
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i);
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.b + i2;
        if (i4 > this.a.length) {
            if (this.d == null) {
                a(i4);
            } else {
                while (true) {
                    char[] cArr = this.a;
                    int length = cArr.length;
                    int i5 = this.b;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.b = this.a.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.a.length) {
                        break;
                    } else {
                        i = i3;
                    }
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.a, this.b);
        this.b = i4;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            writeNull();
        } else {
            write(str, 0, str.length());
        }
    }

    public void write(boolean z) {
        write(z ? "true" : "false");
    }
}
