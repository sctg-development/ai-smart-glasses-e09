package defpackage;

import java.io.EOFException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Locale;
import okio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public final class yb7 {
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', t2c.t, 'B', t2c.l, 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public static final class b {
        public String a;
        public String b;
        public int c = -1;

        private static String canonicalizeHost(String str, int i, int i2) {
            String strC = yb7.c(str, i, i2, false);
            if (!strC.startsWith("[") || !strC.endsWith("]")) {
                return domainToAscii(strC);
            }
            InetAddress inetAddressDecodeIpv6 = decodeIpv6(strC, 1, strC.length() - 1);
            if (inetAddressDecodeIpv6 == null) {
                return null;
            }
            byte[] address = inetAddressDecodeIpv6.getAddress();
            if (address.length == 16) {
                return inet6AddressToAscii(address);
            }
            throw new AssertionError();
        }

        private static boolean containsInvalidHostnameAsciiCodes(String str) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                    return true;
                }
            }
            return false;
        }

        private static boolean decodeIpv4Suffix(String str, int i, int i2, byte[] bArr, int i3) {
            int i4 = i3;
            while (i < i2) {
                if (i4 == bArr.length) {
                    return false;
                }
                if (i4 != i3) {
                    if (str.charAt(i) != '.') {
                        return false;
                    }
                    i++;
                }
                int i5 = i;
                int i6 = 0;
                while (i5 < i2) {
                    char cCharAt = str.charAt(i5);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                        return false;
                    }
                    i5++;
                }
                if (i5 - i == 0) {
                    return false;
                }
                bArr[i4] = (byte) i6;
                i4++;
                i = i5;
            }
            return i4 == i3 + 4;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x004f  */
        /* JADX WARN: Code duplicated, block: B:34:0x005a A[LOOP:1: B:30:0x004d->B:34:0x005a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:59:0x0060 A[EDGE_INSN: B:59:0x0060->B:35:0x0060 BREAK  A[LOOP:1: B:30:0x004d->B:34:0x005a], SYNTHETIC] */
        private static InetAddress decodeIpv6(String str, int i, int i2) {
            int i3;
            int i4;
            int iB;
            byte[] bArr = new byte[16];
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            while (i < i2) {
                if (i5 == 16) {
                    return null;
                }
                int i8 = i + 2;
                if (i8 <= i2 && str.regionMatches(i, "::", 0, 2)) {
                    if (i6 != -1) {
                        return null;
                    }
                    i5 += 2;
                    i6 = i5;
                    if (i8 == i2) {
                        break;
                    }
                    i7 = i8;
                    i3 = 0;
                    i = i7;
                    while (i < i2) {
                        iB = yb7.b(str.charAt(i));
                        if (iB == -1) {
                            break;
                            break;
                        }
                        i3 = (i3 << 4) + iB;
                        i++;
                    }
                    i4 = i - i7;
                    if (i4 != 0) {
                    }
                    return null;
                }
                if (i5 != 0) {
                    if (!str.regionMatches(i, j9h.c, 0, 1)) {
                        if (!str.regionMatches(i, ".", 0, 1) || !decodeIpv4Suffix(str, i7, i2, bArr, i5 - 2)) {
                            return null;
                        }
                        i5 += 2;
                        break;
                    }
                    i++;
                }
                i7 = i;
                i3 = 0;
                i = i7;
                while (i < i2) {
                    iB = yb7.b(str.charAt(i));
                    if (iB == -1) {
                        break;
                    }
                    i3 = (i3 << 4) + iB;
                    i++;
                }
                i4 = i - i7;
                if (i4 != 0 || i4 > 4) {
                    return null;
                }
                int i9 = i5 + 1;
                bArr[i5] = (byte) ((i3 >>> 8) & 255);
                i5 += 2;
                bArr[i9] = (byte) (i3 & 255);
            }
            if (i5 != 16) {
                if (i6 == -1) {
                    return null;
                }
                int i10 = i5 - i6;
                System.arraycopy(bArr, i6, bArr, 16 - i10, i10);
                Arrays.fill(bArr, i6, (16 - i5) + i6, (byte) 0);
            }
            try {
                return InetAddress.getByAddress(bArr);
            } catch (UnknownHostException unused) {
                throw new AssertionError();
            }
        }

        private static String domainToAscii(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty() || containsInvalidHostnameAsciiCodes(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private static String inet6AddressToAscii(byte[] bArr) {
            int i = -1;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i3 < bArr.length) {
                int i5 = i3;
                while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                    i5 += 2;
                }
                int i6 = i5 - i3;
                if (i6 > i4) {
                    i = i3;
                    i4 = i6;
                }
                i3 = i5 + 2;
            }
            Buffer buffer = new Buffer();
            while (i2 < bArr.length) {
                if (i2 == i) {
                    buffer.writeByte(58);
                    i2 += i4;
                    if (i2 == 16) {
                        buffer.writeByte(58);
                    }
                } else {
                    if (i2 > 0) {
                        buffer.writeByte(58);
                    }
                    buffer.writeHexadecimalUnsignedLong(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                    i2 += 2;
                }
            }
            return buffer.readUtf8();
        }

        public int a() {
            int i = this.c;
            return i != -1 ? i : yb7.defaultPort(this.a);
        }

        public yb7 build() {
            if (this.a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.b != null) {
                return new yb7(this);
            }
            throw new IllegalStateException("host == null");
        }

        public b host(String str) {
            if (str == null) {
                throw new IllegalArgumentException("host == null");
            }
            String strCanonicalizeHost = canonicalizeHost(str, 0, str.length());
            if (strCanonicalizeHost != null) {
                this.b = strCanonicalizeHost;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public b port(int i) {
            if (i > 0 && i <= 65535) {
                this.c = i;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i);
        }

        public b scheme(String str) {
            if (str == null) {
                throw new IllegalArgumentException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.a = "http";
            } else {
                if (!str.equalsIgnoreCase("https")) {
                    throw new IllegalArgumentException("unexpected scheme: " + str);
                }
                this.a = "https";
            }
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("://");
            if (this.b.indexOf(58) != -1) {
                sb.append(g2.k);
                sb.append(this.b);
                sb.append(g2.l);
            } else {
                sb.append(this.b);
            }
            int iA = a();
            if (iA != yb7.defaultPort(this.a)) {
                sb.append(':');
                sb.append(iA);
            }
            return sb.toString();
        }
    }

    public static void a(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3) {
        Buffer buffer2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z2) {
                    buffer.writeUtf8(z ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z3) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && !z))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.writeUtf8CodePoint(iCodePointAt);
                    while (!buffer2.exhausted()) {
                        try {
                            fakeEofExceptionMethod();
                            byte b2 = buffer2.readByte();
                            buffer.writeByte(37);
                            char[] cArr = e;
                            buffer.writeByte((int) cArr[((b2 & 255) >> 4) & 15]);
                            buffer.writeByte((int) cArr[b2 & 15]);
                        } catch (EOFException e2) {
                            throw new IndexOutOfBoundsException(e2.getMessage());
                        }
                    }
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static int b(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public static String c(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, i3);
                d(buffer, str, i3, i2, z);
                return buffer.readUtf8();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static void d(Buffer buffer, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iB = b(str.charAt(i + 1));
                int iB2 = b(str.charAt(i3));
                if (iB == -1 || iB2 == -1) {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                } else {
                    buffer.writeByte((iB << 4) + iB2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                buffer.writeByte(32);
            } else {
                buffer.writeUtf8CodePoint(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    public static int defaultPort(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    private static void fakeEofExceptionMethod() throws EOFException {
    }

    public boolean equals(Object obj) {
        return (obj instanceof yb7) && ((yb7) obj).d.equals(this.d);
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String host() {
        return this.b;
    }

    public boolean isHttps() {
        return this.a.equals("https");
    }

    public b newBuilder() {
        b bVar = new b();
        String str = this.a;
        bVar.a = str;
        bVar.b = this.b;
        bVar.c = this.c != defaultPort(str) ? this.c : -1;
        return bVar;
    }

    public int port() {
        return this.c;
    }

    public String scheme() {
        return this.a;
    }

    public String toString() {
        return this.d;
    }

    private yb7(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.a();
        this.d = bVar.toString();
    }
}
