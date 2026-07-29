package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class vu8<E> extends v2<E> {
    public vu8(int distinctElements) {
        super(distinctElements);
    }

    public static <E> vu8<E> create() {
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
        return new x2b(distinctElements);
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public static <E> vu8<E> create(int distinctElements) {
        return new vu8<>(distinctElements);
    }

    public static <E> vu8<E> create(Iterable<? extends E> elements) {
        vu8<E> vu8VarCreate = create(ona.e(elements));
        e48.addAll(vu8VarCreate, elements);
        return vu8VarCreate;
    }
}
