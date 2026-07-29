package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class e75 implements rbg {
    public static final double e = 0.85d;
    public static final int f = 10;
    public final LinkedHashMap<qg3, Long> a;
    public final double b;
    public final v22 c;
    public long d;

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

    public e75() {
        this(0.85d, v22.a);
    }

    @Override // defpackage.rbg
    public long getTimeToFirstByteEstimateUs() {
        return this.d;
    }

    @Override // defpackage.rbg
    public void onTransferInitializing(qg3 qg3Var) {
        this.a.remove(qg3Var);
        this.a.put(qg3Var, Long.valueOf(x8h.msToUs(this.c.elapsedRealtime())));
    }

    @Override // defpackage.rbg
    public void onTransferStart(qg3 qg3Var) {
        Long lRemove = this.a.remove(qg3Var);
        if (lRemove == null) {
            return;
        }
        long jMsToUs = x8h.msToUs(this.c.elapsedRealtime()) - lRemove.longValue();
        long j = this.d;
        if (j == ij1.b) {
            this.d = jMsToUs;
        } else {
            double d = this.b;
            this.d = (long) ((j * d) + ((1.0d - d) * jMsToUs));
        }
    }

    @Override // defpackage.rbg
    public void reset() {
        this.d = ij1.b;
    }

    public e75(double d) {
        this(d, v22.a);
    }

    @mkh
    public e75(double d, v22 v22Var) {
        this.b = d;
        this.c = v22Var;
        this.a = new a(10);
        this.d = ij1.b;
    }
}
