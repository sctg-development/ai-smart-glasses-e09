package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ntg implements npf {
    public final itg a;
    public final long[] b;
    public final Map<String, mtg> c;
    public final Map<String, ktg> d;
    public final Map<String, String> e;

    public ntg(itg itgVar, Map<String, mtg> map, Map<String, ktg> map2, Map<String, String> map3) {
        this.a = itgVar;
        this.d = map2;
        this.e = map3;
        this.c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.b = itgVar.getEventTimesUs();
    }

    @mkh
    public Map<String, mtg> a() {
        return this.c;
    }

    @mkh
    public itg b() {
        return this.a;
    }

    @Override // defpackage.npf
    public List<d93> getCues(long j) {
        return this.a.getCues(j, this.c, this.d, this.e);
    }

    @Override // defpackage.npf
    public long getEventTime(int i) {
        return this.b[i];
    }

    @Override // defpackage.npf
    public int getEventTimeCount() {
        return this.b.length;
    }

    @Override // defpackage.npf
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = x8h.binarySearchCeil(this.b, j, false, false);
        if (iBinarySearchCeil < this.b.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
