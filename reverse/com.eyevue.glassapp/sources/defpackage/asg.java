package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 4)
public final class asg<K, V> extends zrg<K, V, Map.Entry<? extends K, ? extends V>> {
    public static final int e = 0;

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        ic2.m2282assert(hasNextKey());
        c(b() + 2);
        return new ef9(a()[b() - 2], a()[b() - 1]);
    }
}
