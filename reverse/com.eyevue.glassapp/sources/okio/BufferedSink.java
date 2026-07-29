package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.qz3;
import defpackage.uz3;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public interface BufferedSink extends Sink, WritableByteChannel {
    @qz3(level = uz3.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @bkd(expression = "buffer", imports = {}))
    @dza
    Buffer buffer();

    @dza
    BufferedSink emit() throws IOException;

    @dza
    BufferedSink emitCompleteSegments() throws IOException;

    @Override // okio.Sink, java.io.Flushable
    void flush() throws IOException;

    @dza
    Buffer getBuffer();

    @dza
    OutputStream outputStream();

    @dza
    BufferedSink write(@dza ByteString byteString) throws IOException;

    @dza
    BufferedSink write(@dza ByteString byteString, int i, int i2) throws IOException;

    @dza
    BufferedSink write(@dza Source source, long j) throws IOException;

    @dza
    BufferedSink write(@dza byte[] bArr) throws IOException;

    @dza
    BufferedSink write(@dza byte[] bArr, int i, int i2) throws IOException;

    long writeAll(@dza Source source) throws IOException;

    @dza
    BufferedSink writeByte(int i) throws IOException;

    @dza
    BufferedSink writeDecimalLong(long j) throws IOException;

    @dza
    BufferedSink writeHexadecimalUnsignedLong(long j) throws IOException;

    @dza
    BufferedSink writeInt(int i) throws IOException;

    @dza
    BufferedSink writeIntLe(int i) throws IOException;

    @dza
    BufferedSink writeLong(long j) throws IOException;

    @dza
    BufferedSink writeLongLe(long j) throws IOException;

    @dza
    BufferedSink writeShort(int i) throws IOException;

    @dza
    BufferedSink writeShortLe(int i) throws IOException;

    @dza
    BufferedSink writeString(@dza String str, int i, int i2, @dza Charset charset) throws IOException;

    @dza
    BufferedSink writeString(@dza String str, @dza Charset charset) throws IOException;

    @dza
    BufferedSink writeUtf8(@dza String str) throws IOException;

    @dza
    BufferedSink writeUtf8(@dza String str, int i, int i2) throws IOException;

    @dza
    BufferedSink writeUtf8CodePoint(int i) throws IOException;
}
