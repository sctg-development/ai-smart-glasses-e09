package defpackage;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class vua {
    public static final String a = "NetworkMonitor";
    public static final Map<String, f> b = new ConcurrentHashMap();
    public static volatile c c;
    public static volatile b d;
    public static volatile boolean e;
    public static volatile e f;

    public interface b {
        String provideTip(String str, List<String> list, String str2);
    }

    public interface c {
        void onAllDomainsFailed(String str, List<String> list, String str2, String str3);
    }

    public static final class d {
        public static final d d = new d(false, false, Collections.emptyList());
        public final boolean a;
        public final boolean b;
        public final List<String> c;

        public d(boolean z, List<String> list) {
            this(z, false, list);
        }

        public static d empty() {
            return d;
        }

        public List<String> getPreferredDomains() {
            return this.c;
        }

        public boolean shouldContinueWhenNoNetwork() {
            return this.a;
        }

        public boolean shouldReplaceDefaultDomains() {
            return this.b;
        }

        public d(boolean z, boolean z2, List<String> list) {
            this.a = z;
            this.b = z2;
            this.c = list == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
        }
    }

    public interface e {
        d provide(String str, int i, String str2, String str3, boolean z);
    }

    public static class f {
        public long a;
        public long b;
        public long c;
        public long d;

        private f() {
            this.a = 0L;
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
        }

        public long a() {
            long j = this.a;
            if (j > 0) {
                return this.c / j;
            }
            return 0L;
        }

        public long b() {
            long j = this.a;
            long j2 = this.b + j;
            if (j2 > 0) {
                return (j * 100) / j2;
            }
            return 0L;
        }
    }

    private static int calculateQualityScore(long j, long j2) {
        int i = (int) j;
        if (j2 > 5000) {
            i -= 20;
        }
        if (j2 > 10000) {
            i -= 30;
        }
        return Math.max(0, i);
    }

    public static void clearAllDomainsFailedTipProvider() {
        d = null;
    }

    public static void clearOnAllDomainsFailedListener() {
        c = null;
    }

    public static void clearRequestPolicyProvider() {
        f = null;
    }

    private static String getHostFromUrl(String str) {
        try {
            return new URL(str).getHost();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public static void logAllDomainsFailed(String str, List<String> list, String str2) {
        if (list == null) {
            list = Collections.emptyList();
        }
        r59.e(a, String.format("All domains failed for host: %s, domains: %s, error: %s", str, list, str2));
        reportToMonitoringSystem("domain_failure", "host=" + str + "&domains=" + String.join(",", list) + "&error=" + str2);
        notifyAllDomainsFailed(str, list, str2);
    }

    public static void logDomainSwitch(String str, String str2, String str3) {
        r59.w(a, String.format("Domain switched from %s to %s, reason: %s", str, str2, str3));
    }

    public static void logRequestFailure(String str, String str2, int i) {
        String hostFromUrl = getHostFromUrl(str);
        Map<String, f> map = b;
        f orDefault = map.getOrDefault(hostFromUrl, new f());
        orDefault.b++;
        orDefault.d += (long) i;
        map.put(hostFromUrl, orDefault);
        r59.d(a, String.format("Request failed: %s, error: %s, retries: %d", str, str2, Integer.valueOf(i)));
    }

    public static void logRequestFinalFailure(String str, String str2) {
        r59.e(a, String.format("Request final failure: %s, error: %s", str, str2));
        reportToMonitoringSystem(str, str2);
    }

    public static void logRequestSuccess(String str, long j, int i) {
        String hostFromUrl = getHostFromUrl(str);
        Map<String, f> map = b;
        f orDefault = map.getOrDefault(hostFromUrl, new f());
        orDefault.a++;
        orDefault.c += j;
        orDefault.d += (long) i;
        map.put(hostFromUrl, orDefault);
        r59.d(a, String.format("Request success: %s, duration: %dms, retries: %d", str, Long.valueOf(j), Integer.valueOf(i)));
    }

    public static void logRequestTimeout(String str, int i) {
        logRequestFailure(str, "Timeout", i);
    }

    private static void notifyAllDomainsFailed(String str, List<String> list, String str2) {
        final c cVar = c;
        if (cVar == null) {
            return;
        }
        final List listEmptyList = list == null ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
        if (str == null) {
            str = "";
        }
        final String str3 = str;
        if (str2 == null) {
            str2 = "unknown";
        }
        final String str4 = str2;
        final String strResolveAllDomainsFailedTip = resolveAllDomainsFailedTip(str3, listEmptyList, str4);
        Runnable runnable = new Runnable() { // from class: uua
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onAllDomainsFailed(str3, listEmptyList, strResolveAllDomainsFailedTip, str4);
            }
        };
        try {
            rua.get().postToThread(runnable);
        } catch (Exception unused) {
            runnable.run();
        }
    }

    public static void reportNetworkQuality() {
        for (Map.Entry<String, f> entry : b.entrySet()) {
            String key = entry.getKey();
            f value = entry.getValue();
            long jB = value.b();
            long jA = value.a();
            r59.i(a, String.format("Host: %s, Success Rate: %d%%, Avg Duration: %dms", key, Long.valueOf(jB), Long.valueOf(jA)));
            r59.i(a, "Network quality score for " + key + ": " + calculateQualityScore(jB, jA));
        }
        b.clear();
    }

    private static void reportToMonitoringSystem(String str, String str2) {
    }

    private static String resolveAllDomainsFailedTip(String str, List<String> list, String str2) {
        b bVar = d;
        if (bVar == null) {
            return "";
        }
        try {
            String strProvideTip = bVar.provideTip(str, list, str2);
            return strProvideTip == null ? "" : strProvideTip;
        } catch (Exception e2) {
            r59.w(a, "resolveAllDomainsFailedTip failed: " + e2.getMessage());
            return "";
        }
    }

    public static d resolveRequestPolicy(String str, int i, String str2, String str3, boolean z) {
        e eVar = f;
        if (eVar == null) {
            return d.empty();
        }
        try {
            d dVarProvide = eVar.provide(str, i, str2, str3, z);
            return dVarProvide == null ? d.empty() : dVarProvide;
        } catch (Exception e2) {
            r59.w(a, "resolveRequestPolicy failed: " + e2.getMessage());
            return d.empty();
        }
    }

    public static void setAllDomainsFailedTipProvider(b bVar) {
        d = bVar;
    }

    public static void setContinueRequestWhenNoNetwork(boolean z) {
        e = z;
        r59.i(a, "setContinueRequestWhenNoNetwork: " + z);
    }

    public static void setOnAllDomainsFailedListener(c cVar) {
        c = cVar;
    }

    public static void setRequestPolicyProvider(e eVar) {
        f = eVar;
    }

    public static boolean shouldContinueRequestWhenNoNetwork() {
        return e;
    }
}
