package defpackage;

import java.io.File;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes6.dex */
public abstract class rwc extends RequestBody {
    public final File a;
    public final String b;
    public final long c;
    public final boolean d;
    public BufferedSink e = null;

    public rwc(File file, String str, long j, boolean z) {
        this.a = file;
        this.b = str;
        this.c = j;
        this.d = z;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return (!this.d || this.c <= 0) ? this.a.length() : this.a.length() - this.c;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        String str = this.b;
        if (str != null) {
            return MediaType.parse(str);
        }
        return null;
    }

    public abstract void onProgress(long j, long j2);

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        if (this.e == null) {
            this.e = bufferedSink.buffer();
        }
        Source source = Okio.source(this.a);
        BufferedSource bufferedSourceBuffer = Okio.buffer(source);
        Buffer buffer = new Buffer();
        long jContentLength = contentLength();
        long j = 0;
        if (this.d && this.c > 0) {
            while (true) {
                long j2 = this.c;
                if (j >= j2) {
                    j = j2;
                    break;
                }
                long j3 = bufferedSourceBuffer.read(buffer, Math.min(8192L, j2 - j));
                if (j3 == -1) {
                    throw new IOException("文件已被修改，无法继续上传");
                }
                j += j3;
                buffer.clear();
            }
        }
        while (true) {
            long j4 = source.read(buffer, 8192L);
            if (j4 == -1) {
                bufferedSink.flush();
                return;
            } else {
                if (Thread.currentThread().isInterrupted()) {
                    source.close();
                    throw new IOException("Upload cancelled");
                }
                bufferedSink.write(buffer, j4);
                j += j4;
                onProgress(j, jContentLength);
            }
        }
    }
}
