package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.k1b;
import defpackage.qz3;
import defpackage.uz3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
public interface BufferedSource extends Source, ReadableByteChannel {
    @qz3(level = uz3.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @bkd(expression = "buffer", imports = {}))
    @dza
    Buffer buffer();

    boolean exhausted() throws IOException;

    @dza
    Buffer getBuffer();

    long indexOf(byte b) throws IOException;

    long indexOf(byte b, long j) throws IOException;

    long indexOf(byte b, long j, long j2) throws IOException;

    long indexOf(@dza ByteString byteString) throws IOException;

    long indexOf(@dza ByteString byteString, long j) throws IOException;

    long indexOfElement(@dza ByteString byteString) throws IOException;

    long indexOfElement(@dza ByteString byteString, long j) throws IOException;

    @dza
    InputStream inputStream();

    @dza
    BufferedSource peek();

    boolean rangeEquals(long j, @dza ByteString byteString) throws IOException;

    boolean rangeEquals(long j, @dza ByteString byteString, int i, int i2) throws IOException;

    int read(@dza byte[] bArr) throws IOException;

    int read(@dza byte[] bArr, int i, int i2) throws IOException;

    long readAll(@dza Sink sink) throws IOException;

    byte readByte() throws IOException;

    @dza
    byte[] readByteArray() throws IOException;

    @dza
    byte[] readByteArray(long j) throws IOException;

    @dza
    ByteString readByteString() throws IOException;

    @dza
    ByteString readByteString(long j) throws IOException;

    long readDecimalLong() throws IOException;

    void readFully(@dza Buffer buffer, long j) throws IOException;

    void readFully(@dza byte[] bArr) throws IOException;

    long readHexadecimalUnsignedLong() throws IOException;

    int readInt() throws IOException;

    int readIntLe() throws IOException;

    long readLong() throws IOException;

    long readLongLe() throws IOException;

    short readShort() throws IOException;

    short readShortLe() throws IOException;

    @dza
    String readString(long j, @dza Charset charset) throws IOException;

    @dza
    String readString(@dza Charset charset) throws IOException;

    @dza
    String readUtf8() throws IOException;

    @dza
    String readUtf8(long j) throws IOException;

    int readUtf8CodePoint() throws IOException;

    @k1b
    String readUtf8Line() throws IOException;

    @dza
    String readUtf8LineStrict() throws IOException;

    @dza
    String readUtf8LineStrict(long j) throws IOException;

    boolean request(long j) throws IOException;

    void require(long j) throws IOException;

    int select(@dza Options options) throws IOException;

    void skip(long j) throws IOException;
}
