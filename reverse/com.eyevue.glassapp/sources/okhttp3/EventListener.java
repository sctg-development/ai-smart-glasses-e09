package okhttp3;

import androidx.core.app.NotificationCompat;
import defpackage.cb8;
import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EventListener {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final EventListener NONE = new EventListener() { // from class: okhttp3.EventListener$Companion$NONE$1
    };

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private Companion() {
        }
    }

    public interface Factory {
        @dza
        EventListener create(@dza Call call);
    }

    public void cacheConditionalHit(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "cachedResponse");
    }

    public void cacheHit(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
    }

    public void cacheMiss(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void callEnd(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void callFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
    }

    public void callStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void canceled(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void connectEnd(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy, @k1b Protocol protocol) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
    }

    public void connectFailed(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy, @k1b Protocol protocol, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
        t08.checkNotNullParameter(iOException, "ioe");
    }

    public void connectStart(@dza Call call, @dza InetSocketAddress inetSocketAddress, @dza Proxy proxy) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        t08.checkNotNullParameter(proxy, "proxy");
    }

    public void connectionAcquired(@dza Call call, @dza Connection connection) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(connection, "connection");
    }

    public void connectionReleased(@dza Call call, @dza Connection connection) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(connection, "connection");
    }

    public void dnsEnd(@dza Call call, @dza String str, @dza List<InetAddress> list) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(str, "domainName");
        t08.checkNotNullParameter(list, "inetAddressList");
    }

    public void dnsStart(@dza Call call, @dza String str) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(str, "domainName");
    }

    public void proxySelectEnd(@dza Call call, @dza HttpUrl httpUrl, @dza List<Proxy> list) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(httpUrl, "url");
        t08.checkNotNullParameter(list, "proxies");
    }

    public void proxySelectStart(@dza Call call, @dza HttpUrl httpUrl) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(httpUrl, "url");
    }

    public void requestBodyEnd(@dza Call call, long j) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void requestBodyStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void requestFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
    }

    public void requestHeadersEnd(@dza Call call, @dza Request request) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(request, "request");
    }

    public void requestHeadersStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseBodyEnd(@dza Call call, long j) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseBodyStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void responseFailed(@dza Call call, @dza IOException iOException) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(iOException, "ioe");
    }

    public void responseHeadersEnd(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
    }

    public void responseHeadersStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void satisfactionFailure(@dza Call call, @dza Response response) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        t08.checkNotNullParameter(response, "response");
    }

    public void secureConnectEnd(@dza Call call, @k1b Handshake handshake) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }

    public void secureConnectStart(@dza Call call) {
        t08.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
    }
}
