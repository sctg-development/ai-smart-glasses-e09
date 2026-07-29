package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/DataIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4151:1\n1#2:4152\n*E\n"})
public final class wf3 implements Iterable<Object>, Iterator<Object>, cc8 {

    @dza
    public final d5f a;
    public final int b;
    public final int c;
    public int d;

    public wf3(@dza d5f d5fVar, int i) {
        this.a = d5fVar;
        int iDataAnchor = f5f.dataAnchor(d5fVar.getGroups(), i);
        this.b = iDataAnchor;
        int i2 = i + 1;
        this.c = i2 < d5fVar.getGroupsSize() ? f5f.dataAnchor(d5fVar.getGroups(), i2) : d5fVar.getSlotsSize();
        this.d = iDataAnchor;
    }

    public final int getEnd() {
        return this.c;
    }

    public final int getIndex() {
        return this.d;
    }

    public final int getStart() {
        return this.b;
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.d < this.c;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<Object> iterator() {
        return this;
    }

    @Override // java.util.Iterator
    @k1b
    public Object next() {
        int i = this.d;
        Object obj = (i < 0 || i >= this.a.getSlots().length) ? null : this.a.getSlots()[this.d];
        this.d++;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int i) {
        this.d = i;
    }
}
