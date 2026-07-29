package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public class kk7<K, V> extends y2<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    @kzb
    public final K a;

    @kzb
    public final V b;

    public kk7(@kzb K key, @kzb V value) {
        this.a = key;
        this.b = value;
    }

    @Override // defpackage.y2, java.util.Map.Entry
    @kzb
    public final K getKey() {
        return this.a;
    }

    @Override // defpackage.y2, java.util.Map.Entry
    @kzb
    public final V getValue() {
        return this.b;
    }

    @Override // defpackage.y2, java.util.Map.Entry
    @kzb
    public final V setValue(@kzb V value) {
        throw new UnsupportedOperationException();
    }
}
