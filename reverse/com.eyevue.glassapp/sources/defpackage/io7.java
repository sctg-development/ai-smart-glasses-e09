package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class io7 {
    public static final int C = 217;
    public static final int D = 167;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 0;
    public static final int I = 1;
    public static final int J = 2;

    @l1b
    public ColorStateList A;
    public Typeface B;
    public final int a;
    public final int b;
    public final int c;

    @kya
    public final TimeInterpolator d;

    @kya
    public final TimeInterpolator e;

    @kya
    public final TimeInterpolator f;
    public final Context g;

    @kya
    public final TextInputLayout h;
    public LinearLayout i;
    public int j;
    public FrameLayout k;

    @l1b
    public Animator l;
    public final float m;
    public int n;
    public int o;

    @l1b
    public CharSequence p;
    public boolean q;

    @l1b
    public TextView r;

    @l1b
    public CharSequence s;
    public int t;
    public int u;

    @l1b
    public ColorStateList v;
    public CharSequence w;
    public boolean x;

    @l1b
    public TextView y;
    public int z;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ int c;
        public final /* synthetic */ TextView d;

        public a(int i, TextView textView, int i2, TextView textView2) {
            this.a = i;
            this.b = textView;
            this.c = i2;
            this.d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            io7.this.n = this.a;
            io7.this.l = null;
            TextView textView = this.b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.c == 1 && io7.this.r != null) {
                    io7.this.r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
                this.d.setAlpha(0.0f);
            }
        }
    }

    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = io7.this.h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public io7(@kya TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.g = context;
        this.h = textInputLayout;
        this.m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.a = wja.resolveThemeDuration(context, R.attr.motionDurationShort4, 217);
        this.b = wja.resolveThemeDuration(context, R.attr.motionDurationMedium4, 167);
        this.c = wja.resolveThemeDuration(context, R.attr.motionDurationShort4, 167);
        this.d = wja.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, qy.d);
        int i = R.attr.motionEasingEmphasizedDecelerateInterpolator;
        TimeInterpolator timeInterpolator = qy.a;
        this.e = wja.resolveThemeInterpolator(context, i, timeInterpolator);
        this.f = wja.resolveThemeInterpolator(context, R.attr.motionEasingLinearInterpolator, timeInterpolator);
    }

    private boolean canAdjustIndicatorPadding() {
        return (this.i == null || this.h.getEditText() == null) ? false : true;
    }

    private void createCaptionAnimators(@kya List<Animator> list, boolean z, @l1b TextView textView, int i, int i2, int i3) {
        if (textView == null || !z) {
            return;
        }
        if (i == i3 || i == i2) {
            ObjectAnimator objectAnimatorCreateCaptionOpacityAnimator = createCaptionOpacityAnimator(textView, i3 == i);
            if (i == i3 && i2 != 0) {
                objectAnimatorCreateCaptionOpacityAnimator.setStartDelay(this.c);
            }
            list.add(objectAnimatorCreateCaptionOpacityAnimator);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorCreateCaptionTranslationYAnimator = createCaptionTranslationYAnimator(textView);
            objectAnimatorCreateCaptionTranslationYAnimator.setStartDelay(this.c);
            list.add(objectAnimatorCreateCaptionTranslationYAnimator);
        }
    }

    private ObjectAnimator createCaptionOpacityAnimator(TextView textView, boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z ? this.b : this.c);
        objectAnimatorOfFloat.setInterpolator(z ? this.e : this.f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator createCaptionTranslationYAnimator(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.a);
        objectAnimatorOfFloat.setInterpolator(this.d);
        return objectAnimatorOfFloat;
    }

    @l1b
    private TextView getCaptionViewFromDisplayState(int i) {
        if (i == 1) {
            return this.r;
        }
        if (i != 2) {
            return null;
        }
        return this.y;
    }

    private int getIndicatorPadding(boolean z, @z54 int i, int i2) {
        return z ? this.g.getResources().getDimensionPixelSize(i) : i2;
    }

    private boolean isCaptionStateError(int i) {
        return (i != 1 || this.r == null || TextUtils.isEmpty(this.p)) ? false : true;
    }

    private boolean isCaptionStateHelperText(int i) {
        return (i != 2 || this.y == null || TextUtils.isEmpty(this.w)) ? false : true;
    }

    private void setCaptionViewVisibilities(int i, int i2) {
        TextView captionViewFromDisplayState;
        TextView captionViewFromDisplayState2;
        if (i == i2) {
            return;
        }
        if (i2 != 0 && (captionViewFromDisplayState2 = getCaptionViewFromDisplayState(i2)) != null) {
            captionViewFromDisplayState2.setVisibility(0);
            captionViewFromDisplayState2.setAlpha(1.0f);
        }
        if (i != 0 && (captionViewFromDisplayState = getCaptionViewFromDisplayState(i)) != null) {
            captionViewFromDisplayState.setVisibility(4);
            if (i == 1) {
                captionViewFromDisplayState.setText((CharSequence) null);
            }
        }
        this.n = i2;
    }

    private void setTextViewTypeface(@l1b TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void setViewGroupGoneIfEmpty(@kya ViewGroup viewGroup, int i) {
        if (i == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean shouldAnimateCaptionView(@l1b TextView textView, @kya CharSequence charSequence) {
        return vfh.isLaidOut(this.h) && this.h.isEnabled() && !(this.o == this.n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    private void updateCaptionViewsVisibility(int i, int i2, boolean z) {
        if (i == i2) {
            return;
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.l = animatorSet;
            ArrayList arrayList = new ArrayList();
            createCaptionAnimators(arrayList, this.x, this.y, 2, i, i2);
            createCaptionAnimators(arrayList, this.q, this.r, 1, i, i2);
            dz.playTogether(animatorSet, arrayList);
            animatorSet.addListener(new a(i2, getCaptionViewFromDisplayState(i), i, getCaptionViewFromDisplayState(i2)));
            animatorSet.start();
        } else {
            setCaptionViewVisibilities(i, i2);
        }
        this.h.p();
        this.h.r(z);
        this.h.s();
    }

    public void A(int i) {
        this.t = i;
        TextView textView = this.r;
        if (textView != null) {
            vfh.setAccessibilityLiveRegion(textView, i);
        }
    }

    public void B(@l1b CharSequence charSequence) {
        this.s = charSequence;
        TextView textView = this.r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void C(boolean z) {
        if (this.q == z) {
            return;
        }
        g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.g);
            this.r = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_error);
            this.r.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.r.setTypeface(typeface);
            }
            D(this.u);
            E(this.v);
            B(this.s);
            A(this.t);
            this.r.setVisibility(4);
            e(this.r, 0);
        } else {
            u();
            z(this.r, 0);
            this.r = null;
            this.h.p();
            this.h.s();
        }
        this.q = z;
    }

    public void D(@qnf int i) {
        this.u = i;
        TextView textView = this.r;
        if (textView != null) {
            this.h.l(textView, i);
        }
    }

    public void E(@l1b ColorStateList colorStateList) {
        this.v = colorStateList;
        TextView textView = this.r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void F(@qnf int i) {
        this.z = i;
        TextView textView = this.y;
        if (textView != null) {
            j7g.setTextAppearance(textView, i);
        }
    }

    public void G(boolean z) {
        if (this.x == z) {
            return;
        }
        g();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.g);
            this.y = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_helper_text);
            this.y.setTextAlignment(5);
            Typeface typeface = this.B;
            if (typeface != null) {
                this.y.setTypeface(typeface);
            }
            this.y.setVisibility(4);
            vfh.setAccessibilityLiveRegion(this.y, 1);
            F(this.z);
            H(this.A);
            e(this.y, 1);
            this.y.setAccessibilityDelegate(new b());
        } else {
            v();
            z(this.y, 1);
            this.y = null;
            this.h.p();
            this.h.s();
        }
        this.x = z;
    }

    public void H(@l1b ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void I(Typeface typeface) {
        if (typeface != this.B) {
            this.B = typeface;
            setTextViewTypeface(this.r, typeface);
            setTextViewTypeface(this.y, typeface);
        }
    }

    public void J(CharSequence charSequence) {
        g();
        this.p = charSequence;
        this.r.setText(charSequence);
        int i = this.n;
        if (i != 1) {
            this.o = 1;
        }
        updateCaptionViewsVisibility(i, this.o, shouldAnimateCaptionView(this.r, charSequence));
    }

    public void K(CharSequence charSequence) {
        g();
        this.w = charSequence;
        this.y.setText(charSequence);
        int i = this.n;
        if (i != 2) {
            this.o = 2;
        }
        updateCaptionViewsVisibility(i, this.o, shouldAnimateCaptionView(this.y, charSequence));
    }

    public void e(TextView textView, int i) {
        if (this.i == null && this.k == null) {
            LinearLayout linearLayout = new LinearLayout(this.g);
            this.i = linearLayout;
            linearLayout.setOrientation(0);
            this.h.addView(this.i, -1, -2);
            this.k = new FrameLayout(this.g);
            this.i.addView(this.k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.h.getEditText() != null) {
                f();
            }
        }
        if (w(i)) {
            this.k.setVisibility(0);
            this.k.addView(textView);
        } else {
            this.i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.i.setVisibility(0);
        this.j++;
    }

    public void f() {
        if (canAdjustIndicatorPadding()) {
            EditText editText = this.h.getEditText();
            boolean zIsFontScaleAtLeast1_3 = qp9.isFontScaleAtLeast1_3(this.g);
            vfh.setPaddingRelative(this.i, getIndicatorPadding(zIsFontScaleAtLeast1_3, R.dimen.material_helper_text_font_1_3_padding_horizontal, vfh.getPaddingStart(editText)), getIndicatorPadding(zIsFontScaleAtLeast1_3, R.dimen.material_helper_text_font_1_3_padding_top, this.g.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top)), getIndicatorPadding(zIsFontScaleAtLeast1_3, R.dimen.material_helper_text_font_1_3_padding_horizontal, vfh.getPaddingEnd(editText)), 0);
        }
    }

    public void g() {
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
    }

    public boolean h() {
        return isCaptionStateError(this.n);
    }

    public boolean i() {
        return isCaptionStateError(this.o);
    }

    public int j() {
        return this.t;
    }

    @l1b
    public CharSequence k() {
        return this.s;
    }

    @l1b
    public CharSequence l() {
        return this.p;
    }

    @m92
    public int m() {
        TextView textView = this.r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    @l1b
    public ColorStateList n() {
        TextView textView = this.r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public CharSequence o() {
        return this.w;
    }

    @l1b
    public View p() {
        return this.y;
    }

    @l1b
    public ColorStateList q() {
        TextView textView = this.y;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    @m92
    public int r() {
        TextView textView = this.y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public boolean s() {
        return isCaptionStateHelperText(this.n);
    }

    public boolean t() {
        return isCaptionStateHelperText(this.o);
    }

    public void u() {
        this.p = null;
        g();
        if (this.n == 1) {
            if (!this.x || TextUtils.isEmpty(this.w)) {
                this.o = 0;
            } else {
                this.o = 2;
            }
        }
        updateCaptionViewsVisibility(this.n, this.o, shouldAnimateCaptionView(this.r, ""));
    }

    public void v() {
        g();
        int i = this.n;
        if (i == 2) {
            this.o = 0;
        }
        updateCaptionViewsVisibility(i, this.o, shouldAnimateCaptionView(this.y, ""));
    }

    public boolean w(int i) {
        return i == 0 || i == 1;
    }

    public boolean x() {
        return this.q;
    }

    public boolean y() {
        return this.x;
    }

    public void z(TextView textView, int i) {
        FrameLayout frameLayout;
        if (this.i == null) {
            return;
        }
        if (!w(i) || (frameLayout = this.k) == null) {
            this.i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i2 = this.j - 1;
        this.j = i2;
        setViewGroupGoneIfEmpty(this.i, i2);
    }
}
