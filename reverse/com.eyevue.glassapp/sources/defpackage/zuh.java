package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,725:1\n135#2:726\n77#3:727\n77#3:728\n77#3:729\n1223#4,6:730\n1223#4,6:736\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n*L\n77#1:726\n113#1:727\n115#1:728\n116#1:729\n117#1:730,6\n120#1:736,6\n*E\n"})
public final class zuh {
    public static final float a = 0.35f;
    public static final float b = ViewConfiguration.getScrollFriction();
    public static final float c = 9.80665f;
    public static final float d = 39.37f;
    public static final double e;
    public static final double f;
    public static final float g = 0.5f;
    public static final float h = 1.0f;
    public static final float i = 0.175f;
    public static final float j = 0.35000002f;

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt\n*L\n1#1,178:1\n78#2,2:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("imeNestedScroll");
        }
    }

    public static final class b extends ah8 implements an6<e, jm2, Integer, e> {
        public static final b a = new b();

        public b() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-369978792);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-369978792, i, -1, "androidx.compose.foundation.layout.imeNestedScroll.<anonymous> (WindowInsetsConnection.android.kt:80)");
            }
            e eVarNestedScroll$default = androidx.compose.ui.input.nestedscroll.a.nestedScroll$default(eVar, zuh.m5684rememberWindowInsetsConnectionVRgvIgI(ivh.x.current(jm2Var, 6).getIme(), xvh.b.m5268getBottomJoeWqyM(), jm2Var, 48), null, 2, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarNestedScroll$default;
        }
    }

    @p9f({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,725:1\n64#2,5:726\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1\n*L\n121#1:726,5\n*E\n"})
    public static final class c extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ uvh a;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1\n*L\n1#1,497:1\n122#2,2:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ uvh a;

            public a(uvh uvhVar) {
                this.a = uvhVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.dispose();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(uvh uvhVar) {
            super(1);
            this.a = uvhVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a);
        }
    }

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        e = dLog;
        f = dLog - 1.0d;
    }

    @b65
    @dza
    public static final e imeNestedScroll(@dza e eVar) {
        if (Build.VERSION.SDK_INT < 30) {
            return eVar;
        }
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new a() : js7.getNoInspectorInfo(), b.a);
    }

    @b65
    @dza
    @rk2
    /* JADX INFO: renamed from: rememberWindowInsetsConnection-VRgvIgI, reason: not valid java name */
    public static final ota m5684rememberWindowInsetsConnectionVRgvIgI(@dza lw lwVar, int i2, @k1b jm2 jm2Var, int i3) {
        jm2Var.startReplaceGroup(-1011341039);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1011341039, i3, -1, "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:108)");
        }
        if (Build.VERSION.SDK_INT < 30) {
            oa4 oa4Var = oa4.a;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return oa4Var;
        }
        wse wseVarM5142chooseCalculatorni1skBw = wse.a.m5142chooseCalculatorni1skBw(i2, (ti8) jm2Var.consume(yn2.getLocalLayoutDirection()));
        View view = (View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView());
        cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
        boolean zChanged = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(lwVar)) || (i3 & 6) == 4) | jm2Var.changed(view) | jm2Var.changed(wseVarM5142chooseCalculatorni1skBw) | jm2Var.changed(cz3Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new uvh(lwVar, view, wseVarM5142chooseCalculatorni1skBw, cz3Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        uvh uvhVar = (uvh) objRememberedValue;
        boolean zChangedInstance = jm2Var.changedInstance(uvhVar);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new c(uvhVar);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.DisposableEffect(uvhVar, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceGroup();
        return uvhVar;
    }
}
