package defpackage;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes4.dex */
@d17
@mp4
public final class chd<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {
    private static final long serialVersionUID = 0;
    public final xgd a;

    private chd(@tv1 K key, @tv1 V value, xgd cause) {
        super(key, value);
        this.a = (xgd) bqc.checkNotNull(cause);
    }

    public static <K, V> chd<K, V> create(@tv1 K key, @tv1 V value, xgd cause) {
        return new chd<>(key, value, cause);
    }

    public xgd getCause() {
        return this.a;
    }

    public boolean wasEvicted() {
        return this.a.a();
    }
}
