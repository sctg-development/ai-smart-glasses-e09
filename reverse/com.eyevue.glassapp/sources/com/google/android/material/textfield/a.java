package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.c02;
import defpackage.fdg;
import defpackage.j6;
import defpackage.j7g;
import defpackage.jc3;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mi4;
import defpackage.nrf;
import defpackage.o7g;
import defpackage.pk4;
import defpackage.pwa;
import defpackage.py6;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.r20;
import defpackage.sg9;
import defpackage.st4;
import defpackage.t1c;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.yd7;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
@nrf({"ViewConstructor"})
public class a extends LinearLayout {
    public final d C;
    public int F;
    public final LinkedHashSet<TextInputLayout.j> H;
    public ColorStateList L;
    public PorterDuff.Mode M;
    public int N;

    @kya
    public ImageView.ScaleType Q;
    public final TextInputLayout a;

    @kya
    public final FrameLayout b;

    @kya
    public final CheckableImageButton c;
    public ColorStateList d;
    public PorterDuff.Mode e;
    public View.OnLongClickListener f;
    public View.OnLongClickListener g1;

    @l1b
    public CharSequence h1;

    @kya
    public final TextView i1;
    public boolean j1;
    public EditText k1;

    @l1b
    public final AccessibilityManager l1;

    @kya
    public final CheckableImageButton m;

    @l1b
    public j6.e m1;
    public final TextWatcher n1;
    public final TextInputLayout.i o1;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0256a extends o7g {
        public C0256a() {
        }

        @Override // defpackage.o7g, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            a.this.k().afterEditTextChanged(editable);
        }

