package defpackage;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public class ez {

    @l1b
    public Animator a;

    public void cancelCurrent() {
        Animator animator = this.a;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void clear() {
        this.a = null;
    }

    public void onNextAnimationStart(Animator animator) {
        cancelCurrent();
        this.a = animator;
    }
}
