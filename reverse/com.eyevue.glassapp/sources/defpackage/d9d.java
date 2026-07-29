package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class d9d extends InputStream {
    public boolean C;
    public final Reader a;
    public final CharsetEncoder b;
    public final byte[] c;
    public CharBuffer d;
    public ByteBuffer e;
    public boolean f;
    public boolean m;

    /* JADX WARN: Illegal instructions before constructor call */
    public d9d(Reader reader, Charset charset, int bufferSize) {
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this(reader, charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction), bufferSize);
    }

    private static int availableCapacity(Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    private int drain(byte[] b, int off, int len) {
        int iMin = Math.min(len, this.e.remaining());
        this.e.get(b, off, iMin);
        return iMin;
    }

    private static CharBuffer grow(CharBuffer buf) {
        CharBuffer charBufferWrap = CharBuffer.wrap(Arrays.copyOf(buf.array(), buf.capacity() * 2));
        u58.e(charBufferWrap, buf.position());
        u58.c(charBufferWrap, buf.limit());
        return charBufferWrap;
    }

    private void readMoreChars() throws IOException {
        if (availableCapacity(this.d) == 0) {
            if (this.d.position() > 0) {
                u58.b(this.d.compact());
            } else {
                this.d = grow(this.d);
            }
        }
        int iLimit = this.d.limit();
        int i = this.a.read(this.d.array(), iLimit, availableCapacity(this.d));
        if (i == -1) {
            this.f = true;
        } else {
            u58.c(this.d, iLimit + i);
        }
    }

    private void startDraining(boolean overflow) {
        u58.b(this.e);
        if (overflow && this.e.remaining() == 0) {
            this.e = ByteBuffer.allocate(this.e.capacity() * 2);
        } else {
            this.m = true;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.c) == 1) {
            return y3h.toInt(this.c[0]);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        CoderResult coderResultFlush;
        bqc.checkPositionIndexes(off, off + len, b.length);
        if (len == 0) {
            return 0;
        }
        boolean z = this.f;
        int iDrain = 0;
        while (true) {
            if (this.m) {
                iDrain += drain(b, off + iDrain, len - iDrain);
                if (iDrain == len || this.C) {
                    break;
                }
                this.m = false;
                u58.a(this.e);
            }
            while (true) {
                if (this.C) {
                    coderResultFlush = CoderResult.UNDERFLOW;
                } else {
                    coderResultFlush = z ? this.b.flush(this.e) : this.b.encode(this.d, this.e, this.f);
                }
                if (coderResultFlush.isOverflow()) {
                    startDraining(true);
                    break;
                }
                if (coderResultFlush.isUnderflow()) {
                    if (z) {
                        this.C = true;
                        startDraining(false);
                        break;
                    }
                    if (this.f) {
                        z = true;
                    } else {
                        readMoreChars();
                    }
                } else if (coderResultFlush.isError()) {
                    coderResultFlush.throwException();
                    return 0;
                }
            }
        }
        if (iDrain > 0) {
            return iDrain;
        }
        return -1;
    }

    public d9d(Reader reader, CharsetEncoder encoder, int bufferSize) {
        this.c = new byte[1];
        this.a = (Reader) bqc.checkNotNull(reader);
        this.b = (CharsetEncoder) bqc.checkNotNull(encoder);
        bqc.checkArgument(bufferSize > 0, "bufferSize must be positive: %s", bufferSize);
        encoder.reset();
        CharBuffer charBufferAllocate = CharBuffer.allocate(bufferSize);
        this.d = charBufferAllocate;
        u58.b(charBufferAllocate);
        this.e = ByteBuffer.allocate(bufferSize);
    }
}
