package defpackage;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes5.dex */
public class swc extends ResponseBody {
    public static final String d = "swc";
    public ResponseBody a;
    public qwc b;
    public BufferedSource c;

    public class a extends ForwardingSource {
        public long a;
        public int b;

        public a(Source source) {
            super(source);
            this.a = 0L;
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            long j2 = super.read(buffer, j);
            long jContentLength = swc.this.a.contentLength();
            if (j2 == -1) {
                this.a = jContentLength;
            } else {
                this.a += j2;
            }
            int i = (int) ((this.a * 100) / jContentLength);
            if (swc.this.b != null && i != this.b) {
                swc.this.b.onProgress(i);
            }
            if (swc.this.b != null && this.a == jContentLength) {
                swc.this.b = null;
            }
            this.b = i;
            return j2;
        }
    }

    public swc(String str, ResponseBody responseBody) {
        this.a = responseBody;
        this.b = pwc.a.get(str);
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.a.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.a.contentType();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.c == null) {
            this.c = Okio.buffer(new a(this.a.source()));
        }
        return this.c;
    }
}
