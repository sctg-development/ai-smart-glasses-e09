package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class k57<E> extends v2<E> {

    @g17
    @i48
    private static final long serialVersionUID = 0;

    public k57(int distinctElements) {
        super(distinctElements);
    }

    public static <E> k57<E> create() {
        return create(3);
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public /* bridge */ /* synthetic */ boolean contains(@tv1 Object element) {
        return super.contains(element);
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.v2
    public w2b<E> f(int distinctElements) {
        return new w2b<>(distinctElements);
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public static <E> k57<E> create(int distinctElements) {
        return new k57<>(distinctElements);
    }

    public static <E> k57<E> create(Iterable<? extends E> elements) {
        k57<E> k57VarCreate = create(ona.e(elements));
        e48.addAll(k57VarCreate, elements);
        return k57VarCreate;
    }
}
