package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
public abstract class n0<K, V> implements ak1<K, V> {

    public static final class a implements b {
        public final b79 a = c79.create();
        public final b79 b = c79.create();
        public final b79 c = c79.create();
        public final b79 d = c79.create();
        public final b79 e = c79.create();
        public final b79 f = c79.create();

        private static long negativeToMaxValue(long value) {
            if (value >= 0) {
                return value;
            }
            return Long.MAX_VALUE;
        }

        public void incrementBy(b other) {
            cl1 cl1VarSnapshot = other.snapshot();
            this.a.add(cl1VarSnapshot.hitCount());
            this.b.add(cl1VarSnapshot.missCount());
            this.c.add(cl1VarSnapshot.loadSuccessCount());
            this.d.add(cl1VarSnapshot.loadExceptionCount());
            this.e.add(cl1VarSnapshot.totalLoadTime());
            this.f.add(cl1VarSnapshot.evictionCount());
        }

        @Override // n0.b
        public void recordEviction() {
            this.f.increment();
        }

        @Override // n0.b
        public void recordHits(int count) {
            this.a.add(count);
        }

        @Override // n0.b
        public void recordLoadException(long loadTime) {
            this.d.increment();
            this.e.add(loadTime);
        }

        @Override // n0.b
        public void recordLoadSuccess(long loadTime) {
            this.c.increment();
            this.e.add(loadTime);
        }

        @Override // n0.b
        public void recordMisses(int count) {
            this.b.add(count);
        }

        @Override // n0.b
        public cl1 snapshot() {
            return new cl1(negativeToMaxValue(this.a.sum()), negativeToMaxValue(this.b.sum()), negativeToMaxValue(this.c.sum()), negativeToMaxValue(this.d.sum()), negativeToMaxValue(this.e.sum()), negativeToMaxValue(this.f.sum()));
        }
    }

    public interface b {
        void recordEviction();

        void recordHits(int count);

        void recordLoadException(long loadTime);

        void recordLoadSuccess(long loadTime);

        void recordMisses(int count);

        cl1 snapshot();
    }

    @Override // defpackage.ak1
    public ConcurrentMap<K, V> asMap() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public void cleanUp() {
    }

    @Override // defpackage.ak1
    public V get(K key, Callable<? extends V> valueLoader) throws ExecutionException {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public uk7<K, V> getAllPresent(Iterable<? extends Object> keys) {
        V ifPresent;
        LinkedHashMap linkedHashMapNewLinkedHashMap = lg9.newLinkedHashMap();
        for (Object obj : keys) {
            if (!linkedHashMapNewLinkedHashMap.containsKey(obj) && (ifPresent = getIfPresent(obj)) != null) {
                linkedHashMapNewLinkedHashMap.put(obj, ifPresent);
            }
        }
        return uk7.copyOf((Map) linkedHashMapNewLinkedHashMap);
    }

    @Override // defpackage.ak1
    public void invalidate(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public void invalidateAll(Iterable<? extends Object> keys) {
        Iterator<? extends Object> it = keys.iterator();
        while (it.hasNext()) {
            invalidate(it.next());
        }
    }

    @Override // defpackage.ak1
    public void put(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public void putAll(Map<? extends K, ? extends V> m) {
        for (Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // defpackage.ak1
    public long size() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public cl1 stats() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ak1
    public void invalidateAll() {
        throw new UnsupportedOperationException();
    }
}
