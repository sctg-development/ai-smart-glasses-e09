package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,222:1\n1208#2:223\n1187#2,2:224\n523#3:226\n523#3:227\n523#3:228\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n*L\n104#1:223\n104#1:224,2\n156#1:226\n158#1:227\n175#1:228\n*E\n"})
@ddf(parameters = 0)
@u55
public final class xoa<T> implements d08<T> {
    public static final int d = 8;

    @dza
    public final pqa<d08.a<T>> a = new pqa<>(new d08.a[16], 0);
    public int b;

    @k1b
    public d08.a<? extends T> c;

    private final void checkIndexBounds(int i) {
        if (i < 0 || i >= getSize()) {
            throw new IndexOutOfBoundsException("Index " + i + ", size " + getSize());
        }
    }

    private final boolean contains(d08.a<? extends T> aVar, int i) {
        return i < aVar.getStartIndex() + aVar.getSize() && aVar.getStartIndex() <= i;
    }

    private final d08.a<T> getIntervalForIndex(int i) {
        d08.a<? extends T> aVar = this.c;
        if (aVar != null && contains(aVar, i)) {
            return aVar;
        }
        pqa<d08.a<T>> pqaVar = this.a;
        d08.a aVar2 = (d08.a<? extends T>) pqaVar.getContent()[e08.binarySearch(pqaVar, i)];
        this.c = aVar2;
        return aVar2;
    }

    public final void addInterval(int i, T t) {
        if (i < 0) {
            throw new IllegalArgumentException(("size should be >=0, but was " + i).toString());
        }
        if (i == 0) {
            return;
        }
        d08.a<T> aVar = new d08.a<>(getSize(), i, t);
        this.b = getSize() + i;
        this.a.add(aVar);
    }

    @Override // defpackage.d08
    public void forEach(int i, int i2, @dza gm6<? super d08.a<? extends T>, u1h> gm6Var) {
        checkIndexBounds(i);
        checkIndexBounds(i2);
        if (i2 < i) {
            throw new IllegalArgumentException(("toIndex (" + i2 + ") should be not smaller than fromIndex (" + i + ')').toString());
        }
        int iBinarySearch = e08.binarySearch(this.a, i);
        int startIndex = this.a.getContent()[iBinarySearch].getStartIndex();
        while (startIndex <= i2) {
            d08.a<T> aVar = this.a.getContent()[iBinarySearch];
            gm6Var.invoke(aVar);
            startIndex += aVar.getSize();
            iBinarySearch++;
        }
    }

    @Override // defpackage.d08
    @dza
    public d08.a<T> get(int i) {
        checkIndexBounds(i);
        return getIntervalForIndex(i);
    }

    @Override // defpackage.d08
    public int getSize() {
        return this.b;
    }
}
