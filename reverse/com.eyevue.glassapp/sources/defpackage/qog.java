package defpackage;

import androidx.mediarouter.media.j;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n*L\n1#1,124:1\n1223#2,6:125\n1223#2,6:138\n1882#3,7:131\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt\n*L\n70#1:125,6\n103#1:138,6\n74#1:131,7\n*E\n"})
public final class qog {

    /* JADX INFO: Add missing generic type declarations: [S] */
    @p9f({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/TransitionKt$animateColor$1\n*L\n1#1,124:1\n*E\n"})
    public static final class a<S> extends ah8 implements an6<hog.b<S>, jm2, Integer, pcf<e92>> {
        public static final a a = new a();

        public a() {
            super(3);
        }

        @dza
        @rk2
        public final pcf<e92> invoke(@dza hog.b<S> bVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1457805428);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1457805428, i, -1, "androidx.compose.animation.animateColor.<anonymous> (Transition.kt:64)");
            }
            pcf<e92> pcfVarSpring$default = ny.spring$default(0.0f, 0.0f, null, 7, null);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return pcfVarSpring$default;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ pcf<e92> invoke(Object obj, jm2 jm2Var, Integer num) {
            return invoke((hog.b) obj, jm2Var, num.intValue());
        }
    }

    @sk2(scheme = "[0[0][0]]")
    @dza
    @rk2
    public static final <S> bff<e92> animateColor(@dza hog<S> hogVar, @k1b an6<? super hog.b<S>, ? super jm2, ? super Integer, ? extends dl5<e92>> an6Var, @k1b String str, @dza an6<? super S, ? super jm2, ? super Integer, e92> an6Var2, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            an6Var = a.a;
        }
        if ((i2 & 2) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        na2 na2VarM1588getColorSpaceimpl = e92.m1588getColorSpaceimpl(an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf((i >> 6) & 112)).m1594unboximpl());
        boolean zChanged = jm2Var.changed(na2VarM1588getColorSpaceimpl);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = (wtg) eb2.getVectorConverter(e92.b).invoke(na2VarM1588getColorSpaceimpl);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        wtg wtgVar = (wtg) objRememberedValue;
        int i3 = i & 14;
        int i4 = i << 3;
        int i5 = i3 | (i4 & j.b) | (i4 & 7168) | (i4 & 57344);
        int i6 = (i5 >> 9) & 112;
        return oog.createTransitionAnimation(hogVar, an6Var2.invoke(hogVar.getCurrentState(), jm2Var, Integer.valueOf(i6)), an6Var2.invoke(hogVar.getTargetState(), jm2Var, Integer.valueOf(i6)), an6Var.invoke(hogVar.getSegment(), jm2Var, Integer.valueOf((i5 >> 3) & 112)), wtgVar, str2, jm2Var, (i5 & 14) | ((i5 << 6) & 458752));
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateColor-DTcfvLk, reason: not valid java name */
    public static final bff<e92> m3994animateColorDTcfvLk(@dza po7 po7Var, long j, long j2, @dza oo7<e92> oo7Var, @k1b String str, @k1b jm2 jm2Var, int i, int i2) {
        String str2 = (i2 & 8) != 0 ? "ColorAnimation" : str;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1901963533, i, -1, "androidx.compose.animation.animateColor (Transition.kt:101)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = (wtg) eb2.getVectorConverter(e92.b).invoke(e92.m1588getColorSpaceimpl(j2));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        int i3 = i << 3;
        bff<e92> bffVarAnimateValue = qo7.animateValue(po7Var, e92.m1574boximpl(j), e92.m1574boximpl(j2), (wtg) objRememberedValue, oo7Var, str2, jm2Var, po7.f | (i & 14) | (i & 112) | (i & j.b) | (oo7.d << 12) | (57344 & i3) | (i3 & 458752), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValue;
    }

    @qz3(level = uz3.HIDDEN, message = "animateColor APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateColor-RIQooxk, reason: not valid java name */
    public static final /* synthetic */ bff m3995animateColorRIQooxk(po7 po7Var, long j, long j2, oo7 oo7Var, jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1400583834, i, -1, "androidx.compose.animation.animateColor (Transition.kt:117)");
        }
        bff<e92> bffVarM3994animateColorDTcfvLk = m3994animateColorDTcfvLk(po7Var, j, j2, oo7Var, "ColorAnimation", jm2Var, po7.f | CpioConstants.C_ISBLK | (i & 14) | (i & 112) | (i & j.b) | (oo7.d << 9) | (i & 7168), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarM3994animateColorDTcfvLk;
    }
}
