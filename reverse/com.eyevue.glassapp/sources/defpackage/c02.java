package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class c02 extends st4 {
    public static final int n = 100;
    public static final int o = 150;
    public static final float p = 0.8f;
    public final int e;
    public final int f;

    @kya
    public final TimeInterpolator g;

    @kya
    public final TimeInterpolator h;

    @l1b
    public EditText i;
    public final View.OnClickListener j;
    public final View.OnFocusChangeListener k;
    public AnimatorSet l;
    public ValueAnimator m;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c02.this.b.S(true);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c02.this.b.S(false);
        }
    }

    public c02(@kya com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.j = new View.OnClickListener() { // from class: xz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(view);
            }
        };
        this.k = new View.OnFocusChangeListener() { // from class: yz1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.lambda$new$1(view, z);
            }
        };
        this.e = wja.resolveThemeDuration(aVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f = wja.resolveThemeDuration(aVar.getContext(), R.attr.motionDurationShort3, 150);
        this.g = wja.resolveThemeInterpolator(aVar.getContext(), R.attr.motionEasingLinearInterpolator, qy.a);
        this.h = wja.resolveThemeInterpolator(aVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, qy.d);
    }

    private void animateIcon(boolean z) {
        boolean z2 = this.b.z() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    private ValueAnimator getAlphaAnimator(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.g);
        valueAnimatorOfFloat.setDuration(this.e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zz1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$getAlphaAnimator$3(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator getScaleAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b02
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$getScaleAnimator$4(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void initAnimators() {
        ValueAnimator scaleAnimator = getScaleAnimator();
        ValueAnimator alphaAnimator = getAlphaAnimator(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(scaleAnimator, alphaAnimator);
        this.l.addListener(new a());
        ValueAnimator alphaAnimator2 = getAlphaAnimator(1.0f, 0.0f);
        this.m = alphaAnimator2;
        alphaAnimator2.addListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAlphaAnimator$3(ValueAnimator valueAnimator) {
        this.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getScaleAnimator$4(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.d.setScaleX(fFloatValue);
        this.d.setScaleY(fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        EditText editText = this.i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view, boolean z) {
        animateIcon(shouldBeVisible());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tearDown$2() {
        animateIcon(true);
    }

    private boolean shouldBeVisible() {
        EditText editText = this.i;
        return editText != null && (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
    }

    @Override // defpackage.st4
    public void afterEditTextChanged(@kya Editable editable) {
        if (this.b.t() != null) {
            return;
        }
        animateIcon(shouldBeVisible());
    }

    @Override // defpackage.st4
    public int b() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // defpackage.st4
    public int c() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // defpackage.st4
    public View.OnFocusChangeListener d() {
        return this.k;
    }

    @Override // defpackage.st4
    public View.OnClickListener e() {
        return this.j;
    }

    @Override // defpackage.st4
    public View.OnFocusChangeListener f() {
        return this.k;
    }

    @Override // defpackage.st4
    public void l(boolean z) {
        if (this.b.t() == null) {
            return;
        }
        animateIcon(z);
    }

    @Override // defpackage.st4
    public void n() {
        initAnimators();
    }

    @Override // defpackage.st4
    public void onEditTextAttached(@l1b EditText editText) {
        this.i = editText;
        this.a.setEndIconVisible(shouldBeVisible());
    }

    @Override // defpackage.st4
    public void p() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: a02
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$tearDown$2();
                }
            });
        }
    }
}
