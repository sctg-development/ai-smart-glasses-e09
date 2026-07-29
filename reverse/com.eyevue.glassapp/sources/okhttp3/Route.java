package okhttp3;

import defpackage.bkd;
import defpackage.brb;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes7.dex */
public final class Route {

    @dza
    private final Address address;

    @dza
    private final Proxy proxy;

    @dza
    private final InetSocketAddress socketAddress;

    public Route(@dza Address address, @dza Proxy proxy, @dza InetSocketAddress inetSocketAddress) {
        t08.checkNotNullParameter(address, brb.c);
        t08.checkNotNullParameter(proxy, "proxy");
        t08.checkNotNullParameter(inetSocketAddress, "socketAddress");
        this.address = address;
        this.proxy = proxy;
        this.socketAddress = inetSocketAddress;
    }

    @fb8(name = "-deprecated_address")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = brb.c, imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_address, reason: not valid java name */
    public final Address m3741deprecated_address() {
        return this.address;
    }

    @fb8(name = "-deprecated_proxy")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "proxy", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m3742deprecated_proxy() {
        return this.proxy;
    }

    @fb8(name = "-deprecated_socketAddress")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "socketAddress", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_socketAddress, reason: not valid java name */
    public final InetSocketAddress m3743deprecated_socketAddress() {
        return this.socketAddress;
    }

    @fb8(name = brb.c)
    @dza
    public final Address address() {
        return this.address;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (t08.areEqual(route.address, this.address) && t08.areEqual(route.proxy, this.proxy) && t08.areEqual(route.socketAddress, this.socketAddress)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.address.hashCode()) * 31) + this.proxy.hashCode()) * 31) + this.socketAddress.hashCode();
    }

    @fb8(name = "proxy")
    @dza
    public final Proxy proxy() {
        return this.proxy;
    }

    public final boolean requiresTunnel() {
        return this.address.sslSocketFactory() != null && this.proxy.type() == Proxy.Type.HTTP;
    }

    @fb8(name = "socketAddress")
    @dza
    public final InetSocketAddress socketAddress() {
        return this.socketAddress;
    }

    @dza
    public String toString() {
        return "Route{" + this.socketAddress + '}';
    }
}
