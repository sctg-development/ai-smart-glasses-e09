package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class x6d {
    public static final void checkStepIsPositive(boolean z, @dza Number number) {
        t08.checkNotNullParameter(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + jo7.c);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Lm32<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @bq7
    @nxe(version = "1.3")
    private static final boolean contains(m32 m32Var, Object obj) {
        t08.checkNotNullParameter(m32Var, "<this>");
        return obj != null && m32Var.contains((Comparable) obj);
    }

    @dza
    public static final <T extends Comparable<? super T>> m32<T> rangeTo(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(t2, "that");
        return new bd2(t, t2);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final <T extends Comparable<? super T>> tob<T> rangeUntil(@dza T t, @dza T t2) {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(t2, "that");
        return new ad2(t, t2);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Ltob<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    private static final boolean contains(tob tobVar, Object obj) {
        t08.checkNotNullParameter(tobVar, "<this>");
        return obj != null && tobVar.contains((Comparable) obj);
    }

    @dza
    @nxe(version = "1.1")
    public static final l32<Double> rangeTo(double d, double d2) {
        return new j32(d, d2);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final tob<Double> rangeUntil(double d, double d2) {
        return new rob(d, d2);
    }

    @dza
    @nxe(version = "1.1")
    public static l32<Float> rangeTo(float f, float f2) {
        return new k32(f, f2);
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static final tob<Float> rangeUntil(float f, float f2) {
        return new sob(f, f2);
    }
}
