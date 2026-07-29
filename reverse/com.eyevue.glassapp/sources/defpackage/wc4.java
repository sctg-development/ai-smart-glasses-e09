package defpackage;

import android.content.SharedPreferences;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes5.dex */
public class wc4 {
    public static final String e = "DomainManager";
    public static volatile wc4 f = null;
    public static final long g = 300000;
    public static final int h = 3;
    public static final long i = 600000;
    public static final String j = "network_domain_state";
    public static final String k = "SP_DOMAIN_STATE_";
    public final Map<String, List<b>> a = new ConcurrentHashMap();
    public final Map<String, a> b = new ConcurrentHashMap();
    public final Map<String, Boolean> c = new ConcurrentHashMap();
    public volatile c d;

    public static class a {
        public int a = 0;
        public long b = 0;
        public long c = 0;
        public int d = 0;
        public int e = 0;

        public int getConsecutiveFailures() {
            return this.a;
        }

        public int getFailedRequests() {
            return this.e;
        }

        public long getLastFailureTime() {
            return this.b;
        }

        public long getLastSuccessTime() {
            return this.c;
        }

        public double getSuccessRate() {
            int i = this.d;
            if (i > 0) {
                return 100.0d * (((double) (i - this.e)) / ((double) i));
            }
            return 100.0d;
        }

        public int getTotalRequests() {
            return this.d;
        }

        public boolean isDisabled() {
            return this.a >= 3;
        }

        public void recordFailure() {
            this.a++;
            this.b = System.currentTimeMillis();
            this.d++;
            this.e++;
        }

        public void recordSuccess() {
            this.a = 0;
            this.c = System.currentTimeMillis();
            this.d++;
        }
    }

    public static class b {
        public final String a;
        public final int b;

        public b(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public int getPriority() {
            return this.b;
        }

        public String getUrl() {
            return this.a;
        }
    }

    public interface c {
        void onCurrentDomainChanged(String str, String str2, boolean z);
    }

    private wc4() {
        initDefaultDomains();
    }

    private String buildDomainStateKey(String str) {
        return k + str;
    }

    private boolean equalsIgnoreCase(String str, String str2) {
        return (isEmpty(str) || isEmpty(str2) || !str.equalsIgnoreCase(str2)) ? false : true;
    }

    private String extractHostFromDomain(String str) {
        String str2;
        try {
            if (isEmpty(str)) {
                return null;
            }
            String strTrim = str.trim();
            if (strTrim.contains("://")) {
                str2 = strTrim;
            } else {
                str2 = "https://" + strTrim;
            }
            String host = URI.create(str2).getHost();
            if (!isEmpty(host)) {
                return host;
            }
            String strReplace = strTrim.replace("https://", "").replace("http://", "");
            int iIndexOf = strReplace.indexOf(rc4.b);
            if (iIndexOf >= 0) {
                strReplace = strReplace.substring(0, iIndexOf);
            }
            int iIndexOf2 = strReplace.indexOf(j9h.c);
            if (iIndexOf2 >= 0) {
                strReplace = strReplace.substring(0, iIndexOf2);
            }
            if (isEmpty(strReplace)) {
                return null;
            }
            return strReplace;
        } catch (Exception e2) {
            r59.e(e, "Failed to extract host from domain: " + str, e2);
            return null;
        }
    }

    private String getDefaultHost() {
        return b10.c;
    }

    private boolean getDomainState(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            return true;
        }
        Boolean bool = this.c.get(strResolveOriginalHost);
        if (bool != null) {
            r59.d(e, "getDomainState from memory for " + strResolveOriginalHost + ": " + bool);
            return bool.booleanValue();
        }
        boolean domainStateFromPreferences = readDomainStateFromPreferences(strResolveOriginalHost);
        this.c.put(strResolveOriginalHost, Boolean.valueOf(domainStateFromPreferences));
        r59.d(e, "getDomainState from SP for " + strResolveOriginalHost + ": " + domainStateFromPreferences);
        return domainStateFromPreferences;
    }

    private SharedPreferences getDomainStatePreferences() {
        return gqd.getAppContext().getSharedPreferences(j, 0);
    }

