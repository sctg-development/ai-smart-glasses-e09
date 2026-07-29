package defpackage;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rq8 implements rk1 {
    public final long a;
    public final TreeSet<bl1> b = new TreeSet<>(new Comparator() { // from class: qq8
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return rq8.compare((bl1) obj, (bl1) obj2);
        }
    });
    public long c;

    public rq8(long j) {
        this.a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int compare(bl1 bl1Var, bl1 bl1Var2) {
        long j = bl1Var.f;
        long j2 = bl1Var2.f;
        if (j - j2 == 0) {
            return bl1Var.compareTo(bl1Var2);
        }
        return j < j2 ? -1 : 1;
    }

    private void evictCache(zj1 zj1Var, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            zj1Var.removeSpan(this.b.first());
        }
    }

    @Override // defpackage.rk1
    public void onCacheInitialized() {
    }

    @Override // zj1.b
    public void onSpanAdded(zj1 zj1Var, bl1 bl1Var) {
        this.b.add(bl1Var);
        this.c += bl1Var.c;
        evictCache(zj1Var, 0L);
    }

    @Override // zj1.b
    public void onSpanRemoved(zj1 zj1Var, bl1 bl1Var) {
        this.b.remove(bl1Var);
        this.c -= bl1Var.c;
    }

    @Override // zj1.b
    public void onSpanTouched(zj1 zj1Var, bl1 bl1Var, bl1 bl1Var2) {
        onSpanRemoved(zj1Var, bl1Var);
        onSpanAdded(zj1Var, bl1Var2);
    }

    @Override // defpackage.rk1
    public void onStartFile(zj1 zj1Var, String str, long j, long j2) {
        if (j2 != -1) {
            evictCache(zj1Var, j2);
        }
    }

    @Override // defpackage.rk1
    public boolean requiresCacheSpanTouches() {
        return true;
    }
}
