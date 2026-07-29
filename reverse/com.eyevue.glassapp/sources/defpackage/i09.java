package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,110:1\n76#2:111\n76#2:112\n76#2:113\n23#3,8:114\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n*L\n51#1:111\n52#1:112\n53#1:113\n53#1:114,8\n*E\n"})
public final class i09 {

    @dza
    public static final i09 a = new i09();

    @dza
    public static final uzc<vkb> b = vn2.compositionLocalOf$default(null, a.a, 1, null);
    public static final int c = 0;

    public static final class a extends ah8 implements dm6<vkb> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final vkb invoke() {
            return null;
        }
    }

    private i09() {
    }

    @fb8(name = "getCurrent")
    @rk2
    @k1b
    public final vkb getCurrent(@k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceableGroup(-2068013981);
        vkb vkbVar = (vkb) jm2Var.consume(b);
        jm2Var.startReplaceableGroup(1680121597);
        if (vkbVar == null) {
            vkbVar = b.get((View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView()));
        }
        jm2Var.endReplaceableGroup();
        if (vkbVar == null) {
            Object baseContext = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof vkb) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            vkbVar = (vkb) baseContext;
        }
        jm2Var.endReplaceableGroup();
        return vkbVar;
    }

    @dza
    public final yzc<vkb> provides(@dza vkb vkbVar) {
        return b.provides(vkbVar);
    }
}
