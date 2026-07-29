package defpackage;

import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
public final class fa8 extends r98 {
    public static final int A1 = 18;
    public static final int B1 = 0;
    public static final int C1 = 1;
    public static final int D1 = 2;
    public static final int E1 = 3;
    public static final int F1 = 4;
    public static final int G1 = 5;
    public static final int H1 = 6;
    public static final int I1 = 7;
    public static final long Q = -922337203685477580L;
    public static final ByteString X = ByteString.encodeUtf8("'\\");
    public static final ByteString Y = ByteString.encodeUtf8("\"\\");
    public static final ByteString Z = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString g1 = ByteString.encodeUtf8("\n\r");
    public static final ByteString h1 = ByteString.encodeUtf8("*/");
    public static final int i1 = 0;
    public static final int j1 = 1;
    public static final int k1 = 2;
    public static final int l1 = 3;
    public static final int m1 = 4;
    public static final int n1 = 5;
    public static final int o1 = 6;
    public static final int p1 = 7;
    public static final int q1 = 8;
    public static final int r1 = 9;
    public static final int s1 = 10;
    public static final int t1 = 11;
    public static final int u1 = 12;
    public static final int v1 = 13;
    public static final int w1 = 14;
    public static final int x1 = 15;
    public static final int y1 = 16;
    public static final int z1 = 17;
    public final BufferedSource C;
    public final Buffer F;
    public int H = 0;
    public long L;
    public int M;

    @l1b
    public String N;

    public fa8(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.C = bufferedSource;
        this.F = bufferedSource.buffer();
        b(6);
    }

