package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongList.kt\nandroidx/collection/MutableLongList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/LongListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
public final class a89 {

    @dza
    public static final z79 a = new cpa(0);

    @dza
    public static final z79 emptyLongList() {
        return a;
    }

    @dza
    public static final z79 longListOf() {
        return a;
    }

    @dza
    public static final cpa mutableLongListOf() {
        return new cpa(0, 1, null);
    }

    @dza
    public static final z79 longListOf(long j) {
        return mutableLongListOf(j);
    }

    @dza
    public static final cpa mutableLongListOf(long j) {
        cpa cpaVar = new cpa(1);
        cpaVar.add(j);
        return cpaVar;
    }

    @dza
    public static final z79 longListOf(long j, long j2) {
        return mutableLongListOf(j, j2);
    }

    @dza
    public static final z79 longListOf(long j, long j2, long j3) {
        return mutableLongListOf(j, j2, j3);
    }

    @dza
    public static final cpa mutableLongListOf(long j, long j2) {
        cpa cpaVar = new cpa(2);
        cpaVar.add(j);
        cpaVar.add(j2);
        return cpaVar;
    }

    @dza
    public static final z79 longListOf(@dza long... jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        cpa cpaVar = new cpa(jArr.length);
        cpaVar.plusAssign(jArr);
        return cpaVar;
    }

    @dza
    public static final cpa mutableLongListOf(long j, long j2, long j3) {
        cpa cpaVar = new cpa(3);
        cpaVar.add(j);
        cpaVar.add(j2);
        cpaVar.add(j3);
        return cpaVar;
    }

    @dza
    public static final cpa mutableLongListOf(@dza long... jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        cpa cpaVar = new cpa(jArr.length);
        cpaVar.plusAssign(jArr);
        return cpaVar;
    }
}
