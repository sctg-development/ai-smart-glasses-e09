package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class d04<E> extends am7<E> {
    public final transient am7<E> f;

    public d04(am7<E> forward) {
        this.f = forward;
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        return this.f.count(element);
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> firstEntry() {
        return this.f.lastEntry();
    }

    @Override // defpackage.cl7
    public nna.a<E> g(int index) {
        return this.f.entrySet().asList().reverse().get(index);
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return this.f.isPartialView();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> lastEntry() {
        return this.f.firstEntry();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        return this.f.size();
    }

    @Override // defpackage.am7, defpackage.cl7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.am7, defpackage.a9f
    public am7<E> descendingMultiset() {
        return this.f;
    }

    @Override // defpackage.am7, defpackage.a9f
    public am7<E> headMultiset(E upperBound, oa1 boundType) {
        return this.f.tailMultiset((Object) upperBound, boundType).descendingMultiset();
    }

    @Override // defpackage.am7, defpackage.a9f
    public am7<E> tailMultiset(E lowerBound, oa1 boundType) {
        return this.f.headMultiset((Object) lowerBound, boundType).descendingMultiset();
    }

    @Override // defpackage.am7, defpackage.cl7, defpackage.nna
    public bm7<E> elementSet() {
        return this.f.elementSet().descendingSet();
    }
}
