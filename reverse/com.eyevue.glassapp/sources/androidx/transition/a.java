package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: androidx.transition.a$a, reason: collision with other inner class name */
    public interface InterfaceC0183a {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    private a() {
    }

    public static void a(@kya Animator animator, @kya AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    public static void b(@kya Animator animator) {
        animator.pause();
    }

    public static void c(@kya Animator animator) {
        animator.resume();
    }
}
