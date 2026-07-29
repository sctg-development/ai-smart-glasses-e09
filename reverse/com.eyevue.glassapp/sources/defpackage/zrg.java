package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class zrg<K, V, T> implements Iterator<T>, cc8 {
    public static final int d = 8;

    @dza
    public Object[] a = xrg.e.getEMPTY$runtime_release().getBuffer$runtime_release();
    public int b;
    public int c;

    @dza
    public final Object[] a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final void c(int i) {
        this.c = i;
    }

    public final K currentKey() {
        ic2.m2282assert(hasNextKey());
        return (K) this.a[this.c];
    }

    @dza
    public final xrg<? extends K, ? extends V> currentNode() {
        ic2.m2282assert(hasNextNode());
        Object obj = this.a[this.c];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (xrg) obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return hasNextKey();
    }

    public final boolean hasNextKey() {
        return this.c < this.b;
    }

    public final boolean hasNextNode() {
        ic2.m2282assert(this.c >= this.b);
        return this.c < this.a.length;
    }

    public final void moveToNextKey() {
        ic2.m2282assert(hasNextKey());
        this.c += 2;
    }

    public final void moveToNextNode() {
        ic2.m2282assert(hasNextNode());
        this.c++;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void reset(@dza Object[] objArr, int i, int i2) {
        this.a = objArr;
        this.b = i;
        this.c = i2;
    }

    public final void reset(@dza Object[] objArr, int i) {
        reset(objArr, i, 0);
    }
}
