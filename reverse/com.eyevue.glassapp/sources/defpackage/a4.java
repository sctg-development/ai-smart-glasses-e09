package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
@p9f({"SMAP\nAbstractPersistentList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPersistentList.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n41#2:61\n41#2:62\n1726#3,3:63\n*S KotlinDebug\n*F\n+ 1 AbstractPersistentList.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList\n*L\n18#1:61\n22#1:62\n50#1:63,3\n*E\n"})
public abstract class a4<E> extends l2<E> implements qac<E> {
    public static final int a = 0;

    public static final class a extends ah8 implements gm6<E, Boolean> {
        public final /* synthetic */ Collection<E> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends E> collection) {
            super(1);
            this.a = collection;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(E e) {
            return Boolean.valueOf(this.a.contains(e));
        }
    }

    public static final class b extends ah8 implements gm6<E, Boolean> {
        public final /* synthetic */ Collection<E> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Collection<? extends E> collection) {
            super(1);
            this.a = collection;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(E e) {
            return Boolean.valueOf(!this.a.contains(e));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        Collection<? extends Object> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.l2, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> addAll(@dza Collection<? extends E> collection) {
        qac.a<E> aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> clear() {
        return m9h.persistentVectorOf();
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> remove(E e) {
        int iIndexOf = indexOf(e);
        return iIndexOf != -1 ? removeAt(iIndexOf) : this;
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> removeAll(@dza Collection<? extends E> collection) {
        return removeAll((gm6) new a(collection));
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> retainAll(@dza Collection<? extends E> collection) {
        return removeAll((gm6) new b(collection));
    }

    @Override // defpackage.l2, java.util.List, defpackage.pk7
    @dza
    public pk7<E> subList(int i, int i2) {
        return super.subList(i, i2);
    }

    @Override // java.util.List, defpackage.qac
    @dza
    public qac<E> addAll(int i, @dza Collection<? extends E> collection) {
        qac.a<E> aVarBuilder = builder();
        aVarBuilder.addAll(i, collection);
        return aVarBuilder.build();
    }
}
