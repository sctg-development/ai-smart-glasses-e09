package okhttp3.logging;

import androidx.core.app.NotificationCompat;
import defpackage.dza;
import defpackage.g2;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class LoggingEventListener extends EventListener {

    @dza
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;

    public static class Factory implements EventListener.Factory {

        @dza
        private final HttpLoggingInterceptor.Logger logger;

        /* JADX WARN: Multi-variable type inference failed */
        @gb8
        public Factory() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // okhttp3.EventListener.Factory
        @dza
        public EventListener create(@dza Call call) {
            t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
            return new LoggingEventListener(this.logger, null);
        }

        @gb8
        public Factory(@dza HttpLoggingInterceptor.Logger logger) {
            t08.checkNotNullParameter(logger, "logger");
            this.logger = logger;
        }

        public /* synthetic */ Factory(HttpLoggingInterceptor.Logger logger, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? HttpLoggingInterceptor.Logger.DEFAULT : logger);
        }
    }

    public /* synthetic */ LoggingEventListener(HttpLoggingInterceptor.Logger logger, oo3 oo3Var) {
        this(logger);
    }

    private final void logWithTime(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        this.logger.log(g2.k + millis + " ms] " + str);
    }

    @Override // okhttp3.EventListener
    public void cacheConditionalHit(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "cachedResponse");
        logWithTime(t08.stringPlus("cacheConditionalHit: ", response));
    }

    @Override // okhttp3.EventListener
    public void cacheHit(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
        logWithTime(t08.stringPlus("cacheHit: ", response));
    }

    @Override // okhttp3.EventListener
    public void cacheMiss(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("cacheMiss");
    }

    @Override // okhttp3.EventListener
    public void callEnd(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("callEnd");
    }

    @Override // okhttp3.EventListener
    public void callFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
        logWithTime(t08.stringPlus("callFailed: ", iOException));
    }

    @Override // okhttp3.EventListener
    public void callStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        this.startNs = System.nanoTime();
        logWithTime(t08.stringPlus("callStart: ", call.request()));
    }

    @Override // okhttp3.EventListener
    public void canceled(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("canceled");
    }

    @Override // okhttp3.EventListener
    public void connectEnd(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy, @k1b Protocol protocol) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
        logWithTime(t08.stringPlus("connectEnd: ", protocol));
    }

    @Override // okhttp3.EventListener
    public void connectFailed(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy, @k1b Protocol protocol, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
        t08.checkNotNullParameter(iOException, "ioe");
        logWithTime("connectFailed: " + protocol + ' ' + iOException);
    }

    @Override // okhttp3.EventListener
    public void connectStart(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
        logWithTime("connectStart: " + inetSocketAddress + ' ' + proxy);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(@dza Call call, @dza Connection connection) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(connection, "connection");
        logWithTime(t08.stringPlus("connectionAcquired: ", connection));
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(@dza Call call, @dza Connection connection) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(connection, "connection");
        logWithTime("connectionReleased");
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(@dza Call call, @dza String str, @dza List<? extends InetAddress> list) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(str, "domainName");
        t08.checkNotNullParameter(list, "inetAddressList");
        logWithTime(t08.stringPlus("dnsEnd: ", list));
    }

    @Override // okhttp3.EventListener
    public void dnsStart(@dza Call call, @dza String str) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(str, "domainName");
        logWithTime(t08.stringPlus("dnsStart: ", str));
    }

    @Override // okhttp3.EventListener
    public void proxySelectEnd(@dza Call call, @dza HttpUrl httpUrl, @dza List<? extends Proxy> list) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(httpUrl, "url");
        t08.checkNotNullParameter(list, "proxies");
        logWithTime(t08.stringPlus("proxySelectEnd: ", list));
    }

    @Override // okhttp3.EventListener
    public void proxySelectStart(@dza Call call, @dza HttpUrl httpUrl) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(httpUrl, "url");
        logWithTime(t08.stringPlus("proxySelectStart: ", httpUrl));
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@dza Call call, long j) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(t08.stringPlus("requestBodyEnd: byteCount=", Long.valueOf(j)));
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("requestBodyStart");
    }

    @Override // okhttp3.EventListener
    public void requestFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
        logWithTime(t08.stringPlus("requestFailed: ", iOException));
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@dza Call call, @dza Request request) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(request, "request");
        logWithTime("requestHeadersEnd");
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("requestHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@dza Call call, long j) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(t08.stringPlus("responseBodyEnd: byteCount=", Long.valueOf(j)));
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("responseBodyStart");
    }

    @Override // okhttp3.EventListener
    public void responseFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
        logWithTime(t08.stringPlus("responseFailed: ", iOException));
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
        logWithTime(t08.stringPlus("responseHeadersEnd: ", response));
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("responseHeadersStart");
    }

    @Override // okhttp3.EventListener
    public void satisfactionFailure(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
        logWithTime(t08.stringPlus("satisfactionFailure: ", response));
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(@dza Call call, @k1b Handshake handshake) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime(t08.stringPlus("secureConnectEnd: ", handshake));
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        logWithTime("secureConnectStart");
    }

    private LoggingEventListener(HttpLoggingInterceptor.Logger logger) {
        this.logger = logger;
    }
}
