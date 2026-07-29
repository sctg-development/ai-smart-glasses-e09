package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@tp4
public abstract class dp0 {
    public static final dp0 a = new h("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final dp0 b = new h("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final dp0 c = new k("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final dp0 d = new k("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final dp0 e = new g("base16()", "0123456789ABCDEF");

    public class a extends pi1 {
        public final /* synthetic */ cu1 a;
        public final /* synthetic */ dp0 b;

        public a(final dp0 this$0, final cu1 val$encodedSink) {
            this.a = val$encodedSink;
            this.b = this$0;
        }

        @Override // defpackage.pi1
        public OutputStream openStream() throws IOException {
            return this.b.encodingStream(this.a.openStream());
        }
    }

    public class b extends qi1 {
        public final /* synthetic */ du1 a;
        public final /* synthetic */ dp0 b;

        public b(final dp0 this$0, final du1 val$encodedSource) {
            this.a = val$encodedSource;
            this.b = this$0;
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return this.b.decodingStream(this.a.openStream());
        }
    }

    public class e extends Writer {
        public final /* synthetic */ Appendable a;
        public final /* synthetic */ Writer b;

        public e(final Appendable val$separatingAppendable, final Writer val$delegate) {
            this.a = val$separatingAppendable;
            this.b = val$delegate;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.b.close();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.b.flush();
        }

        @Override // java.io.Writer
        public void write(int c) throws IOException {
            this.a.append((char) c);
        }

        @Override // java.io.Writer
        public void write(char[] chars, int off, int len) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    public static final class f {
        public final String a;
        public final char[] b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final byte[] g;
        public final boolean[] h;
        public final boolean i;

        public f(String name, char[] chars) {
            this(name, chars, decodabetFor(chars), false);
        }

        private static byte[] decodabetFor(char[] chars) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i = 0; i < chars.length; i++) {
                char c = chars[i];
                boolean z = true;
                bqc.checkArgument(c < 128, "Non-ASCII character: %s", c);
                if (bArr[c] != -1) {
                    z = false;
                }
                bqc.checkArgument(z, "Duplicate character: %s", c);
                bArr[c] = (byte) i;
            }
            return bArr;
        }

        private boolean hasLowerCase() {
            for (char c : this.b) {
                if (e80.isLowerCase(c)) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasUpperCase() {
            for (char c : this.b) {
                if (e80.isUpperCase(c)) {
                    return true;
                }
            }
            return false;
        }

        public boolean b(char ch) {
            return ch <= 127 && this.g[ch] != -1;
        }

        public int c(char ch) throws i {
            if (ch > 127) {
                throw new i("Unrecognized character: 0x" + Integer.toHexString(ch));
            }
            byte b = this.g[ch];
            if (b != -1) {
                return b;
            }
            if (ch <= ' ' || ch == 127) {
                throw new i("Unrecognized character: 0x" + Integer.toHexString(ch));
            }
            throw new i("Unrecognized character: " + ch);
        }

        public char d(int bits) {
            return this.b[bits];
        }

        public f e() {
            if (this.i) {
                return this;
            }
            byte[] bArr = this.g;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i = 65;
            while (true) {
                if (i > 90) {
                    return new f(this.a + ".ignoreCase()", this.b, bArrCopyOf, true);
                }
                int i2 = i | 32;
                byte[] bArr2 = this.g;
                byte b = bArr2[i];
                byte b2 = bArr2[i2];
                if (b == -1) {
                    bArrCopyOf[i] = b2;
                } else {
                    bqc.checkState(b2 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i, (char) i2);
                    bArrCopyOf[i2] = b;
                }
                i++;
            }
        }

        public boolean equals(@tv1 Object other) {
            if (!(other instanceof f)) {
                return false;
            }
            f fVar = (f) other;
            return this.i == fVar.i && Arrays.equals(this.b, fVar.b);
        }

        public boolean f(int index) {
            return this.h[index % this.e];
        }

        public f g() {
            if (!hasUpperCase()) {
                return this;
            }
            bqc.checkState(!hasLowerCase(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.b.length];
            int i = 0;
            while (true) {
                char[] cArr2 = this.b;
                if (i >= cArr2.length) {
                    break;
                }
                cArr[i] = e80.toLowerCase(cArr2[i]);
                i++;
            }
            f fVar = new f(this.a + ".lowerCase()", cArr);
            return this.i ? fVar.e() : fVar;
        }

        public f h() {
            if (!hasLowerCase()) {
                return this;
            }
            bqc.checkState(!hasUpperCase(), "Cannot call upperCase() on a mixed-case alphabet");
            char[] cArr = new char[this.b.length];
            int i = 0;
            while (true) {
                char[] cArr2 = this.b;
                if (i >= cArr2.length) {
                    break;
                }
                cArr[i] = e80.toUpperCase(cArr2[i]);
                i++;
            }
            f fVar = new f(this.a + ".upperCase()", cArr);
            return this.i ? fVar.e() : fVar;
        }

        public int hashCode() {
            return Arrays.hashCode(this.b) + (this.i ? 1231 : 1237);
        }

        public boolean matches(char c) {
            byte[] bArr = this.g;
            return c < bArr.length && bArr[c] != -1;
        }

        public String toString() {
            return this.a;
        }

        private f(String name, char[] chars, byte[] decodabet, boolean ignoreCase) {
            this.a = (String) bqc.checkNotNull(name);
            this.b = (char[]) bqc.checkNotNull(chars);
            try {
                int iLog2 = cu7.log2(chars.length, RoundingMode.UNNECESSARY);
                this.d = iLog2;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iLog2);
                int i = 1 << (3 - iNumberOfTrailingZeros);
                this.e = i;
                this.f = iLog2 >> iNumberOfTrailingZeros;
                this.c = chars.length - 1;
                this.g = decodabet;
                boolean[] zArr = new boolean[i];
                for (int i2 = 0; i2 < this.f; i2++) {
                    zArr[cu7.divide(i2 * 8, this.d, RoundingMode.CEILING)] = true;
                }
                this.h = zArr;
                this.i = ignoreCase;
            } catch (ArithmeticException e) {
                throw new IllegalArgumentException("Illegal alphabet length " + chars.length, e);
            }
        }
    }

    public static final class g extends k {
        public final char[] k;

        public g(String name, String alphabetChars) {
            this(new f(name, alphabetChars.toCharArray()));
        }

        @Override // dp0.k, defpackage.dp0
        public int b(byte[] target, CharSequence chars) throws i {
            bqc.checkNotNull(target);
            if (chars.length() % 2 == 1) {
                throw new i("Invalid input length " + chars.length());
            }
            int i = 0;
            int i2 = 0;
            while (i < chars.length()) {
                target[i2] = (byte) ((this.f.c(chars.charAt(i)) << 4) | this.f.c(chars.charAt(i + 1)));
                i += 2;
                i2++;
            }
            return i2;
        }

        @Override // dp0.k, defpackage.dp0
        public void c(Appendable target, byte[] bytes, int off, int len) throws IOException {
            bqc.checkNotNull(target);
            bqc.checkPositionIndexes(off, off + len, bytes.length);
            for (int i = 0; i < len; i++) {
                int i2 = bytes[off + i] & 255;
                target.append(this.k[i2]);
                target.append(this.k[i2 | 256]);
            }
        }

        @Override // dp0.k
        public dp0 k(f alphabet, @tv1 Character paddingChar) {
            return new g(alphabet);
        }

        private g(f alphabet) {
            super(alphabet, null);
            this.k = new char[512];
            bqc.checkArgument(alphabet.b.length == 16);
            for (int i = 0; i < 256; i++) {
                this.k[i] = alphabet.d(i >>> 4);
                this.k[i | 256] = alphabet.d(i & 15);
            }
        }
    }

    public static final class h extends k {
        public h(String name, String alphabetChars, @tv1 Character paddingChar) {
            this(new f(name, alphabetChars.toCharArray()), paddingChar);
        }

        @Override // dp0.k, defpackage.dp0
        public int b(byte[] target, CharSequence chars) throws i {
            bqc.checkNotNull(target);
            CharSequence charSequenceI = i(chars);
            if (!this.f.f(charSequenceI.length())) {
                throw new i("Invalid input length " + charSequenceI.length());
            }
            int i = 0;
            int i2 = 0;
            while (i < charSequenceI.length()) {
                int i3 = i + 2;
                int iC = (this.f.c(charSequenceI.charAt(i)) << 18) | (this.f.c(charSequenceI.charAt(i + 1)) << 12);
                int i4 = i2 + 1;
                target[i2] = (byte) (iC >>> 16);
                if (i3 < charSequenceI.length()) {
                    int i5 = i + 3;
                    int iC2 = iC | (this.f.c(charSequenceI.charAt(i3)) << 6);
                    int i6 = i2 + 2;
                    target[i4] = (byte) ((iC2 >>> 8) & 255);
                    if (i5 < charSequenceI.length()) {
                        i += 4;
                        i2 += 3;
                        target[i6] = (byte) ((iC2 | this.f.c(charSequenceI.charAt(i5))) & 255);
                    } else {
                        i2 = i6;
                        i = i5;
                    }
                } else {
                    i2 = i4;
                    i = i3;
                }
            }
            return i2;
        }

        @Override // dp0.k, defpackage.dp0
        public void c(Appendable target, byte[] bytes, int off, int len) throws IOException {
            bqc.checkNotNull(target);
            int i = off + len;
            bqc.checkPositionIndexes(off, i, bytes.length);
            while (len >= 3) {
                int i2 = off + 2;
                int i3 = ((bytes[off + 1] & 255) << 8) | ((bytes[off] & 255) << 16);
                off += 3;
                int i4 = i3 | (bytes[i2] & 255);
                target.append(this.f.d(i4 >>> 18));
                target.append(this.f.d((i4 >>> 12) & 63));
                target.append(this.f.d((i4 >>> 6) & 63));
                target.append(this.f.d(i4 & 63));
                len -= 3;
            }
            if (off < i) {
                j(target, bytes, off, i - off);
            }
        }

        @Override // dp0.k
        public dp0 k(f alphabet, @tv1 Character paddingChar) {
            return new h(alphabet, paddingChar);
        }

        private h(f alphabet, @tv1 Character paddingChar) {
            super(alphabet, paddingChar);
            bqc.checkArgument(alphabet.b.length == 64);
        }
    }

    public static final class i extends IOException {
        public i(String message) {
            super(message);
        }
    }

    public static final class j extends dp0 {
        public final dp0 f;
        public final String g;
        public final int h;

        public j(dp0 delegate, String separator, int afterEveryChars) {
            this.f = (dp0) bqc.checkNotNull(delegate);
            this.g = (String) bqc.checkNotNull(separator);
            this.h = afterEveryChars;
            bqc.checkArgument(afterEveryChars > 0, "Cannot add a separator after every %s chars", afterEveryChars);
        }

        @Override // defpackage.dp0
        public int b(byte[] target, CharSequence chars) throws i {
            StringBuilder sb = new StringBuilder(chars.length());
            for (int i = 0; i < chars.length(); i++) {
                char cCharAt = chars.charAt(i);
                if (this.g.indexOf(cCharAt) < 0) {
                    sb.append(cCharAt);
                }
            }
            return this.f.b(target, sb);
        }

        @Override // defpackage.dp0
        public void c(Appendable target, byte[] bytes, int off, int len) throws IOException {
            this.f.c(dp0.g(target, this.g, this.h), bytes, off, len);
        }

        @Override // defpackage.dp0
        public boolean canDecode(CharSequence chars) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < chars.length(); i++) {
                char cCharAt = chars.charAt(i);
                if (this.g.indexOf(cCharAt) < 0) {
                    sb.append(cCharAt);
                }
            }
            return this.f.canDecode(sb);
        }

        @Override // defpackage.dp0
        @g17
        @i48
        public InputStream decodingStream(Reader reader) {
            return this.f.decodingStream(dp0.d(reader, this.g));
        }

        @Override // defpackage.dp0
        public int e(int chars) {
            return this.f.e(chars);
        }

        @Override // defpackage.dp0
        @g17
        @i48
        public OutputStream encodingStream(Writer output) {
            return this.f.encodingStream(dp0.h(output, this.g, this.h));
        }

        @Override // defpackage.dp0
        public int f(int bytes) {
            int iF = this.f.f(bytes);
            return iF + (this.g.length() * cu7.divide(Math.max(0, iF - 1), this.h, RoundingMode.FLOOR));
        }

        @Override // defpackage.dp0
        public CharSequence i(CharSequence chars) {
            return this.f.i(chars);
        }

        @Override // defpackage.dp0
        public dp0 ignoreCase() {
            return this.f.ignoreCase().withSeparator(this.g, this.h);
        }

        @Override // defpackage.dp0
        public dp0 lowerCase() {
            return this.f.lowerCase().withSeparator(this.g, this.h);
        }

        @Override // defpackage.dp0
        public dp0 omitPadding() {
            return this.f.omitPadding().withSeparator(this.g, this.h);
        }

        public String toString() {
            return this.f + ".withSeparator(\"" + this.g + "\", " + this.h + wja.d;
        }

        @Override // defpackage.dp0
        public dp0 upperCase() {
            return this.f.upperCase().withSeparator(this.g, this.h);
        }

        @Override // defpackage.dp0
        public dp0 withPadChar(char padChar) {
            return this.f.withPadChar(padChar).withSeparator(this.g, this.h);
        }

        @Override // defpackage.dp0
        public dp0 withSeparator(String separator, int afterEveryChars) {
            throw new UnsupportedOperationException("Already have a separator");
        }
    }

    public static class k extends dp0 {
        public final f f;

        @tv1
        public final Character g;

        @tv1
        @jm8
        public volatile dp0 h;

        @tv1
        @jm8
        public volatile dp0 i;

        @tv1
        @jm8
        public volatile dp0 j;

        public class a extends OutputStream {
            public int a = 0;
            public int b = 0;
            public int c = 0;
            public final /* synthetic */ Writer d;
            public final /* synthetic */ k e;

            public a(final k this$0, final Writer val$out) {
                this.d = val$out;
                this.e = this$0;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                int i = this.b;
                if (i > 0) {
                    int i2 = this.a;
                    f fVar = this.e.f;
                    this.d.write(fVar.d((i2 << (fVar.d - i)) & fVar.c));
                    this.c++;
                    if (this.e.g != null) {
                        while (true) {
                            int i3 = this.c;
                            k kVar = this.e;
                            if (i3 % kVar.f.e == 0) {
                                break;
                            }
                            this.d.write(kVar.g.charValue());
                            this.c++;
                        }
                    }
                }
                this.d.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.d.flush();
            }

            @Override // java.io.OutputStream
            public void write(int b) throws IOException {
                this.a = (b & 255) | (this.a << 8);
                this.b += 8;
                while (true) {
                    int i = this.b;
                    f fVar = this.e.f;
                    int i2 = fVar.d;
                    if (i < i2) {
                        return;
                    }
                    this.d.write(fVar.d((this.a >> (i - i2)) & fVar.c));
                    this.c++;
                    this.b -= this.e.f.d;
                }
            }
        }

        public k(String name, String alphabetChars, @tv1 Character paddingChar) {
            this(new f(name, alphabetChars.toCharArray()), paddingChar);
        }

        @Override // defpackage.dp0
        public int b(byte[] target, CharSequence chars) throws i {
            f fVar;
            bqc.checkNotNull(target);
            CharSequence charSequenceI = i(chars);
            if (!this.f.f(charSequenceI.length())) {
                throw new i("Invalid input length " + charSequenceI.length());
            }
            int i = 0;
            int i2 = 0;
            while (i < charSequenceI.length()) {
                long jC = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    fVar = this.f;
                    if (i3 >= fVar.e) {
                        break;
                    }
                    jC <<= fVar.d;
                    if (i + i3 < charSequenceI.length()) {
                        jC |= (long) this.f.c(charSequenceI.charAt(i4 + i));
                        i4++;
                    }
                    i3++;
                }
                int i5 = fVar.f;
                int i6 = (i5 * 8) - (i4 * fVar.d);
                int i7 = (i5 - 1) * 8;
                while (i7 >= i6) {
                    target[i2] = (byte) ((jC >>> i7) & 255);
                    i7 -= 8;
                    i2++;
                }
                i += this.f.e;
            }
            return i2;
        }

        @Override // defpackage.dp0
        public void c(Appendable target, byte[] bytes, int off, int len) throws IOException {
            bqc.checkNotNull(target);
            bqc.checkPositionIndexes(off, off + len, bytes.length);
            int i = 0;
            while (i < len) {
                j(target, bytes, off + i, Math.min(this.f.f, len - i));
                i += this.f.f;
            }
        }

        @Override // defpackage.dp0
        public boolean canDecode(CharSequence chars) {
            bqc.checkNotNull(chars);
            CharSequence charSequenceI = i(chars);
            if (!this.f.f(charSequenceI.length())) {
                return false;
            }
            for (int i = 0; i < charSequenceI.length(); i++) {
                if (!this.f.b(charSequenceI.charAt(i))) {
                    return false;
                }
            }
            return true;
        }

        @Override // defpackage.dp0
        @g17
        @i48
        public InputStream decodingStream(Reader reader) {
            bqc.checkNotNull(reader);
            return new b(this, reader);
        }

        @Override // defpackage.dp0
        public int e(int chars) {
            return (int) (((((long) this.f.d) * ((long) chars)) + 7) / 8);
        }

        @Override // defpackage.dp0
        @g17
        @i48
        public OutputStream encodingStream(Writer out) {
            bqc.checkNotNull(out);
            return new a(this, out);
        }

        public boolean equals(@tv1 Object other) {
            if (!(other instanceof k)) {
                return false;
            }
            k kVar = (k) other;
            return this.f.equals(kVar.f) && Objects.equals(this.g, kVar.g);
        }

        @Override // defpackage.dp0
        public int f(int bytes) {
            f fVar = this.f;
            return fVar.e * cu7.divide(bytes, fVar.f, RoundingMode.CEILING);
        }

        public int hashCode() {
            return this.f.hashCode() ^ Objects.hashCode(this.g);
        }

        @Override // defpackage.dp0
        public CharSequence i(CharSequence chars) {
            bqc.checkNotNull(chars);
            Character ch = this.g;
            if (ch == null) {
                return chars;
            }
            char cCharValue = ch.charValue();
            int length = chars.length() - 1;
            while (length >= 0 && chars.charAt(length) == cCharValue) {
                length--;
            }
            return chars.subSequence(0, length + 1);
        }

        @Override // defpackage.dp0
        public dp0 ignoreCase() {
            dp0 dp0VarK = this.j;
            if (dp0VarK == null) {
                f fVarE = this.f.e();
                dp0VarK = fVarE == this.f ? this : k(fVarE, this.g);
                this.j = dp0VarK;
            }
            return dp0VarK;
        }

        public void j(Appendable target, byte[] bytes, int off, int len) throws IOException {
            bqc.checkNotNull(target);
            bqc.checkPositionIndexes(off, off + len, bytes.length);
            int i = 0;
            bqc.checkArgument(len <= this.f.f);
            long j = 0;
            for (int i2 = 0; i2 < len; i2++) {
                j = (j | ((long) (bytes[off + i2] & 255))) << 8;
            }
            int i3 = ((len + 1) * 8) - this.f.d;
            while (i < len * 8) {
                f fVar = this.f;
                target.append(fVar.d(((int) (j >>> (i3 - i))) & fVar.c));
                i += this.f.d;
            }
            if (this.g != null) {
                while (i < this.f.f * 8) {
                    target.append(this.g.charValue());
                    i += this.f.d;
                }
            }
        }

        public dp0 k(f alphabet, @tv1 Character paddingChar) {
            return new k(alphabet, paddingChar);
        }

        @Override // defpackage.dp0
        public dp0 lowerCase() {
            dp0 dp0VarK = this.i;
            if (dp0VarK == null) {
                f fVarG = this.f.g();
                dp0VarK = fVarG == this.f ? this : k(fVarG, this.g);
                this.i = dp0VarK;
            }
            return dp0VarK;
        }

        @Override // defpackage.dp0
        public dp0 omitPadding() {
            return this.g == null ? this : k(this.f, null);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f);
            if (8 % this.f.d != 0) {
                if (this.g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        @Override // defpackage.dp0
        public dp0 upperCase() {
            dp0 dp0VarK = this.h;
            if (dp0VarK == null) {
                f fVarH = this.f.h();
                dp0VarK = fVarH == this.f ? this : k(fVarH, this.g);
                this.h = dp0VarK;
            }
            return dp0VarK;
        }

        @Override // defpackage.dp0
        public dp0 withPadChar(char padChar) {
            Character ch;
            return (8 % this.f.d == 0 || ((ch = this.g) != null && ch.charValue() == padChar)) ? this : k(this.f, Character.valueOf(padChar));
        }

        @Override // defpackage.dp0
        public dp0 withSeparator(String separator, int afterEveryChars) {
            for (int i = 0; i < separator.length(); i++) {
                bqc.checkArgument(!this.f.matches(separator.charAt(i)), "Separator (%s) cannot contain alphabet characters", separator);
            }
            Character ch = this.g;
            if (ch != null) {
                bqc.checkArgument(separator.indexOf(ch.charValue()) < 0, "Separator (%s) cannot contain padding character", separator);
            }
            return new j(this, separator, afterEveryChars);
        }

        public k(f alphabet, @tv1 Character paddingChar) {
            this.f = (f) bqc.checkNotNull(alphabet);
            bqc.checkArgument(paddingChar == null || !alphabet.matches(paddingChar.charValue()), "Padding character %s was already in alphabet", paddingChar);
            this.g = paddingChar;
        }

        public class b extends InputStream {
            public int a = 0;
            public int b = 0;
            public int c = 0;
            public boolean d = false;
            public final /* synthetic */ Reader e;
            public final /* synthetic */ k f;

            public b(final k this$0, final Reader val$reader) {
                this.e = val$reader;
                this.f = this$0;
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.e.close();
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                int i;
                while (true) {
                    int i2 = this.e.read();
                    if (i2 == -1) {
                        if (this.d || this.f.f.f(this.c)) {
                            return -1;
                        }
                        throw new i("Invalid input length " + this.c);
                    }
                    this.c++;
                    char c = (char) i2;
                    Character ch = this.f.g;
                    if (ch == null || ch.charValue() != c) {
                        if (this.d) {
                            throw new i("Expected padding character but found '" + c + "' at index " + this.c);
                        }
                        int i3 = this.a;
                        f fVar = this.f.f;
                        int i4 = i3 << fVar.d;
                        this.a = i4;
                        int iC = fVar.c(c) | i4;
                        this.a = iC;
                        int i5 = this.b + this.f.f.d;
                        this.b = i5;
                        if (i5 >= 8) {
                            int i6 = i5 - 8;
                            this.b = i6;
                            return (iC >> i6) & 255;
                        }
                    } else {
                        if (!this.d && ((i = this.c) == 1 || !this.f.f.f(i - 1))) {
                            throw new i("Padding cannot start at index " + this.c);
                        }
                        this.d = true;
                    }
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] buf, int off, int len) throws IOException {
                int i = len + off;
                bqc.checkPositionIndexes(off, i, buf.length);
                int i2 = off;
                while (i2 < i) {
                    int i3 = read();
                    if (i3 == -1) {
                        int i4 = i2 - off;
                        if (i4 == 0) {
                            return -1;
                        }
                        return i4;
                    }
                    buf[i2] = (byte) i3;
                    i2++;
                }
                return i2 - off;
            }
        }
    }

    public static dp0 base16() {
        return e;
    }

    public static dp0 base32() {
        return c;
    }

    public static dp0 base32Hex() {
        return d;
    }

    public static dp0 base64() {
        return a;
    }

    public static dp0 base64Url() {
        return b;
    }

    @g17
    @i48
    public static Reader d(Reader delegate, String toIgnore) {
        bqc.checkNotNull(delegate);
        bqc.checkNotNull(toIgnore);
        return new c(delegate, toIgnore);
    }

    private static byte[] extract(byte[] result, int length) {
        if (length == result.length) {
            return result;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(result, 0, bArr, 0, length);
        return bArr;
    }

    public static Appendable g(Appendable delegate, String separator, int afterEveryChars) {
        bqc.checkNotNull(delegate);
        bqc.checkNotNull(separator);
        bqc.checkArgument(afterEveryChars > 0);
        return new d(afterEveryChars, delegate, separator);
    }

    @g17
    @i48
    public static Writer h(Writer delegate, String separator, int afterEveryChars) {
        return new e(g(delegate, separator, afterEveryChars), delegate);
    }

    public final byte[] a(CharSequence chars) throws i {
        CharSequence charSequenceI = i(chars);
        byte[] bArr = new byte[e(charSequenceI.length())];
        return extract(bArr, b(bArr, charSequenceI));
    }

    public abstract int b(byte[] target, CharSequence chars) throws i;

    public abstract void c(Appendable target, byte[] bytes, int off, int len) throws IOException;

    public abstract boolean canDecode(CharSequence chars);

    public final byte[] decode(CharSequence chars) {
        try {
            return a(chars);
        } catch (i e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @g17
    @i48
    public final qi1 decodingSource(du1 encodedSource) {
        bqc.checkNotNull(encodedSource);
        return new b(this, encodedSource);
    }

    @g17
    @i48
    public abstract InputStream decodingStream(Reader reader);

    public abstract int e(int chars);

    public String encode(byte[] bytes) {
        return encode(bytes, 0, bytes.length);
    }

    @g17
    @i48
    public final pi1 encodingSink(cu1 encodedSink) {
        bqc.checkNotNull(encodedSink);
        return new a(this, encodedSink);
    }

    @g17
    @i48
    public abstract OutputStream encodingStream(Writer writer);

    public abstract int f(int bytes);

    public CharSequence i(CharSequence chars) {
        return (CharSequence) bqc.checkNotNull(chars);
    }

    public abstract dp0 ignoreCase();

    public abstract dp0 lowerCase();

    public abstract dp0 omitPadding();

    public abstract dp0 upperCase();

    public abstract dp0 withPadChar(char padChar);

    public abstract dp0 withSeparator(String separator, int n);

    public class c extends Reader {
        public final /* synthetic */ Reader a;
        public final /* synthetic */ String b;

        public c(final Reader val$delegate, final String val$toIgnore) {
            this.a = val$delegate;
            this.b = val$toIgnore;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // java.io.Reader
        public int read() throws IOException {
            int i;
            do {
                i = this.a.read();
                if (i == -1) {
                    break;
                }
            } while (this.b.indexOf((char) i) >= 0);
            return i;
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int off, int len) throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    public final String encode(byte[] bytes, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, bytes.length);
        StringBuilder sb = new StringBuilder(f(len));
        try {
            c(sb, bytes, off, len);
            return sb.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public class d implements Appendable {
        public int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Appendable c;
        public final /* synthetic */ String d;

        public d(final int val$afterEveryChars, final Appendable val$delegate, final String val$separator) {
            this.b = val$afterEveryChars;
            this.c = val$delegate;
            this.d = val$separator;
            this.a = val$afterEveryChars;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            if (this.a == 0) {
                this.c.append(this.d);
                this.a = this.b;
            }
            this.c.append(c);
            this.a--;
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@tv1 CharSequence chars, int off, int len) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Appendable
        public Appendable append(@tv1 CharSequence chars) {
            throw new UnsupportedOperationException();
        }
    }
}
