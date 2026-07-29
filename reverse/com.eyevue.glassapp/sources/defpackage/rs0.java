package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rs0 {
    public final Map<String, Long> a;
    public final Map<Integer, Long> b;
    public final Map<List<Pair<String, Integer>>, ps0> c;
    public final Random d;

    public rs0() {
        this(new Random());
    }

    private static <T> void addExclusion(T t, long j, Map<T, Long> map) {
        if (map.containsKey(t)) {
            j = Math.max(j, ((Long) x8h.castNonNull(map.get(t))).longValue());
        }
        map.put(t, Long.valueOf(j));
    }

    private List<ps0> applyExclusions(List<ps0> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        removeExpiredExclusions(jElapsedRealtime, this.a);
        removeExpiredExclusions(jElapsedRealtime, this.b);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ps0 ps0Var = list.get(i);
            if (!this.a.containsKey(ps0Var.b) && !this.b.containsKey(Integer.valueOf(ps0Var.c))) {
                arrayList.add(ps0Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int compareBaseUrl(ps0 ps0Var, ps0 ps0Var2) {
        int iCompare = Integer.compare(ps0Var.c, ps0Var2.c);
        return iCompare != 0 ? iCompare : ps0Var.b.compareTo(ps0Var2.b);
    }

    public static int getPriorityCount(List<ps0> list) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            hashSet.add(Integer.valueOf(list.get(i).c));
        }
        return hashSet.size();
    }

    private static <T> void removeExpiredExclusions(long j, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    private ps0 selectWeighted(List<ps0> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            i += list.get(i2).d;
        }
        int iNextInt = this.d.nextInt(i);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ps0 ps0Var = list.get(i4);
            i3 += ps0Var.d;
            if (iNextInt < i3) {
                return ps0Var;
            }
        }
        return (ps0) e48.getLast(list);
    }

    public void exclude(ps0 ps0Var, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        addExclusion(ps0Var.b, jElapsedRealtime, this.a);
        int i = ps0Var.c;
        if (i != Integer.MIN_VALUE) {
            addExclusion(Integer.valueOf(i), jElapsedRealtime, this.b);
        }
    }

    public int getPriorityCountAfterExclusion(List<ps0> list) {
        HashSet hashSet = new HashSet();
        List<ps0> listApplyExclusions = applyExclusions(list);
        for (int i = 0; i < listApplyExclusions.size(); i++) {
            hashSet.add(Integer.valueOf(listApplyExclusions.get(i).c));
        }
        return hashSet.size();
    }

    public void reset() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
    }

    @l1b
    public ps0 selectBaseUrl(List<ps0> list) {
        List<ps0> listApplyExclusions = applyExclusions(list);
        if (listApplyExclusions.size() < 2) {
            return (ps0) e48.getFirst(listApplyExclusions, null);
        }
        Collections.sort(listApplyExclusions, new Comparator() { // from class: qs0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return rs0.compareBaseUrl((ps0) obj, (ps0) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i = listApplyExclusions.get(0).c;
        for (int i2 = 0; i2 < listApplyExclusions.size(); i2++) {
            ps0 ps0Var = listApplyExclusions.get(i2);
            if (i != ps0Var.c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return listApplyExclusions.get(0);
            }
            arrayList.add(new Pair(ps0Var.b, Integer.valueOf(ps0Var.d)));
        }
        ps0 ps0Var2 = this.c.get(arrayList);
        if (ps0Var2 != null) {
            return ps0Var2;
        }
        ps0 ps0VarSelectWeighted = selectWeighted(listApplyExclusions.subList(0, arrayList.size()));
        this.c.put(arrayList, ps0VarSelectWeighted);
        return ps0VarSelectWeighted;
    }

    @mkh
    public rs0(Random random) {
        this.c = new HashMap();
        this.d = random;
        this.a = new HashMap();
        this.b = new HashMap();
    }
}
