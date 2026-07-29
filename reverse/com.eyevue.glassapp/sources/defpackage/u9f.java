package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SourceInformationGroupDataIterator\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4151:1\n33#2,6:4152\n1#3:4158\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SourceInformationGroupDataIterator\n*L\n3681#1:4152,6\n*E\n"})
public final class u9f implements Iterable<Object>, Iterator<Object>, cc8 {

    @dza
    public final d5f a;
    public final int b;
    public final int c;
    public final int d;

    @dza
    public final c11 e;
    public int f;

    public u9f(@dza d5f d5fVar, int i, @dza dz6 dz6Var) {
        this.a = d5fVar;
        int iDataAnchor = f5f.dataAnchor(d5fVar.getGroups(), i);
        this.b = iDataAnchor;
        this.c = dz6Var.getDataStartOffset();
        int dataEndOffset = dz6Var.getDataEndOffset();
        if (dataEndOffset <= 0) {
            int i2 = i + 1;
            dataEndOffset = (i2 < d5fVar.getGroupsSize() ? f5f.dataAnchor(d5fVar.getGroups(), i2) : d5fVar.getSlotsSize()) - iDataAnchor;
        }
        this.d = dataEndOffset;
        c11 c11Var = new c11();
        ArrayList<Object> groups = dz6Var.getGroups();
        if (groups != null) {
            int size = groups.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = groups.get(i3);
                if (obj instanceof dz6) {
                    dz6 dz6Var2 = (dz6) obj;
                    c11Var.setRange(dz6Var2.getDataStartOffset(), dz6Var2.getDataEndOffset());
                }
            }
        }
        this.e = c11Var;
        this.f = c11Var.nextClear(this.c);
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f < this.d;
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
        int i2 = this.f;
        Object obj = (i2 < 0 || i2 >= i) ? null : this.a.getSlots()[this.b + this.f];
        this.f = this.e.nextClear(this.f + 1);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
