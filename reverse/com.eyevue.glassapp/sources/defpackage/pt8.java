package defpackage;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nConsole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Console.kt\nkotlin/io/LineReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
public final class pt8 {

    @dza
    public static final pt8 a = new pt8();
    public static final int b = 32;
    public static CharsetDecoder c;
    public static boolean d;

    @dza
    public static final byte[] e;

    @dza
    public static final char[] f;

    @dza
    public static final ByteBuffer g;

    @dza
    public static final CharBuffer h;

    @dza
    public static final StringBuilder i;

    static {
        byte[] bArr = new byte[32];
        e = bArr;
        char[] cArr = new char[32];
        f = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        t08.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        g = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        t08.checkNotNullExpressionValue(charBufferWrap, "wrap(...)");
        h = charBufferWrap;
        i = new StringBuilder();
    }

    private pt8() {
    }

    private final int compactBytes() {
        ByteBuffer byteBuffer = g;
        byteBuffer.compact();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    private final int decode(boolean z) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = c;
            if (charsetDecoder == null) {
                t08.throwUninitializedPropertyAccessException("decoder");
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = g;
            CharBuffer charBuffer = h;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z);
            t08.checkNotNullExpressionValue(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                resetAll();
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb = i;
            char[] cArr = f;
            int i2 = iPosition - 1;
            sb.append(cArr, 0, i2);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i2]);
        }
    }

    private final int decodeEndOfInput(int i2, int i3) throws CharacterCodingException {
        ByteBuffer byteBuffer = g;
        byteBuffer.limit(i2);
        h.position(i3);
        int iDecode = decode(true);
        CharsetDecoder charsetDecoder = c;
        if (charsetDecoder == null) {
            t08.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return iDecode;
    }

    private final void resetAll() {
        CharsetDecoder charsetDecoder = c;
        if (charsetDecoder == null) {
            t08.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        g.position(0);
        i.setLength(0);
    }

    private final void trimStringBuilder() {
        StringBuilder sb = i;
        sb.setLength(32);
        sb.trimToSize();
    }

    private final void updateCharset(Charset charset) {
        c = charset.newDecoder();
        ByteBuffer byteBuffer = g;
        byteBuffer.clear();
        CharBuffer charBuffer = h;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = c;
        if (charsetDecoder == null) {
            t08.throwUninitializedPropertyAccessException("decoder");
            charsetDecoder = null;
        }
        boolean z = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == '\n') {
            z = true;
        }
        d = z;
        resetAll();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0001, B:6:0x0012, B:9:0x001c, B:13:0x002c, B:15:0x0037, B:21:0x0045, B:35:0x007a, B:37:0x0082, B:39:0x0086, B:41:0x008e, B:43:0x0092, B:45:0x009a, B:48:0x00a3, B:50:0x00b7, B:51:0x00ba, B:22:0x004a, B:25:0x0055, B:29:0x005c, B:31:0x006c, B:33:0x0074, B:54:0x00bf, B:11:0x0026), top: B:57:0x0001 }] */
    @k1b
    public final synchronized String readLine(@dza InputStream inputStream, @dza Charset charset) {
        int iDecodeEndOfInput;
        try {
            t08.checkNotNullParameter(inputStream, "inputStream");
            t08.checkNotNullParameter(charset, w9a.g);
            CharsetDecoder charsetDecoder = c;
            if (charsetDecoder == null) {
                updateCharset(charset);
            } else {
                if (charsetDecoder == null) {
                    t08.throwUninitializedPropertyAccessException("decoder");
                    charsetDecoder = null;
                }
                if (!t08.areEqual(charsetDecoder.charset(), charset)) {
                    updateCharset(charset);
                }
            }
            int iCompactBytes = 0;
            int iDecode = 0;
            while (true) {
                int i2 = inputStream.read();
                if (i2 == -1) {
                    if (i.length() != 0 || iCompactBytes != 0 || iDecode != 0) {
                        iDecodeEndOfInput = decodeEndOfInput(iCompactBytes, iDecode);
                        break;
                    }
                    return null;
                }
                int i3 = iCompactBytes + 1;
                e[iCompactBytes] = (byte) i2;
                if (i2 == 10 || i3 == 32 || !d) {
                    ByteBuffer byteBuffer = g;
                    byteBuffer.limit(i3);
                    h.position(iDecode);
                    iDecode = decode(false);
                    if (iDecode > 0 && f[iDecode - 1] == '\n') {
                        byteBuffer.position(0);
                        iDecodeEndOfInput = iDecode;
                        break;
                    }
                    iCompactBytes = compactBytes();
                } else {
                    iCompactBytes = i3;
                }
            }
            if (iDecodeEndOfInput > 0) {
                char[] cArr = f;
                if (cArr[iDecodeEndOfInput - 1] == '\n') {
                    int i4 = iDecodeEndOfInput - 1;
                    iDecodeEndOfInput = (i4 <= 0 || cArr[iDecodeEndOfInput + (-2)] != '\r') ? i4 : iDecodeEndOfInput - 2;
                }
            }
            StringBuilder sb = i;
            if (sb.length() == 0) {
                return new String(f, 0, iDecodeEndOfInput);
            }
            sb.append(f, 0, iDecodeEndOfInput);
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "toString(...)");
            if (sb.length() > 32) {
                trimStringBuilder();
            }
            sb.setLength(0);
            return string;
        } catch (Throwable th) {
            throw th;
        }
    }
}
