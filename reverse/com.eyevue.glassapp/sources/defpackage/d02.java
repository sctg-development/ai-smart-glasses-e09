package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public class d02 implements Dns {
    public final Dns a = Dns.SYSTEM;
    public final ConcurrentHashMap<String, List<InetAddress>> b = new ConcurrentHashMap<>();

    public void clearAllCache() {
        this.b.clear();
    }

    public void clearCache(String str) {
        this.b.remove(str);
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        List<InetAddress> list = this.b.get(str);
        if (list != null) {
            return list;
        }
        List<InetAddress> listLookup = this.a.lookup(str);
        this.b.put(str, listLookup);
        return listLookup;
    }
}
