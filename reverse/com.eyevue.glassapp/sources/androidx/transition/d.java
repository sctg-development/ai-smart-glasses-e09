package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.kjh;
import defpackage.kya;
import defpackage.rcd;
import defpackage.vfh;

/* JADX INFO: loaded from: classes3.dex */
public class d extends q {
    public static final String M1 = "android:clipBounds:bounds";
    public static final String L1 = "android:clipBounds:clip";
    public static final String[] N1 = {L1};

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            vfh.setClipBounds(this.a, null);
        }
    }

    public d() {
    }

    private void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = vfh.getClipBounds(view);
        bpgVar.a.put(L1, clipBounds);
        if (clipBounds == null) {
            bpgVar.a.put(M1, new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public Animator createAnimator(@kya ViewGroup viewGroup, bpg bpgVar, bpg bpgVar2) {
        ObjectAnimator objectAnimatorOfObject = null;
        if (bpgVar != null && bpgVar2 != null && bpgVar.a.containsKey(L1) && bpgVar2.a.containsKey(L1)) {
            Rect rect = (Rect) bpgVar.a.get(L1);
            Rect rect2 = (Rect) bpgVar2.a.get(L1);
            boolean z = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) bpgVar.a.get(M1);
            } else if (rect2 == null) {
                rect2 = (Rect) bpgVar2.a.get(M1);
            }
            if (rect.equals(rect2)) {
                return null;
            }
            vfh.setClipBounds(bpgVar2.b, rect);
            objectAnimatorOfObject = ObjectAnimator.ofObject(bpgVar2.b, (Property<View, V>) kjh.d, (TypeEvaluator) new rcd(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z) {
                objectAnimatorOfObject.addListener(new a(bpgVar2.b));
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // androidx.transition.q
    public String[] getTransitionProperties() {
        return N1;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
