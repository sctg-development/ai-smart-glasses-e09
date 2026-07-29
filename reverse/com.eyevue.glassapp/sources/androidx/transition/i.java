package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.kjh;
import defpackage.kya;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.vfh;

/* JADX INFO: loaded from: classes3.dex */
public class i extends a0 {
    public static final String S1 = "android:fade:transitionAlpha";
    public static final String T1 = "Fade";
    public static final int U1 = 1;
    public static final int V1 = 2;

    public class a extends t {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            kjh.h(this.a, 1.0f);
            kjh.a(this.a);
            qVar.removeListener(this);
        }
    }

    public static class b extends AnimatorListenerAdapter {
        public final View a;
        public boolean b = false;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kjh.h(this.a, 1.0f);
            if (this.b) {
                this.a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (vfh.hasOverlappingRendering(this.a) && this.a.getLayerType() == 0) {
                this.b = true;
                this.a.setLayerType(2, null);
            }
        }
    }

    public i(int i) {
        setMode(i);
    }

    private Animator createAnimation(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        kjh.h(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, kjh.c, f2);
        objectAnimatorOfFloat.addListener(new b(view));
        addListener(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float getStartAlpha(bpg bpgVar, float f) {
        Float f2;
        return (bpgVar == null || (f2 = (Float) bpgVar.a.get(S1)) == null) ? f : f2.floatValue();
    }

    @Override // androidx.transition.a0, androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        super.captureStartValues(bpgVar);
        bpgVar.a.put(S1, Float.valueOf(kjh.c(bpgVar.b)));
    }

    @Override // androidx.transition.a0
    public Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        float startAlpha = getStartAlpha(bpgVar, 0.0f);
        return createAnimation(view, startAlpha != 1.0f ? startAlpha : 0.0f, 1.0f);
    }

    @Override // androidx.transition.a0
    public Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        kjh.e(view);
        return createAnimation(view, getStartAlpha(bpgVar, 1.0f), 0.0f);
    }

    public i() {
    }

    @nrf({"RestrictedApi"})
    public i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f);
        setMode(pvg.getNamedInt(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, getMode()));
        typedArrayObtainStyledAttributes.recycle();
    }
}
