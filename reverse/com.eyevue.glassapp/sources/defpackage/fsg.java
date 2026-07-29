package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class fsg<K, V> extends zrg<K, V, Map.Entry<K, V>> {
    public static final int f = 8;

    @dza
    public final aac<K, V> e;

    public fsg(@dza aac<K, V> aacVar) {
        this.e = aacVar;
    }

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        ic2.m2282assert(hasNextKey());
        c(b() + 2);
        return new hpa(this.e, a()[b() - 2], a()[b() - 1]);
    }
}
