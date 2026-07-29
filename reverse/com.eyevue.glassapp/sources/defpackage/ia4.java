package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public final class ia4 extends asa {
    public static final String a = "dns";
    public static final boolean b = zy7.isAndroid(ia4.class.getClassLoader());

    @Override // defpackage.asa
    public boolean b() {
        return true;
    }

    @Override // yra.d
    public String getDefaultScheme() {
        return a;
    }

    @Override // defpackage.asa
    public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // yra.d
    public yra newNameResolver(URI uri, yra.b bVar) {
        if (!a.equals(uri.getScheme())) {
            return null;
        }
        String str = (String) bqc.checkNotNull(uri.getPath(), "targetPath");
        bqc.checkArgument(str.startsWith(rc4.b), "the path component (%s) of the target (%s) must start with '/'", str, uri);
        return new ha4(uri.getAuthority(), str.substring(1), bVar, b07.K, vhf.createUnstarted(), b);
    }

    @Override // defpackage.asa
    public int priority() {
        return 5;
    }
}
