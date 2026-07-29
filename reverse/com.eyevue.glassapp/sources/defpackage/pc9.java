package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class pc9<K, V> {

    @dza
    public final LinkedHashMap<K, V> a;

    public pc9() {
        this(0, 0.0f, 3, null);
    }

    @k1b
    public final V get(@dza K k) {
        t08.checkNotNullParameter(k, "key");
        return this.a.get(k);
    }

    @dza
    public final Set<Map.Entry<K, V>> getEntries() {
        Set<Map.Entry<K, V>> setEntrySet = this.a.entrySet();
        t08.checkNotNullExpressionValue(setEntrySet, "map.entries");
        return setEntrySet;
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @k1b
    public final V put(@dza K k, @dza V v) {
        t08.checkNotNullParameter(k, "key");
        t08.checkNotNullParameter(v, "value");
        return this.a.put(k, v);
    }

    @k1b
    public final V remove(@dza K k) {
        t08.checkNotNullParameter(k, "key");
        return this.a.remove(k);
    }

    public pc9(int i, float f) {
        this.a = new LinkedHashMap<>(i, f, true);
    }

    public /* synthetic */ pc9(int i, float f, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 16 : i, (i2 & 2) != 0 ? 0.75f : f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pc9(@dza pc9<? extends K, V> pc9Var) {
        this(0, 0.0f, 3, null);
        t08.checkNotNullParameter(pc9Var, "original");
        for (Map.Entry<? extends K, V> entry : pc9Var.getEntries()) {
            put(entry.getKey(), entry.getValue());
        }
    }
}
