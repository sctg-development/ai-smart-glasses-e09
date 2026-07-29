package okhttp3.internal.http;

import defpackage.dza;
import defpackage.k1b;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealConnection;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
public interface ExchangeCodec {

    @dza
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DISCARD_STREAM_TIMEOUT_MILLIS = 100;

        private Companion() {
        }
    }

    void cancel();

    @dza
    Sink createRequestBody(@dza Request request, long j) throws IOException;

    void finishRequest() throws IOException;

    void flushRequest() throws IOException;

    @dza
    RealConnection getConnection();

    @dza
    Source openResponseBodySource(@dza Response response) throws IOException;

    @k1b
    Response.Builder readResponseHeaders(boolean z) throws IOException;

    long reportedContentLength(@dza Response response) throws IOException;

    @dza
    Headers trailers() throws IOException;

    void writeRequestHeaders(@dza Request request) throws IOException;
}
