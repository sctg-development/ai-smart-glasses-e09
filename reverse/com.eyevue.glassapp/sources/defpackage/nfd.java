package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class nfd<E> extends am7<E> {
    public static final long[] H = {0};
    public static final am7<?> L = new nfd(wqb.natural());
    public final transient int C;
    public final transient int F;

    @nkh
    public final transient ofd<E> f;
    public final transient long[] m;

    public nfd(Comparator<? super E> comparator) {
        this.f = bm7.l(comparator);
        this.m = H;
        this.C = 0;
        this.F = 0;
    }

    private int getCount(int index) {
        long[] jArr = this.m;
        int i = this.C;
        return (int) (jArr[(i + index) + 1] - jArr[i + index]);
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        int iIndexOf = this.f.indexOf(element);
        if (iIndexOf >= 0) {
            return getCount(iIndexOf);
        }
        return 0;
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return g(0);
    }

    @Override // defpackage.cl7
    public nna.a<E> g(int index) {
        return ona.immutableEntry(this.f.asList().get(index), getCount(index));
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return this.C > 0 || this.F < this.m.length - 1;
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return g(this.F - 1);
    }

    public am7<E> n(int from, int to) {
        bqc.checkPositionIndexes(from, to, this.F);
        if (from == to) {
            return am7.m(comparator());
        }
        return (from == 0 && to == this.F) ? this : new nfd(this.f.r(from, to), this.m, this.C + from, to - from);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        long[] jArr = this.m;
        int i = this.C;
        return y08.saturatedCast(jArr[this.F + i] - jArr[i]);
    }

    @Override // defpackage.am7, defpackage.cl7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.am7, defpackage.a9f
    public am7<E> headMultiset(E upperBound, oa1 boundType) {
        return n(0, this.f.s(upperBound, bqc.checkNotNull(boundType) == oa1.CLOSED));
    }

    @Override // defpackage.am7, defpackage.a9f
    public am7<E> tailMultiset(E lowerBound, oa1 boundType) {
        return n(this.f.t(lowerBound, bqc.checkNotNull(boundType) == oa1.CLOSED), this.F);
    }

    @Override // defpackage.am7, defpackage.cl7, defpackage.nna
    public bm7<E> elementSet() {
        return this.f;
    }

    public nfd(ofd<E> elementSet, long[] cumulativeCounts, int offset, int length) {
        this.f = elementSet;
        this.m = cumulativeCounts;
        this.C = offset;
        this.F = length;
    }
}
