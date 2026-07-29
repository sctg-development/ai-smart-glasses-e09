package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class kp9 extends yp9<ud5> {
    public static final float d = 0.8f;
    public static final float e = 0.3f;

    @qb0
    public static final int f = R.attr.motionDurationMedium4;

    @qb0
    public static final int m = R.attr.motionDurationShort3;

    @qb0
    public static final int C = R.attr.motionEasingEmphasizedDecelerateInterpolator;

    @qb0
    public static final int F = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    public kp9() {
        super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
    }

    private static ud5 createPrimaryAnimatorProvider() {
        ud5 ud5Var = new ud5();
        ud5Var.setIncomingEndThreshold(0.3f);
        return ud5Var;
    }

    private static ikh createSecondaryAnimatorProvider() {
        g4e g4eVar = new g4e();
        g4eVar.setScaleOnDisappear(false);
        g4eVar.setIncomingStartScale(0.8f);
        return g4eVar;
    }

    @Override // defpackage.yp9
    @kya
    public TimeInterpolator a(boolean z) {
        return qy.a;
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya ikh ikhVar) {
        super.addAdditionalAnimatorProvider(ikhVar);
    }

    @Override // defpackage.yp9
    @qb0
    public int b(boolean z) {
        return z ? f : m;
    }

    @Override // defpackage.yp9
    @qb0
    public int c(boolean z) {
        return z ? C : F;
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void clearAdditionalAnimatorProvider() {
        super.clearAdditionalAnimatorProvider();
    }

    @Override // defpackage.yp9
    @kya
    public /* bridge */ /* synthetic */ ikh getPrimaryAnimatorProvider() {
        return super.getPrimaryAnimatorProvider();
    }

    @Override // defpackage.yp9
    @l1b
    public /* bridge */ /* synthetic */ ikh getSecondaryAnimatorProvider() {
        return super.getSecondaryAnimatorProvider();
    }

    @Override // defpackage.yp9, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // defpackage.yp9, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ boolean removeAdditionalAnimatorProvider(@kya ikh ikhVar) {
        return super.removeAdditionalAnimatorProvider(ikhVar);
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void setSecondaryAnimatorProvider(@l1b ikh ikhVar) {
        super.setSecondaryAnimatorProvider(ikhVar);
    }
}
