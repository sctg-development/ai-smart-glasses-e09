package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 4)
public final class csg<K, V> extends zrg<K, V, K> {
    public static final int e = 0;

    @Override // java.util.Iterator
    public K next() {
        ic2.m2282assert(hasNextKey());
        c(b() + 2);
        return (K) a()[b() - 2];
    }
}
