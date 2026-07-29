package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 4)
public final class gsg<K, V> extends zrg<K, V, V> {
    public static final int e = 0;

    @Override // java.util.Iterator
    public V next() {
        ic2.m2282assert(hasNextKey());
        c(b() + 2);
        return (V) a()[b() - 1];
    }
}
