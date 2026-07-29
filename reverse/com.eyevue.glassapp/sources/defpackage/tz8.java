package defpackage;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
public interface tz8<K, V> extends ak1<K, V>, bn6<K, V> {
    @Override // defpackage.bn6
    @Deprecated
    V apply(K key);

    @Override // defpackage.ak1
    ConcurrentMap<K, V> asMap();

    @vn1
    V get(K key) throws ExecutionException;

    @vn1
    uk7<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException;

    @vn1
    V getUnchecked(K key);

    void refresh(K key);
}
