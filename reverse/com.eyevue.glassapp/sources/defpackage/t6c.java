package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class t6c implements rbg {
    public static final int f = 10;
    public static final float g = 0.5f;
    public static final int h = 10;
    public final LinkedHashMap<qg3, Long> a;
    public final w4f b;
    public final float c;
    public final v22 d;
    public boolean e;

    public static class a<K, V> extends LinkedHashMap<K, V> {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.a;
        }
    }

    public t6c() {
        this(10, 0.5f);
    }

    @Override // defpackage.rbg
    public long getTimeToFirstByteEstimateUs() {
        return !this.e ? (long) this.b.getPercentile(this.c) : ij1.b;
    }

    @Override // defpackage.rbg
    public void onTransferInitializing(qg3 qg3Var) {
        this.a.remove(qg3Var);
        this.a.put(qg3Var, Long.valueOf(x8h.msToUs(this.d.elapsedRealtime())));
    }

    @Override // defpackage.rbg
    public void onTransferStart(qg3 qg3Var) {
        Long lRemove = this.a.remove(qg3Var);
        if (lRemove == null) {
            return;
        }
        this.b.addSample(1, x8h.msToUs(this.d.elapsedRealtime()) - lRemove.longValue());
        this.e = false;
    }

    @Override // defpackage.rbg
    public void reset() {
        this.b.reset();
        this.e = true;
    }

    public t6c(int i, float f2) {
        this(i, f2, v22.a);
    }

    @mkh
    public t6c(int i, float f2, v22 v22Var) {
        r80.checkArgument(i > 0 && f2 > 0.0f && f2 <= 1.0f);
        this.c = f2;
        this.d = v22Var;
        this.a = new a(10);
        this.b = new w4f(i);
        this.e = true;
    }
}
