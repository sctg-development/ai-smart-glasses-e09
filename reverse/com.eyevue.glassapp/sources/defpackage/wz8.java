package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/LocalActivityResultRegistryOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,161:1\n76#2:162\n76#2:163\n23#3,8:164\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/LocalActivityResultRegistryOwner\n*L\n48#1:162\n49#1:163\n49#1:164,8\n*E\n"})
public final class wz8 {

    @dza
    public static final wz8 a = new wz8();

    @dza
    public static final uzc<xc> b = vn2.compositionLocalOf$default(null, a.a, 1, null);
    public static final int c = 0;

    public static final class a extends ah8 implements dm6<xc> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final xc invoke() {
            return null;
        }
    }

    private wz8() {
    }

    @fb8(name = "getCurrent")
    @rk2
    @k1b
    public final xc getCurrent(@k1b jm2 jm2Var, int i) {
        jm2Var.startReplaceableGroup(1418020823);
        xc xcVar = (xc) jm2Var.consume(b);
        if (xcVar == null) {
            Object baseContext = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof xc) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            xcVar = (xc) baseContext;
        }
        jm2Var.endReplaceableGroup();
        return xcVar;
    }

    @dza
    public final yzc<xc> provides(@dza xc xcVar) {
        return b.provides(xcVar);
    }
}
