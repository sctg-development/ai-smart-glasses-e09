package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/LocalFullyDrawnReporterOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,176:1\n76#2:177\n76#2:178\n76#2:179\n23#3,8:180\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/LocalFullyDrawnReporterOwner\n*L\n106#1:177\n107#1:178\n108#1:179\n108#1:180,8\n*E\n"})
public final class f09 {

    @dza
    public static final f09 a = new f09();

    @dza
    public static final uzc<yl6> b = vn2.compositionLocalOf$default(null, a.a, 1, null);
    public static final int c = 0;

    public static final class a extends ah8 implements dm6<yl6> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final yl6 invoke() {
            return null;
        }
    }

    private f09() {
    }

    @fb8(name = "getCurrent")
    @rk2
    @k1b
    public final yl6 getCurrent(@k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceableGroup(540186968);
        yl6 yl6Var = (yl6) jm2Var.consume(b);
        jm2Var.startReplaceableGroup(1606493384);
        if (yl6Var == null) {
            yl6Var = androidx.activity.a.get((View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView()));
        }
        jm2Var.endReplaceableGroup();
        if (yl6Var == null) {
            Object baseContext = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof yl6) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            yl6Var = (yl6) baseContext;
        }
        jm2Var.endReplaceableGroup();
        return yl6Var;
    }

    @dza
    public final yzc<yl6> provides(@dza yl6 yl6Var) {
        return b.provides(yl6Var);
    }
}
