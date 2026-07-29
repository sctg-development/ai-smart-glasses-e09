package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,875:1\n77#2:876\n77#2:877\n1223#3,6:878\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n*L\n65#1:876\n66#1:877\n68#1:878,6\n*E\n"})
public final class rt {
    @dza
    @rk2
    public static final dtb rememberOverscrollEffect(@k1b jm2 jm2Var, int i) {
        dtb dtbVar;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1476348564, i, -1, "androidx.compose.foundation.rememberOverscrollEffect (AndroidOverscroll.android.kt:63)");
        }
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        btb btbVar = (btb) jm2Var.consume(ctb.getLocalOverscrollConfiguration());
        if (btbVar != null) {
            jm2Var.startReplaceGroup(1586021609);
            boolean zChanged = jm2Var.changed(context) | jm2Var.changed(btbVar);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new bs(context, btbVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            dtbVar = (bs) objRememberedValue;
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(1586120933);
            jm2Var.endReplaceGroup();
            dtbVar = bxa.a;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return dtbVar;
    }
}
