package defpackage;

import android.content.Context;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class v67 {
    public static v67 b = null;
    public static final String d = "FirebaseAppHeartBeat";
    public static final String e = "FirebaseHeartBeat";
    public static final int h = 30;
    public final c68 a;
    public static final jrc.a<Long> c = orc.longKey("fire-global");
    public static final jrc.a<Long> f = orc.longKey("fire-count");
    public static final jrc.a<String> g = orc.stringKey("last-used-date");

    public v67(Context context, String str) {
        this.a = new c68(context, e + str);
    }

    private synchronized long cleanUpStoredHeartBeats(spa spaVar) {
        long j;
        try {
            long jLongValue = ((Long) d68.getOrDefault(spaVar, f, 0L)).longValue();
            String name = "";
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry<jrc.a<?>, Object> entry : spaVar.asMap().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            name = entry.getKey().getName();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            spaVar.set(orc.stringSetKey(name), hashSet2);
            j = jLongValue - 1;
            spaVar.set(f, Long.valueOf(j));
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    private synchronized String getFormattedDate(long j) {
        return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private synchronized jrc.a<Set<String>> getStoredUserAgentString(spa spaVar, String str) {
        for (Map.Entry<jrc.a<?>, Object> entry : spaVar.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return orc.stringSetKey(entry.getKey().getName());
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u1h lambda$deleteAllHeartBeats$0(spa spaVar) {
        long j = 0;
        for (Map.Entry<jrc.a<?>, Object> entry : spaVar.asMap().entrySet()) {
            if (entry.getValue() instanceof Set) {
                jrc.a<?> key = entry.getKey();
                Set set = (Set) entry.getValue();
                String formattedDate = getFormattedDate(System.currentTimeMillis());
                if (set.contains(formattedDate)) {
                    spaVar.set(key, jei.a(new Object[]{formattedDate}));
                    j++;
                } else {
                    spaVar.remove(key);
                }
            }
        }
        if (j == 0) {
            spaVar.remove(f);
            return null;
        }
        spaVar.set(f, Long.valueOf(j));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u1h lambda$postHeartBeatCleanUp$1(String str, spa spaVar) {
        spaVar.set(g, str);
        removeStoredDate(spaVar, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u1h lambda$storeHeartBeat$2(String str, String str2, jrc.a aVar, spa spaVar) {
        jrc.a<String> aVar2 = g;
        if (((String) d68.getOrDefault(spaVar, aVar2, "")).equals(str)) {
            jrc.a<Set<String>> storedUserAgentString = getStoredUserAgentString(spaVar, str);
            if (storedUserAgentString == null || storedUserAgentString.getName().equals(str2)) {
                return null;
            }
            updateStoredUserAgent(spaVar, aVar, str);
            return null;
        }
        jrc.a<Long> aVar3 = f;
        long jLongValue = ((Long) d68.getOrDefault(spaVar, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = cleanUpStoredHeartBeats(spaVar);
        }
        HashSet hashSet = new HashSet((Collection) d68.getOrDefault(spaVar, aVar, new HashSet()));
        hashSet.add(str);
        spaVar.set(aVar, hashSet);
        spaVar.set(aVar3, Long.valueOf(jLongValue + 1));
        spaVar.set(aVar2, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ u1h lambda$updateGlobalHeartBeat$3(long j, spa spaVar) {
        spaVar.set(c, Long.valueOf(j));
        return null;
    }

    private synchronized void removeStoredDate(spa spaVar, String str) {
        try {
            jrc.a<Set<String>> storedUserAgentString = getStoredUserAgentString(spaVar, str);
            if (storedUserAgentString == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) d68.getOrDefault(spaVar, storedUserAgentString, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                spaVar.remove(storedUserAgentString);
            } else {
                spaVar.set(storedUserAgentString, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void updateStoredUserAgent(spa spaVar, jrc.a<Set<String>> aVar, String str) {
        removeStoredDate(spaVar, str);
        HashSet hashSet = new HashSet((Collection) d68.getOrDefault(spaVar, aVar, new HashSet()));
        hashSet.add(str);
        spaVar.set(aVar, hashSet);
    }

    public synchronized void e() {
        this.a.editSync(new gm6() { // from class: s67
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return this.a.lambda$deleteAllHeartBeats$0((spa) obj);
            }
        });
    }

    public synchronized List<w67> f() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            for (Map.Entry<jrc.a<?>, Object> entry : this.a.getAllSync().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(formattedDate);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(w67.create(entry.getKey().getName(), new ArrayList(hashSet)));
                    }
                }
            }
            n(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    @fpd({fpd.a.TESTS})
    @mkh
    public int g() {
        return ((Long) this.a.getSync(f, 0L)).intValue();
    }

    public synchronized long h() {
        return ((Long) this.a.getSync(c, -1L)).longValue();
    }

    public synchronized boolean i(long j, long j2) {
        return getFormattedDate(j).equals(getFormattedDate(j2));
    }

    public synchronized void j() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.a.editSync(new gm6() { // from class: t67
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return this.a.lambda$postHeartBeatCleanUp$1(formattedDate, (spa) obj);
            }
        });
    }

    public synchronized boolean k(long j) {
        return l(c, j);
    }

    public synchronized boolean l(jrc.a<Long> aVar, long j) {
        if (i(((Long) this.a.getSync(aVar, -1L)).longValue(), j)) {
            return false;
        }
        this.a.putSync(aVar, Long.valueOf(j));
        return true;
    }

    public synchronized void m(long j, final String str) {
        final String formattedDate = getFormattedDate(j);
        final jrc.a<Set<String>> aVarStringSetKey = orc.stringSetKey(str);
        this.a.editSync(new gm6() { // from class: r67
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return this.a.lambda$storeHeartBeat$2(formattedDate, str, aVarStringSetKey, (spa) obj);
            }
        });
    }

    public synchronized void n(final long j) {
        this.a.editSync(new gm6() { // from class: u67
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return v67.lambda$updateGlobalHeartBeat$3(j, (spa) obj);
            }
        });
    }

    @fpd({fpd.a.TESTS})
    @mkh
    public v67(c68 c68Var) {
        this.a = c68Var;
    }
}