    public static wc4 getInstance() {
        if (f == null) {
            synchronized (wc4.class) {
                try {
                    if (f == null) {
                        f = new wc4();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    private synchronized void initDefaultDomains() {
        try {
            this.a.clear();
            ArrayList arrayList = new ArrayList();
            if (!isEmpty(b10.g)) {
                arrayList.add(new b(b10.g, 1));
            }
            if (!isEmpty(b10.h)) {
                arrayList.add(new b(b10.h, 2));
            }
            registerDomainMapping(b10.c, arrayList);
            registerDomainMapping(b10.d, arrayList);
            registerDomainMapping(extractHostFromDomain(b10.g), arrayList);
            registerDomainMapping(extractHostFromDomain(b10.h), arrayList);
            r59.d(e, "initDefaultDomains keys: " + this.a.keySet() + ", domains: " + arrayList.stream().map(new vc4()).collect(Collectors.toList()));
            for (String str : this.a.keySet()) {
                this.c.put(str, Boolean.valueOf(readDomainStateFromPreferences(str)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isConfiguredApiHost(String str) {
        if (isEmpty(str)) {
            return false;
        }
        return equalsIgnoreCase(str, b10.c) || equalsIgnoreCase(str, b10.d) || equalsIgnoreCase(str, extractHostFromDomain(b10.g)) || equalsIgnoreCase(str, extractHostFromDomain(b10.h));
    }

    private boolean isDomainAvailable(String str) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            return true;
        }
        if (!aVar.isDisabled()) {
            return aVar.getConsecutiveFailures() < 3;
        }
        if (System.currentTimeMillis() - aVar.getLastFailureTime() < 600000) {
            return false;
        }
        this.b.remove(str);
        return true;
    }

    private boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getAvailableDomains$0(b bVar) {
        return isDomainAvailable(bVar.a);
    }

    private boolean readDomainStateFromPreferences(String str) {
        String strBuildDomainStateKey = buildDomainStateKey(str);
        r59.d(e, "Get domain state from SP: " + strBuildDomainStateKey);
        try {
            return getDomainStatePreferences().getBoolean(strBuildDomainStateKey, true);
        } catch (Exception e2) {
            r59.w(e, "readDomainState failed for " + str + ": " + e2.getMessage());
            return true;
        }
    }

    public static void refreshDomainsFromApiData() {
        wc4 wc4Var = f;
        if (wc4Var != null) {
            wc4Var.initDefaultDomains();
        }
    }

    private void registerDomainMapping(String str, List<b> list) {
        if (isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        this.a.put(str, list);
    }

    private void saveDomainState(String str, boolean z) {
        if (isEmpty(str)) {
            return;
        }
        try {
            getDomainStatePreferences().edit().putBoolean(buildDomainStateKey(str), z).apply();
            r59.d(e, "saveDomainState for " + str + ": " + z);
        } catch (Exception e2) {
            r59.w(e, "saveDomainState failed for " + str + ": " + e2.getMessage());
        }
    }

    private void updateCurrentDomainState(String str, boolean z, String str2) {
        boolean domainState = getDomainState(str);
        String currentDomain = getCurrentDomain(str);
        this.c.put(str, Boolean.valueOf(z));
        saveDomainState(str, z);
        String currentDomain2 = getCurrentDomain(str);
        if (domainState == z && equalsIgnoreCase(currentDomain, currentDomain2)) {
            return;
        }
        r59.i(e, "Current domain changed, host=" + str + ", from=" + currentDomain + ", to=" + currentDomain2 + ", reason=" + str2);
        c cVar = this.d;
        if (cVar != null) {
            try {
                cVar.onCurrentDomainChanged(str, currentDomain2, !z);
            } catch (Exception e2) {
                r59.w(e, "notify current domain changed failed", e2);
            }
        }
    }

    public void addDomainMapping(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < list.size()) {
            String str2 = list.get(i2);
            i2++;
            arrayList.add(new b(str2, i2));
        }
        this.a.put(str, arrayList);
        this.c.put(str, Boolean.TRUE);
        saveDomainState(str, true);
    }

    public void clearOnCurrentDomainChangedListener() {
        this.d = null;
    }

    public Map<String, String> getAllDomainStatus() {
        HashMap map = new HashMap();
        for (String str : this.a.keySet()) {
            map.put(str, getDomainStatus(str));
        }
        return map;
    }

    public List<String> getAvailableDomains() {
        return getAvailableDomains(getDefaultHost());
    }

    public String getBackupDomain() {
        return getBackupDomain(getDefaultHost());
    }

    public String getCurrentDomain() {
        return getCurrentDomain(getDefaultHost());
    }

    public String getCurrentHost() {
        return getCurrentHost(getDefaultHost());
    }

    public Map<String, a> getDomainHealthReport() {
        return new HashMap(this.b);
    }

    public String getDomainStatus() {
        return getDomainStatus(getDefaultHost());
    }

    public String getPrimaryDomain() {
        return getPrimaryDomain(getDefaultHost());
    }

    public boolean isDomainSwitched() {
        return isDomainSwitched(getDefaultHost());
    }

    public void reportDomainFailure(String str, Throwable th) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            aVar = new a();
            this.b.put(str, aVar);
        }
        aVar.recordFailure();
        r59.w(e, "Domain " + str + " failed, consecutive failures: " + aVar.getConsecutiveFailures() + ", error: " + th.getMessage());
    }

    public void reportDomainSuccess(String str) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            aVar = new a();
            this.b.put(str, aVar);
        }
        aVar.recordSuccess();
        r59.d(e, "Domain " + str + " succeeded, failures: " + aVar.getConsecutiveFailures());
    }

    public void resetDomainHealth(String str) {
        this.b.remove(str);
        r59.i(e, "Reset health for domain: " + str);
    }

    public void resetToDefault() {
        resetToDefault(getDefaultHost());
    }

    public String resolveOriginalHost(String str) {
        if (!isEmpty(str) && !isConfiguredApiHost(str)) {
            if (this.a.containsKey(str)) {
                return str;
            }
            for (Map.Entry<String, List<b>> entry : this.a.entrySet()) {
                List<b> value = entry.getValue();
                if (value != null && !value.isEmpty()) {
                    Iterator<b> it = value.iterator();
                    while (it.hasNext()) {
                        String strExtractHostFromDomain = extractHostFromDomain(it.next().a);
                        if (!isEmpty(strExtractHostFromDomain) && str.equalsIgnoreCase(strExtractHostFromDomain)) {
                            return entry.getKey();
                        }
                    }
                }
            }
            return str;
        }
        return getDefaultHost();
    }

    public void setCurrentDomain(String str) {
        String strResolveOriginalHost = resolveOriginalHost(extractHostFromDomain(str));
        if (strResolveOriginalHost == null) {
            r59.e(e, "Failed to extract host from domain: " + str);
            return;
        }
        List<String> availableDomains = getAvailableDomains(strResolveOriginalHost);
        if (availableDomains.isEmpty()) {
            r59.e(e, "No available domains for host: " + strResolveOriginalHost);
            return;
        }
        updateCurrentDomainState(strResolveOriginalHost, str.equals(availableDomains.get(0)), "setCurrentDomain");
        r59.d(e, "Set current domain to: " + str + " for host: " + strResolveOriginalHost);
    }

    public void setOnCurrentDomainChangedListener(c cVar) {
        this.d = cVar;
    }

    public void switchToBackup() {
        switchToBackup(getDefaultHost());
    }

    public void switchToPrimary() {
        switchToPrimary(getDefaultHost());
    }

    public List<String> getAvailableDomains(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            r59.w(e, "originalHost is empty");
            return Collections.emptyList();
        }
        List<b> list = this.a.get(strResolveOriginalHost);
        if (list != null && !list.isEmpty()) {
            List<String> list2 = (List) list.stream().filter(new Predicate() { // from class: tc4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return this.a.lambda$getAvailableDomains$0((wc4.b) obj);
                }
            }).sorted(Comparator.comparingInt(new ToIntFunction() { // from class: uc4
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((wc4.b) obj).getPriority();
                }
            })).map(new vc4()).collect(Collectors.toList());
            return !list2.isEmpty() ? list2 : (List) list.stream().sorted(Comparator.comparingInt(new ToIntFunction() { // from class: uc4
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((wc4.b) obj).getPriority();
                }
            })).map(new vc4()).collect(Collectors.toList());
        }
        r59.w(e, "No domain mapping for originalHost: " + str + ", resolvedHost: " + strResolveOriginalHost + ", domainMapKeys: " + this.a.keySet() + ", BASE_API_HOST: " + b10.c + ", BASE_API_DOMAIN_HOST: " + b10.d + ", BASE_API: " + b10.g + ", BASE_API_BACKUP: " + b10.h);
        return Collections.singletonList("https://" + strResolveOriginalHost + rc4.b);
    }

