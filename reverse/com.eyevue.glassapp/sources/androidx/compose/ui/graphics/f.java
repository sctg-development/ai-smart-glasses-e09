package androidx.compose.ui.graphics;

import defpackage.bk7;
import defpackage.db8;
import defpackage.dza;
import defpackage.edf;
import defpackage.hng;
import defpackage.o1d;
import defpackage.oo3;
import defpackage.p9f;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nTransformOrigin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformOrigin.kt\nandroidx/compose/ui/graphics/TransformOrigin\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,83:1\n72#2:84\n86#2:86\n22#3:85\n22#3:87\n*S KotlinDebug\n*F\n+ 1 TransformOrigin.kt\nandroidx/compose/ui/graphics/TransformOrigin\n*L\n46#1:84\n55#1:86\n46#1:85\n55#1:87\n*E\n"})
@bk7
public final class f {

    @dza
    public static final a b = new a(null);
    public static final long c = hng.TransformOrigin(0.5f, 0.5f);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-SzJe1aQ, reason: not valid java name */
        public final long m627getCenterSzJe1aQ() {
            return f.c;
        }

        private a() {
        }
    }

    private /* synthetic */ f(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f m614boximpl(long j) {
        return new f(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m615component1impl(long j) {
        return m622getPivotFractionXimpl(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m616component2impl(long j) {
        return m623getPivotFractionYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m617constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-zey9I6w, reason: not valid java name */
    public static final long m618copyzey9I6w(long j, float f, float f2) {
        return hng.TransformOrigin(f, f2);
    }

    /* JADX INFO: renamed from: copy-zey9I6w$default, reason: not valid java name */
    public static /* synthetic */ long m619copyzey9I6w$default(long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = m622getPivotFractionXimpl(j);
        }
        if ((i & 2) != 0) {
            f2 = m623getPivotFractionYimpl(j);
        }
        return m618copyzey9I6w(j, f, f2);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m620equalsimpl(long j, Object obj) {
        return (obj instanceof f) && j == ((f) obj).m626unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m621equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getPivotFractionX-impl, reason: not valid java name */
    public static final float m622getPivotFractionXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getPivotFractionY-impl, reason: not valid java name */
    public static final float m623getPivotFractionYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m624hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m625toStringimpl(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public boolean equals(Object obj) {
        return m620equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m624hashCodeimpl(this.a);
    }

    public String toString() {
        return m625toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m626unboximpl() {
        return this.a;
    }
}
