package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nIntIntPair.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n+ 2 PackingUtils.kt\nandroidx/collection/PackingUtilsKt\n*L\n1#1,83:1\n33#2:84\n*S KotlinDebug\n*F\n+ 1 IntIntPair.kt\nandroidx/collection/IntIntPair\n*L\n41#1:84\n*E\n"})
public final class tt7 {

    @cb8
    public final long a;

    private /* synthetic */ tt7(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ tt7 m4547boximpl(long j) {
        return new tt7(j);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m4548component1impl(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m4549component2impl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4551constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4552equalsimpl(long j, Object obj) {
        return (obj instanceof tt7) && j == ((tt7) obj).m4558unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4553equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getFirst-impl, reason: not valid java name */
    public static final int m4554getFirstimpl(long j) {
        return (int) (j >> 32);
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getSecond-impl, reason: not valid java name */
    public static final int m4555getSecondimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4556hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4557toStringimpl(long j) {
        return '(' + m4554getFirstimpl(j) + ", " + m4555getSecondimpl(j) + ')';
    }

    public boolean equals(Object obj) {
        return m4552equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4556hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4557toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4558unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4550constructorimpl(int i, int i2) {
        return m4551constructorimpl((((long) i2) & 4294967295L) | (((long) i) << 32));
    }
}
