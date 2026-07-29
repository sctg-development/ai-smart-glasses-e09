package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,1618:1\n1#2:1619\n948#3,2:1620\n948#3,2:1622\n948#3,2:1624\n948#3,2:1626\n948#3,2:1628\n948#3,2:1630\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectListKt\n*L\n1587#1:1620,2\n1596#1:1622,2\n1597#1:1624,2\n1607#1:1626,2\n1608#1:1628,2\n1609#1:1630,2\n*E\n"})
public final class j3b {

    @dza
    public static final Object[] a = new Object[0];

    @dza
    public static final i3b<Object> b = new ppa(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkIndex(List<?> list, int i) {
        int size = list.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds. The list has " + size + " elements.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkSubIndex(List<?> list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i + ") is greater than toIndex (" + i2 + ").");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i + ") is less than 0.");
        }
        if (i2 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is more than than the list size (" + size + ')');
    }

    @dza
    public static final <E> i3b<E> emptyObjectList() {
        i3b<E> i3bVar = (i3b<E>) b;
        t08.checkNotNull(i3bVar, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
        return i3bVar;
    }

    @dza
    public static final <E> ppa<E> mutableObjectListOf() {
        return new ppa<>(0, 1, null);
    }

    @dza
    public static final <E> i3b<E> objectListOf() {
        i3b<E> i3bVar = (i3b<E>) b;
        t08.checkNotNull(i3bVar, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.objectListOf>");
        return i3bVar;
    }

    @dza
    public static final <E> ppa<E> mutableObjectListOf(E e) {
        ppa<E> ppaVar = new ppa<>(1);
        ppaVar.add(e);
        return ppaVar;
    }

    @dza
    public static final <E> i3b<E> objectListOf(E e) {
        return mutableObjectListOf(e);
    }

    @dza
    public static final <E> i3b<E> objectListOf(E e, E e2) {
        return mutableObjectListOf(e, e2);
    }

    @dza
    public static final <E> ppa<E> mutableObjectListOf(E e, E e2) {
        ppa<E> ppaVar = new ppa<>(2);
        ppaVar.add(e);
        ppaVar.add(e2);
        return ppaVar;
    }

    @dza
    public static final <E> i3b<E> objectListOf(E e, E e2, E e3) {
        return mutableObjectListOf(e, e2, e3);
    }

    @dza
    public static final <E> i3b<E> objectListOf(@dza E... eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        ppa ppaVar = new ppa(eArr.length);
        ppaVar.plusAssign((Object[]) eArr);
        return ppaVar;
    }

    @dza
    public static final <E> ppa<E> mutableObjectListOf(E e, E e2, E e3) {
        ppa<E> ppaVar = new ppa<>(3);
        ppaVar.add(e);
        ppaVar.add(e2);
        ppaVar.add(e3);
        return ppaVar;
    }

    @dza
    public static final <E> ppa<E> mutableObjectListOf(@dza E... eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        ppa<E> ppaVar = new ppa<>(eArr.length);
        ppaVar.plusAssign((Object[]) eArr);
        return ppaVar;
    }
}
