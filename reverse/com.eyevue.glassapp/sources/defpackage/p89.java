package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSet.kt\nandroidx/collection/LongSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,837:1\n1#2:838\n*E\n"})
public final class p89 {

    @dza
    public static final fpa a = new fpa(0);

    @dza
    public static final long[] b = new long[0];

    @dza
    public static final o89 emptyLongSet() {
        return a;
    }

    @dza
    public static final long[] getEmptyLongArray() {
        return b;
    }

    public static final int hash(long j) {
        int iHashCode = Long.hashCode(j) * (-862048943);
        return iHashCode ^ (iHashCode << 16);
    }

    @dza
    public static final o89 longSetOf() {
        return a;
    }

    @dza
    public static final fpa mutableLongSetOf() {
        return new fpa(0, 1, null);
    }

    @dza
    public static final o89 longSetOf(long j) {
        return mutableLongSetOf(j);
    }

    @dza
    public static final fpa mutableLongSetOf(long j) {
        fpa fpaVar = new fpa(1);
        fpaVar.plusAssign(j);
        return fpaVar;
    }

    @dza
    public static final o89 longSetOf(long j, long j2) {
        return mutableLongSetOf(j, j2);
    }

    @dza
    public static final o89 longSetOf(long j, long j2, long j3) {
        return mutableLongSetOf(j, j2, j3);
    }

    @dza
    public static final fpa mutableLongSetOf(long j, long j2) {
        fpa fpaVar = new fpa(2);
        fpaVar.plusAssign(j);
        fpaVar.plusAssign(j2);
        return fpaVar;
    }

    @dza
    public static final o89 longSetOf(@dza long... jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        fpa fpaVar = new fpa(jArr.length);
        fpaVar.plusAssign(jArr);
        return fpaVar;
    }

    @dza
    public static final fpa mutableLongSetOf(long j, long j2, long j3) {
        fpa fpaVar = new fpa(3);
        fpaVar.plusAssign(j);
        fpaVar.plusAssign(j2);
        fpaVar.plusAssign(j3);
        return fpaVar;
    }

    @dza
    public static final fpa mutableLongSetOf(@dza long... jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        fpa fpaVar = new fpa(jArr.length);
        fpaVar.plusAssign(jArr);
        return fpaVar;
    }
}
