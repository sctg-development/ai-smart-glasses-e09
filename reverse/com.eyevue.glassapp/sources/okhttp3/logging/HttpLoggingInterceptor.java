package okhttp3.logging;

import com.blankj.utilcode.util.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.ax4;
import defpackage.bkd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g32;
import defpackage.gb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.vne;
import defpackage.y82;
import defpackage.yjf;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    @dza
    private volatile Set<String> headersToRedact;

    @dza
    private volatile Level level;

    @dza
    private final Logger logger;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface Logger {

        @dza
        public static final Companion Companion = Companion.$$INSTANCE;

        @dza
        @cb8
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public static final class DefaultLogger implements Logger {
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public void log(@dza String str) {
                    t08.checkNotNullParameter(str, ax4.h);
                    Platform.log$default(Platform.Companion.get(), str, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }

        void log(@dza String str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public HttpLoggingInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || ulf.equals(str, "identity", true) || ulf.equals(str, "gzip", true)) ? false : true;
    }

    private final void logHeader(Headers headers, int i) {
        String strValue = this.headersToRedact.contains(headers.name(i)) ? "██" : headers.value(i);
        this.logger.log(headers.name(i) + ": " + strValue);
    }

    @fb8(name = "-deprecated_level")
    @qz3(level = uz3.ERROR, message = "moved to var", replaceWith = @bkd(expression = FirebaseAnalytics.d.t, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_level, reason: not valid java name */
    public final Level m3747deprecated_level() {
        return this.level;
    }

    @dza
    public final Level getLevel() {
        return this.level;
    }

    @Override // okhttp3.Interceptor
    @dza
    public Response intercept(@dza Interceptor.Chain chain) throws Exception {
        char c;
        String string;
        Charset charset;
        Long lValueOf;
        t08.checkNotNullParameter(chain, "chain");
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        boolean z = level == Level.BODY;
        boolean z2 = z || level == Level.HEADERS;
        RequestBody requestBodyBody = request.body();
        Connection connection = chain.connection();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(request.method());
        sb.append(' ');
        sb.append(request.url());
        sb.append(connection != null ? t08.stringPlus(f.z, connection.protocol()) : "");
        String string2 = sb.toString();
        if (!z2 && requestBodyBody != null) {
            string2 = string2 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        this.logger.log(string2);
        if (z2) {
            Headers headers = request.headers();
            if (requestBodyBody != null) {
                MediaType mediaTypeContentType = requestBodyBody.contentType();
                if (mediaTypeContentType != null && headers.get("Content-Type") == null) {
                    this.logger.log(t08.stringPlus("Content-Type: ", mediaTypeContentType));
                }
                if (requestBodyBody.contentLength() != -1 && headers.get("Content-Length") == null) {
                    this.logger.log(t08.stringPlus("Content-Length: ", Long.valueOf(requestBodyBody.contentLength())));
                }
            }
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                logHeader(headers, i);
            }
            if (!z || requestBodyBody == null) {
                this.logger.log(t08.stringPlus("--> END ", request.method()));
            } else if (bodyHasUnknownEncoding(request.headers())) {
                this.logger.log("--> END " + request.method() + " (encoded body omitted)");
            } else if (requestBodyBody.isDuplex()) {
                this.logger.log("--> END " + request.method() + " (duplex request body omitted)");
            } else if (requestBodyBody.isOneShot()) {
                this.logger.log("--> END " + request.method() + " (one-shot body omitted)");
            } else {
                Buffer buffer = new Buffer();
                requestBodyBody.writeTo(buffer);
                MediaType mediaTypeContentType2 = requestBodyBody.contentType();
                Charset charset2 = mediaTypeContentType2 == null ? null : mediaTypeContentType2.charset(StandardCharsets.UTF_8);
                if (charset2 == null) {
                    charset2 = StandardCharsets.UTF_8;
                    t08.checkNotNullExpressionValue(charset2, "UTF_8");
                }
                this.logger.log("");
                if (Utf8Kt.isProbablyUtf8(buffer)) {
                    this.logger.log(buffer.readString(charset2));
                    this.logger.log("--> END " + request.method() + " (" + requestBodyBody.contentLength() + "-byte body)");
                } else {
                    this.logger.log("--> END " + request.method() + " (binary " + requestBodyBody.contentLength() + "-byte body omitted)");
                }
            }
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            t08.checkNotNull(responseBodyBody);
            long jContentLength = responseBodyBody.contentLength();
            String str = jContentLength != -1 ? jContentLength + "-byte" : "unknown-length";
            Logger logger = this.logger;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<-- ");
            sb2.append(responseProceed.code());
            if (responseProceed.message().length() == 0) {
                string = "";
                c = ' ';
            } else {
                String strMessage = responseProceed.message();
                StringBuilder sb3 = new StringBuilder();
                c = ' ';
                sb3.append(' ');
                sb3.append(strMessage);
                string = sb3.toString();
            }
            sb2.append(string);
            sb2.append(c);
            sb2.append(responseProceed.request().url());
            sb2.append(" (");
            sb2.append(millis);
            sb2.append("ms");
            sb2.append(z2 ? "" : ", " + str + " body");
            sb2.append(')');
            logger.log(sb2.toString());
            if (z2) {
                Headers headers2 = responseProceed.headers();
                int size2 = headers2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    logHeader(headers2, i2);
                }
                if (!z || !HttpHeaders.promisesBody(responseProceed)) {
                    this.logger.log("<-- END HTTP");
                } else if (bodyHasUnknownEncoding(responseProceed.headers())) {
                    this.logger.log("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource bufferedSourceSource = responseBodyBody.source();
                    bufferedSourceSource.request(Long.MAX_VALUE);
                    Buffer buffer2 = bufferedSourceSource.getBuffer();
                    if (ulf.equals("gzip", headers2.get("Content-Encoding"), true)) {
                        lValueOf = Long.valueOf(buffer2.size());
                        GzipSource gzipSource = new GzipSource(buffer2.clone());
                        try {
                            buffer2 = new Buffer();
                            buffer2.writeAll(gzipSource);
                            charset = null;
                            g32.closeFinally(gzipSource, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                g32.closeFinally(gzipSource, th);
                                throw th2;
                            }
                        }
                    } else {
                        charset = null;
                        lValueOf = null;
                    }
                    MediaType mediaTypeContentType3 = responseBodyBody.contentType();
                    Charset charset3 = mediaTypeContentType3 == null ? charset : mediaTypeContentType3.charset(StandardCharsets.UTF_8);
                    if (charset3 == null) {
                        charset3 = StandardCharsets.UTF_8;
                        t08.checkNotNullExpressionValue(charset3, "UTF_8");
                    }
                    if (!Utf8Kt.isProbablyUtf8(buffer2)) {
                        this.logger.log("");
                        this.logger.log("<-- END HTTP (binary " + buffer2.size() + "-byte body omitted)");
                        return responseProceed;
                    }
                    if (jContentLength != 0) {
                        this.logger.log("");
                        this.logger.log(buffer2.clone().readString(charset3));
                    }
                    if (lValueOf != null) {
                        this.logger.log("<-- END HTTP (" + buffer2.size() + "-byte, " + lValueOf + "-gzipped-byte body)");
                    } else {
                        this.logger.log("<-- END HTTP (" + buffer2.size() + "-byte body)");
                    }
                }
            }
            return responseProceed;
        } catch (Exception e) {
            this.logger.log(t08.stringPlus("<-- HTTP FAILED: ", e));
            throw e;
        }
    }

    @fb8(name = FirebaseAnalytics.d.t)
    public final void level(@dza Level level) {
        t08.checkNotNullParameter(level, "<set-?>");
        this.level = level;
    }

    public final void redactHeader(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        TreeSet treeSet = new TreeSet(ulf.getCASE_INSENSITIVE_ORDER(yjf.a));
        y82.addAll(treeSet, this.headersToRedact);
        treeSet.add(str);
        this.headersToRedact = treeSet;
    }

    @dza
    public final HttpLoggingInterceptor setLevel(@dza Level level) {
        t08.checkNotNullParameter(level, FirebaseAnalytics.d.t);
        level(level);
        return this;
    }

    @gb8
    public HttpLoggingInterceptor(@dza Logger logger) {
        t08.checkNotNullParameter(logger, "logger");
        this.logger = logger;
        this.headersToRedact = vne.emptySet();
        this.level = Level.NONE;
    }

    public /* synthetic */ HttpLoggingInterceptor(Logger logger, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? Logger.DEFAULT : logger);
    }
}
