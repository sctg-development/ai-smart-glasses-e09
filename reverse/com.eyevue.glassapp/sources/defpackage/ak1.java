package defpackage;

import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
@ma4("Use CacheBuilder.newBuilder().build()")
public interface ak1<K, V> {
    ConcurrentMap<K, V> asMap();

    void cleanUp();

    @vn1
    V get(K key, Callable<? extends V> loader) throws ExecutionException;

    uk7<K, V> getAllPresent(Iterable<? extends Object> keys);

    @vn1
    @tv1
    V getIfPresent(@be2("K") Object key);

    void invalidate(@be2("K") Object key);

    void invalidateAll();

    void invalidateAll(Iterable<? extends Object> keys);

    void put(K key, V value);

    void putAll(Map<? extends K, ? extends V> m);

    long size();

    cl1 stats();
}
