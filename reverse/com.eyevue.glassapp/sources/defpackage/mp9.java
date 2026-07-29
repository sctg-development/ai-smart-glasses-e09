package defpackage;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class mp9 extends yp9<yd5> {
    public static final float d = 0.92f;

    @qb0
    public static final int e = R.attr.motionDurationLong1;

    @qb0
    public static final int f = R.attr.motionEasingEmphasizedInterpolator;

    public mp9() {
        super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
    }

    private static yd5 createPrimaryAnimatorProvider() {
        return new yd5();
    }

    private static ikh createSecondaryAnimatorProvider() {
        g4e g4eVar = new g4e();
        g4eVar.setScaleOnDisappear(false);
        g4eVar.setIncomingStartScale(0.92f);
        return g4eVar;
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya ikh ikhVar) {
        super.addAdditionalAnimatorProvider(ikhVar);
    }

    @Override // defpackage.yp9
    @qb0
    public int b(boolean z) {
        return e;
    }

    @Override // defpackage.yp9
    @qb0
    public int c(boolean z) {
        return f;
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
