package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public class n5f implements Dns {
    public static final long b = 300000;
    public static final Dns a = Dns.SYSTEM;
    public static final Map<String, a> c = new ConcurrentHashMap();

    public static class a {
        public final List<InetAddress> a;
        public final long b = System.currentTimeMillis();

        public a(List<InetAddress> list) {
            this.a = list;
        }

        public boolean a() {
            return System.currentTimeMillis() - this.b > 300000;
        }
    }

    public static void clearExpiredCache() {
        Iterator<Map.Entry<String, a>> it = c.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().a()) {
                it.remove();
            }
        }
    }

    private List<InetAddress> tryBackupDnsLookup(String str) throws UnknownHostException {
        try {
            return InetAddress.getAllByName(str) != null ? Arrays.asList(InetAddress.getAllByName(str)) : a.lookup(str);
        } catch (Exception unused) {
            throw new UnknownHostException("All DNS resolution attempts failed for: " + str);
        }
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        Map<String, a> map = c;
        a aVar = map.get(str);
        if (aVar != null && !aVar.a()) {
            return aVar.a;
        }
        try {
            List<InetAddress> listLookup = a.lookup(str);
            map.put(str, new a(listLookup));
            return listLookup;
        } catch (UnknownHostException e) {
            r59.e("SmartDns", "DNS lookup failed for: " + str, e);
            return tryBackupDnsLookup(str);
        }
    }
}
