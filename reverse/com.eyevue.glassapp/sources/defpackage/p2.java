package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public abstract class p2<K, V> extends n0<K, V> implements tz8<K, V> {
    @Override // defpackage.tz8, defpackage.bn6
    public final V apply(K key) {
        return getUnchecked(key);
    }

    @Override // defpackage.tz8
    public uk7<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
        LinkedHashMap linkedHashMapNewLinkedHashMap = lg9.newLinkedHashMap();
        for (K k : keys) {
            if (!linkedHashMapNewLinkedHashMap.containsKey(k)) {
                linkedHashMapNewLinkedHashMap.put(k, get(k));
            }
        }
        return uk7.copyOf((Map) linkedHashMapNewLinkedHashMap);
    }

    @Override // defpackage.tz8
    @vn1
    public V getUnchecked(K key) {
        try {
            return get(key);
        } catch (ExecutionException e) {
            throw new h0h(e.getCause());
        }
    }

    @Override // defpackage.tz8
    public void refresh(K key) {
        throw new UnsupportedOperationException();
    }
}
