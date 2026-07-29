package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/MutableIntList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/IntListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
public final class yt7 {

    @dza
    public static final wt7 a = new qoa(0);

    @dza
    public static final wt7 emptyIntList() {
        return a;
    }

    @dza
    public static final wt7 intListOf() {
        return a;
    }

    @dza
    public static final qoa mutableIntListOf() {
        return new qoa(0, 1, null);
    }

    @dza
    public static final wt7 intListOf(int i) {
        return mutableIntListOf(i);
    }

    @dza
    public static final qoa mutableIntListOf(int i) {
        qoa qoaVar = new qoa(1);
        qoaVar.add(i);
        return qoaVar;
    }

    @dza
    public static final wt7 intListOf(int i, int i2) {
        return mutableIntListOf(i, i2);
    }

    @dza
    public static final wt7 intListOf(int i, int i2, int i3) {
        return mutableIntListOf(i, i2, i3);
    }

    @dza
    public static final qoa mutableIntListOf(int i, int i2) {
        qoa qoaVar = new qoa(2);
        qoaVar.add(i);
        qoaVar.add(i2);
        return qoaVar;
    }

    @dza
    public static final wt7 intListOf(@dza int... iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        qoa qoaVar = new qoa(iArr.length);
        qoaVar.plusAssign(iArr);
        return qoaVar;
    }

    @dza
    public static final qoa mutableIntListOf(int i, int i2, int i3) {
        qoa qoaVar = new qoa(3);
        qoaVar.add(i);
        qoaVar.add(i2);
        qoaVar.add(i3);
        return qoaVar;
    }

    @dza
    public static final qoa mutableIntListOf(@dza int... iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        qoa qoaVar = new qoa(iArr.length);
        qoaVar.plusAssign(iArr);
        return qoaVar;
    }
}
