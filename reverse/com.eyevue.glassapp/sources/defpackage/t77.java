package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public final class t77 extends Visibility {
    @Override // android.transition.Visibility
    @kya
    public Animator onAppear(@kya ViewGroup viewGroup, @kya View view, @l1b TransitionValues transitionValues, @l1b TransitionValues transitionValues2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // android.transition.Visibility
    @kya
    public Animator onDisappear(@kya ViewGroup viewGroup, @kya View view, @l1b TransitionValues transitionValues, @l1b TransitionValues transitionValues2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