        @Override // defpackage.o7g, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            a.this.k().a(charSequence, i, i2, i3);
        }
    }

    public class b implements TextInputLayout.i {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.i
        public void onEditTextAttached(@kya TextInputLayout textInputLayout) {
            if (a.this.k1 == textInputLayout.getEditText()) {
                return;
            }
            if (a.this.k1 != null) {
                a.this.k1.removeTextChangedListener(a.this.n1);
                if (a.this.k1.getOnFocusChangeListener() == a.this.k().d()) {
                    a.this.k1.setOnFocusChangeListener(null);
                }
            }
            a.this.k1 = textInputLayout.getEditText();
            if (a.this.k1 != null) {
                a.this.k1.addTextChangedListener(a.this.n1);
            }
            a.this.k().onEditTextAttached(a.this.k1);
            a aVar = a.this;
            aVar.setOnFocusChangeListenersIfNeeded(aVar.k());
        }
    }

    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            a.this.addTouchExplorationStateChangeListenerIfNeeded();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a.this.removeTouchExplorationStateChangeListenerIfNeeded();
        }
    }

    public static class d {
        public final SparseArray<st4> a = new SparseArray<>();
        public final a b;
        public final int c;
        public final int d;

        public d(a aVar, fdg fdgVar) {
            this.b = aVar;
            this.c = fdgVar.getResourceId(R.styleable.TextInputLayout_endIconDrawable, 0);
            this.d = fdgVar.getResourceId(R.styleable.TextInputLayout_passwordToggleDrawable, 0);
        }

        private st4 create(int i) {
            if (i == -1) {
                return new jc3(this.b);
            }
            if (i == 0) {
                return new pwa(this.b);
            }
            if (i == 1) {
                return new t1c(this.b, this.d);
            }
            if (i == 2) {
                return new c02(this.b);
            }
            if (i == 3) {
                return new pk4(this.b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i);
        }

        public st4 b(int i) {
            st4 st4Var = this.a.get(i);
            if (st4Var != null) {
                return st4Var;
            }
            st4 st4VarCreate = create(i);
            this.a.append(i, st4VarCreate);
            return st4VarCreate;
        }
    }

    public a(TextInputLayout textInputLayout, fdg fdgVar) {
        super(textInputLayout.getContext());
        this.F = 0;
        this.H = new LinkedHashSet<>();
        this.n1 = new C0256a();
        b bVar = new b();
        this.o1 = bVar;
        this.l1 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, py6.c));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonCreateIconView = createIconView(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.c = checkableImageButtonCreateIconView;
        CheckableImageButton checkableImageButtonCreateIconView2 = createIconView(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.m = checkableImageButtonCreateIconView2;
        this.C = new d(this, fdgVar);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.i1 = appCompatTextView;
        initErrorIconView(fdgVar);
        initEndIconView(fdgVar);
        initSuffixTextView(fdgVar);
        frameLayout.addView(checkableImageButtonCreateIconView2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonCreateIconView);
        textInputLayout.addOnEditTextAttachedListener(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTouchExplorationStateChangeListenerIfNeeded() {
        if (this.m1 == null || this.l1 == null || !vfh.isAttachedToWindow(this)) {
            return;
        }
        j6.addTouchExplorationStateChangeListener(this.l1, this.m1);
    }

    private CheckableImageButton createIconView(ViewGroup viewGroup, LayoutInflater layoutInflater, @me7 int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        yd7.d(checkableImageButton);
        if (qp9.isFontScaleAtLeast1_3(getContext())) {
            sg9.setMarginStart((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    private void dispatchOnEndIconChanged(int i) {
        Iterator<TextInputLayout.j> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().onEndIconChanged(this.a, i);
        }
    }

    private int getIconResId(st4 st4Var) {
        int i = this.C.c;
        return i == 0 ? st4Var.c() : i;
    }

    private void initEndIconView(fdg fdgVar) {
        if (!fdgVar.hasValue(R.styleable.TextInputLayout_passwordToggleEnabled)) {
            if (fdgVar.hasValue(R.styleable.TextInputLayout_endIconTint)) {
                this.L = qp9.getColorStateList(getContext(), fdgVar, R.styleable.TextInputLayout_endIconTint);
            }
            if (fdgVar.hasValue(R.styleable.TextInputLayout_endIconTintMode)) {
                this.M = jjh.parseTintMode(fdgVar.getInt(R.styleable.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (fdgVar.hasValue(R.styleable.TextInputLayout_endIconMode)) {
            O(fdgVar.getInt(R.styleable.TextInputLayout_endIconMode, 0));
            if (fdgVar.hasValue(R.styleable.TextInputLayout_endIconContentDescription)) {
                K(fdgVar.getText(R.styleable.TextInputLayout_endIconContentDescription));
            }
            I(fdgVar.getBoolean(R.styleable.TextInputLayout_endIconCheckable, true));
        } else if (fdgVar.hasValue(R.styleable.TextInputLayout_passwordToggleEnabled)) {
            if (fdgVar.hasValue(R.styleable.TextInputLayout_passwordToggleTint)) {
                this.L = qp9.getColorStateList(getContext(), fdgVar, R.styleable.TextInputLayout_passwordToggleTint);
            }
            if (fdgVar.hasValue(R.styleable.TextInputLayout_passwordToggleTintMode)) {
                this.M = jjh.parseTintMode(fdgVar.getInt(R.styleable.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            O(fdgVar.getBoolean(R.styleable.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            K(fdgVar.getText(R.styleable.TextInputLayout_passwordToggleContentDescription));
        }
        N(fdgVar.getDimensionPixelSize(R.styleable.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size)));
        if (fdgVar.hasValue(R.styleable.TextInputLayout_endIconScaleType)) {
            P(yd7.b(fdgVar.getInt(R.styleable.TextInputLayout_endIconScaleType, -1)));
        }
    }

    private void initErrorIconView(fdg fdgVar) {
        if (fdgVar.hasValue(R.styleable.TextInputLayout_errorIconTint)) {
            this.d = qp9.getColorStateList(getContext(), fdgVar, R.styleable.TextInputLayout_errorIconTint);
        }
        if (fdgVar.hasValue(R.styleable.TextInputLayout_errorIconTintMode)) {
            this.e = jjh.parseTintMode(fdgVar.getInt(R.styleable.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (fdgVar.hasValue(R.styleable.TextInputLayout_errorIconDrawable)) {
            U(fdgVar.getDrawable(R.styleable.TextInputLayout_errorIconDrawable));
        }
        this.c.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        vfh.setImportantForAccessibility(this.c, 2);
        this.c.setClickable(false);
        this.c.setPressable(false);
        this.c.setFocusable(false);
    }

    private void initSuffixTextView(fdg fdgVar) {
        this.i1.setVisibility(8);
        this.i1.setId(R.id.textinput_suffix_text);
        this.i1.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        vfh.setAccessibilityLiveRegion(this.i1, 1);
        f0(fdgVar.getResourceId(R.styleable.TextInputLayout_suffixTextAppearance, 0));
        if (fdgVar.hasValue(R.styleable.TextInputLayout_suffixTextColor)) {
            g0(fdgVar.getColorStateList(R.styleable.TextInputLayout_suffixTextColor));
        }
        e0(fdgVar.getText(R.styleable.TextInputLayout_suffixText));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTouchExplorationStateChangeListenerIfNeeded() {
        AccessibilityManager accessibilityManager;
        j6.e eVar = this.m1;
        if (eVar == null || (accessibilityManager = this.l1) == null) {
            return;
        }
        j6.removeTouchExplorationStateChangeListener(accessibilityManager, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnFocusChangeListenersIfNeeded(st4 st4Var) {
        if (this.k1 == null) {
            return;
        }
        if (st4Var.d() != null) {
            this.k1.setOnFocusChangeListener(st4Var.d());
        }
        if (st4Var.f() != null) {
            this.m.setOnFocusChangeListener(st4Var.f());
        }
    }

    private void setUpDelegate(@kya st4 st4Var) {
        st4Var.n();
        this.m1 = st4Var.getTouchExplorationStateChangeListener();
        addTouchExplorationStateChangeListenerIfNeeded();
    }

    private void tearDownDelegate(@kya st4 st4Var) {
        removeTouchExplorationStateChangeListenerIfNeeded();
        this.m1 = null;
        st4Var.p();
    }

    private void tintEndIconOnError(boolean z) {
        if (!z || l() == null) {
            yd7.a(this.a, this.m, this.L, this.M);
            return;
        }
        Drawable drawableMutate = mi4.wrap(l()).mutate();
        mi4.setTint(drawableMutate, this.a.getErrorCurrentTextColors());
        this.m.setImageDrawable(drawableMutate);
    }

    private void updateEndLayoutVisibility() {
        this.b.setVisibility((this.m.getVisibility() != 0 || A()) ? 8 : 0);
        setVisibility((z() || A() || ((this.h1 == null || this.j1) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    private void updateErrorIconVisibility() {
        this.c.setVisibility(q() != null && this.a.isErrorEnabled() && this.a.m() ? 0 : 8);
        updateEndLayoutVisibility();
        i0();
        if (w()) {
            return;
        }
        this.a.o();
    }

    private void updateSuffixTextVisibility() {
        int visibility = this.i1.getVisibility();
        int i = (this.h1 == null || this.j1) ? 8 : 0;
        if (visibility != i) {
            k().l(i == 0);
        }
        updateEndLayoutVisibility();
        this.i1.setVisibility(i);
        this.a.o();
    }

    public boolean A() {
        return this.c.getVisibility() == 0;
    }

    public boolean B() {
        return this.F == 1;
    }

    public void C(boolean z) {
        this.j1 = z;
        updateSuffixTextVisibility();
    }

    public void D() {
        updateErrorIconVisibility();
        F();
        E();
        if (k().o()) {
            tintEndIconOnError(this.a.m());
        }
    }

    public void E() {
        yd7.c(this.a, this.m, this.L);
    }

    public void F() {
        yd7.c(this.a, this.c, this.d);
    }

    public void G(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        st4 st4VarK = k();
        boolean z3 = true;
        if (!st4VarK.j() || (zIsChecked = this.m.isChecked()) == st4VarK.k()) {
            z2 = false;
        } else {
            this.m.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!st4VarK.h() || (zIsActivated = this.m.isActivated()) == st4VarK.i()) {
            z3 = z2;
        } else {
            H(!zIsActivated);
        }
        if (z || z3) {
            E();
        }
    }

    public void H(boolean z) {
        this.m.setActivated(z);
    }

    public void I(boolean z) {
        this.m.setCheckable(z);
    }

    public void J(@tkf int i) {
        K(i != 0 ? getResources().getText(i) : null);
    }

    public void K(@l1b CharSequence charSequence) {
        if (j() != charSequence) {
            this.m.setContentDescription(charSequence);
        }
    }

    public void L(@ui4 int i) {
        M(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    public void M(@l1b Drawable drawable) {
        this.m.setImageDrawable(drawable);
        if (drawable != null) {
            yd7.a(this.a, this.m, this.L, this.M);
            E();
        }
    }

    public void N(@v1d int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.N) {
            this.N = i;
            yd7.e(this.m, i);
            yd7.e(this.c, i);
        }
    }

    public void O(int i) {
        if (this.F == i) {
            return;
        }
        tearDownDelegate(k());
        int i2 = this.F;
        this.F = i;
        dispatchOnEndIconChanged(i2);
        S(i != 0);
        st4 st4VarK = k();
        L(getIconResId(st4VarK));
        J(st4VarK.b());
        I(st4VarK.j());
        if (!st4VarK.g(this.a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        setUpDelegate(st4VarK);
        setEndIconOnClickListener(st4VarK.e());
        EditText editText = this.k1;
        if (editText != null) {
            st4VarK.onEditTextAttached(editText);
            setOnFocusChangeListenersIfNeeded(st4VarK);
        }
        yd7.a(this.a, this.m, this.L, this.M);
        G(true);
    }

    public void P(@kya ImageView.ScaleType scaleType) {
        this.Q = scaleType;
        yd7.h(this.m, scaleType);
        yd7.h(this.c, scaleType);
    }

    public void Q(@l1b ColorStateList colorStateList) {
        if (this.L != colorStateList) {
            this.L = colorStateList;
            yd7.a(this.a, this.m, colorStateList, this.M);
        }
    }

    public void R(@l1b PorterDuff.Mode mode) {
        if (this.M != mode) {
            this.M = mode;
            yd7.a(this.a, this.m, this.L, mode);
        }
    }

    public void S(boolean z) {
        if (z() != z) {
            this.m.setVisibility(z ? 0 : 8);
            updateEndLayoutVisibility();
            i0();
            this.a.o();
        }
    }

    public void T(@ui4 int i) {
        U(i != 0 ? r20.getDrawable(getContext(), i) : null);
        F();
    }

    public void U(@l1b Drawable drawable) {
        this.c.setImageDrawable(drawable);
        updateErrorIconVisibility();
        yd7.a(this.a, this.c, this.d, this.e);
    }

    public void V(@l1b ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            yd7.a(this.a, this.c, colorStateList, this.e);
        }
    }

    public void W(@l1b PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            yd7.a(this.a, this.c, this.d, mode);
        }
    }

    public void X(@tkf int i) {
        Y(i != 0 ? getResources().getText(i) : null);
    }

    public void Y(@l1b CharSequence charSequence) {
        this.m.setContentDescription(charSequence);
    }

    public void Z(@ui4 int i) {
        a0(i != 0 ? r20.getDrawable(getContext(), i) : null);
    }

    public void a0(@l1b Drawable drawable) {
        this.m.setImageDrawable(drawable);
    }

    public void addOnEndIconChangedListener(@kya TextInputLayout.j jVar) {
        this.H.add(jVar);
    }

    public void b0(boolean z) {
        if (z && this.F != 1) {
            O(1);
        } else {
            if (z) {
                return;
            }
            O(0);
        }
    }

    public void c0(@l1b ColorStateList colorStateList) {
        this.L = colorStateList;
        yd7.a(this.a, this.m, colorStateList, this.M);
    }

    public void d0(@l1b PorterDuff.Mode mode) {
        this.M = mode;
        yd7.a(this.a, this.m, this.L, mode);
    }

    public void e0(@l1b CharSequence charSequence) {
        this.h1 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.i1.setText(charSequence);
        updateSuffixTextVisibility();
    }

    public void f0(@qnf int i) {
        j7g.setTextAppearance(this.i1, i);
    }

    public void g() {
        this.m.performClick();
        this.m.jumpDrawablesToCurrentState();
    }

    public void g0(@kya ColorStateList colorStateList) {
        this.i1.setTextColor(colorStateList);
    }

    public void h() {
        this.H.clear();
    }

    public void h0(boolean z) {
        if (this.F == 1) {
            this.m.performClick();
            if (z) {
                this.m.jumpDrawablesToCurrentState();
            }
        }
    }

    @l1b
    public CheckableImageButton i() {
        if (A()) {
            return this.c;
        }
        if (w() && z()) {
            return this.m;
        }
        return null;
    }

    public void i0() {
        if (this.a.d == null) {
            return;
        }
        vfh.setPaddingRelative(this.i1, getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), this.a.d.getPaddingTop(), (z() || A()) ? 0 : vfh.getPaddingEnd(this.a.d), this.a.d.getPaddingBottom());
    }

    @l1b
    public CharSequence j() {
        return this.m.getContentDescription();
    }

    public st4 k() {
        return this.C.b(this.F);
    }

    @l1b
    public Drawable l() {
        return this.m.getDrawable();
    }

    public int m() {
        return this.N;
    }

    public int n() {
        return this.F;
    }

    @kya
    public ImageView.ScaleType o() {
        return this.Q;
    }

    public CheckableImageButton p() {
        return this.m;
    }

    public Drawable q() {
        return this.c.getDrawable();
    }

    @l1b
    public CharSequence r() {
        return this.m.getContentDescription();
    }

    public void removeOnEndIconChangedListener(@kya TextInputLayout.j jVar) {
        this.H.remove(jVar);
    }

    @l1b
    public Drawable s() {
        return this.m.getDrawable();
    }

    public void setEndIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        yd7.f(this.m, onClickListener, this.g1);
    }

    public void setEndIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.g1 = onLongClickListener;
        yd7.g(this.m, onLongClickListener);
    }

    public void setErrorIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        yd7.f(this.c, onClickListener, this.f);
    }

    public void setErrorIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.f = onLongClickListener;
        yd7.g(this.c, onLongClickListener);
    }

    @l1b
    public CharSequence t() {
        return this.h1;
    }

    @l1b
    public ColorStateList u() {
        return this.i1.getTextColors();
    }

    public TextView v() {
        return this.i1;
    }

    public boolean w() {
        return this.F != 0;
    }

    public boolean x() {
        return this.m.isCheckable();
    }

    public boolean y() {
        return w() && this.m.isChecked();
    }

    public boolean z() {
        return this.b.getVisibility() == 0 && this.m.getVisibility() == 0;
    }
}
