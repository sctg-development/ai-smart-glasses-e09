package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public final class s4f implements io0 {
    @Override // defpackage.io0
    @dza
    public Animator[] animators(@dza View view) {
        t08.checkParameterIsNotNull(view, "view");
        View rootView = view.getRootView();
        t08.checkExpressionValueIsNotNull(rootView, "view.rootView");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", -rootView.getWidth(), 0.0f);
        t08.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "animator");
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.8f));
        return new Animator[]{objectAnimatorOfFloat};
    }
}
