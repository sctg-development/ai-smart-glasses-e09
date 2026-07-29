package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import defpackage.bpg;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
public class x {

    public static class a extends AnimatorListenerAdapter implements q.h {
        public final float C;
        public final float F;
        public final View a;
        public final View b;
        public final int c;
        public final int d;
        public int[] e;
        public float f;
        public float m;

        public a(View view, View view2, int i, int i2, float f, float f2) {
            this.b = view;
            this.a = view2;
            this.c = i - Math.round(view.getTranslationX());
            this.d = i2 - Math.round(view.getTranslationY());
            this.C = f;
            this.F = f2;
            int[] iArr = (int[]) view2.getTag(R.id.transition_position);
            this.e = iArr;
            if (iArr != null) {
                view2.setTag(R.id.transition_position, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.e == null) {
                this.e = new int[2];
            }
            this.e[0] = Math.round(this.c + this.b.getTranslationX());
            this.e[1] = Math.round(this.d + this.b.getTranslationY());
            this.a.setTag(R.id.transition_position, this.e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f = this.b.getTranslationX();
            this.m = this.b.getTranslationY();
            this.b.setTranslationX(this.C);
            this.b.setTranslationY(this.F);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.b.setTranslationX(this.f);
            this.b.setTranslationY(this.m);
        }

        @Override // androidx.transition.q.h
        public void onTransitionCancel(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            this.b.setTranslationX(this.C);
            this.b.setTranslationY(this.F);
            qVar.removeListener(this);
        }

        @Override // androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionStart(@kya q qVar) {
        }
    }

    private x() {
    }

    @l1b
    public static Animator a(@kya View view, @kya bpg bpgVar, int i, int i2, float f, float f2, float f3, float f4, @l1b TimeInterpolator timeInterpolator, @kya q qVar) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) bpgVar.b.getTag(R.id.transition_position);
        if (iArr != null) {
            f5 = (iArr[0] - i) + translationX;
            f6 = (iArr[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        int iRound = Math.round(f5 - translationX) + i;
        int iRound2 = i2 + Math.round(f6 - translationY);
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f6, f4));
        a aVar = new a(view, bpgVar.b, iRound, iRound2, translationX, translationY);
        qVar.addListener(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        androidx.transition.a.a(objectAnimatorOfPropertyValuesHolder, aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
