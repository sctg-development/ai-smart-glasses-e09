package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public class zt5 extends com.google.android.material.floatingactionbutton.a {

    @l1b
    public StateListAnimator c0;

    public static class a extends rp9 {
        public a(mpe mpeVar) {
            super(mpeVar);
        }

        @Override // defpackage.rp9, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public zt5(FloatingActionButton floatingActionButton, kpe kpeVar) {
        super(floatingActionButton, kpeVar);
    }

    @kya
    private StateListAnimator createDefaultStateListAnimator(float f, float f2, float f3) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.W, createElevationAnimator(f, f3));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.X, createElevationAnimator(f, f2));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.Y, createElevationAnimator(f, f2));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.Z, createElevationAnimator(f, f2));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.w, "elevation", f).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.a.D);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.a0, animatorSet);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.a.b0, createElevationAnimator(0.0f, 0.0f));
        return stateListAnimator;
    }

    @kya
    private Animator createElevationAnimator(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.w, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.a.D);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public boolean F() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void Q(@l1b ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(zrd.sanitizeRippleDrawableColor(colorStateList));
        } else {
            super.Q(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public boolean U() {
        return this.x.isCompatPaddingEnabled() || !V();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void X() {
    }

    @kya
    public q91 b0(int i, ColorStateList colorStateList) {
        Context context = this.w.getContext();
        q91 q91Var = new q91((mpe) fqc.checkNotNull(this.a));
        q91Var.c(gx2.getColor(context, R.color.design_fab_stroke_top_outer_color), gx2.getColor(context, R.color.design_fab_stroke_top_inner_color), gx2.getColor(context, R.color.design_fab_stroke_end_inner_color), gx2.getColor(context, R.color.design_fab_stroke_end_outer_color));
        q91Var.setBorderWidth(i);
        q91Var.b(colorStateList);
        return q91Var;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    @kya
    public rp9 g() {
        return new a((mpe) fqc.checkNotNull(this.a));
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public float getElevation() {
        return this.w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void l(@kya Rect rect) {
        if (this.x.isCompatPaddingEnabled()) {
            super.l(rect);
        } else if (V()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.k - this.w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void q(ColorStateList colorStateList, @l1b PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable layerDrawable;
        rp9 rp9VarG = g();
        this.b = rp9VarG;
        rp9VarG.setTintList(colorStateList);
        if (mode != null) {
            this.b.setTintMode(mode);
        }
        this.b.initializeElevationOverlay(this.w.getContext());
        if (i > 0) {
            this.d = b0(i, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) fqc.checkNotNull(this.d), (Drawable) fqc.checkNotNull(this.b)});
        } else {
            this.d = null;
            layerDrawable = this.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(zrd.sanitizeRippleDrawableColor(colorStateList2), layerDrawable, null);
        this.c = rippleDrawable;
        this.e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void t() {
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void v() {
        Z();
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void x(int[] iArr) {
    }

    @Override // com.google.android.material.floatingactionbutton.a
    public void y(float f, float f2, float f3) {
        if (this.w.getStateListAnimator() == this.c0) {
            StateListAnimator stateListAnimatorCreateDefaultStateListAnimator = createDefaultStateListAnimator(f, f2, f3);
            this.c0 = stateListAnimatorCreateDefaultStateListAnimator;
            this.w.setStateListAnimator(stateListAnimatorCreateDefaultStateListAnimator);
        }
        if (U()) {
            Z();
        }
    }
}
