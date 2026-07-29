package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSet.kt\nandroidx/collection/IntSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,837:1\n1#2:838\n*E\n"})
public final class wu7 {

    @dza
    public static final toa a = new toa(0);

    @dza
    public static final int[] b = new int[0];

    @dza
    public static final vu7 emptyIntSet() {
        return a;
    }

    @dza
    public static final int[] getEmptyIntArray() {
        return b;
    }

    public static final int hash(int i) {
        int iHashCode = Integer.hashCode(i) * (-862048943);
        return iHashCode ^ (iHashCode << 16);
    }

    @dza
    public static final vu7 intSetOf() {
        return a;
    }

    @dza
    public static final toa mutableIntSetOf() {
        return new toa(0, 1, null);
    }

    @dza
    public static final vu7 intSetOf(int i) {
        return mutableIntSetOf(i);
    }

    @dza
    public static final toa mutableIntSetOf(int i) {
        toa toaVar = new toa(1);
        toaVar.plusAssign(i);
        return toaVar;
    }

    @dza
    public static final vu7 intSetOf(int i, int i2) {
        return mutableIntSetOf(i, i2);
    }

    @dza
    public static final vu7 intSetOf(int i, int i2, int i3) {
        return mutableIntSetOf(i, i2, i3);
    }

    @dza
    public static final toa mutableIntSetOf(int i, int i2) {
        toa toaVar = new toa(2);
        toaVar.plusAssign(i);
        toaVar.plusAssign(i2);
        return toaVar;
    }

    @dza
    public static final vu7 intSetOf(@dza int... iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        toa toaVar = new toa(iArr.length);
        toaVar.plusAssign(iArr);
        return toaVar;
    }

    @dza
    public static final toa mutableIntSetOf(int i, int i2, int i3) {
        toa toaVar = new toa(3);
        toaVar.plusAssign(i);
        toaVar.plusAssign(i2);
        toaVar.plusAssign(i3);
        return toaVar;
    }

    @dza
    public static final toa mutableIntSetOf(@dza int... iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        toa toaVar = new toa(iArr.length);
        toaVar.plusAssign(iArr);
        return toaVar;
    }
}
