package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n1#1,969:1\n1#2:970\n713#3,2:971\n713#3,2:973\n713#3,2:975\n713#3,2:977\n713#3,2:979\n713#3,2:981\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatListKt\n*L\n938#1:971,2\n947#1:973,2\n948#1:975,2\n958#1:977,2\n959#1:979,2\n960#1:981,2\n*E\n"})
public final class at5 {

    @dza
    public static final zs5 a = new hoa(0);

    @dza
    public static final zs5 emptyFloatList() {
        return a;
    }

    @dza
    public static final zs5 floatListOf() {
        return a;
    }

    @dza
    public static final hoa mutableFloatListOf() {
        return new hoa(0, 1, null);
    }

    @dza
    public static final zs5 floatListOf(float f) {
        return mutableFloatListOf(f);
    }

    @dza
    public static final hoa mutableFloatListOf(float f) {
        hoa hoaVar = new hoa(1);
        hoaVar.add(f);
        return hoaVar;
    }

    @dza
    public static final zs5 floatListOf(float f, float f2) {
        return mutableFloatListOf(f, f2);
    }

    @dza
    public static final zs5 floatListOf(float f, float f2, float f3) {
        return mutableFloatListOf(f, f2, f3);
    }

    @dza
    public static final hoa mutableFloatListOf(float f, float f2) {
        hoa hoaVar = new hoa(2);
        hoaVar.add(f);
        hoaVar.add(f2);
        return hoaVar;
    }

    @dza
    public static final zs5 floatListOf(@dza float... fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        hoa hoaVar = new hoa(fArr.length);
        hoaVar.plusAssign(fArr);
        return hoaVar;
    }

    @dza
    public static final hoa mutableFloatListOf(float f, float f2, float f3) {
        hoa hoaVar = new hoa(3);
        hoaVar.add(f);
        hoaVar.add(f2);
        hoaVar.add(f3);
        return hoaVar;
    }

    @dza
    public static final hoa mutableFloatListOf(@dza float... fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        hoa hoaVar = new hoa(fArr.length);
        hoaVar.plusAssign(fArr);
        return hoaVar;
    }
}
