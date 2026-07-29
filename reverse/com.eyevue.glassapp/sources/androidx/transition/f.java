package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
public class f extends q {
    public static final String L1 = "android:changeScroll:x";
    public static final String M1 = "android:changeScroll:y";
    public static final String[] N1 = {L1, M1};

    public f() {
    }

    private void captureValues(bpg bpgVar) {
        bpgVar.a.put(L1, Integer.valueOf(bpgVar.b.getScrollX()));
        bpgVar.a.put(M1, Integer.valueOf(bpgVar.b.getScrollY()));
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
    @l1b
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b bpg bpgVar, @l1b bpg bpgVar2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (bpgVar == null || bpgVar2 == null) {
            return null;
        }
        View view = bpgVar2.b;
        int iIntValue = ((Integer) bpgVar.a.get(L1)).intValue();
        int iIntValue2 = ((Integer) bpgVar2.a.get(L1)).intValue();
        int iIntValue3 = ((Integer) bpgVar.a.get(M1)).intValue();
        int iIntValue4 = ((Integer) bpgVar2.a.get(M1)).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return w.b(objectAnimatorOfInt, objectAnimatorOfInt2);
    }

    @Override // androidx.transition.q
    @l1b
    public String[] getTransitionProperties() {
        return N1;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