    public String getBackupDomain(String str) {
        List<String> availableDomains = getAvailableDomains(str);
        if (availableDomains.size() > 1) {
            return availableDomains.get(1);
        }
        return null;
    }

    public String getCurrentDomain(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            r59.w(e, "originalHost is empty");
            return "";
        }
        boolean domainState = getDomainState(strResolveOriginalHost);
        List<String> availableDomains = getAvailableDomains(strResolveOriginalHost);
        if (!availableDomains.isEmpty()) {
            if (domainState) {
                return availableDomains.get(0);
            }
            return availableDomains.size() > 1 ? availableDomains.get(1) : availableDomains.get(0);
        }
        return "https://" + strResolveOriginalHost + rc4.b;
    }

    public String getCurrentHost(String str) {
        return extractHostFromDomain(getCurrentDomain(str));
    }

    public String getDomainStatus(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        boolean domainState = getDomainState(strResolveOriginalHost);
        r59.d(e, "getDomainStatus usePrimary: " + domainState);
        String currentDomain = getCurrentDomain(strResolveOriginalHost);
        String primaryDomain = getPrimaryDomain(strResolveOriginalHost);
        String backupDomain = getBackupDomain(strResolveOriginalHost);
        StringBuilder sb = new StringBuilder();
        sb.append("原始主机名: ");
        sb.append(strResolveOriginalHost);
        sb.append("\n");
        sb.append("当前使用: ");
        sb.append(domainState ? "主域名" : "备用域名");
        sb.append("\n");
        sb.append("当前域名: ");
        sb.append(currentDomain);
        sb.append("\n");
        sb.append("主域名: ");
        sb.append(primaryDomain);
        sb.append("\n");
        sb.append("备用域名: ");
        if (backupDomain == null) {
            backupDomain = "无";
        }
        sb.append(backupDomain);
        sb.append("\n");
        sb.append("是否切换: ");
        sb.append(isDomainSwitched(strResolveOriginalHost) ? "是" : "否");
        return sb.toString();
    }

    public String getPrimaryDomain(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        List<String> availableDomains = getAvailableDomains(strResolveOriginalHost);
        if (!availableDomains.isEmpty()) {
            return availableDomains.get(0);
        }
        return "https://" + strResolveOriginalHost + rc4.b;
    }

    public boolean isDomainSwitched(String str) {
        return !getDomainState(resolveOriginalHost(str));
    }

    public void resetToDefault(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            r59.w(e, "originalHost is empty");
            return;
        }
        updateCurrentDomainState(strResolveOriginalHost, true, "resetToDefault");
        r59.d(e, "Reset to default domain for host: " + strResolveOriginalHost);
    }

    public void switchToBackup(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            r59.w(e, "originalHost is empty");
            return;
        }
        if (getBackupDomain(strResolveOriginalHost) == null) {
            r59.w(e, "No backup domain for host: " + strResolveOriginalHost);
            return;
        }
        updateCurrentDomainState(strResolveOriginalHost, false, "switchToBackup");
        r59.i(e, "Switched to backup domain for host: " + strResolveOriginalHost);
    }

    public void switchToPrimary(String str) {
        String strResolveOriginalHost = resolveOriginalHost(str);
        if (isEmpty(strResolveOriginalHost)) {
            r59.w(e, "originalHost is empty");
            return;
        }
        updateCurrentDomainState(strResolveOriginalHost, true, "switchToPrimary");
        r59.i(e, "Switched to primary domain for host: " + strResolveOriginalHost);
    }
}
