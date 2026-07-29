package okhttp3.internal.proxy;

import defpackage.dza;
import defpackage.k1b;
import defpackage.s82;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class NullProxySelector extends ProxySelector {

    @dza
    public static final NullProxySelector INSTANCE = new NullProxySelector();

    private NullProxySelector() {
    }

    @Override // java.net.ProxySelector
    public void connectFailed(@k1b URI uri, @k1b SocketAddress socketAddress, @k1b IOException iOException) {
    }

    @Override // java.net.ProxySelector
    @dza
    public List<Proxy> select(@k1b URI uri) {
        if (uri != null) {
            return s82.listOf(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }
}
