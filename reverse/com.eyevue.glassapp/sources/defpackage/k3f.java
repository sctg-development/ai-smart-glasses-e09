package defpackage;

import androidx.mediarouter.media.j;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSingleValueAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,111:1\n1223#2,6:112\n*S KotlinDebug\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n*L\n63#1:112,6\n*E\n"})
public final class k3f {

    @dza
    public static final pcf<e92> a = ny.spring$default(0.0f, 0.0f, null, 7, null);

    @dza
    /* JADX INFO: renamed from: Animatable-8_81llA, reason: not valid java name */
    public static final qw<e92, vy> m2537Animatable8_81llA(long j) {
        return new qw<>(e92.m1574boximpl(j), eb2.getVectorConverter(e92.b).invoke(e92.m1588getColorSpaceimpl(j)), null, null, 12, null);
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateColorAsState-KTwxG1Y, reason: not valid java name */
    public static final /* synthetic */ bff m2538animateColorAsStateKTwxG1Y(long j, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = a;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1942442407, i, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:79)");
        }
        bff<e92> bffVarM2539animateColorAsStateeuL9pac = m2539animateColorAsStateeuL9pac(j, myVar2, null, gm6Var2, jm2Var, (i & 126) | ((i << 3) & 7168), 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarM2539animateColorAsStateeuL9pac;
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateColorAsState-euL9pac, reason: not valid java name */
    public static final bff<e92> m2539animateColorAsStateeuL9pac(long j, @k1b my<e92> myVar, @k1b String str, @k1b gm6<? super e92, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<e92> myVar2 = (i2 & 2) != 0 ? a : myVar;
        String str2 = (i2 & 4) != 0 ? "ColorAnimation" : str;
        gm6<? super e92, u1h> gm6Var2 = (i2 & 8) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-451899108, i, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zChanged = jm2Var.changed(e92.m1588getColorSpaceimpl(j));
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = (wtg) eb2.getVectorConverter(e92.b).invoke(e92.m1588getColorSpaceimpl(j));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        int i3 = i << 6;
        bff<e92> bffVarAnimateValueAsState = mx.animateValueAsState(e92.m1574boximpl(j), (wtg) objRememberedValue, myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }
}
