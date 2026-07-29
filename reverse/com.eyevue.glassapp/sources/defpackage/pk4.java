package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class pk4 extends st4 {

    @ow1(api = 21)
    public static final boolean s = true;
    public static final int t = 50;
    public static final int u = 67;
    public final int e;
    public final int f;

    @kya
    public final TimeInterpolator g;

    @l1b
    public AutoCompleteTextView h;
    public final View.OnClickListener i;
    public final View.OnFocusChangeListener j;
    public final j6.e k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;

    @l1b
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            pk4.this.m();
            pk4.this.r.start();
        }
    }

    public pk4(@kya com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.i = new View.OnClickListener() { // from class: lk4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(view);
            }
        };
        this.j = new View.OnFocusChangeListener() { // from class: mk4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.lambda$new$1(view, z);
            }
        };
        this.k = new j6.e() { // from class: nk4
            @Override // j6.e
            public final void onTouchExplorationStateChanged(boolean z) {
                this.a.lambda$new$2(z);
            }
        };
        this.o = Long.MAX_VALUE;
        this.f = wja.resolveThemeDuration(aVar.getContext(), R.attr.motionDurationShort3, 67);
        this.e = wja.resolveThemeDuration(aVar.getContext(), R.attr.motionDurationShort3, 50);
        this.g = wja.resolveThemeInterpolator(aVar.getContext(), R.attr.motionEasingLinearInterpolator, qy.a);
    }

    @kya
    private static AutoCompleteTextView castAutoCompleteTextViewOrThrow(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator getAlphaAnimator(int i, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.g);
        valueAnimatorOfFloat.setDuration(i);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ik4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$getAlphaAnimator$6(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void initAnimators() {
        this.r = getAlphaAnimator(this.f, 0.0f, 1.0f);
        ValueAnimator alphaAnimator = getAlphaAnimator(this.e, 1.0f, 0.0f);
        this.q = alphaAnimator;
        alphaAnimator.addListener(new a());
    }

    private boolean isDropdownPopupActive() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$afterEditTextChanged$3() {
        boolean zIsPopupShowing = this.h.isPopupShowing();
        setEndIconChecked(zIsPopupShowing);
        this.m = zIsPopupShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAlphaAnimator$6(ValueAnimator valueAnimator) {
        this.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        showHideDropdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view, boolean z) {
        this.l = z;
        m();
        if (z) {
            return;
        }
        setEndIconChecked(false);
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(boolean z) {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView == null || ko4.a(autoCompleteTextView)) {
            return;
        }
        vfh.setImportantForAccessibility(this.d, z ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setUpDropdownShowHideBehavior$4(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (isDropdownPopupActive()) {
                this.m = false;
            }
            showHideDropdown();
            updateDropdownPopupDirty();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpDropdownShowHideBehavior$5() {
        updateDropdownPopupDirty();
        setEndIconChecked(false);
    }

    private void setEndIconChecked(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    @nrf({"ClickableViewAccessibility"})
    private void setUpDropdownShowHideBehavior() {
        this.h.setOnTouchListener(new View.OnTouchListener() { // from class: jk4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.lambda$setUpDropdownShowHideBehavior$4(view, motionEvent);
            }
        });
        if (s) {
            this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: kk4
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    this.a.lambda$setUpDropdownShowHideBehavior$5();
                }
            });
        }
        this.h.setThreshold(0);
    }

    private void showHideDropdown() {
        if (this.h == null) {
            return;
        }
        if (isDropdownPopupActive()) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        if (s) {
            setEndIconChecked(!this.n);
        } else {
            this.n = !this.n;
            m();
        }
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }

    private void updateDropdownPopupDirty() {
        this.m = true;
        this.o = System.currentTimeMillis();
    }

    @Override // defpackage.st4
    public void afterEditTextChanged(Editable editable) {
        if (this.p.isTouchExplorationEnabled() && ko4.a(this.h) && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new Runnable() { // from class: ok4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$afterEditTextChanged$3();
            }
        });
    }

    @Override // defpackage.st4
    public int b() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // defpackage.st4
    public int c() {
        return s ? R.drawable.mtrl_dropdown_arrow : R.drawable.mtrl_ic_arrow_drop_down;
    }

    @Override // defpackage.st4
    public View.OnFocusChangeListener d() {
        return this.j;
    }

    @Override // defpackage.st4
    public View.OnClickListener e() {
        return this.i;
    }

    @Override // defpackage.st4
    public boolean g(int i) {
        return i != 0;
    }

    @Override // defpackage.st4
    public j6.e getTouchExplorationStateChangeListener() {
        return this.k;
    }

    @Override // defpackage.st4
    public boolean h() {
        return true;
    }

    @Override // defpackage.st4
    public boolean i() {
        return this.l;
    }

    @Override // defpackage.st4
    public boolean j() {
        return true;
    }

    @Override // defpackage.st4
    public boolean k() {
        return this.n;
    }

    @Override // defpackage.st4
    public void n() {
        initAnimators();
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // defpackage.st4
    public boolean o() {
        return true;
    }

    @Override // defpackage.st4
    public void onEditTextAttached(@l1b EditText editText) {
        this.h = castAutoCompleteTextViewOrThrow(editText);
        setUpDropdownShowHideBehavior();
        this.a.setErrorIconDrawable((Drawable) null);
        if (!ko4.a(editText) && this.p.isTouchExplorationEnabled()) {
            vfh.setImportantForAccessibility(this.d, 2);
        }
        this.a.setEndIconVisible(true);
    }

    @Override // defpackage.st4
    public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
        if (!ko4.a(this.h)) {
            i7Var.setClassName(Spinner.class.getName());
        }
        if (i7Var.isShowingHintText()) {
            i7Var.setHintText(null);
        }
    }

    @Override // defpackage.st4
    @nrf({"WrongConstant"})
    public void onPopulateAccessibilityEvent(View view, @kya AccessibilityEvent accessibilityEvent) {
        if (!this.p.isEnabled() || ko4.a(this.h)) {
            return;
        }
        boolean z = accessibilityEvent.getEventType() == 32768 && this.n && !this.h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            showHideDropdown();
            updateDropdownPopupDirty();
        }
    }

    @Override // defpackage.st4
    @nrf({"ClickableViewAccessibility"})
    public void p() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (s) {
                this.h.setOnDismissListener(null);
            }
        }
    }
}
