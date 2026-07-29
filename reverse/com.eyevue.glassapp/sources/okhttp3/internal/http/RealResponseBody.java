package okhttp3.internal.http;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes7.dex */
public final class RealResponseBody extends ResponseBody {
    private final long contentLength;

    @k1b
    private final String contentTypeString;

    @dza
    private final BufferedSource source;

    public RealResponseBody(@k1b String str, long j, @dza BufferedSource bufferedSource) {
        t08.checkNotNullParameter(bufferedSource, "source");
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = bufferedSource;
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.contentLength;
    }

    @Override // okhttp3.ResponseBody
    @k1b
    public MediaType contentType() {
        String str = this.contentTypeString;
        if (str == null) {
            return null;
        }
        return MediaType.Companion.parse(str);
    }

    @Override // okhttp3.ResponseBody
    @dza
    public BufferedSource source() {
        return this.source;
    }
}
