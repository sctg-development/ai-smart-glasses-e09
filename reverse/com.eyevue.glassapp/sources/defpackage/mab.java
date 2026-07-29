package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface mab<K, V> extends Map<K, V> {

    public static abstract class a<T extends mab<K, V>, K, V> {
        public abstract void onMapChanged(T sender, K key);
    }

    void addOnMapChangedCallback(a<? extends mab<K, V>, K, V> callback);

    void removeOnMapChangedCallback(a<? extends mab<K, V>, K, V> callback);
}
