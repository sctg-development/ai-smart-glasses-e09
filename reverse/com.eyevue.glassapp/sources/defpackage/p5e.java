package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/ScatterSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1084:1\n1#2:1085\n*E\n"})
public final class p5e {

    @dza
    public static final eqa<Object> a = new eqa<>(0);

    @dza
    public static final <E> o5e<E> emptyScatterSet() {
        eqa<Object> eqaVar = a;
        t08.checkNotNull(eqaVar, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        return eqaVar;
    }

    @dza
    public static final <E> eqa<E> mutableScatterSetOf() {
        return new eqa<>(0, 1, null);
    }

    @dza
    public static final <E> o5e<E> scatterSetOf() {
        eqa<Object> eqaVar = a;
        t08.checkNotNull(eqaVar, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.scatterSetOf>");
        return eqaVar;
    }

    @dza
    public static final <E> eqa<E> mutableScatterSetOf(E e) {
        eqa<E> eqaVar = new eqa<>(1);
        eqaVar.plusAssign(e);
        return eqaVar;
    }

    @dza
    public static final <E> o5e<E> scatterSetOf(E e) {
        return mutableScatterSetOf(e);
    }

    @dza
    public static final <E> o5e<E> scatterSetOf(E e, E e2) {
        return mutableScatterSetOf(e, e2);
    }

    @dza
    public static final <E> eqa<E> mutableScatterSetOf(E e, E e2) {
        eqa<E> eqaVar = new eqa<>(2);
        eqaVar.plusAssign(e);
        eqaVar.plusAssign(e2);
        return eqaVar;
    }

    @dza
    public static final <E> o5e<E> scatterSetOf(E e, E e2, E e3) {
        return mutableScatterSetOf(e, e2, e3);
    }

    @dza
    public static final <E> o5e<E> scatterSetOf(@dza E... eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        eqa eqaVar = new eqa(eArr.length);
        eqaVar.plusAssign((Object[]) eArr);
        return eqaVar;
    }

    @dza
    public static final <E> eqa<E> mutableScatterSetOf(E e, E e2, E e3) {
        eqa<E> eqaVar = new eqa<>(3);
        eqaVar.plusAssign(e);
        eqaVar.plusAssign(e2);
        eqaVar.plusAssign(e3);
        return eqaVar;
    }

    @dza
    public static final <E> eqa<E> mutableScatterSetOf(@dza E... eArr) {
        t08.checkNotNullParameter(eArr, "elements");
        eqa<E> eqaVar = new eqa<>(eArr.length);
        eqaVar.plusAssign((Object[]) eArr);
        return eqaVar;
    }
}
