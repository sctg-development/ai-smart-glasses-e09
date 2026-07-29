package defpackage;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: classes6.dex */
public class d23 extends RequestBody {
    public RequestBody a;
    public b b;
    public a c;

    public final class a extends ForwardingSink {
        public long a;

        public a(Sink sink) {
            super(sink);
            this.a = 0L;
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            super.write(buffer, j);
            long j2 = this.a + j;
            this.a = j2;
            d23 d23Var = d23.this;
            d23Var.b.onRequestProgress(j2, d23Var.contentLength());
        }
    }

    public interface b {
        void onRequestProgress(long j, long j2);
    }

    public d23(RequestBody requestBody, b bVar) {
        this.a = requestBody;
        this.b = bVar;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        try {
            return this.a.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.a.contentType();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        a aVar = new a(bufferedSink);
        this.c = aVar;
        BufferedSink bufferedSinkBuffer = Okio.buffer(aVar);
        this.a.writeTo(bufferedSinkBuffer);
        bufferedSinkBuffer.flush();
    }
}