    private void checkLenient() throws IOException {
        if (!this.e) {
            throw c("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private int doPeek() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iNextNonWhitespace = nextNonWhitespace(true);
            this.F.readByte();
            if (iNextNonWhitespace != 44) {
                if (iNextNonWhitespace != 59) {
                    if (iNextNonWhitespace != 93) {
                        throw c("Unterminated array");
                    }
                    this.H = 4;
                    return 4;
                }
                checkLenient();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iNextNonWhitespace2 = nextNonWhitespace(true);
                    this.F.readByte();
                    if (iNextNonWhitespace2 != 44) {
                        if (iNextNonWhitespace2 != 59) {
                            if (iNextNonWhitespace2 != 125) {
                                throw c("Unterminated object");
                            }
                            this.H = 2;
                            return 2;
                        }
                        checkLenient();
                    }
                }
                int iNextNonWhitespace3 = nextNonWhitespace(true);
                if (iNextNonWhitespace3 == 34) {
                    this.F.readByte();
                    this.H = 13;
                    return 13;
                }
                if (iNextNonWhitespace3 == 39) {
                    this.F.readByte();
                    checkLenient();
                    this.H = 12;
                    return 12;
                }
                if (iNextNonWhitespace3 != 125) {
                    checkLenient();
                    if (!isLiteral((char) iNextNonWhitespace3)) {
                        throw c("Expected name");
                    }
                    this.H = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw c("Expected name");
                }
                this.F.readByte();
                this.H = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iNextNonWhitespace4 = nextNonWhitespace(true);
                this.F.readByte();
                if (iNextNonWhitespace4 != 58) {
                    if (iNextNonWhitespace4 != 61) {
                        throw c("Expected ':'");
                    }
                    checkLenient();
                    if (this.C.request(1L) && this.F.getByte(0L) == 62) {
                        this.F.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (nextNonWhitespace(false) == -1) {
                    this.H = 18;
                    return 18;
                }
                checkLenient();
            } else if (i2 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iNextNonWhitespace5 = nextNonWhitespace(true);
        if (iNextNonWhitespace5 == 34) {
            this.F.readByte();
            this.H = 9;
            return 9;
        }
        if (iNextNonWhitespace5 == 39) {
            checkLenient();
            this.F.readByte();
            this.H = 8;
            return 8;
        }
        if (iNextNonWhitespace5 != 44 && iNextNonWhitespace5 != 59) {
            if (iNextNonWhitespace5 == 91) {
                this.F.readByte();
                this.H = 3;
                return 3;
            }
            if (iNextNonWhitespace5 != 93) {
                if (iNextNonWhitespace5 == 123) {
                    this.F.readByte();
                    this.H = 1;
                    return 1;
                }
                int iPeekKeyword = peekKeyword();
                if (iPeekKeyword != 0) {
                    return iPeekKeyword;
                }
                int iPeekNumber = peekNumber();
                if (iPeekNumber != 0) {
                    return iPeekNumber;
                }
                if (!isLiteral(this.F.getByte(0L))) {
                    throw c("Expected value");
                }
                checkLenient();
                this.H = 10;
                return 10;
            }
            if (i2 == 1) {
                this.F.readByte();
                this.H = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw c("Unexpected value");
        }
        checkLenient();
        this.H = 7;
        return 7;
    }

    private int findName(String str, r98.a aVar) {
        int length = aVar.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(aVar.a[i])) {
                this.H = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    private boolean isLiteral(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    private int nextNonWhitespace(boolean z) throws IOException {
        byte b;
        while (true) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!this.C.request(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                b = this.F.getByte(i);
                if (b == 10 || b == 32 || b == 13 || b == 9) {
                    i = i2;
                }
            }
            this.F.skip(i);
            if (b == 47) {
                if (!this.C.request(2L)) {
                    return b;
                }
                checkLenient();
                byte b2 = this.F.getByte(1L);
                if (b2 == 42) {
                    this.F.readByte();
                    this.F.readByte();
                    if (!skipToEndOfBlockComment()) {
                        throw c("Unterminated comment");
                    }
                } else {
                    if (b2 != 47) {
                        return b;
                    }
                    this.F.readByte();
                    this.F.readByte();
                    skipToEndOfLine();
                }
            } else {
                if (b != 35) {
                    return b;
                }
                checkLenient();
                skipToEndOfLine();
            }
        }
    }

    private String nextQuotedValue(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.C.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw c("Unterminated string");
            }
            if (this.F.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.F.readUtf8(jIndexOfElement);
                    this.F.readByte();
                    return utf8;
                }
                sb.append(this.F.readUtf8(jIndexOfElement));
                this.F.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.F.readUtf8(jIndexOfElement));
            this.F.readByte();
            sb.append(readEscapeCharacter());
        }
    }

    private String nextUnquotedValue() throws IOException {
        long jIndexOfElement = this.C.indexOfElement(Z);
        return jIndexOfElement != -1 ? this.F.readUtf8(jIndexOfElement) : this.F.readUtf8();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private int peekKeyword() throws IOException {
        String str;
        String str2;
        int i;
        byte b = this.F.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (b == 102 || b == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.C.request(i3)) {
                return 0;
            }
            byte b2 = this.F.getByte(i2);
            if (b2 != str.charAt(i2) && b2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.C.request(length + 1) && isLiteral(this.F.getByte(length))) {
            return 0;
        }
        this.F.skip(length);
        this.H = i;
        return i;
    }

    private int peekNumber() throws IOException {
        char c;
        boolean z = true;
        long j = 0;
        int i = 0;
        char c2 = 0;
        boolean z2 = false;
        boolean z3 = true;
        while (true) {
            int i2 = i + 1;
            if (!this.C.request(i2)) {
                break;
            }
            byte b = this.F.getByte(i);
            if (b != 43) {
                if (b == 69 || b == 101) {
                    if (c2 != 2 && c2 != 4) {
                        return 0;
                    }
                    c2 = 5;
                } else if (b == 45) {
                    c = 6;
                    if (c2 == 0) {
                        c2 = 1;
                        z2 = true;
                    } else if (c2 != 5) {
                        return 0;
                    }
                } else if (b != 46) {
                    if (b < 48 || b > 57) {
                        if (!isLiteral(b)) {
                            break;
                        }
                        return 0;
                    }
                    if (c2 == z || c2 == 0) {
                        j = -(b - 48);
                        c2 = 2;
                    } else if (c2 == 2) {
                        if (j == 0) {
                            return 0;
                        }
                        long j2 = (10 * j) - ((long) (b - 48));
                        z3 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                        j = j2;
                    } else if (c2 == 3) {
                        c2 = 4;
                    } else if (c2 == 5 || c2 == 6) {
                        c2 = 7;
                    }
                } else {
                    if (c2 != 2) {
                        return 0;
                    }
                    c2 = 3;
                }
                i = i2;
                z = true;
            } else {
                c = 6;
                if (c2 != 5) {
                    return 0;
                }
            }
            c2 = c;
            i = i2;
            z = true;
        }
        if (c2 == 2 && z3 && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
            if (!z2) {
                j = -j;
            }
            this.L = j;
            this.F.skip(i);
            this.H = 16;
            return 16;
        }
        if (c2 != 2 && c2 != 4 && c2 != 7) {
            return 0;
        }
        this.M = i;
        this.H = 17;
        return 17;
    }

    private char readEscapeCharacter() throws IOException {
        int i;
        if (!this.C.request(1L)) {
            throw c("Unterminated escape sequence");
        }
        byte b = this.F.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.e) {
                return (char) b;
            }
            throw c("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.C.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b2 = this.F.getByte(i2);
            char c2 = (char) (c << 4);
            if (b2 >= 48 && b2 <= 57) {
                i = b2 - 48;
            } else if (b2 >= 97 && b2 <= 102) {
                i = b2 - 87;
            } else {
                if (b2 < 65 || b2 > 70) {
                    throw c("\\u" + this.F.readUtf8(4L));
                }
                i = b2 + b15.v7;
            }
            c = (char) (c2 + i);
        }
        this.F.skip(4L);
        return c;
    }

    private void skipQuotedValue(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.C.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw c("Unterminated string");
            }
            if (this.F.getByte(jIndexOfElement) != 92) {
                this.F.skip(jIndexOfElement + 1);
                return;
            } else {
                this.F.skip(jIndexOfElement + 1);
                readEscapeCharacter();
            }
        }
    }

    private boolean skipToEndOfBlockComment() throws IOException {
        BufferedSource bufferedSource = this.C;
        ByteString byteString = h1;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.F;
        buffer.skip(z ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z;
    }

    private void skipToEndOfLine() throws IOException {
        long jIndexOfElement = this.C.indexOfElement(g1);
        Buffer buffer = this.F;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    private void skipUnquotedValue() throws IOException {
        long jIndexOfElement = this.C.indexOfElement(Z);
        Buffer buffer = this.F;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    @Override // defpackage.r98
    public void beginArray() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            b(1);
            this.d[this.a - 1] = 0;
            this.H = 0;
        } else {
            throw new v78("Expected BEGIN_ARRAY but was " + peek() + " at path " + getPath());
        }
    }

    @Override // defpackage.r98
    public void beginObject() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            b(3);
            this.H = 0;
            return;
        }
        throw new v78("Expected BEGIN_OBJECT but was " + peek() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.H = 0;
        this.b[0] = 8;
        this.a = 1;
        this.F.clear();
        this.C.close();
    }

    @Override // defpackage.r98
    public void endArray() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw new v78("Expected END_ARRAY but was " + peek() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.H = 0;
    }

    @Override // defpackage.r98
    public void endObject() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw new v78("Expected END_OBJECT but was " + peek() + " at path " + getPath());
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.H = 0;
    }

