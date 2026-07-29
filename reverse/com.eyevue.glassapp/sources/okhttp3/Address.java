package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.ia4;
import defpackage.k1b;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
public final class Address {

    @k1b
    private final CertificatePinner certificatePinner;

    @dza
    private final List<ConnectionSpec> connectionSpecs;

    @dza
    private final Dns dns;

    @k1b
    private final HostnameVerifier hostnameVerifier;

    @dza
    private final List<Protocol> protocols;

    @k1b
    private final Proxy proxy;

    @dza
    private final Authenticator proxyAuthenticator;

    @dza
    private final ProxySelector proxySelector;

    @dza
    private final SocketFactory socketFactory;

    @k1b
    private final SSLSocketFactory sslSocketFactory;

    @dza
    private final HttpUrl url;

    public Address(@dza String str, int i, @dza Dns dns, @dza SocketFactory socketFactory, @k1b SSLSocketFactory sSLSocketFactory, @k1b HostnameVerifier hostnameVerifier, @k1b CertificatePinner certificatePinner, @dza Authenticator authenticator, @k1b Proxy proxy, @dza List<? extends Protocol> list, @dza List<ConnectionSpec> list2, @dza ProxySelector proxySelector) {
        t08.checkNotNullParameter(str, "uriHost");
        t08.checkNotNullParameter(dns, ia4.a);
        t08.checkNotNullParameter(socketFactory, "socketFactory");
        t08.checkNotNullParameter(authenticator, "proxyAuthenticator");
        t08.checkNotNullParameter(list, "protocols");
        t08.checkNotNullParameter(list2, "connectionSpecs");
        t08.checkNotNullParameter(proxySelector, "proxySelector");
        this.dns = dns;
        this.socketFactory = socketFactory;
        this.sslSocketFactory = sSLSocketFactory;
        this.hostnameVerifier = hostnameVerifier;
        this.certificatePinner = certificatePinner;
        this.proxyAuthenticator = authenticator;
        this.proxy = proxy;
        this.proxySelector = proxySelector;
        this.url = new HttpUrl.Builder().scheme(sSLSocketFactory != null ? "https" : "http").host(str).port(i).build();
        this.protocols = Util.toImmutableList(list);
        this.connectionSpecs = Util.toImmutableList(list2);
    }

    @fb8(name = "-deprecated_certificatePinner")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "certificatePinner", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_certificatePinner, reason: not valid java name */
    public final CertificatePinner m3611deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @fb8(name = "-deprecated_connectionSpecs")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "connectionSpecs", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_connectionSpecs, reason: not valid java name */
    public final List<ConnectionSpec> m3612deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @fb8(name = "-deprecated_dns")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = ia4.a, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_dns, reason: not valid java name */
    public final Dns m3613deprecated_dns() {
        return this.dns;
    }

    @fb8(name = "-deprecated_hostnameVerifier")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "hostnameVerifier", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_hostnameVerifier, reason: not valid java name */
    public final HostnameVerifier m3614deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @fb8(name = "-deprecated_protocols")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "protocols", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_protocols, reason: not valid java name */
    public final List<Protocol> m3615deprecated_protocols() {
        return this.protocols;
    }

    @fb8(name = "-deprecated_proxy")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxy", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m3616deprecated_proxy() {
        return this.proxy;
    }

    @fb8(name = "-deprecated_proxyAuthenticator")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxyAuthenticator", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_proxyAuthenticator, reason: not valid java name */
    public final Authenticator m3617deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @fb8(name = "-deprecated_proxySelector")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxySelector", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_proxySelector, reason: not valid java name */
    public final ProxySelector m3618deprecated_proxySelector() {
        return this.proxySelector;
    }

    @fb8(name = "-deprecated_socketFactory")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "socketFactory", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_socketFactory, reason: not valid java name */
    public final SocketFactory m3619deprecated_socketFactory() {
        return this.socketFactory;
    }

    @fb8(name = "-deprecated_sslSocketFactory")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "sslSocketFactory", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_sslSocketFactory, reason: not valid java name */
    public final SSLSocketFactory m3620deprecated_sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @fb8(name = "-deprecated_url")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "url", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_url, reason: not valid java name */
    public final HttpUrl m3621deprecated_url() {
        return this.url;
    }

    @fb8(name = "certificatePinner")
    @k1b
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @fb8(name = "connectionSpecs")
    @dza
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @fb8(name = ia4.a)
    @dza
    public final Dns dns() {
        return this.dns;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof Address) {
            Address address = (Address) obj;
            if (t08.areEqual(this.url, address.url) && equalsNonHost$okhttp(address)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equalsNonHost$okhttp(@dza Address address) {
        t08.checkNotNullParameter(address, "that");
        return t08.areEqual(this.dns, address.dns) && t08.areEqual(this.proxyAuthenticator, address.proxyAuthenticator) && t08.areEqual(this.protocols, address.protocols) && t08.areEqual(this.connectionSpecs, address.connectionSpecs) && t08.areEqual(this.proxySelector, address.proxySelector) && t08.areEqual(this.proxy, address.proxy) && t08.areEqual(this.sslSocketFactory, address.sslSocketFactory) && t08.areEqual(this.hostnameVerifier, address.hostnameVerifier) && t08.areEqual(this.certificatePinner, address.certificatePinner) && this.url.port() == address.url.port();
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.url.hashCode()) * 31) + this.dns.hashCode()) * 31) + this.proxyAuthenticator.hashCode()) * 31) + this.protocols.hashCode()) * 31) + this.connectionSpecs.hashCode()) * 31) + this.proxySelector.hashCode()) * 31) + Objects.hashCode(this.proxy)) * 31) + Objects.hashCode(this.sslSocketFactory)) * 31) + Objects.hashCode(this.hostnameVerifier)) * 31) + Objects.hashCode(this.certificatePinner);
    }

    @fb8(name = "hostnameVerifier")
    @k1b
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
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

    @fb8(name = "socketFactory")
    @dza
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @fb8(name = "sslSocketFactory")
    @k1b
    public final SSLSocketFactory sslSocketFactory() {
        return this.sslSocketFactory;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.url.host());
        sb.append(':');
        sb.append(this.url.port());
        sb.append(", ");
        Proxy proxy = this.proxy;
        sb.append(proxy != null ? t08.stringPlus("proxy=", proxy) : t08.stringPlus("proxySelector=", this.proxySelector));
        sb.append('}');
        return sb.toString();
    }

    @fb8(name = "url")
    @dza
    public final HttpUrl url() {
        return this.url;
    }
}
