package defpackage;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes7.dex */
public final class ru1 {

    @dza
    public final InputStream a;

    @dza
    public final Charset b;

    @dza
    public final CharsetDecoder c;

    @dza
    public final ByteBuffer d;
    public boolean e;
    public char f;

    public ru1(@dza InputStream inputStream, @dza Charset charset) {
        t08.checkNotNullParameter(inputStream, "inputStream");
        t08.checkNotNullParameter(charset, w9a.g);
        this.a = inputStream;
        this.b = charset;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.c = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(ih1.c.take());
        this.d = byteBufferWrap;
        byteBufferWrap.flip();
    }

    private final int doRead(char[] cArr, int i, int i2) throws CharacterCodingException {
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        boolean z = false;
        while (true) {
            CoderResult coderResultDecode = this.c.decode(this.d, charBufferWrap, z);
            if (coderResultDecode.isUnderflow()) {
                if (!z && charBufferWrap.hasRemaining()) {
                    if (fillByteBuffer() < 0) {
                        if (charBufferWrap.position() == 0 && !this.d.hasRemaining()) {
                            z = true;
                            break;
                        }
                        this.c.reset();
                        z = true;
                    } else {
                        continue;
                    }
                } else {
                    break;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    charBufferWrap.position();
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z) {
            this.c.reset();
        }
        if (charBufferWrap.position() == 0) {
            return -1;
        }
        return charBufferWrap.position();
    }

    private final int fillByteBuffer() {
        this.d.compact();
        try {
            int iLimit = this.d.limit();
            int iPosition = this.d.position();
            int i = this.a.read(this.d.array(), this.d.arrayOffset() + iPosition, iPosition <= iLimit ? iLimit - iPosition : 0);
            if (i < 0) {
                return i;
            }
            ByteBuffer byteBuffer = this.d;
            t08.checkNotNull(byteBuffer, "null cannot be cast to non-null type java.nio.Buffer");
            byteBuffer.position(iPosition + i);
            return this.d.remaining();
        } finally {
            this.d.flip();
        }
    }

    private final int oneShotReadSlowPath() {
        if (this.e) {
            this.e = false;
            return this.f;
        }
        char[] cArr = new char[2];
        int i = read(cArr, 0, 2);
        if (i == -1) {
            return -1;
        }
        if (i == 1) {
            return cArr[0];
        }
        if (i == 2) {
            this.f = cArr[1];
            this.e = true;
            return cArr[0];
        }
        throw new IllegalStateException(("Unreachable state: " + i).toString());
    }

    public final int read(@dza char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "array");
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (i < 0 || i >= cArr.length || i2 < 0 || i + i2 > cArr.length) {
            throw new IllegalArgumentException(("Unexpected arguments: " + i + ", " + i2 + ", " + cArr.length).toString());
        }
        if (this.e) {
            cArr[i] = this.f;
            i++;
            i2--;
            this.e = false;
            if (i2 == 0) {
                return 1;
            }
            i3 = 1;
        }
        if (i2 != 1) {
            return doRead(cArr, i, i2) + i3;
        }
        int iOneShotReadSlowPath = oneShotReadSlowPath();
        if (iOneShotReadSlowPath != -1) {
            cArr[i] = (char) iOneShotReadSlowPath;
            return i3 + 1;
        }
        if (i3 == 0) {
            return -1;
        }
        return i3;
    }

    public final void release() {
        ih1 ih1Var = ih1.c;
        byte[] bArrArray = this.d.array();
        t08.checkNotNullExpressionValue(bArrArray, "array(...)");
        ih1Var.release(bArrArray);
    }
}
