package defpackage;

import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public abstract class gf6<K, V> extends ch6 implements ak1<K, V> {

    public static abstract class a<K, V> extends gf6<K, V> {
        public final ak1<K, V> a;

        public a(ak1<K, V> delegate) {
            this.a = (ak1) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.gf6, defpackage.ch6
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ak1<K, V> m() {
            return this.a;
        }
    }

    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a */
    public abstract ak1<K, V> m();

    @Override // defpackage.ak1
    public ConcurrentMap<K, V> asMap() {
        return m().asMap();
    }

    @Override // defpackage.ak1
    public void cleanUp() {
        m().cleanUp();
    }

    @Override // defpackage.ak1
    public V get(K key, Callable<? extends V> valueLoader) throws ExecutionException {
        return m().get(key, valueLoader);
    }

    @Override // defpackage.ak1
    public uk7<K, V> getAllPresent(Iterable<? extends Object> keys) {
        return m().getAllPresent(keys);
    }

    @Override // defpackage.ak1
    @tv1
    public V getIfPresent(Object key) {
        return m().getIfPresent(key);
    }

    @Override // defpackage.ak1
    public void invalidate(Object key) {
        m().invalidate(key);
    }

    @Override // defpackage.ak1
    public void invalidateAll(Iterable<? extends Object> keys) {
        m().invalidateAll(keys);
    }

    @Override // defpackage.ak1
    public void put(K key, V value) {
        m().put(key, value);
    }

    @Override // defpackage.ak1
    public void putAll(Map<? extends K, ? extends V> m) {
        m().putAll(m);
    }

    @Override // defpackage.ak1
    public long size() {
        return m().size();
    }

    @Override // defpackage.ak1
    public cl1 stats() {
        return m().stats();
    }

    @Override // defpackage.ak1
    public void invalidateAll() {
        m().invalidateAll();
    }
}
