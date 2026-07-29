package okhttp3;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.bkd;
import defpackage.cf7;
import defpackage.d92;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.ia4;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p02;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import defpackage.y82;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes7.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {

    @dza
    private final Authenticator authenticator;

    @k1b
    private final Cache cache;
    private final int callTimeoutMillis;

    @k1b
    private final CertificateChainCleaner certificateChainCleaner;

    @dza
    private final CertificatePinner certificatePinner;
    private final int connectTimeoutMillis;

    @dza
    private final ConnectionPool connectionPool;

    @dza
    private final List<ConnectionSpec> connectionSpecs;

    @dza
    private final CookieJar cookieJar;

    @dza
    private final Dispatcher dispatcher;

    @dza
    private final Dns dns;

    @dza
    private final EventListener.Factory eventListenerFactory;
    private final boolean followRedirects;
    private final boolean followSslRedirects;

    @dza
    private final HostnameVerifier hostnameVerifier;

    @dza
    private final List<Interceptor> interceptors;
    private final long minWebSocketMessageToCompress;

    @dza
    private final List<Interceptor> networkInterceptors;
    private final int pingIntervalMillis;

    @dza
    private final List<Protocol> protocols;

    @k1b
    private final Proxy proxy;

    @dza
    private final Authenticator proxyAuthenticator;

    @dza
    private final ProxySelector proxySelector;
    private final int readTimeoutMillis;
    private final boolean retryOnConnectionFailure;

    @dza
    private final RouteDatabase routeDatabase;

    @dza
    private final SocketFactory socketFactory;

    @k1b
    private final SSLSocketFactory sslSocketFactoryOrNull;
    private final int writeTimeoutMillis;

    @k1b
    private final X509TrustManager x509TrustManager;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final List<Protocol> DEFAULT_PROTOCOLS = Util.immutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1);

    @dza
    private static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS = Util.immutableListOf(ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT);

    public static final class Builder {

        @dza
        private Authenticator authenticator;

        @k1b
        private Cache cache;
        private int callTimeout;

        @k1b
        private CertificateChainCleaner certificateChainCleaner;

        @dza
        private CertificatePinner certificatePinner;
        private int connectTimeout;

        @dza
        private ConnectionPool connectionPool;

        @dza
        private List<ConnectionSpec> connectionSpecs;

        @dza
        private CookieJar cookieJar;

        @dza
        private Dispatcher dispatcher;

        @dza
        private Dns dns;

        @dza
        private EventListener.Factory eventListenerFactory;
        private boolean followRedirects;
        private boolean followSslRedirects;

        @dza
        private HostnameVerifier hostnameVerifier;

        @dza
        private final List<Interceptor> interceptors;
        private long minWebSocketMessageToCompress;

        @dza
        private final List<Interceptor> networkInterceptors;
        private int pingInterval;

        @dza
        private List<? extends Protocol> protocols;

        @k1b
        private Proxy proxy;

        @dza
        private Authenticator proxyAuthenticator;

        @k1b
        private ProxySelector proxySelector;
        private int readTimeout;
        private boolean retryOnConnectionFailure;

        @k1b
        private RouteDatabase routeDatabase;

        @dza
        private SocketFactory socketFactory;

        @k1b
        private SSLSocketFactory sslSocketFactoryOrNull;
        private int writeTimeout;

        @k1b
        private X509TrustManager x509TrustManagerOrNull;

        public Builder() {
            this.dispatcher = new Dispatcher();
            this.connectionPool = new ConnectionPool();
            this.interceptors = new ArrayList();
            this.networkInterceptors = new ArrayList();
            this.eventListenerFactory = Util.asFactory(EventListener.NONE);
            this.retryOnConnectionFailure = true;
            Authenticator authenticator = Authenticator.NONE;
            this.authenticator = authenticator;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = CookieJar.NO_COOKIES;
            this.dns = Dns.SYSTEM;
            this.proxyAuthenticator = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            t08.checkNotNullExpressionValue(socketFactory, "getDefault()");
            this.socketFactory = socketFactory;
            Companion companion = OkHttpClient.Companion;
            this.connectionSpecs = companion.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.protocols = companion.getDEFAULT_PROTOCOLS$okhttp();
            this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
            this.certificatePinner = CertificatePinner.DEFAULT;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = 1024L;
        }

        @fb8(name = "-addInterceptor")
        @dza
        /* JADX INFO: renamed from: -addInterceptor, reason: not valid java name */
        public final Builder m3721addInterceptor(@dza final gm6<? super Interceptor.Chain, Response> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "block");
            return addInterceptor(new Interceptor() { // from class: okhttp3.OkHttpClient$Builder$addInterceptor$2
                @Override // okhttp3.Interceptor
                @dza
                public final Response intercept(@dza Interceptor.Chain chain) {
                    t08.checkNotNullParameter(chain, "chain");
                    return gm6Var.invoke(chain);
                }
            });
        }

        @fb8(name = "-addNetworkInterceptor")
        @dza
        /* JADX INFO: renamed from: -addNetworkInterceptor, reason: not valid java name */
        public final Builder m3722addNetworkInterceptor(@dza final gm6<? super Interceptor.Chain, Response> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "block");
            return addNetworkInterceptor(new Interceptor() { // from class: okhttp3.OkHttpClient$Builder$addNetworkInterceptor$2
                @Override // okhttp3.Interceptor
                @dza
                public final Response intercept(@dza Interceptor.Chain chain) {
                    t08.checkNotNullParameter(chain, "chain");
                    return gm6Var.invoke(chain);
                }
            });
        }

        @dza
        public final Builder addInterceptor(@dza Interceptor interceptor) {
            t08.checkNotNullParameter(interceptor, "interceptor");
            getInterceptors$okhttp().add(interceptor);
            return this;
        }

        @dza
        public final Builder addNetworkInterceptor(@dza Interceptor interceptor) {
            t08.checkNotNullParameter(interceptor, "interceptor");
            getNetworkInterceptors$okhttp().add(interceptor);
            return this;
        }

        @dza
        public final Builder authenticator(@dza Authenticator authenticator) {
            t08.checkNotNullParameter(authenticator, "authenticator");
            setAuthenticator$okhttp(authenticator);
            return this;
        }

        @dza
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }

        @dza
        public final Builder cache(@k1b Cache cache) {
            setCache$okhttp(cache);
            return this;
        }

        @dza
        public final Builder callTimeout(long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "unit");
            setCallTimeout$okhttp(Util.checkDuration(p02.g.b, j, timeUnit));
            return this;
        }

        @dza
        public final Builder certificatePinner(@dza CertificatePinner certificatePinner) {
            t08.checkNotNullParameter(certificatePinner, "certificatePinner");
            if (!t08.areEqual(certificatePinner, getCertificatePinner$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setCertificatePinner$okhttp(certificatePinner);
            return this;
        }

        @dza
        public final Builder connectTimeout(long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "unit");
            setConnectTimeout$okhttp(Util.checkDuration(p02.g.b, j, timeUnit));
            return this;
        }

        @dza
        public final Builder connectionPool(@dza ConnectionPool connectionPool) {
            t08.checkNotNullParameter(connectionPool, "connectionPool");
            setConnectionPool$okhttp(connectionPool);
            return this;
        }

        @dza
        public final Builder connectionSpecs(@dza List<ConnectionSpec> list) {
            t08.checkNotNullParameter(list, "connectionSpecs");
            if (!t08.areEqual(list, getConnectionSpecs$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setConnectionSpecs$okhttp(Util.toImmutableList(list));
            return this;
        }

        @dza
        public final Builder cookieJar(@dza CookieJar cookieJar) {
            t08.checkNotNullParameter(cookieJar, "cookieJar");
            setCookieJar$okhttp(cookieJar);
            return this;
        }

        @dza
        public final Builder dispatcher(@dza Dispatcher dispatcher) {
            t08.checkNotNullParameter(dispatcher, "dispatcher");
            setDispatcher$okhttp(dispatcher);
            return this;
        }

        @dza
        public final Builder dns(@dza Dns dns) {
            t08.checkNotNullParameter(dns, ia4.a);
            if (!t08.areEqual(dns, getDns$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setDns$okhttp(dns);
            return this;
        }

        @dza
        public final Builder eventListener(@dza EventListener eventListener) {
            t08.checkNotNullParameter(eventListener, "eventListener");
            setEventListenerFactory$okhttp(Util.asFactory(eventListener));
            return this;
        }

        @dza
        public final Builder eventListenerFactory(@dza EventListener.Factory factory) {
            t08.checkNotNullParameter(factory, "eventListenerFactory");
            setEventListenerFactory$okhttp(factory);
            return this;
        }

        @dza
        public final Builder followRedirects(boolean z) {
            setFollowRedirects$okhttp(z);
            return this;
        }

        @dza
        public final Builder followSslRedirects(boolean z) {
            setFollowSslRedirects$okhttp(z);
            return this;
        }

        @dza
        public final Authenticator getAuthenticator$okhttp() {
            return this.authenticator;
        }

        @k1b
        public final Cache getCache$okhttp() {
            return this.cache;
        }

        public final int getCallTimeout$okhttp() {
            return this.callTimeout;
        }

        @k1b
        public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
            return this.certificateChainCleaner;
        }

        @dza
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.certificatePinner;
        }

        public final int getConnectTimeout$okhttp() {
            return this.connectTimeout;
        }

        @dza
        public final ConnectionPool getConnectionPool$okhttp() {
            return this.connectionPool;
        }

        @dza
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.connectionSpecs;
        }

        @dza
        public final CookieJar getCookieJar$okhttp() {
            return this.cookieJar;
        }

        @dza
        public final Dispatcher getDispatcher$okhttp() {
            return this.dispatcher;
        }

        @dza
        public final Dns getDns$okhttp() {
            return this.dns;
        }

        @dza
        public final EventListener.Factory getEventListenerFactory$okhttp() {
            return this.eventListenerFactory;
        }

        public final boolean getFollowRedirects$okhttp() {
            return this.followRedirects;
        }

        public final boolean getFollowSslRedirects$okhttp() {
            return this.followSslRedirects;
        }

        @dza
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.hostnameVerifier;
        }

        @dza
        public final List<Interceptor> getInterceptors$okhttp() {
            return this.interceptors;
        }

        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.minWebSocketMessageToCompress;
        }

        @dza
        public final List<Interceptor> getNetworkInterceptors$okhttp() {
            return this.networkInterceptors;
        }

        public final int getPingInterval$okhttp() {
            return this.pingInterval;
        }

        @dza
        public final List<Protocol> getProtocols$okhttp() {
            return this.protocols;
        }

        @k1b
        public final Proxy getProxy$okhttp() {
            return this.proxy;
        }

        @dza
        public final Authenticator getProxyAuthenticator$okhttp() {
            return this.proxyAuthenticator;
        }

        @k1b
        public final ProxySelector getProxySelector$okhttp() {
            return this.proxySelector;
        }

        public final int getReadTimeout$okhttp() {
            return this.readTimeout;
        }

        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.retryOnConnectionFailure;
        }

        @k1b
        public final RouteDatabase getRouteDatabase$okhttp() {
            return this.routeDatabase;
        }

        @dza
        public final SocketFactory getSocketFactory$okhttp() {
            return this.socketFactory;
        }

        @k1b
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.sslSocketFactoryOrNull;
        }

        public final int getWriteTimeout$okhttp() {
            return this.writeTimeout;
        }

        @k1b
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.x509TrustManagerOrNull;
        }

        @dza
        public final Builder hostnameVerifier(@dza HostnameVerifier hostnameVerifier) {
            t08.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            if (!t08.areEqual(hostnameVerifier, getHostnameVerifier$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setHostnameVerifier$okhttp(hostnameVerifier);
            return this;
        }

        @dza
        public final List<Interceptor> interceptors() {
            return this.interceptors;
        }

        @dza
        public final Builder minWebSocketMessageToCompress(long j) {
            if (j < 0) {
                throw new IllegalArgumentException(t08.stringPlus("minWebSocketMessageToCompress must be positive: ", Long.valueOf(j)).toString());
            }
            setMinWebSocketMessageToCompress$okhttp(j);
            return this;
        }

        @dza
        public final List<Interceptor> networkInterceptors() {
            return this.networkInterceptors;
        }

        @dza
        public final Builder pingInterval(long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "unit");
            setPingInterval$okhttp(Util.checkDuration("interval", j, timeUnit));
            return this;
        }

        @dza
        public final Builder protocols(@dza List<? extends Protocol> list) {
            t08.checkNotNullParameter(list, "protocols");
            List mutableList = d92.toMutableList((Collection) list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!mutableList.contains(protocol) && !mutableList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(t08.stringPlus("protocols must contain h2_prior_knowledge or http/1.1: ", mutableList).toString());
            }
            if (mutableList.contains(protocol) && mutableList.size() > 1) {
                throw new IllegalArgumentException(t08.stringPlus("protocols containing h2_prior_knowledge cannot use other protocols: ", mutableList).toString());
            }
            if (mutableList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException(t08.stringPlus("protocols must not contain http/1.0: ", mutableList).toString());
            }
            if (mutableList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            mutableList.remove(Protocol.SPDY_3);
            if (!t08.areEqual(mutableList, getProtocols$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            List<? extends Protocol> listUnmodifiableList = Collections.unmodifiableList(mutableList);
            t08.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            setProtocols$okhttp(listUnmodifiableList);
            return this;
        }

        @dza
        public final Builder proxy(@k1b Proxy proxy) {
            if (!t08.areEqual(proxy, getProxy$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxy$okhttp(proxy);
            return this;
        }

        @dza
        public final Builder proxyAuthenticator(@dza Authenticator authenticator) {
            t08.checkNotNullParameter(authenticator, "proxyAuthenticator");
            if (!t08.areEqual(authenticator, getProxyAuthenticator$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxyAuthenticator$okhttp(authenticator);
            return this;
        }

        @dza
        public final Builder proxySelector(@dza ProxySelector proxySelector) {
            t08.checkNotNullParameter(proxySelector, "proxySelector");
            if (!t08.areEqual(proxySelector, getProxySelector$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setProxySelector$okhttp(proxySelector);
            return this;
        }

        @dza
        public final Builder readTimeout(long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "unit");
            setReadTimeout$okhttp(Util.checkDuration(p02.g.b, j, timeUnit));
            return this;
        }

        @dza
        public final Builder retryOnConnectionFailure(boolean z) {
            setRetryOnConnectionFailure$okhttp(z);
            return this;
        }

        public final void setAuthenticator$okhttp(@dza Authenticator authenticator) {
            t08.checkNotNullParameter(authenticator, "<set-?>");
            this.authenticator = authenticator;
        }

        public final void setCache$okhttp(@k1b Cache cache) {
            this.cache = cache;
        }

        public final void setCallTimeout$okhttp(int i) {
            this.callTimeout = i;
        }

        public final void setCertificateChainCleaner$okhttp(@k1b CertificateChainCleaner certificateChainCleaner) {
            this.certificateChainCleaner = certificateChainCleaner;
        }

        public final void setCertificatePinner$okhttp(@dza CertificatePinner certificatePinner) {
            t08.checkNotNullParameter(certificatePinner, "<set-?>");
            this.certificatePinner = certificatePinner;
        }

        public final void setConnectTimeout$okhttp(int i) {
            this.connectTimeout = i;
        }

        public final void setConnectionPool$okhttp(@dza ConnectionPool connectionPool) {
            t08.checkNotNullParameter(connectionPool, "<set-?>");
            this.connectionPool = connectionPool;
        }

        public final void setConnectionSpecs$okhttp(@dza List<ConnectionSpec> list) {
            t08.checkNotNullParameter(list, "<set-?>");
            this.connectionSpecs = list;
        }

        public final void setCookieJar$okhttp(@dza CookieJar cookieJar) {
            t08.checkNotNullParameter(cookieJar, "<set-?>");
            this.cookieJar = cookieJar;
        }

        public final void setDispatcher$okhttp(@dza Dispatcher dispatcher) {
            t08.checkNotNullParameter(dispatcher, "<set-?>");
            this.dispatcher = dispatcher;
        }

        public final void setDns$okhttp(@dza Dns dns) {
            t08.checkNotNullParameter(dns, "<set-?>");
            this.dns = dns;
        }

        public final void setEventListenerFactory$okhttp(@dza EventListener.Factory factory) {
            t08.checkNotNullParameter(factory, "<set-?>");
            this.eventListenerFactory = factory;
        }

        public final void setFollowRedirects$okhttp(boolean z) {
            this.followRedirects = z;
        }

        public final void setFollowSslRedirects$okhttp(boolean z) {
            this.followSslRedirects = z;
        }

        public final void setHostnameVerifier$okhttp(@dza HostnameVerifier hostnameVerifier) {
            t08.checkNotNullParameter(hostnameVerifier, "<set-?>");
            this.hostnameVerifier = hostnameVerifier;
        }

        public final void setMinWebSocketMessageToCompress$okhttp(long j) {
            this.minWebSocketMessageToCompress = j;
        }

        public final void setPingInterval$okhttp(int i) {
            this.pingInterval = i;
        }

        public final void setProtocols$okhttp(@dza List<? extends Protocol> list) {
            t08.checkNotNullParameter(list, "<set-?>");
            this.protocols = list;
        }

        public final void setProxy$okhttp(@k1b Proxy proxy) {
            this.proxy = proxy;
        }

        public final void setProxyAuthenticator$okhttp(@dza Authenticator authenticator) {
            t08.checkNotNullParameter(authenticator, "<set-?>");
            this.proxyAuthenticator = authenticator;
        }

        public final void setProxySelector$okhttp(@k1b ProxySelector proxySelector) {
            this.proxySelector = proxySelector;
        }

        public final void setReadTimeout$okhttp(int i) {
            this.readTimeout = i;
        }

        public final void setRetryOnConnectionFailure$okhttp(boolean z) {
            this.retryOnConnectionFailure = z;
        }

        public final void setRouteDatabase$okhttp(@k1b RouteDatabase routeDatabase) {
            this.routeDatabase = routeDatabase;
        }

        public final void setSocketFactory$okhttp(@dza SocketFactory socketFactory) {
            t08.checkNotNullParameter(socketFactory, "<set-?>");
            this.socketFactory = socketFactory;
        }

        public final void setSslSocketFactoryOrNull$okhttp(@k1b SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactoryOrNull = sSLSocketFactory;
        }

        public final void setWriteTimeout$okhttp(int i) {
            this.writeTimeout = i;
        }

        public final void setX509TrustManagerOrNull$okhttp(@k1b X509TrustManager x509TrustManager) {
            this.x509TrustManagerOrNull = x509TrustManager;
        }

        @dza
        public final Builder socketFactory(@dza SocketFactory socketFactory) {
            t08.checkNotNullParameter(socketFactory, "socketFactory");
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            if (!t08.areEqual(socketFactory, getSocketFactory$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSocketFactory$okhttp(socketFactory);
            return this;
        }

        @qz3(level = uz3.ERROR, message = "Use the sslSocketFactory overload that accepts a X509TrustManager.")
        @dza
        public final Builder sslSocketFactory(@dza SSLSocketFactory sSLSocketFactory) {
            t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
            if (!t08.areEqual(sSLSocketFactory, getSslSocketFactoryOrNull$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSslSocketFactoryOrNull$okhttp(sSLSocketFactory);
            Platform.Companion companion = Platform.Companion;
            X509TrustManager x509TrustManagerTrustManager = companion.get().trustManager(sSLSocketFactory);
            if (x509TrustManagerTrustManager != null) {
                setX509TrustManagerOrNull$okhttp(x509TrustManagerTrustManager);
                Platform platform = companion.get();
                X509TrustManager x509TrustManagerOrNull$okhttp = getX509TrustManagerOrNull$okhttp();
                t08.checkNotNull(x509TrustManagerOrNull$okhttp);
                setCertificateChainCleaner$okhttp(platform.buildCertificateChainCleaner(x509TrustManagerOrNull$okhttp));
                return this;
            }
            throw new IllegalStateException("Unable to extract the trust manager on " + companion.get() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
        }

        @dza
        public final Builder writeTimeout(long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "unit");
            setWriteTimeout$okhttp(Util.checkDuration(p02.g.b, j, timeUnit));
            return this;
        }

        @cf7
        @dza
        public final Builder callTimeout(@dza Duration duration) {
            t08.checkNotNullParameter(duration, "duration");
            callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @cf7
        @dza
        public final Builder connectTimeout(@dza Duration duration) {
            t08.checkNotNullParameter(duration, "duration");
            connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @cf7
        @dza
        public final Builder pingInterval(@dza Duration duration) {
            t08.checkNotNullParameter(duration, "duration");
            pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @cf7
        @dza
        public final Builder readTimeout(@dza Duration duration) {
            t08.checkNotNullParameter(duration, "duration");
            readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @cf7
        @dza
        public final Builder writeTimeout(@dza Duration duration) {
            t08.checkNotNullParameter(duration, "duration");
            writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @dza
        public final Builder sslSocketFactory(@dza SSLSocketFactory sSLSocketFactory, @dza X509TrustManager x509TrustManager) {
            t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
            t08.checkNotNullParameter(x509TrustManager, "trustManager");
            if (!t08.areEqual(sSLSocketFactory, getSslSocketFactoryOrNull$okhttp()) || !t08.areEqual(x509TrustManager, getX509TrustManagerOrNull$okhttp())) {
                setRouteDatabase$okhttp(null);
            }
            setSslSocketFactoryOrNull$okhttp(sSLSocketFactory);
            setCertificateChainCleaner$okhttp(CertificateChainCleaner.Companion.get(x509TrustManager));
            setX509TrustManagerOrNull$okhttp(x509TrustManager);
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@dza OkHttpClient okHttpClient) {
            this();
            t08.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.dispatcher = okHttpClient.dispatcher();
            this.connectionPool = okHttpClient.connectionPool();
            y82.addAll(this.interceptors, okHttpClient.interceptors());
            y82.addAll(this.networkInterceptors, okHttpClient.networkInterceptors());
            this.eventListenerFactory = okHttpClient.eventListenerFactory();
            this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure();
            this.authenticator = okHttpClient.authenticator();
            this.followRedirects = okHttpClient.followRedirects();
            this.followSslRedirects = okHttpClient.followSslRedirects();
            this.cookieJar = okHttpClient.cookieJar();
            this.cache = okHttpClient.cache();
            this.dns = okHttpClient.dns();
            this.proxy = okHttpClient.proxy();
            this.proxySelector = okHttpClient.proxySelector();
            this.proxyAuthenticator = okHttpClient.proxyAuthenticator();
            this.socketFactory = okHttpClient.socketFactory();
            this.sslSocketFactoryOrNull = okHttpClient.sslSocketFactoryOrNull;
            this.x509TrustManagerOrNull = okHttpClient.x509TrustManager();
            this.connectionSpecs = okHttpClient.connectionSpecs();
            this.protocols = okHttpClient.protocols();
            this.hostnameVerifier = okHttpClient.hostnameVerifier();
            this.certificatePinner = okHttpClient.certificatePinner();
            this.certificateChainCleaner = okHttpClient.certificateChainCleaner();
            this.callTimeout = okHttpClient.callTimeoutMillis();
            this.connectTimeout = okHttpClient.connectTimeoutMillis();
            this.readTimeout = okHttpClient.readTimeoutMillis();
            this.writeTimeout = okHttpClient.writeTimeoutMillis();
            this.pingInterval = okHttpClient.pingIntervalMillis();
            this.minWebSocketMessageToCompress = okHttpClient.minWebSocketMessageToCompress();
            this.routeDatabase = okHttpClient.getRouteDatabase();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return OkHttpClient.DEFAULT_CONNECTION_SPECS;
        }

        @dza
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return OkHttpClient.DEFAULT_PROTOCOLS;
        }

        private Companion() {
        }
    }

    public OkHttpClient(@dza Builder builder) {
        ProxySelector proxySelector$okhttp;
        t08.checkNotNullParameter(builder, "builder");
        this.dispatcher = builder.getDispatcher$okhttp();
        this.connectionPool = builder.getConnectionPool$okhttp();
        this.interceptors = Util.toImmutableList(builder.getInterceptors$okhttp());
        this.networkInterceptors = Util.toImmutableList(builder.getNetworkInterceptors$okhttp());
        this.eventListenerFactory = builder.getEventListenerFactory$okhttp();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure$okhttp();
        this.authenticator = builder.getAuthenticator$okhttp();
        this.followRedirects = builder.getFollowRedirects$okhttp();
        this.followSslRedirects = builder.getFollowSslRedirects$okhttp();
        this.cookieJar = builder.getCookieJar$okhttp();
        this.cache = builder.getCache$okhttp();
        this.dns = builder.getDns$okhttp();
        this.proxy = builder.getProxy$okhttp();
        if (builder.getProxy$okhttp() != null) {
            proxySelector$okhttp = NullProxySelector.INSTANCE;
        } else {
            proxySelector$okhttp = builder.getProxySelector$okhttp();
            proxySelector$okhttp = proxySelector$okhttp == null ? ProxySelector.getDefault() : proxySelector$okhttp;
            if (proxySelector$okhttp == null) {
                proxySelector$okhttp = NullProxySelector.INSTANCE;
            }
        }
        this.proxySelector = proxySelector$okhttp;
        this.proxyAuthenticator = builder.getProxyAuthenticator$okhttp();
        this.socketFactory = builder.getSocketFactory$okhttp();
        List<ConnectionSpec> connectionSpecs$okhttp = builder.getConnectionSpecs$okhttp();
        this.connectionSpecs = connectionSpecs$okhttp;
        this.protocols = builder.getProtocols$okhttp();
        this.hostnameVerifier = builder.getHostnameVerifier$okhttp();
        this.callTimeoutMillis = builder.getCallTimeout$okhttp();
        this.connectTimeoutMillis = builder.getConnectTimeout$okhttp();
        this.readTimeoutMillis = builder.getReadTimeout$okhttp();
        this.writeTimeoutMillis = builder.getWriteTimeout$okhttp();
        this.pingIntervalMillis = builder.getPingInterval$okhttp();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress$okhttp();
        RouteDatabase routeDatabase$okhttp = builder.getRouteDatabase$okhttp();
        this.routeDatabase = routeDatabase$okhttp == null ? new RouteDatabase() : routeDatabase$okhttp;
        List<ConnectionSpec> list = connectionSpecs$okhttp;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = CertificatePinner.DEFAULT;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ConnectionSpec) it.next()).isTls()) {
                    if (builder.getSslSocketFactoryOrNull$okhttp() != null) {
                        this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull$okhttp();
                        CertificateChainCleaner certificateChainCleaner$okhttp = builder.getCertificateChainCleaner$okhttp();
                        t08.checkNotNull(certificateChainCleaner$okhttp);
                        this.certificateChainCleaner = certificateChainCleaner$okhttp;
                        X509TrustManager x509TrustManagerOrNull$okhttp = builder.getX509TrustManagerOrNull$okhttp();
                        t08.checkNotNull(x509TrustManagerOrNull$okhttp);
                        this.x509TrustManager = x509TrustManagerOrNull$okhttp;
                        CertificatePinner certificatePinner$okhttp = builder.getCertificatePinner$okhttp();
                        t08.checkNotNull(certificateChainCleaner$okhttp);
                        this.certificatePinner = certificatePinner$okhttp.withCertificateChainCleaner$okhttp(certificateChainCleaner$okhttp);
                    } else {
                        Platform.Companion companion = Platform.Companion;
                        X509TrustManager x509TrustManagerPlatformTrustManager = companion.get().platformTrustManager();
                        this.x509TrustManager = x509TrustManagerPlatformTrustManager;
                        Platform platform = companion.get();
                        t08.checkNotNull(x509TrustManagerPlatformTrustManager);
                        this.sslSocketFactoryOrNull = platform.newSslSocketFactory(x509TrustManagerPlatformTrustManager);
                        CertificateChainCleaner.Companion companion2 = CertificateChainCleaner.Companion;
                        t08.checkNotNull(x509TrustManagerPlatformTrustManager);
                        CertificateChainCleaner certificateChainCleaner = companion2.get(x509TrustManagerPlatformTrustManager);
                        this.certificateChainCleaner = certificateChainCleaner;
                        CertificatePinner certificatePinner$okhttp2 = builder.getCertificatePinner$okhttp();
                        t08.checkNotNull(certificateChainCleaner);
                        this.certificatePinner = certificatePinner$okhttp2.withCertificateChainCleaner$okhttp(certificateChainCleaner);
                    }
                }
            }
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = CertificatePinner.DEFAULT;
        }
        verifyClientState();
    }

    private final void verifyClientState() {
        if (this.interceptors.contains(null)) {
            throw new IllegalStateException(t08.stringPlus("Null interceptor: ", interceptors()).toString());
        }
        if (this.networkInterceptors.contains(null)) {
            throw new IllegalStateException(t08.stringPlus("Null network interceptor: ", networkInterceptors()).toString());
        }
        List<ConnectionSpec> list = this.connectionSpecs;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ConnectionSpec) it.next()).isTls()) {
                    if (this.sslSocketFactoryOrNull == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.certificateChainCleaner == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.sslSocketFactoryOrNull != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.certificateChainCleaner != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.x509TrustManager != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!t08.areEqual(this.certificatePinner, CertificatePinner.DEFAULT)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @fb8(name = "-deprecated_authenticator")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "authenticator", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_authenticator, reason: not valid java name */
    public final Authenticator m3695deprecated_authenticator() {
        return this.authenticator;
    }

    @fb8(name = "-deprecated_cache")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cache", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_cache, reason: not valid java name */
    public final Cache m3696deprecated_cache() {
        return this.cache;
    }

    @fb8(name = "-deprecated_callTimeoutMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "callTimeoutMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_callTimeoutMillis, reason: not valid java name */
    public final int m3697deprecated_callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @fb8(name = "-deprecated_certificatePinner")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "certificatePinner", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m3698deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @fb8(name = "-deprecated_connectTimeoutMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "connectTimeoutMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_connectTimeoutMillis, reason: not valid java name */
    public final int m3699deprecated_connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @fb8(name = "-deprecated_connectionPool")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "connectionPool", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_connectionPool, reason: not valid java name */
    public final ConnectionPool m3700deprecated_connectionPool() {
        return this.connectionPool;
    }

    @fb8(name = "-deprecated_connectionSpecs")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "connectionSpecs", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m3701deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @fb8(name = "-deprecated_cookieJar")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cookieJar", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_cookieJar, reason: not valid java name */
    public final CookieJar m3702deprecated_cookieJar() {
        return this.cookieJar;
    }

    @fb8(name = "-deprecated_dispatcher")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "dispatcher", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_dispatcher, reason: not valid java name */
    public final Dispatcher m3703deprecated_dispatcher() {
        return this.dispatcher;
    }

    @fb8(name = "-deprecated_dns")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = ia4.a, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name */
    public final Dns m3704deprecated_dns() {
        return this.dns;
    }

    @fb8(name = "-deprecated_eventListenerFactory")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "eventListenerFactory", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_eventListenerFactory, reason: not valid java name */
    public final EventListener.Factory m3705deprecated_eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @fb8(name = "-deprecated_followRedirects")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "followRedirects", imports = {}))
    /* JADX INFO: renamed from: -deprecated_followRedirects, reason: not valid java name */
    public final boolean m3706deprecated_followRedirects() {
        return this.followRedirects;
    }

    @fb8(name = "-deprecated_followSslRedirects")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "followSslRedirects", imports = {}))
    /* JADX INFO: renamed from: -deprecated_followSslRedirects, reason: not valid java name */
    public final boolean m3707deprecated_followSslRedirects() {
        return this.followSslRedirects;
    }

    @fb8(name = "-deprecated_hostnameVerifier")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "hostnameVerifier", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m3708deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @fb8(name = "-deprecated_interceptors")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "interceptors", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_interceptors, reason: not valid java name */
    public final List<Interceptor> m3709deprecated_interceptors() {
        return this.interceptors;
    }

    @fb8(name = "-deprecated_networkInterceptors")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "networkInterceptors", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_networkInterceptors, reason: not valid java name */
    public final List<Interceptor> m3710deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }

    @fb8(name = "-deprecated_pingIntervalMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "pingIntervalMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_pingIntervalMillis, reason: not valid java name */
    public final int m3711deprecated_pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @fb8(name = "-deprecated_protocols")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "protocols", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m3712deprecated_protocols() {
        return this.protocols;
    }

    @fb8(name = "-deprecated_proxy")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxy", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m3713deprecated_proxy() {
        return this.proxy;
    }

    @fb8(name = "-deprecated_proxyAuthenticator")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxyAuthenticator", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final Authenticator m3714deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @fb8(name = "-deprecated_proxySelector")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxySelector", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m3715deprecated_proxySelector() {
        return this.proxySelector;
    }

    @fb8(name = "-deprecated_readTimeoutMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "readTimeoutMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_readTimeoutMillis, reason: not valid java name */
    public final int m3716deprecated_readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @fb8(name = "-deprecated_retryOnConnectionFailure")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "retryOnConnectionFailure", imports = {}))
    /* JADX INFO: renamed from: -deprecated_retryOnConnectionFailure, reason: not valid java name */
    public final boolean m3717deprecated_retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @fb8(name = "-deprecated_socketFactory")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "socketFactory", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m3718deprecated_socketFactory() {
        return this.socketFactory;
    }

    @fb8(name = "-deprecated_sslSocketFactory")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "sslSocketFactory", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m3719deprecated_sslSocketFactory() {
        return sslSocketFactory();
    }

    @fb8(name = "-deprecated_writeTimeoutMillis")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "writeTimeoutMillis", imports = {}))
    /* JADX INFO: renamed from: -deprecated_writeTimeoutMillis, reason: not valid java name */
    public final int m3720deprecated_writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @fb8(name = "authenticator")
    @dza
    public final Authenticator authenticator() {
        return this.authenticator;
    }

    @fb8(name = "cache")
    @k1b
    public final Cache cache() {
        return this.cache;
    }

    @fb8(name = "callTimeoutMillis")
    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @fb8(name = "certificateChainCleaner")
    @k1b
    public final CertificateChainCleaner certificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    @fb8(name = "certificatePinner")
    @dza
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @dza
    public Object clone() {
        return super.clone();
    }

    @fb8(name = "connectTimeoutMillis")
    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @fb8(name = "connectionPool")
    @dza
    public final ConnectionPool connectionPool() {
        return this.connectionPool;
    }

    @fb8(name = "connectionSpecs")
    @dza
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @fb8(name = "cookieJar")
    @dza
    public final CookieJar cookieJar() {
        return this.cookieJar;
    }

    @fb8(name = "dispatcher")
    @dza
    public final Dispatcher dispatcher() {
        return this.dispatcher;
    }

    @fb8(name = ia4.a)
    @dza
    public final Dns dns() {
        return this.dns;
    }

    @fb8(name = "eventListenerFactory")
    @dza
    public final EventListener.Factory eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @fb8(name = "followRedirects")
    public final boolean followRedirects() {
        return this.followRedirects;
    }

    @fb8(name = "followSslRedirects")
    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }

    @dza
    public final RouteDatabase getRouteDatabase() {
        return this.routeDatabase;
    }

    @fb8(name = "hostnameVerifier")
    @dza
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @fb8(name = "interceptors")
    @dza
    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }

    @fb8(name = "minWebSocketMessageToCompress")
    public final long minWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    @fb8(name = "networkInterceptors")
    @dza
    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }

    @dza
    public Builder newBuilder() {
        return new Builder(this);
    }

    @Override // okhttp3.Call.Factory
    @dza
    public Call newCall(@dza Request request) {
        t08.checkNotNullParameter(request, "request");
        return new RealCall(this, request, false);
    }

    @Override // okhttp3.WebSocket.Factory
    @dza
    public WebSocket newWebSocket(@dza Request request, @dza WebSocketListener webSocketListener) {
        t08.checkNotNullParameter(request, "request");
        t08.checkNotNullParameter(webSocketListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        RealWebSocket realWebSocket = new RealWebSocket(TaskRunner.INSTANCE, request, webSocketListener, new Random(), this.pingIntervalMillis, null, this.minWebSocketMessageToCompress);
        realWebSocket.connect(this);
        return realWebSocket;
    }

    @fb8(name = "pingIntervalMillis")
    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @fb8(name = "protocols")
    @dza
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @fb8(name = "proxy")
    @k1b
    public final Proxy proxy() {
        return this.proxy;
    }

    @fb8(name = "proxyAuthenticator")
    @dza
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @fb8(name = "proxySelector")
    @dza
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    @fb8(name = "readTimeoutMillis")
    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @fb8(name = "retryOnConnectionFailure")
    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @fb8(name = "socketFactory")
    @dza
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @fb8(name = "sslSocketFactory")
    @dza
    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    @fb8(name = "writeTimeoutMillis")
    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @fb8(name = "x509TrustManager")
    @k1b
    public final X509TrustManager x509TrustManager() {
        return this.x509TrustManager;
    }

    public OkHttpClient() {
        this(new Builder());
    }
}
