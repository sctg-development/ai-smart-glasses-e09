package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bsg<E> {
    public static final int c = 8;

    @dza
    public Object[] a = yrg.d.getEMPTY$runtime_release().getBuffer();
    public int b;

    public static /* synthetic */ void reset$default(bsg bsgVar, Object[] objArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        bsgVar.reset(objArr, i);
    }

    public final E currentElement() {
        ic2.m2282assert(hasNextElement());
        return (E) this.a[this.b];
    }

    @dza
    public final yrg<? extends E> currentNode() {
        ic2.m2282assert(hasNextNode());
        Object obj = this.a[this.b];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeIterator>");
        return (yrg) obj;
    }

    public final boolean hasNextCell() {
        return this.b < this.a.length;
    }

    public final boolean hasNextElement() {
        return hasNextCell() && !(this.a[this.b] instanceof yrg);
    }

    public final boolean hasNextNode() {
        return hasNextCell() && (this.a[this.b] instanceof yrg);
    }

    public final void moveToNextCell() {
        ic2.m2282assert(hasNextCell());
        this.b++;
    }

    public final E nextElement() {
        ic2.m2282assert(hasNextElement());
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        return (E) objArr[i];
    }

    public final void reset(@dza Object[] objArr, int i) {
        this.a = objArr;
        this.b = i;
    }
}
