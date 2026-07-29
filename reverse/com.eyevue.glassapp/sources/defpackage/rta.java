package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,239:1\n77#2:240\n1223#3,6:241\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnectionKt\n*L\n235#1:240\n236#1:241,6\n*E\n"})
@fb8(name = "NestedScrollInteropConnectionKt")
public final class rta {
    public static final float a = 0.5f;

    private static final float ceilAwayFromZero(float f) {
        return (float) (f >= 0.0f ? Math.ceil(f) : Math.floor(f));
    }

    public static final int composeToViewOffset(float f) {
        return ((int) ceilAwayFromZero(f)) * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getScrollAxes-k-4lQ0M, reason: not valid java name */
    public static final int m4195getScrollAxesk4lQ0M(long j) {
        int i = Math.abs(kib.m2899getXimpl(j)) >= 0.5f ? 1 : 0;
        return Math.abs(kib.m2900getYimpl(j)) >= 0.5f ? i | 2 : i;
    }

    @dza
    @rk2
    public static final ota rememberNestedScrollInteropConnection(@k1b View view, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            view = (View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView());
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1075877987, i, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:235)");
        }
        boolean zChanged = jm2Var.changed(view);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new qta(view);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        qta qtaVar = (qta) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return qtaVar;
    }

    private static final float reverseAxis(int i) {
        return i * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toOffset-Uv8p0NA, reason: not valid java name */
    public static final long m4196toOffsetUv8p0NA(int[] iArr, long j) {
        return oib.Offset(kib.m2899getXimpl(j) >= 0.0f ? y6d.coerceAtMost(reverseAxis(iArr[0]), kib.m2899getXimpl(j)) : y6d.coerceAtLeast(reverseAxis(iArr[0]), kib.m2899getXimpl(j)), kib.m2900getYimpl(j) >= 0.0f ? y6d.coerceAtMost(reverseAxis(iArr[1]), kib.m2900getYimpl(j)) : y6d.coerceAtLeast(reverseAxis(iArr[1]), kib.m2900getYimpl(j)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toViewType-GyEprt8, reason: not valid java name */
    public static final int m4197toViewTypeGyEprt8(int i) {
        return !vta.m4952equalsimpl0(i, vta.b.m4964getUserInputWNlRxjI()) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float toViewVelocity(float f) {
        return f * (-1.0f);
    }
}
