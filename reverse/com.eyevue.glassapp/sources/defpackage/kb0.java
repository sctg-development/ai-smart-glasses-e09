package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@d17
@i48
@kp4
public final class kb0<K> implements Serializable {
    public final ConcurrentHashMap<K, AtomicLong> a;

    @tv1
    @jm8
    public transient Map<K, Long> b;

    public class a implements bn6<AtomicLong, Long> {
        public a() {
        }

        @Override // defpackage.bn6
        public Long apply(AtomicLong atomic) {
            return Long.valueOf(atomic.get());
        }
    }

    private kb0(ConcurrentHashMap<K, AtomicLong> map) {
        this.a = (ConcurrentHashMap) bqc.checkNotNull(map);
    }

    public static <K> kb0<K> create() {
        return new kb0<>(new ConcurrentHashMap());
    }

    private Map<K, Long> createAsMap() {
        return Collections.unmodifiableMap(lg9.transformValues(this.a, new a()));
    }

    public long a(K key, long newValue) {
        AtomicLong atomicLongPutIfAbsent;
        do {
            atomicLongPutIfAbsent = this.a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.a.putIfAbsent(key, new AtomicLong(newValue))) == null) {
                return 0L;
            }
            long j = atomicLongPutIfAbsent.get();
            if (j != 0) {
                return j;
            }
        } while (!this.a.replace(key, atomicLongPutIfAbsent, new AtomicLong(newValue)));
        return 0L;
    }

    @vn1
    public long addAndGet(K key, long delta) {
        AtomicLong atomicLongPutIfAbsent;
        long j;
        long j2;
        do {
            atomicLongPutIfAbsent = this.a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.a.putIfAbsent(key, new AtomicLong(delta))) == null) {
                return delta;
            }
            do {
                j = atomicLongPutIfAbsent.get();
                if (j != 0) {
                    j2 = j + delta;
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j, j2));
            return j2;
        } while (!this.a.replace(key, atomicLongPutIfAbsent, new AtomicLong(delta)));
        return delta;
    }

    public Map<K, Long> asMap() {
        Map<K, Long> map = this.b;
        if (map != null) {
            return map;
        }
        Map<K, Long> mapCreateAsMap = createAsMap();
        this.b = mapCreateAsMap;
        return mapCreateAsMap;
    }

    public boolean b(K key, long value) {
        AtomicLong atomicLong = this.a.get(key);
        if (atomicLong == null) {
            return false;
        }
        long j = atomicLong.get();
        if (j != value) {
            return false;
        }
        if (j != 0 && !atomicLong.compareAndSet(j, 0L)) {
            return false;
        }
        this.a.remove(key, atomicLong);
        return true;
    }

    public boolean c(K key, long expectedOldValue, long newValue) {
        if (expectedOldValue == 0) {
            return a(key, newValue) == 0;
        }
        AtomicLong atomicLong = this.a.get(key);
        if (atomicLong == null) {
            return false;
        }
        return atomicLong.compareAndSet(expectedOldValue, newValue);
    }

    public void clear() {
        this.a.clear();
    }

    public boolean containsKey(Object key) {
        return this.a.containsKey(key);
    }

    @vn1
    public long decrementAndGet(K key) {
        return addAndGet(key, -1L);
    }

    public long get(K key) {
        AtomicLong atomicLong = this.a.get(key);
        if (atomicLong == null) {
            return 0L;
        }
        return atomicLong.get();
    }

    @vn1
    public long getAndAdd(K key, long delta) {
        AtomicLong atomicLongPutIfAbsent;
        long j;
        do {
            atomicLongPutIfAbsent = this.a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.a.putIfAbsent(key, new AtomicLong(delta))) == null) {
                return 0L;
            }
            do {
                j = atomicLongPutIfAbsent.get();
                if (j == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j, j + delta));
            return j;
        } while (!this.a.replace(key, atomicLongPutIfAbsent, new AtomicLong(delta)));
        return 0L;
    }

    @vn1
    public long getAndDecrement(K key) {
        return getAndAdd(key, -1L);
    }

    @vn1
    public long getAndIncrement(K key) {
        return getAndAdd(key, 1L);
    }

    @vn1
    public long incrementAndGet(K key) {
        return addAndGet(key, 1L);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @vn1
    public long put(K key, long newValue) {
        AtomicLong atomicLongPutIfAbsent;
        long j;
        do {
            atomicLongPutIfAbsent = this.a.get(key);
            if (atomicLongPutIfAbsent == null && (atomicLongPutIfAbsent = this.a.putIfAbsent(key, new AtomicLong(newValue))) == null) {
                return 0L;
            }
            do {
                j = atomicLongPutIfAbsent.get();
                if (j == 0) {
                }
            } while (!atomicLongPutIfAbsent.compareAndSet(j, newValue));
            return j;
        } while (!this.a.replace(key, atomicLongPutIfAbsent, new AtomicLong(newValue)));
        return 0L;
    }

    public void putAll(Map<? extends K, ? extends Long> m) {
        for (Map.Entry<? extends K, ? extends Long> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue().longValue());
        }
    }

    @vn1
    public long remove(K key) {
        long j;
        AtomicLong atomicLong = this.a.get(key);
        if (atomicLong == null) {
            return 0L;
        }
        do {
            j = atomicLong.get();
            if (j == 0) {
                break;
            }
        } while (!atomicLong.compareAndSet(j, 0L));
        this.a.remove(key, atomicLong);
        return j;
    }

    public void removeAllZeros() {
        Iterator<Map.Entry<K, AtomicLong>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            AtomicLong value = it.next().getValue();
            if (value != null && value.get() == 0) {
                it.remove();
            }
        }
    }

    @vn1
    public boolean removeIfZero(K key) {
        return b(key, 0L);
    }

    public int size() {
        return this.a.size();
    }

    public long sum() {
        Iterator<AtomicLong> it = this.a.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().get();
        }
        return j;
    }

    public String toString() {
        return this.a.toString();
    }

    public static <K> kb0<K> create(Map<? extends K, ? extends Long> m) {
        kb0<K> kb0VarCreate = create();
        kb0VarCreate.putAll(m);
        return kb0VarCreate;
    }
}
