package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface rac<K, V> extends vk7<K, V> {

    public interface a<K, V> extends Map<K, V>, ic8 {
        @dza
        rac<K, V> build();
    }

    @dza
    a<K, V> builder();

    @Override // java.util.Map
    @dza
    rac<K, V> clear();

    @Override // java.util.Map
    @dza
    rac<K, V> put(K k, V v);

    @Override // java.util.Map
    @dza
    rac<K, V> putAll(@dza Map<? extends K, ? extends V> map);

    @Override // java.util.Map
    @dza
    rac<K, V> remove(K k);

    @Override // java.util.Map
    @dza
    rac<K, V> remove(K k, V v);
}
