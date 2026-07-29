package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class fc9<T, Y> {
    public final Map<T, a<Y>> a = new LinkedHashMap(100, 0.75f, true);
    public final long b;
    public long c;
    public long d;

    public static final class a<Y> {
        public final Y a;
        public final int b;

        public a(Y y, int i) {
            this.a = y;
            this.b = i;
        }
    }

    public fc9(long j) {
        this.b = j;
        this.c = j;
    }

    private void evict() {
        d(this.c);
    }

    public synchronized int a() {
        return this.a.size();
    }

    public int b(@l1b Y y) {
        return 1;
    }

    public void c(@kya T t, @l1b Y y) {
    }

    public void clearMemory() {
        d(0L);
    }

    public synchronized boolean contains(@kya T t) {
        return this.a.containsKey(t);
    }

    public synchronized void d(long j) {
        while (this.d > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.d -= (long) value.b;
            T key = next.getKey();
            it.remove();
            c(key, value.a);
        }
    }

    @l1b
    public synchronized Y get(@kya T t) {
        a<Y> aVar;
        aVar = this.a.get(t);
        return aVar != null ? aVar.a : null;
    }

    public synchronized long getCurrentSize() {
        return this.d;
    }

    public synchronized long getMaxSize() {
        return this.c;
    }

    @l1b
    public synchronized Y put(@kya T t, @l1b Y y) {
        int iB = b(y);
        long j = iB;
        if (j >= this.c) {
            c(t, y);
            return null;
        }
        if (y != null) {
            this.d += j;
        }
        a<Y> aVarPut = this.a.put(t, y == null ? null : new a<>(y, iB));
        if (aVarPut != null) {
            this.d -= (long) aVarPut.b;
            if (!aVarPut.a.equals(y)) {
                c(t, aVarPut.a);
            }
        }
        evict();
        return aVarPut != null ? aVarPut.a : null;
    }

    @l1b
    public synchronized Y remove(@kya T t) {
        a<Y> aVarRemove = this.a.remove(t);
        if (aVarRemove == null) {
            return null;
        }
        this.d -= (long) aVarRemove.b;
        return aVarRemove.a;
    }

    public synchronized void setSizeMultiplier(float f) {
        try {
            if (f < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.c = Math.round(this.b * f);
            evict();
        } catch (Throwable th) {
            throw th;
        }
    }
}
