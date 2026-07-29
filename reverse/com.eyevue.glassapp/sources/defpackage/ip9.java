package defpackage;

import android.animation.Animator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class ip9 extends yp9<g4e> {
    public static final float e = 0.85f;
    public final boolean d;

    public ip9(boolean z) {
        super(createPrimaryAnimatorProvider(z), createSecondaryAnimatorProvider());
        this.d = z;
    }

    private static g4e createPrimaryAnimatorProvider(boolean z) {
        g4e g4eVar = new g4e(z);
        g4eVar.setOutgoingEndScale(0.85f);
        g4eVar.setIncomingStartScale(0.85f);
        return g4eVar;
    }

    private static ikh createSecondaryAnimatorProvider() {
        return new ud5();
    }

    @Override // defpackage.yp9
    public /* bridge */ /* synthetic */ void addAdditionalAnimatorProvider(@kya ikh ikhVar) {
        super.addAdditionalAnimatorProvider(ikhVar);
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

    public boolean isGrowing() {
        return this.d;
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
