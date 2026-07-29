package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFloatSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatSet.kt\nandroidx/collection/FloatSetKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,837:1\n1#2:838\n*E\n"})
public final class mt5 {

    @dza
    public static final koa a = new koa(0);

    @dza
    public static final float[] b = new float[0];

    @dza
    public static final lt5 emptyFloatSet() {
        return a;
    }

    @dza
    public static final lt5 floatSetOf() {
        return a;
    }

    @dza
    public static final float[] getEmptyFloatArray() {
        return b;
    }

    public static final int hash(float f) {
        int iHashCode = Float.hashCode(f) * (-862048943);
        return iHashCode ^ (iHashCode << 16);
    }

    @dza
    public static final koa mutableFloatSetOf() {
        return new koa(0, 1, null);
    }

    @dza
    public static final lt5 floatSetOf(float f) {
        return mutableFloatSetOf(f);
    }

    @dza
    public static final koa mutableFloatSetOf(float f) {
        koa koaVar = new koa(1);
        koaVar.plusAssign(f);
        return koaVar;
    }

    @dza
    public static final lt5 floatSetOf(float f, float f2) {
        return mutableFloatSetOf(f, f2);
    }

    @dza
    public static final lt5 floatSetOf(float f, float f2, float f3) {
        return mutableFloatSetOf(f, f2, f3);
    }

    @dza
    public static final koa mutableFloatSetOf(float f, float f2) {
        koa koaVar = new koa(2);
        koaVar.plusAssign(f);
        koaVar.plusAssign(f2);
        return koaVar;
    }

    @dza
    public static final lt5 floatSetOf(@dza float... fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        koa koaVar = new koa(fArr.length);
        koaVar.plusAssign(fArr);
        return koaVar;
    }

    @dza
    public static final koa mutableFloatSetOf(float f, float f2, float f3) {
        koa koaVar = new koa(3);
        koaVar.plusAssign(f);
        koaVar.plusAssign(f2);
        koaVar.plusAssign(f3);
        return koaVar;
    }

    @dza
    public static final koa mutableFloatSetOf(@dza float... fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        koa koaVar = new koa(fArr.length);
        koaVar.plusAssign(fArr);
        return koaVar;
    }
}