    @Override // defpackage.r98
    public boolean hasNext() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 18) ? false : true;
    }

    @Override // defpackage.r98
    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.H = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iDoPeek == 6) {
            this.H = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new v78("Expected a boolean but was " + peek() + " at path " + getPath());
    }

    @Override // defpackage.r98
    public double nextDouble() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.H = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.L;
        }
        if (iDoPeek == 17) {
            this.N = this.F.readUtf8(this.M);
        } else if (iDoPeek == 9) {
            this.N = nextQuotedValue(Y);
        } else if (iDoPeek == 8) {
            this.N = nextQuotedValue(X);
        } else if (iDoPeek == 10) {
            this.N = nextUnquotedValue();
        } else if (iDoPeek != 11) {
            throw new v78("Expected a double but was " + peek() + " at path " + getPath());
        }
        this.H = 11;
        try {
            double d = Double.parseDouble(this.N);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.N = null;
                this.H = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new o88("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new v78("Expected a double but was " + this.N + " at path " + getPath());
        }
    }

    @Override // defpackage.r98
    public int nextInt() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            long j = this.L;
            int i = (int) j;
            if (j == i) {
                this.H = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new v78("Expected an int but was " + this.L + " at path " + getPath());
        }
        if (iDoPeek == 17) {
            this.N = this.F.readUtf8(this.M);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            String strNextQuotedValue = iDoPeek == 9 ? nextQuotedValue(Y) : nextQuotedValue(X);
            this.N = strNextQuotedValue;
            try {
                int i3 = Integer.parseInt(strNextQuotedValue);
                this.H = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            throw new v78("Expected an int but was " + peek() + " at path " + getPath());
        }
        this.H = 11;
        try {
            double d = Double.parseDouble(this.N);
            int i5 = (int) d;
            if (i5 == d) {
                this.N = null;
                this.H = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new v78("Expected an int but was " + this.N + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new v78("Expected an int but was " + this.N + " at path " + getPath());
        }
    }

    @Override // defpackage.r98
    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 13) {
            strNextQuotedValue = nextQuotedValue(Y);
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue(X);
        } else {
            if (iDoPeek != 15) {
                throw new v78("Expected a name but was " + peek() + " at path " + getPath());
            }
            strNextQuotedValue = this.N;
        }
        this.H = 0;
        this.c[this.a - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    @Override // defpackage.r98
    public String nextString() throws IOException {
        String utf8;
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            utf8 = nextUnquotedValue();
        } else if (iDoPeek == 9) {
            utf8 = nextQuotedValue(Y);
        } else if (iDoPeek == 8) {
            utf8 = nextQuotedValue(X);
        } else if (iDoPeek == 11) {
            utf8 = this.N;
            this.N = null;
        } else if (iDoPeek == 16) {
            utf8 = Long.toString(this.L);
        } else {
            if (iDoPeek != 17) {
                throw new v78("Expected a string but was " + peek() + " at path " + getPath());
            }
            utf8 = this.F.readUtf8(this.M);
        }
        this.H = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return utf8;
    }

    @Override // defpackage.r98
    public r98.b peek() throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return r98.b.BEGIN_OBJECT;
            case 2:
                return r98.b.END_OBJECT;
            case 3:
                return r98.b.BEGIN_ARRAY;
            case 4:
                return r98.b.END_ARRAY;
            case 5:
            case 6:
                return r98.b.BOOLEAN;
            case 7:
                return r98.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return r98.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return r98.b.NAME;
            case 16:
            case 17:
                return r98.b.NUMBER;
            case 18:
                return r98.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.r98
    public int selectName(r98.a aVar) throws IOException {
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 12 || iDoPeek > 15) {
            return -1;
        }
        if (iDoPeek == 15) {
            return findName(this.N, aVar);
        }
        int iSelect = this.C.select(aVar.b);
        if (iSelect != -1) {
            this.H = 0;
            this.c[this.a - 1] = aVar.a[iSelect];
            return iSelect;
        }
        String str = this.c[this.a - 1];
        String strNextName = nextName();
        int iFindName = findName(strNextName, aVar);
        if (iFindName == -1) {
            this.H = 15;
            this.N = strNextName;
            this.c[this.a - 1] = str;
        }
        return iFindName;
    }

    @Override // defpackage.r98
    public void skipName() throws IOException {
        if (this.f) {
            throw new v78("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int iDoPeek = this.H;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            skipUnquotedValue();
        } else if (iDoPeek == 13) {
            skipQuotedValue(Y);
        } else if (iDoPeek == 12) {
            skipQuotedValue(X);
        } else if (iDoPeek != 15) {
            throw new v78("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.H = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // defpackage.r98
    public void skipValue() throws IOException {
        if (this.f) {
            throw new v78("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i = 0;
        do {
            int iDoPeek = this.H;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            if (iDoPeek == 3) {
                b(1);
            } else {
                if (iDoPeek == 1) {
                    b(3);
                } else if (iDoPeek == 4) {
                    i--;
                    if (i < 0) {
                        throw new v78("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iDoPeek == 2) {
                    i--;
                    if (i < 0) {
                        throw new v78("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iDoPeek == 14 || iDoPeek == 10) {
                    skipUnquotedValue();
                } else if (iDoPeek == 9 || iDoPeek == 13) {
                    skipQuotedValue(Y);
                } else if (iDoPeek == 8 || iDoPeek == 12) {
                    skipQuotedValue(X);
                } else if (iDoPeek == 17) {
                    this.F.skip(this.M);
                } else if (iDoPeek == 18) {
                    throw new v78("Expected a value but was " + peek() + " at path " + getPath());
                }
                this.H = 0;
            }
            i++;
            this.H = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    public String toString() {
        return "JsonReader(" + this.C + wja.d;
    }
}
