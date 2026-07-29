package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.customview.view.AbsSavedState;
import androidx.transition.u;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.a52;
import defpackage.ba2;
import defpackage.c04;
import defpackage.ej4;
import defpackage.ej9;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.g6;
import defpackage.gx2;
import defpackage.i7;
import defpackage.io7;
import defpackage.j20;
import defpackage.j7g;
import defpackage.jjh;
import defpackage.kef;
import defpackage.ko4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lz0;
import defpackage.m92;
import defpackage.mi4;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.nu7;
import defpackage.pxf;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.qqh;
import defpackage.qy;
import defpackage.r20;
import defpackage.rp9;
import defpackage.sg9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wd3;
import defpackage.wja;
import defpackage.wp9;
import defpackage.z54;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public class TextInputLayout extends LinearLayout {
    public static final int A2 = 1;
    public static final int B2 = 2;
    public static final int C2 = 3;
    public static final int o2 = 167;
    public static final int p2 = 87;
    public static final int q2 = 67;
    public static final int r2 = -1;
    public static final int s2 = -1;
    public static final String u2 = "TextInputLayout";
    public static final int v2 = 0;
    public static final int w2 = 1;
    public static final int x2 = 2;
    public static final int y2 = -1;
    public static final int z2 = 0;

    @l1b
    public rp9 A1;

    @kya
    public mpe B1;
    public int C;
    public boolean C1;
    public final int D1;
    public int E1;
    public int F;
    public int F1;
    public int G1;
    public final io7 H;
    public int H1;
    public int I1;

    @m92
    public int J1;

    @m92
    public int K1;
    public boolean L;
    public final Rect L1;
    public int M;
    public final Rect M1;
    public boolean N;
    public final RectF N1;
    public Typeface O1;

    @l1b
    public Drawable P1;

    @kya
    public h Q;
    public int Q1;
    public final LinkedHashSet<i> R1;

    @l1b
    public Drawable S1;
    public int T1;
    public Drawable U1;
    public ColorStateList V1;
    public ColorStateList W1;

    @m92
    public int X1;

    @m92
    public int Y1;

    @m92
    public int Z1;

    @kya
    public final FrameLayout a;
    public ColorStateList a2;

    @kya
    public final kef b;

    @m92
    public int b2;

    @kya
    public final com.google.android.material.textfield.a c;

    @m92
    public int c2;
    public EditText d;

    @m92
    public int d2;
    public CharSequence e;

    @m92
    public int e2;
    public int f;

    @m92
    public int f2;

    @l1b
    public TextView g1;
    public boolean g2;
    public int h1;
    public final a52 h2;
    public int i1;
    public boolean i2;
    public CharSequence j1;
    public boolean j2;
    public boolean k1;
    public ValueAnimator k2;
    public TextView l1;
    public boolean l2;
    public int m;

    @l1b
    public ColorStateList m1;
    public boolean m2;
    public int n1;

    @l1b
    public androidx.transition.i o1;

    @l1b
    public androidx.transition.i p1;

    @l1b
    public ColorStateList q1;

    @l1b
    public ColorStateList r1;
    public boolean s1;
    public CharSequence t1;
    public boolean u1;

    @l1b
    public rp9 v1;
    public rp9 w1;
    public StateListDrawable x1;
    public boolean y1;

    @l1b
    public rp9 z1;
    public static final int n2 = R.style.Widget_Design_TextInputLayout;
    public static final int[][] t2 = {new int[]{16842919}, new int[0]};

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        @l1b
        public CharSequence a;
        public boolean b;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @kya
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @kya
            public SavedState createFromParcel(@kya Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @l1b
            public SavedState createFromParcel(@kya Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @kya
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.a) + qqh.e;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.a, parcel, i);
            parcel.writeInt(this.b ? 1 : 0);
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.b = parcel.readInt() == 1;
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@kya Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.r(!textInputLayout.m2);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.L) {
                textInputLayout2.n(editable);
            }
            if (TextInputLayout.this.k1) {
                TextInputLayout.this.updatePlaceholderText(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.c.g();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.d.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            TextInputLayout.this.h2.setExpansionFraction(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends g6 {
        public final TextInputLayout a;

        public e(@kya TextInputLayout textInputLayout) {
            this.a = textInputLayout;
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(@kya View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            EditText editText = this.a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.a.getHint();
            CharSequence error = this.a.getError();
            CharSequence placeholderText = this.a.getPlaceholderText();
            int counterMaxLength = this.a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zK = this.a.k();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.a.b.w(i7Var);
            if (!zIsEmpty) {
                i7Var.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                i7Var.setText(string);
                if (!zK && placeholderText != null) {
                    i7Var.setText(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                i7Var.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                i7Var.setHintText(string);
                i7Var.setShowingHintText(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            i7Var.setMaxTextLength(counterMaxLength);
            if (z) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                i7Var.setError(error);
            }
            View viewP = this.a.H.p();
            if (viewP != null) {
                i7Var.setLabelFor(viewP);
            }
            this.a.c.k().onInitializeAccessibilityNodeInfo(view, i7Var);
        }

        @Override // defpackage.g6
        public void onPopulateAccessibilityEvent(@kya View view, @kya AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.a.c.k().onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    public interface h {
        int countLength(@l1b Editable editable);
    }

    public interface i {
        void onEditTextAttached(@kya TextInputLayout textInputLayout);
    }

    public interface j {
        void onEndIconChanged(@kya TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(@kya Context context) {
        this(context, null);
    }

    private void addPlaceholderTextView() {
        TextView textView = this.l1;
        if (textView != null) {
            this.a.addView(textView);
            this.l1.setVisibility(0);
        }
    }

    private void adjustFilledEditTextPaddingForLargeFont() {
        if (this.d == null || this.E1 != 1) {
            return;
        }
        if (qp9.isFontScaleAtLeast2_0(getContext())) {
            EditText editText = this.d;
            vfh.setPaddingRelative(editText, vfh.getPaddingStart(editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), vfh.getPaddingEnd(this.d), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (qp9.isFontScaleAtLeast1_3(getContext())) {
            EditText editText2 = this.d;
            vfh.setPaddingRelative(editText2, vfh.getPaddingStart(editText2), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), vfh.getPaddingEnd(this.d), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    private void applyBoxAttributes() {
        rp9 rp9Var = this.v1;
        if (rp9Var == null) {
            return;
        }
        mpe shapeAppearanceModel = rp9Var.getShapeAppearanceModel();
        mpe mpeVar = this.B1;
        if (shapeAppearanceModel != mpeVar) {
            this.v1.setShapeAppearanceModel(mpeVar);
        }
        if (canDrawOutlineStroke()) {
            this.v1.setStroke(this.G1, this.J1);
        }
        int iCalculateBoxBackgroundColor = calculateBoxBackgroundColor();
        this.K1 = iCalculateBoxBackgroundColor;
        this.v1.setFillColor(ColorStateList.valueOf(iCalculateBoxBackgroundColor));
        applyBoxUnderlineAttributes();
        q();
    }

    private void applyBoxUnderlineAttributes() {
        if (this.z1 == null || this.A1 == null) {
            return;
        }
        if (canDrawStroke()) {
            this.z1.setFillColor(this.d.isFocused() ? ColorStateList.valueOf(this.X1) : ColorStateList.valueOf(this.J1));
            this.A1.setFillColor(ColorStateList.valueOf(this.J1));
        }
        invalidate();
    }

    private void applyCutoutPadding(@kya RectF rectF) {
        float f2 = rectF.left;
        int i2 = this.D1;
        rectF.left = f2 - i2;
        rectF.right += i2;
    }

    private void assignBoxBackgroundByMode() {
        int i2 = this.E1;
        if (i2 == 0) {
            this.v1 = null;
            this.z1 = null;
            this.A1 = null;
            return;
        }
        if (i2 == 1) {
            this.v1 = new rp9(this.B1);
            this.z1 = new rp9();
            this.A1 = new rp9();
        } else {
            if (i2 != 2) {
                throw new IllegalArgumentException(this.E1 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.s1 || (this.v1 instanceof wd3)) {
                this.v1 = new rp9(this.B1);
            } else {
                this.v1 = wd3.k(this.B1);
            }
            this.z1 = null;
            this.A1 = null;
        }
    }

    private int calculateBoxBackgroundColor() {
        return this.E1 == 1 ? ej9.layer(ej9.getColor(this, R.attr.colorSurface, 0), this.K1) : this.K1;
    }

    @kya
    private Rect calculateCollapsedTextBounds(@kya Rect rect) {
        if (this.d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.M1;
        boolean zIsLayoutRtl = jjh.isLayoutRtl(this);
        rect2.bottom = rect.bottom;
        int i2 = this.E1;
        if (i2 == 1) {
            rect2.left = getLabelLeftBoundAlightWithPrefix(rect.left, zIsLayoutRtl);
            rect2.top = rect.top + this.F1;
            rect2.right = getLabelRightBoundAlignedWithSuffix(rect.right, zIsLayoutRtl);
            return rect2;
        }
        if (i2 != 2) {
            rect2.left = getLabelLeftBoundAlightWithPrefix(rect.left, zIsLayoutRtl);
            rect2.top = getPaddingTop();
            rect2.right = getLabelRightBoundAlignedWithSuffix(rect.right, zIsLayoutRtl);
            return rect2;
        }
        rect2.left = rect.left + this.d.getPaddingLeft();
        rect2.top = rect.top - calculateLabelMarginTop();
        rect2.right = rect.right - this.d.getPaddingRight();
        return rect2;
    }

    private int calculateExpandedLabelBottom(@kya Rect rect, @kya Rect rect2, float f2) {
        return isSingleLineFilledTextField() ? (int) (rect2.top + f2) : rect.bottom - this.d.getCompoundPaddingBottom();
    }

    private int calculateExpandedLabelTop(@kya Rect rect, float f2) {
        return isSingleLineFilledTextField() ? (int) (rect.centerY() - (f2 / 2.0f)) : rect.top + this.d.getCompoundPaddingTop();
    }

    @kya
    private Rect calculateExpandedTextBounds(@kya Rect rect) {
        if (this.d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.M1;
        float expandedTextHeight = this.h2.getExpandedTextHeight();
        rect2.left = rect.left + this.d.getCompoundPaddingLeft();
        rect2.top = calculateExpandedLabelTop(rect, expandedTextHeight);
        rect2.right = rect.right - this.d.getCompoundPaddingRight();
        rect2.bottom = calculateExpandedLabelBottom(rect, rect2, expandedTextHeight);
        return rect2;
    }

    private int calculateLabelMarginTop() {
        float collapsedTextHeight;
        if (!this.s1) {
            return 0;
        }
        int i2 = this.E1;
        if (i2 == 0) {
            collapsedTextHeight = this.h2.getCollapsedTextHeight();
        } else {
            if (i2 != 2) {
                return 0;
            }
            collapsedTextHeight = this.h2.getCollapsedTextHeight() / 2.0f;
        }
        return (int) collapsedTextHeight;
    }

    private boolean canDrawOutlineStroke() {
        return this.E1 == 2 && canDrawStroke();
    }

    private boolean canDrawStroke() {
        return this.G1 > -1 && this.J1 != 0;
    }

    private void closeCutout() {
        if (cutoutEnabled()) {
            ((wd3) this.v1).m();
        }
    }

    private void collapseHint(boolean z) {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.k2.cancel();
        }
        if (z && this.j2) {
            h(1.0f);
        } else {
            this.h2.setExpansionFraction(1.0f);
        }
        this.g2 = false;
        if (cutoutEnabled()) {
            openCutout();
        }
        updatePlaceholderText();
        this.b.j(false);
        this.c.C(false);
    }

    private androidx.transition.i createPlaceholderFadeTransition() {
        androidx.transition.i iVar = new androidx.transition.i();
        iVar.setDuration(wja.resolveThemeDuration(getContext(), R.attr.motionDurationShort2, 87));
        iVar.setInterpolator(wja.resolveThemeInterpolator(getContext(), R.attr.motionEasingLinearInterpolator, qy.a));
        return iVar;
    }

    private boolean cutoutEnabled() {
        return this.s1 && !TextUtils.isEmpty(this.t1) && (this.v1 instanceof wd3);
    }

    private void dispatchOnEditTextAttached() {
        Iterator<i> it = this.R1.iterator();
        while (it.hasNext()) {
            it.next().onEditTextAttached(this);
        }
    }

    private void drawBoxUnderline(Canvas canvas) {
        rp9 rp9Var;
        if (this.A1 == null || (rp9Var = this.z1) == null) {
            return;
        }
        rp9Var.draw(canvas);
        if (this.d.isFocused()) {
            Rect bounds = this.A1.getBounds();
            Rect bounds2 = this.z1.getBounds();
            float expansionFraction = this.h2.getExpansionFraction();
            int iCenterX = bounds2.centerX();
            bounds.left = qy.lerp(iCenterX, bounds2.left, expansionFraction);
            bounds.right = qy.lerp(iCenterX, bounds2.right, expansionFraction);
            this.A1.draw(canvas);
        }
    }

    private void drawHint(@kya Canvas canvas) {
        if (this.s1) {
            this.h2.draw(canvas);
        }
    }

    private void expandHint(boolean z) {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.k2.cancel();
        }
        if (z && this.j2) {
            h(0.0f);
        } else {
            this.h2.setExpansionFraction(0.0f);
        }
        if (cutoutEnabled() && ((wd3) this.v1).l()) {
            closeCutout();
        }
        this.g2 = true;
        hidePlaceholderText();
        this.b.j(true);
        this.c.C(true);
    }

    private rp9 getDropDownMaterialShapeDrawable(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float f2 = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.d;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        mpe mpeVarBuild = mpe.builder().setTopLeftCornerSize(f2).setTopRightCornerSize(f2).setBottomLeftCornerSize(dimensionPixelOffset).setBottomRightCornerSize(dimensionPixelOffset).build();
        rp9 rp9VarCreateWithElevationOverlay = rp9.createWithElevationOverlay(getContext(), popupElevation);
        rp9VarCreateWithElevationOverlay.setShapeAppearanceModel(mpeVarBuild);
        rp9VarCreateWithElevationOverlay.setPadding(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return rp9VarCreateWithElevationOverlay;
    }

    @l1b
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.d;
        if (!(editText instanceof AutoCompleteTextView) || ko4.a(editText)) {
            return this.v1;
        }
        int color = ej9.getColor(this.d, R.attr.colorControlHighlight);
        int i2 = this.E1;
        if (i2 == 2) {
            return getOutlinedBoxBackgroundWithRipple(getContext(), this.v1, color, t2);
        }
        if (i2 == 1) {
            return getFilledBoxBackgroundWithRipple(this.v1, this.K1, color, t2);
        }
        return null;
    }

    private static Drawable getFilledBoxBackgroundWithRipple(rp9 rp9Var, int i2, int i3, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{ej9.layer(i3, i2, 0.1f), i2}), rp9Var, rp9Var);
    }

    private int getLabelLeftBoundAlightWithPrefix(int i2, boolean z) {
        int compoundPaddingLeft = i2 + this.d.getCompoundPaddingLeft();
        return (getPrefixText() == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    private int getLabelRightBoundAlignedWithSuffix(int i2, boolean z) {
        int compoundPaddingRight = i2 - this.d.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.x1 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.x1 = stateListDrawable;
            stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.x1.addState(new int[0], getDropDownMaterialShapeDrawable(false));
        }
        return this.x1;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.w1 == null) {
            this.w1 = getDropDownMaterialShapeDrawable(true);
        }
        return this.w1;
    }

    private static Drawable getOutlinedBoxBackgroundWithRipple(Context context, rp9 rp9Var, int i2, int[][] iArr) {
        int color = ej9.getColor(context, R.attr.colorSurface, u2);
        rp9 rp9Var2 = new rp9(rp9Var.getShapeAppearanceModel());
        int iLayer = ej9.layer(i2, color, 0.1f);
        rp9Var2.setFillColor(new ColorStateList(iArr, new int[]{iLayer, 0}));
        rp9Var2.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iLayer, color});
        rp9 rp9Var3 = new rp9(rp9Var.getShapeAppearanceModel());
        rp9Var3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, rp9Var2, rp9Var3), rp9Var});
    }

    private void hidePlaceholderText() {
        TextView textView = this.l1;
        if (textView == null || !this.k1) {
            return;
        }
        textView.setText((CharSequence) null);
        u.beginDelayedTransition(this.a, this.p1);
        this.l1.setVisibility(4);
    }

    private boolean isSingleLineFilledTextField() {
        return this.E1 == 1 && this.d.getMinLines() <= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private void onApplyBoxBackgroundMode() {
        assignBoxBackgroundByMode();
        q();
        s();
        updateBoxCollapsedPaddingTop();
        adjustFilledEditTextPaddingForLargeFont();
        if (this.E1 != 0) {
            updateInputLayoutMargins();
        }
        setDropDownMenuBackgroundIfNeeded();
    }

    private void openCutout() {
        if (cutoutEnabled()) {
            RectF rectF = this.N1;
            this.h2.getCollapsedTextActualBounds(rectF, this.d.getWidth(), this.d.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            applyCutoutPadding(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.G1);
            ((wd3) this.v1).o(rectF);
        }
    }

    private void recalculateCutout() {
        if (!cutoutEnabled() || this.g2) {
            return;
        }
        closeCutout();
        openCutout();
    }

    private static void recursiveSetEnabled(@kya ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                recursiveSetEnabled((ViewGroup) childAt, z);
            }
        }
    }

    private void removePlaceholderTextView() {
        TextView textView = this.l1;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void setDropDownMenuBackgroundIfNeeded() {
        EditText editText = this.d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i2 = this.E1;
                if (i2 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i2 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i(u2, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.d = editText;
        int i2 = this.f;
        if (i2 != -1) {
            setMinEms(i2);
        } else {
            setMinWidth(this.C);
        }
        int i3 = this.m;
        if (i3 != -1) {
            setMaxEms(i3);
        } else {
            setMaxWidth(this.F);
        }
        this.y1 = false;
        onApplyBoxBackgroundMode();
        setTextInputAccessibilityDelegate(new e(this));
        this.h2.setTypefaces(this.d.getTypeface());
        this.h2.setExpandedTextSize(this.d.getTextSize());
        this.h2.setExpandedLetterSpacing(this.d.getLetterSpacing());
        int gravity = this.d.getGravity();
        this.h2.setCollapsedTextGravity((gravity & (-113)) | 48);
        this.h2.setExpandedTextGravity(gravity);
        this.d.addTextChangedListener(new a());
        if (this.V1 == null) {
            this.V1 = this.d.getHintTextColors();
        }
        if (this.s1) {
            if (TextUtils.isEmpty(this.t1)) {
                CharSequence hint = this.d.getHint();
                this.e = hint;
                setHint(hint);
                this.d.setHint((CharSequence) null);
            }
            this.u1 = true;
        }
        if (this.g1 != null) {
            n(this.d.getText());
        }
        p();
        this.H.f();
        this.b.bringToFront();
        this.c.bringToFront();
        dispatchOnEditTextAttached();
        this.c.i0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        updateLabelState(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.t1)) {
            return;
        }
        this.t1 = charSequence;
        this.h2.setText(charSequence);
        if (this.g2) {
            return;
        }
        openCutout();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.k1 == z) {
            return;
        }
        if (z) {
            addPlaceholderTextView();
        } else {
            removePlaceholderTextView();
            this.l1 = null;
        }
        this.k1 = z;
    }

    private boolean shouldUpdateEndDummyDrawable() {
        return (this.c.A() || ((this.c.w() && isEndIconVisible()) || this.c.t() != null)) && this.c.getMeasuredWidth() > 0;
    }

    private boolean shouldUpdateStartDummyDrawable() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.b.getMeasuredWidth() > 0;
    }

    private void showPlaceholderText() {
        if (this.l1 == null || !this.k1 || TextUtils.isEmpty(this.j1)) {
            return;
        }
        this.l1.setText(this.j1);
        u.beginDelayedTransition(this.a, this.o1);
        this.l1.setVisibility(0);
        this.l1.bringToFront();
        announceForAccessibility(this.j1);
    }

    private void updateBoxCollapsedPaddingTop() {
        if (this.E1 == 1) {
            if (qp9.isFontScaleAtLeast2_0(getContext())) {
                this.F1 = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (qp9.isFontScaleAtLeast1_3(getContext())) {
                this.F1 = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    private void updateBoxUnderlineBounds(@kya Rect rect) {
        rp9 rp9Var = this.z1;
        if (rp9Var != null) {
            int i2 = rect.bottom;
            rp9Var.setBounds(rect.left, i2 - this.H1, rect.right, i2);
        }
        rp9 rp9Var2 = this.A1;
        if (rp9Var2 != null) {
            int i3 = rect.bottom;
            rp9Var2.setBounds(rect.left, i3 - this.I1, rect.right, i3);
        }
    }

    private void updateCounter() {
        if (this.g1 != null) {
            EditText editText = this.d;
            n(editText == null ? null : editText.getText());
        }
    }

    private static void updateCounterContentDescription(@kya Context context, @kya TextView textView, int i2, int i3, boolean z) {
        textView.setContentDescription(context.getString(z ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    private void updateCounterTextAppearanceAndColor() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.g1;
        if (textView != null) {
            l(textView, this.N ? this.h1 : this.i1);
            if (!this.N && (colorStateList2 = this.q1) != null) {
                this.g1.setTextColor(colorStateList2);
            }
            if (!this.N || (colorStateList = this.r1) == null) {
                return;
            }
            this.g1.setTextColor(colorStateList);
        }
    }

    @pxf(29)
    private void updateCursorColor(boolean z) {
        ColorStateList colorStateListOrNull = ej9.getColorStateListOrNull(getContext(), R.attr.colorControlActivated);
        EditText editText = this.d;
        if (editText == null || editText.getTextCursorDrawable() == null || colorStateListOrNull == null) {
            return;
        }
        Drawable textCursorDrawable = this.d.getTextCursorDrawable();
        if (z) {
            ColorStateList colorStateListValueOf = this.a2;
            if (colorStateListValueOf == null) {
                colorStateListValueOf = ColorStateList.valueOf(this.J1);
            }
            colorStateListOrNull = colorStateListValueOf;
        }
        mi4.setTintList(textCursorDrawable, colorStateListOrNull);
    }

    private boolean updateEditTextHeightBasedOnIcon() {
        int iMax;
        if (this.d == null || this.d.getMeasuredHeight() >= (iMax = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            return false;
        }
        this.d.setMinimumHeight(iMax);
        return true;
    }

    private void updateInputLayoutMargins() {
        if (this.E1 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int iCalculateLabelMarginTop = calculateLabelMarginTop();
            if (iCalculateLabelMarginTop != layoutParams.topMargin) {
                layoutParams.topMargin = iCalculateLabelMarginTop;
                this.a.requestLayout();
            }
        }
    }

    private void updateLabelState(boolean z, boolean z3) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.d;
        boolean z4 = false;
        boolean z5 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.d;
        if (editText2 != null && editText2.hasFocus()) {
            z4 = true;
        }
        ColorStateList colorStateList2 = this.V1;
        if (colorStateList2 != null) {
            this.h2.setCollapsedAndExpandedTextColor(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.V1;
            this.h2.setCollapsedAndExpandedTextColor(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f2) : this.f2));
        } else if (m()) {
            this.h2.setCollapsedAndExpandedTextColor(this.H.n());
        } else if (this.N && (textView = this.g1) != null) {
            this.h2.setCollapsedAndExpandedTextColor(textView.getTextColors());
        } else if (z4 && (colorStateList = this.W1) != null) {
            this.h2.setCollapsedTextColor(colorStateList);
        }
        if (z5 || !this.i2 || (isEnabled() && z4)) {
            if (z3 || this.g2) {
                collapseHint(z);
                return;
            }
            return;
        }
        if (z3 || !this.g2) {
            expandHint(z);
        }
    }

    private void updatePlaceholderMeasurementsBasedOnEditText() {
        EditText editText;
        if (this.l1 == null || (editText = this.d) == null) {
            return;
        }
        this.l1.setGravity(editText.getGravity());
        this.l1.setPadding(this.d.getCompoundPaddingLeft(), this.d.getCompoundPaddingTop(), this.d.getCompoundPaddingRight(), this.d.getCompoundPaddingBottom());
    }

    private void updatePlaceholderText() {
        EditText editText = this.d;
        updatePlaceholderText(editText == null ? null : editText.getText());
    }

    private void updateStrokeErrorColor(boolean z, boolean z3) {
        int defaultColor = this.a2.getDefaultColor();
        int colorForState = this.a2.getColorForState(new int[]{android.R.attr.state_hovered, 16842910}, defaultColor);
        int colorForState2 = this.a2.getColorForState(new int[]{android.R.attr.state_activated, 16842910}, defaultColor);
        if (z) {
            this.J1 = colorForState2;
        } else if (z3) {
            this.J1 = colorForState;
        } else {
            this.J1 = defaultColor;
        }
    }

    public void addOnEditTextAttachedListener(@kya i iVar) {
        this.R1.add(iVar);
        if (this.d != null) {
            iVar.onEditTextAttached(this);
        }
    }

    public void addOnEndIconChangedListener(@kya j jVar) {
        this.c.addOnEndIconChangedListener(jVar);
    }

    @Override // android.view.ViewGroup
    public void addView(@kya View view, int i2, @kya ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i2, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.a.addView(view, layoutParams2);
        this.a.setLayoutParams(layoutParams);
        updateInputLayoutMargins();
        setEditText((EditText) view);
    }

    public void clearOnEditTextAttachedListeners() {
        this.R1.clear();
    }

    public void clearOnEndIconChangedListeners() {
        this.c.h();
    }

    @Override // android.view.ViewGroup, android.view.View
    @pxf(26)
    public void dispatchProvideAutofillStructure(@kya ViewStructure viewStructure, int i2) {
        EditText editText = this.d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i2);
            return;
        }
        if (this.e != null) {
            boolean z = this.u1;
            this.u1 = false;
            CharSequence hint = editText.getHint();
            this.d.setHint(this.e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i2);
                return;
            } finally {
                this.d.setHint(hint);
                this.u1 = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i2);
        onProvideAutofillVirtualStructure(viewStructure, i2);
        viewStructure.setChildCount(this.a.getChildCount());
        for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
            View childAt = this.a.getChildAt(i3);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i3);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i2);
            if (childAt == this.d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@kya SparseArray<Parcelable> sparseArray) {
        this.m2 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.m2 = false;
    }

    @Override // android.view.View
    public void draw(@kya Canvas canvas) {
        super.draw(canvas);
        drawHint(canvas);
        drawBoxUnderline(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.l2) {
            return;
        }
        this.l2 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        a52 a52Var = this.h2;
        boolean state = a52Var != null ? a52Var.setState(drawableState) : false;
        if (this.d != null) {
            r(vfh.isLaidOut(this) && isEnabled());
        }
        p();
        s();
        if (state) {
            invalidate();
        }
        this.l2 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + calculateLabelMarginTop() : super.getBaseline();
    }

    @kya
    public rp9 getBoxBackground() {
        int i2 = this.E1;
        if (i2 == 1 || i2 == 2) {
            return this.v1;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.K1;
    }

    public int getBoxBackgroundMode() {
        return this.E1;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.F1;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return jjh.isLayoutRtl(this) ? this.B1.getBottomLeftCornerSize().getCornerSize(this.N1) : this.B1.getBottomRightCornerSize().getCornerSize(this.N1);
    }

    public float getBoxCornerRadiusBottomStart() {
        return jjh.isLayoutRtl(this) ? this.B1.getBottomRightCornerSize().getCornerSize(this.N1) : this.B1.getBottomLeftCornerSize().getCornerSize(this.N1);
    }

    public float getBoxCornerRadiusTopEnd() {
        return jjh.isLayoutRtl(this) ? this.B1.getTopLeftCornerSize().getCornerSize(this.N1) : this.B1.getTopRightCornerSize().getCornerSize(this.N1);
    }

    public float getBoxCornerRadiusTopStart() {
        return jjh.isLayoutRtl(this) ? this.B1.getTopRightCornerSize().getCornerSize(this.N1) : this.B1.getTopLeftCornerSize().getCornerSize(this.N1);
    }

    public int getBoxStrokeColor() {
        return this.Z1;
    }

    @l1b
    public ColorStateList getBoxStrokeErrorColor() {
        return this.a2;
    }

    public int getBoxStrokeWidth() {
        return this.H1;
    }

    public int getBoxStrokeWidthFocused() {
        return this.I1;
    }

    public int getCounterMaxLength() {
        return this.M;
    }

    @l1b
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.L && this.N && (textView = this.g1) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @l1b
    public ColorStateList getCounterOverflowTextColor() {
        return this.r1;
    }

    @l1b
    public ColorStateList getCounterTextColor() {
        return this.q1;
    }

    @l1b
    public ColorStateList getDefaultHintTextColor() {
        return this.V1;
    }

    @l1b
    public EditText getEditText() {
        return this.d;
    }

    @l1b
    public CharSequence getEndIconContentDescription() {
        return this.c.j();
    }

    @l1b
    public Drawable getEndIconDrawable() {
        return this.c.l();
    }

    public int getEndIconMinSize() {
        return this.c.m();
    }

    public int getEndIconMode() {
        return this.c.n();
    }

    @kya
    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.o();
    }

    @kya
    public CheckableImageButton getEndIconView() {
        return this.c.p();
    }

    @l1b
    public CharSequence getError() {
        if (this.H.x()) {
            return this.H.l();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.H.j();
    }

    @l1b
    public CharSequence getErrorContentDescription() {
        return this.H.k();
    }

    @m92
    public int getErrorCurrentTextColors() {
        return this.H.m();
    }

    @l1b
    public Drawable getErrorIconDrawable() {
        return this.c.q();
    }

    @l1b
    public CharSequence getHelperText() {
        if (this.H.y()) {
            return this.H.o();
        }
        return null;
    }

    @m92
    public int getHelperTextCurrentTextColor() {
        return this.H.r();
    }

    @l1b
    public CharSequence getHint() {
        if (this.s1) {
            return this.t1;
        }
        return null;
    }

    @mkh
    public final float getHintCollapsedTextHeight() {
        return this.h2.getCollapsedTextHeight();
    }

    @mkh
    public final int getHintCurrentCollapsedTextColor() {
        return this.h2.getCurrentCollapsedTextColor();
    }

    @l1b
    public ColorStateList getHintTextColor() {
        return this.W1;
    }

    @kya
    public h getLengthCounter() {
        return this.Q;
    }

    public int getMaxEms() {
        return this.m;
    }

    @v1d
    public int getMaxWidth() {
        return this.F;
    }

    public int getMinEms() {
        return this.f;
    }

    @v1d
    public int getMinWidth() {
        return this.C;
    }

    @l1b
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.c.r();
    }

    @l1b
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.s();
    }

    @l1b
    public CharSequence getPlaceholderText() {
        if (this.k1) {
            return this.j1;
        }
        return null;
    }

    @qnf
    public int getPlaceholderTextAppearance() {
        return this.n1;
    }

    @l1b
    public ColorStateList getPlaceholderTextColor() {
        return this.m1;
    }

    @l1b
    public CharSequence getPrefixText() {
        return this.b.a();
    }

    @l1b
    public ColorStateList getPrefixTextColor() {
        return this.b.b();
    }

    @kya
    public TextView getPrefixTextView() {
        return this.b.c();
    }

    @kya
    public mpe getShapeAppearanceModel() {
        return this.B1;
    }

    @l1b
    public CharSequence getStartIconContentDescription() {
        return this.b.d();
    }

    @l1b
    public Drawable getStartIconDrawable() {
        return this.b.e();
    }

    public int getStartIconMinSize() {
        return this.b.f();
    }

    @kya
    public ImageView.ScaleType getStartIconScaleType() {
        return this.b.g();
    }

    @l1b
    public CharSequence getSuffixText() {
        return this.c.t();
    }

    @l1b
    public ColorStateList getSuffixTextColor() {
        return this.c.u();
    }

    @kya
    public TextView getSuffixTextView() {
        return this.c.v();
    }

    @l1b
    public Typeface getTypeface() {
        return this.O1;
    }

    @mkh
    public void h(float f2) {
        if (this.h2.getExpansionFraction() == f2) {
            return;
        }
        if (this.k2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.k2 = valueAnimator;
            valueAnimator.setInterpolator(wja.resolveThemeInterpolator(getContext(), R.attr.motionEasingEmphasizedInterpolator, qy.b));
            this.k2.setDuration(wja.resolveThemeDuration(getContext(), R.attr.motionDurationMedium4, 167));
            this.k2.addUpdateListener(new d());
        }
        this.k2.setFloatValues(this.h2.getExpansionFraction(), f2);
        this.k2.start();
    }

    @mkh
    public boolean i() {
        return cutoutEnabled() && ((wd3) this.v1).l();
    }

    public boolean isCounterEnabled() {
        return this.L;
    }

    public boolean isEndIconCheckable() {
        return this.c.x();
    }

    public boolean isEndIconVisible() {
        return this.c.z();
    }

    public boolean isErrorEnabled() {
        return this.H.x();
    }

    public boolean isExpandedHintEnabled() {
        return this.i2;
    }

    public boolean isHelperTextEnabled() {
        return this.H.y();
    }

    public boolean isHintAnimationEnabled() {
        return this.j2;
    }

    public boolean isHintEnabled() {
        return this.s1;
    }

    @Deprecated
    public boolean isPasswordVisibilityToggleEnabled() {
        return this.c.B();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isProvidingHint() {
        return this.u1;
    }

    public boolean isStartIconCheckable() {
        return this.b.h();
    }

    public boolean isStartIconVisible() {
        return this.b.i();
    }

    @mkh
    public final boolean j() {
        return this.H.s();
    }

    public final boolean k() {
        return this.g2;
    }

    public void l(@kya TextView textView, @qnf int i2) {
        try {
            j7g.setTextAppearance(textView, i2);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        j7g.setTextAppearance(textView, R.style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(gx2.getColor(getContext(), R.color.design_error));
    }

    public boolean m() {
        return this.H.i();
    }

    public void n(@l1b Editable editable) {
        int iCountLength = this.Q.countLength(editable);
        boolean z = this.N;
        int i2 = this.M;
        if (i2 == -1) {
            this.g1.setText(String.valueOf(iCountLength));
            this.g1.setContentDescription(null);
            this.N = false;
        } else {
            this.N = iCountLength > i2;
            updateCounterContentDescription(getContext(), this.g1, iCountLength, this.M, this.N);
            if (z != this.N) {
                updateCounterTextAppearanceAndColor();
            }
            this.g1.setText(lz0.getInstance().unicodeWrap(getContext().getString(R.string.character_counter_pattern, Integer.valueOf(iCountLength), Integer.valueOf(this.M))));
        }
        if (this.d == null || z == this.N) {
            return;
        }
        r(false);
        s();
        p();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public boolean o() {
        boolean z;
        if (this.d == null) {
            return false;
        }
        boolean z3 = true;
        if (shouldUpdateStartDummyDrawable()) {
            int measuredWidth = this.b.getMeasuredWidth() - this.d.getPaddingLeft();
            if (this.P1 == null || this.Q1 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.P1 = colorDrawable;
                this.Q1 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = j7g.getCompoundDrawablesRelative(this.d);
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.P1;
            if (drawable != drawable2) {
                j7g.setCompoundDrawablesRelative(this.d, drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.P1 != null) {
            Drawable[] compoundDrawablesRelative2 = j7g.getCompoundDrawablesRelative(this.d);
            j7g.setCompoundDrawablesRelative(this.d, null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.P1 = null;
            z = true;
        } else {
            z = false;
        }
        if (shouldUpdateEndDummyDrawable()) {
            int measuredWidth2 = this.c.v().getMeasuredWidth() - this.d.getPaddingRight();
            CheckableImageButton checkableImageButtonI = this.c.i();
            if (checkableImageButtonI != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonI.getMeasuredWidth() + sg9.getMarginStart((ViewGroup.MarginLayoutParams) checkableImageButtonI.getLayoutParams());
            }
            Drawable[] compoundDrawablesRelative3 = j7g.getCompoundDrawablesRelative(this.d);
            Drawable drawable3 = this.S1;
            if (drawable3 == null || this.T1 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.S1 = colorDrawable2;
                    this.T1 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.S1;
                if (drawable4 != drawable5) {
                    this.U1 = drawable4;
                    j7g.setCompoundDrawablesRelative(this.d, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z3 = z;
                }
            } else {
                this.T1 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                j7g.setCompoundDrawablesRelative(this.d, compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.S1, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.S1 == null) {
                return z;
            }
            Drawable[] compoundDrawablesRelative4 = j7g.getCompoundDrawablesRelative(this.d);
            if (compoundDrawablesRelative4[2] == this.S1) {
                j7g.setCompoundDrawablesRelative(this.d, compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.U1, compoundDrawablesRelative4[3]);
            } else {
                z3 = z;
            }
            this.S1 = null;
        }
        return z3;
    }

    @Override // android.view.View
    public void onConfigurationChanged(@kya Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.h2.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        EditText editText = this.d;
        if (editText != null) {
            Rect rect = this.L1;
            c04.getDescendantRect(this, editText, rect);
            updateBoxUnderlineBounds(rect);
            if (this.s1) {
                this.h2.setExpandedTextSize(this.d.getTextSize());
                int gravity = this.d.getGravity();
                this.h2.setCollapsedTextGravity((gravity & (-113)) | 48);
                this.h2.setExpandedTextGravity(gravity);
                this.h2.setCollapsedBounds(calculateCollapsedTextBounds(rect));
                this.h2.setExpandedBounds(calculateExpandedTextBounds(rect));
                this.h2.recalculate();
                if (!cutoutEnabled() || this.g2) {
                    return;
                }
                openCutout();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        boolean zUpdateEditTextHeightBasedOnIcon = updateEditTextHeightBasedOnIcon();
        boolean zO = o();
        if (zUpdateEditTextHeightBasedOnIcon || zO) {
            this.d.post(new c());
        }
        updatePlaceholderMeasurementsBasedOnEditText();
        this.c.i0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@l1b Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.a);
        if (savedState.b) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        boolean z = i2 == 1;
        if (z != this.C1) {
            float cornerSize = this.B1.getTopLeftCornerSize().getCornerSize(this.N1);
            float cornerSize2 = this.B1.getTopRightCornerSize().getCornerSize(this.N1);
            mpe mpeVarBuild = mpe.builder().setTopLeftCorner(this.B1.getTopRightCorner()).setTopRightCorner(this.B1.getTopLeftCorner()).setBottomLeftCorner(this.B1.getBottomRightCorner()).setBottomRightCorner(this.B1.getBottomLeftCorner()).setTopLeftCornerSize(cornerSize2).setTopRightCornerSize(cornerSize).setBottomLeftCornerSize(this.B1.getBottomRightCornerSize().getCornerSize(this.N1)).setBottomRightCornerSize(this.B1.getBottomLeftCornerSize().getCornerSize(this.N1)).build();
            this.C1 = z;
            setShapeAppearanceModel(mpeVarBuild);
        }
    }

    @Override // android.view.View
    @l1b
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m()) {
            savedState.a = getError();
        }
        savedState.b = this.c.y();
        return savedState;
    }

    public void p() {
        Drawable background;
        TextView textView;
        EditText editText = this.d;
        if (editText == null || this.E1 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (ej4.canSafelyMutateDrawable(background)) {
            background = background.mutate();
        }
        if (m()) {
            background.setColorFilter(j20.getPorterDuffColorFilter(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.N && (textView = this.g1) != null) {
            background.setColorFilter(j20.getPorterDuffColorFilter(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mi4.clearColorFilter(background);
            this.d.refreshDrawableState();
        }
    }

    @Deprecated
    public void passwordVisibilityToggleRequested(boolean z) {
        this.c.h0(z);
    }

    public void q() {
        EditText editText = this.d;
        if (editText == null || this.v1 == null) {
            return;
        }
        if ((this.y1 || editText.getBackground() == null) && this.E1 != 0) {
            vfh.setBackground(this.d, getEditTextBoxBackground());
            this.y1 = true;
        }
    }

    public void r(boolean z) {
        updateLabelState(z, false);
    }

    public void refreshEndIconDrawableState() {
        this.c.E();
    }

    public void refreshErrorIconDrawableState() {
        this.c.F();
    }

    public void refreshStartIconDrawableState() {
        this.b.k();
    }

    public void removeOnEditTextAttachedListener(@kya i iVar) {
        this.R1.remove(iVar);
    }

    public void removeOnEndIconChangedListener(@kya j jVar) {
        this.c.removeOnEndIconChangedListener(jVar);
    }

    public void s() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.v1 == null || this.E1 == 0) {
            return;
        }
        boolean z = false;
        boolean z3 = isFocused() || ((editText2 = this.d) != null && editText2.hasFocus());
        boolean z4 = isHovered() || ((editText = this.d) != null && editText.isHovered());
        if (m() || (this.g1 != null && this.N)) {
            z = true;
        }
        if (!isEnabled()) {
            this.J1 = this.f2;
        } else if (m()) {
            if (this.a2 != null) {
                updateStrokeErrorColor(z3, z4);
            } else {
                this.J1 = getErrorCurrentTextColors();
            }
        } else if (!this.N || (textView = this.g1) == null) {
            if (z3) {
                this.J1 = this.Z1;
            } else if (z4) {
                this.J1 = this.Y1;
            } else {
                this.J1 = this.X1;
            }
        } else if (this.a2 != null) {
            updateStrokeErrorColor(z3, z4);
        } else {
            this.J1 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            updateCursorColor(z);
        }
        this.c.D();
        refreshStartIconDrawableState();
        if (this.E1 == 2) {
            int i2 = this.G1;
            if (z3 && isEnabled()) {
                this.G1 = this.I1;
            } else {
                this.G1 = this.H1;
            }
            if (this.G1 != i2) {
                recalculateCutout();
            }
        }
        if (this.E1 == 1) {
            if (!isEnabled()) {
                this.K1 = this.c2;
            } else if (z4 && !z3) {
                this.K1 = this.e2;
            } else if (z3) {
                this.K1 = this.d2;
            } else {
                this.K1 = this.b2;
            }
        }
        applyBoxAttributes();
    }

    public void setBoxBackgroundColor(@m92 int i2) {
        if (this.K1 != i2) {
            this.K1 = i2;
            this.b2 = i2;
            this.d2 = i2;
            this.e2 = i2;
            applyBoxAttributes();
        }
    }

    public void setBoxBackgroundColorResource(@ba2 int i2) {
        setBoxBackgroundColor(gx2.getColor(getContext(), i2));
    }

    public void setBoxBackgroundColorStateList(@kya ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.b2 = defaultColor;
        this.K1 = defaultColor;
        this.c2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.d2 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, 16842910}, -1);
        this.e2 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, 16842910}, -1);
        applyBoxAttributes();
    }

    public void setBoxBackgroundMode(int i2) {
        if (i2 == this.E1) {
            return;
        }
        this.E1 = i2;
        if (this.d != null) {
            onApplyBoxBackgroundMode();
        }
    }

    public void setBoxCollapsedPaddingTop(int i2) {
        this.F1 = i2;
    }

    public void setBoxCornerFamily(int i2) {
        this.B1 = this.B1.toBuilder().setTopLeftCorner(i2, this.B1.getTopLeftCornerSize()).setTopRightCorner(i2, this.B1.getTopRightCornerSize()).setBottomLeftCorner(i2, this.B1.getBottomLeftCornerSize()).setBottomRightCorner(i2, this.B1.getBottomRightCornerSize()).build();
        applyBoxAttributes();
    }

    public void setBoxCornerRadii(float f2, float f3, float f4, float f5) {
        boolean zIsLayoutRtl = jjh.isLayoutRtl(this);
        this.C1 = zIsLayoutRtl;
        float f6 = zIsLayoutRtl ? f3 : f2;
        if (!zIsLayoutRtl) {
            f2 = f3;
        }
        float f7 = zIsLayoutRtl ? f5 : f4;
        if (!zIsLayoutRtl) {
            f4 = f5;
        }
        rp9 rp9Var = this.v1;
        if (rp9Var != null && rp9Var.getTopLeftCornerResolvedSize() == f6 && this.v1.getTopRightCornerResolvedSize() == f2 && this.v1.getBottomLeftCornerResolvedSize() == f7 && this.v1.getBottomRightCornerResolvedSize() == f4) {
            return;
        }
        this.B1 = this.B1.toBuilder().setTopLeftCornerSize(f6).setTopRightCornerSize(f2).setBottomLeftCornerSize(f7).setBottomRightCornerSize(f4).build();
        applyBoxAttributes();
    }

    public void setBoxCornerRadiiResources(@z54 int i2, @z54 int i3, @z54 int i4, @z54 int i5) {
        setBoxCornerRadii(getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i3), getContext().getResources().getDimension(i5), getContext().getResources().getDimension(i4));
    }

    public void setBoxStrokeColor(@m92 int i2) {
        if (this.Z1 != i2) {
            this.Z1 = i2;
            s();
        }
    }

    public void setBoxStrokeColorStateList(@kya ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.X1 = colorStateList.getDefaultColor();
            this.f2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.Y1 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, 16842910}, -1);
            this.Z1 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, 16842910}, -1);
        } else if (this.Z1 != colorStateList.getDefaultColor()) {
            this.Z1 = colorStateList.getDefaultColor();
        }
        s();
    }

    public void setBoxStrokeErrorColor(@l1b ColorStateList colorStateList) {
        if (this.a2 != colorStateList) {
            this.a2 = colorStateList;
            s();
        }
    }

    public void setBoxStrokeWidth(int i2) {
        this.H1 = i2;
        s();
    }

    public void setBoxStrokeWidthFocused(int i2) {
        this.I1 = i2;
        s();
    }

    public void setBoxStrokeWidthFocusedResource(@z54 int i2) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i2));
    }

    public void setBoxStrokeWidthResource(@z54 int i2) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i2));
    }

    public void setCounterEnabled(boolean z) {
        if (this.L != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.g1 = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.O1;
                if (typeface != null) {
                    this.g1.setTypeface(typeface);
                }
                this.g1.setMaxLines(1);
                this.H.e(this.g1, 2);
                sg9.setMarginStart((ViewGroup.MarginLayoutParams) this.g1.getLayoutParams(), getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                updateCounterTextAppearanceAndColor();
                updateCounter();
            } else {
                this.H.z(this.g1, 2);
                this.g1 = null;
            }
            this.L = z;
        }
    }

    public void setCounterMaxLength(int i2) {
        if (this.M != i2) {
            if (i2 > 0) {
                this.M = i2;
            } else {
                this.M = -1;
            }
            if (this.L) {
                updateCounter();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i2) {
        if (this.h1 != i2) {
            this.h1 = i2;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterOverflowTextColor(@l1b ColorStateList colorStateList) {
        if (this.r1 != colorStateList) {
            this.r1 = colorStateList;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterTextAppearance(int i2) {
        if (this.i1 != i2) {
            this.i1 = i2;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setCounterTextColor(@l1b ColorStateList colorStateList) {
        if (this.q1 != colorStateList) {
            this.q1 = colorStateList;
            updateCounterTextAppearanceAndColor();
        }
    }

    public void setDefaultHintTextColor(@l1b ColorStateList colorStateList) {
        this.V1 = colorStateList;
        this.W1 = colorStateList;
        if (this.d != null) {
            r(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        recursiveSetEnabled(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.c.H(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.c.I(z);
    }

    public void setEndIconContentDescription(@tkf int i2) {
        this.c.J(i2);
    }

    public void setEndIconDrawable(@ui4 int i2) {
        this.c.L(i2);
    }

    public void setEndIconMinSize(@nu7(from = 0) int i2) {
        this.c.N(i2);
    }

    public void setEndIconMode(int i2) {
        this.c.O(i2);
    }

    public void setEndIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        this.c.setEndIconOnClickListener(onClickListener);
    }

    public void setEndIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.c.setEndIconOnLongClickListener(onLongClickListener);
    }

    public void setEndIconScaleType(@kya ImageView.ScaleType scaleType) {
        this.c.P(scaleType);
    }

    public void setEndIconTintList(@l1b ColorStateList colorStateList) {
        this.c.Q(colorStateList);
    }

    public void setEndIconTintMode(@l1b PorterDuff.Mode mode) {
        this.c.R(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.c.S(z);
    }

    public void setError(@l1b CharSequence charSequence) {
        if (!this.H.x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.H.u();
        } else {
            this.H.J(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i2) {
        this.H.A(i2);
    }

    public void setErrorContentDescription(@l1b CharSequence charSequence) {
        this.H.B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.H.C(z);
    }

    public void setErrorIconDrawable(@ui4 int i2) {
        this.c.T(i2);
    }

    public void setErrorIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        this.c.setErrorIconOnClickListener(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.c.setErrorIconOnLongClickListener(onLongClickListener);
    }

    public void setErrorIconTintList(@l1b ColorStateList colorStateList) {
        this.c.V(colorStateList);
    }

    public void setErrorIconTintMode(@l1b PorterDuff.Mode mode) {
        this.c.W(mode);
    }

    public void setErrorTextAppearance(@qnf int i2) {
        this.H.D(i2);
    }

    public void setErrorTextColor(@l1b ColorStateList colorStateList) {
        this.H.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.i2 != z) {
            this.i2 = z;
            r(false);
        }
    }

    public void setHelperText(@l1b CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (isHelperTextEnabled()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!isHelperTextEnabled()) {
                setHelperTextEnabled(true);
            }
            this.H.K(charSequence);
        }
    }

    public void setHelperTextColor(@l1b ColorStateList colorStateList) {
        this.H.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.H.G(z);
    }

    public void setHelperTextTextAppearance(@qnf int i2) {
        this.H.F(i2);
    }

    public void setHint(@l1b CharSequence charSequence) {
        if (this.s1) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.j2 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.s1) {
            this.s1 = z;
            if (z) {
                CharSequence hint = this.d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.t1)) {
                        setHint(hint);
                    }
                    this.d.setHint((CharSequence) null);
                }
                this.u1 = true;
            } else {
                this.u1 = false;
                if (!TextUtils.isEmpty(this.t1) && TextUtils.isEmpty(this.d.getHint())) {
                    this.d.setHint(this.t1);
                }
                setHintInternal(null);
            }
            if (this.d != null) {
                updateInputLayoutMargins();
            }
        }
    }

    public void setHintTextAppearance(@qnf int i2) {
        this.h2.setCollapsedTextAppearance(i2);
        this.W1 = this.h2.getCollapsedTextColor();
        if (this.d != null) {
            r(false);
            updateInputLayoutMargins();
        }
    }

    public void setHintTextColor(@l1b ColorStateList colorStateList) {
        if (this.W1 != colorStateList) {
            if (this.V1 == null) {
                this.h2.setCollapsedTextColor(colorStateList);
            }
            this.W1 = colorStateList;
            if (this.d != null) {
                r(false);
            }
        }
    }

    public void setLengthCounter(@kya h hVar) {
        this.Q = hVar;
    }

    public void setMaxEms(int i2) {
        this.m = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxEms(i2);
    }

    public void setMaxWidth(@v1d int i2) {
        this.F = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMaxWidth(i2);
    }

    public void setMaxWidthResource(@z54 int i2) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    public void setMinEms(int i2) {
        this.f = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinEms(i2);
    }

    public void setMinWidth(@v1d int i2) {
        this.C = i2;
        EditText editText = this.d;
        if (editText == null || i2 == -1) {
            return;
        }
        editText.setMinWidth(i2);
    }

    public void setMinWidthResource(@z54 int i2) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i2));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@tkf int i2) {
        this.c.X(i2);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@ui4 int i2) {
        this.c.Z(i2);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.c.b0(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@l1b ColorStateList colorStateList) {
        this.c.c0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@l1b PorterDuff.Mode mode) {
        this.c.d0(mode);
    }

    public void setPlaceholderText(@l1b CharSequence charSequence) {
        if (this.l1 == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.l1 = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            vfh.setImportantForAccessibility(this.l1, 2);
            androidx.transition.i iVarCreatePlaceholderFadeTransition = createPlaceholderFadeTransition();
            this.o1 = iVarCreatePlaceholderFadeTransition;
            iVarCreatePlaceholderFadeTransition.setStartDelay(67L);
            this.p1 = createPlaceholderFadeTransition();
            setPlaceholderTextAppearance(this.n1);
            setPlaceholderTextColor(this.m1);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.k1) {
                setPlaceholderTextEnabled(true);
            }
            this.j1 = charSequence;
        }
        updatePlaceholderText();
    }

    public void setPlaceholderTextAppearance(@qnf int i2) {
        this.n1 = i2;
        TextView textView = this.l1;
        if (textView != null) {
            j7g.setTextAppearance(textView, i2);
        }
    }

    public void setPlaceholderTextColor(@l1b ColorStateList colorStateList) {
        if (this.m1 != colorStateList) {
            this.m1 = colorStateList;
            TextView textView = this.l1;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(@l1b CharSequence charSequence) {
        this.b.l(charSequence);
    }

    public void setPrefixTextAppearance(@qnf int i2) {
        this.b.m(i2);
    }

    public void setPrefixTextColor(@kya ColorStateList colorStateList) {
        this.b.n(colorStateList);
    }

    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        rp9 rp9Var = this.v1;
        if (rp9Var == null || rp9Var.getShapeAppearanceModel() == mpeVar) {
            return;
        }
        this.B1 = mpeVar;
        applyBoxAttributes();
    }

    public void setStartIconCheckable(boolean z) {
        this.b.o(z);
    }

    public void setStartIconContentDescription(@tkf int i2) {
        setStartIconContentDescription(i2 != 0 ? getResources().getText(i2) : null);
    }

    public void setStartIconDrawable(@ui4 int i2) {
        setStartIconDrawable(i2 != 0 ? r20.getDrawable(getContext(), i2) : null);
    }

    public void setStartIconMinSize(@nu7(from = 0) int i2) {
        this.b.r(i2);
    }

    public void setStartIconOnClickListener(@l1b View.OnClickListener onClickListener) {
        this.b.setStartIconOnClickListener(onClickListener);
    }

    public void setStartIconOnLongClickListener(@l1b View.OnLongClickListener onLongClickListener) {
        this.b.setStartIconOnLongClickListener(onLongClickListener);
    }

    public void setStartIconScaleType(@kya ImageView.ScaleType scaleType) {
        this.b.s(scaleType);
    }

    public void setStartIconTintList(@l1b ColorStateList colorStateList) {
        this.b.t(colorStateList);
    }

    public void setStartIconTintMode(@l1b PorterDuff.Mode mode) {
        this.b.u(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.b.v(z);
    }

    public void setSuffixText(@l1b CharSequence charSequence) {
        this.c.e0(charSequence);
    }

    public void setSuffixTextAppearance(@qnf int i2) {
        this.c.f0(i2);
    }

    public void setSuffixTextColor(@kya ColorStateList colorStateList) {
        this.c.g0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@l1b e eVar) {
        EditText editText = this.d;
        if (editText != null) {
            vfh.setAccessibilityDelegate(editText, eVar);
        }
    }

    public void setTypeface(@l1b Typeface typeface) {
        if (typeface != this.O1) {
            this.O1 = typeface;
            this.h2.setTypefaces(typeface);
            this.H.I(typeface);
            TextView textView = this.g1;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public TextInputLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textInputStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaceholderText(@l1b Editable editable) {
        if (this.Q.countLength(editable) != 0 || this.g2) {
            hidePlaceholderText();
        } else {
            showPlaceholderText();
        }
    }

    public void setEndIconContentDescription(@l1b CharSequence charSequence) {
        this.c.K(charSequence);
    }

    public void setEndIconDrawable(@l1b Drawable drawable) {
        this.c.M(drawable);
    }

    public void setErrorIconDrawable(@l1b Drawable drawable) {
        this.c.U(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@l1b CharSequence charSequence) {
        this.c.Y(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@l1b Drawable drawable) {
        this.c.a0(drawable);
    }

    public void setStartIconContentDescription(@l1b CharSequence charSequence) {
        this.b.p(charSequence);
    }

    public void setStartIconDrawable(@l1b Drawable drawable) {
        this.b.q(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@kya Context context, @l1b AttributeSet attributeSet, int i2) {
        int i3 = n2;
        super(wp9.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        this.f = -1;
        this.m = -1;
        this.C = -1;
        this.F = -1;
        this.H = new io7(this);
        this.Q = new h() { // from class: n4g
            @Override // com.google.android.material.textfield.TextInputLayout.h
            public final int countLength(Editable editable) {
                return TextInputLayout.lambda$new$0(editable);
            }
        };
        this.L1 = new Rect();
        this.M1 = new Rect();
        this.N1 = new RectF();
        this.R1 = new LinkedHashSet<>();
        a52 a52Var = new a52(this);
        this.h2 = a52Var;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = qy.a;
        a52Var.setTextSizeInterpolator(timeInterpolator);
        a52Var.setPositionInterpolator(timeInterpolator);
        a52Var.setCollapsedTextGravity(8388659);
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.TextInputLayout, i2, i3, R.styleable.TextInputLayout_counterTextAppearance, R.styleable.TextInputLayout_counterOverflowTextAppearance, R.styleable.TextInputLayout_errorTextAppearance, R.styleable.TextInputLayout_helperTextTextAppearance, R.styleable.TextInputLayout_hintTextAppearance);
        kef kefVar = new kef(this, fdgVarObtainTintedStyledAttributes);
        this.b = kefVar;
        this.s1 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_hintEnabled, true);
        setHint(fdgVarObtainTintedStyledAttributes.getText(R.styleable.TextInputLayout_android_hint));
        this.j2 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.i2 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_expandedHintEnabled, true);
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_android_minEms)) {
            setMinEms(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.TextInputLayout_android_minEms, -1));
        } else if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_android_minWidth)) {
            setMinWidth(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.TextInputLayout_android_minWidth, -1));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.TextInputLayout_android_maxEms, -1));
        } else if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.TextInputLayout_android_maxWidth, -1));
        }
        this.B1 = mpe.builder(context2, attributeSet, i2, i3).build();
        this.D1 = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.F1 = fdgVarObtainTintedStyledAttributes.getDimensionPixelOffset(R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.H1 = fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.I1 = fdgVarObtainTintedStyledAttributes.getDimensionPixelSize(R.styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.G1 = this.H1;
        float dimension = fdgVarObtainTintedStyledAttributes.getDimension(R.styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = fdgVarObtainTintedStyledAttributes.getDimension(R.styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = fdgVarObtainTintedStyledAttributes.getDimension(R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = fdgVarObtainTintedStyledAttributes.getDimension(R.styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        mpe.b builder = this.B1.toBuilder();
        if (dimension >= 0.0f) {
            builder.setTopLeftCornerSize(dimension);
        }
        if (dimension2 >= 0.0f) {
            builder.setTopRightCornerSize(dimension2);
        }
        if (dimension3 >= 0.0f) {
            builder.setBottomRightCornerSize(dimension3);
        }
        if (dimension4 >= 0.0f) {
            builder.setBottomLeftCornerSize(dimension4);
        }
        this.B1 = builder.build();
        ColorStateList colorStateList = qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateList != null) {
            int defaultColor = colorStateList.getDefaultColor();
            this.b2 = defaultColor;
            this.K1 = defaultColor;
            if (colorStateList.isStateful()) {
                this.c2 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                this.d2 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, 16842910}, -1);
                this.e2 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, 16842910}, -1);
            } else {
                this.d2 = this.b2;
                ColorStateList colorStateList2 = r20.getColorStateList(context2, R.color.mtrl_filled_background_color);
                this.c2 = colorStateList2.getColorForState(new int[]{-16842910}, -1);
                this.e2 = colorStateList2.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
        } else {
            this.K1 = 0;
            this.b2 = 0;
            this.c2 = 0;
            this.d2 = 0;
            this.e2 = 0;
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateList3 = fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_android_textColorHint);
            this.W1 = colorStateList3;
            this.V1 = colorStateList3;
        }
        ColorStateList colorStateList4 = qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.TextInputLayout_boxStrokeColor);
        this.Z1 = fdgVarObtainTintedStyledAttributes.getColor(R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.X1 = gx2.getColor(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.f2 = gx2.getColor(context2, R.color.mtrl_textinput_disabled_color);
        this.Y1 = gx2.getColor(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateList4 != null) {
            setBoxStrokeColorStateList(colorStateList4);
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int resourceId = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_errorTextAppearance, 0);
        CharSequence text = fdgVarObtainTintedStyledAttributes.getText(R.styleable.TextInputLayout_errorContentDescription);
        int i4 = fdgVarObtainTintedStyledAttributes.getInt(R.styleable.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean z = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_errorEnabled, false);
        int resourceId2 = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean z3 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence text2 = fdgVarObtainTintedStyledAttributes.getText(R.styleable.TextInputLayout_helperText);
        int resourceId3 = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence text3 = fdgVarObtainTintedStyledAttributes.getText(R.styleable.TextInputLayout_placeholderText);
        boolean z4 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.TextInputLayout_counterMaxLength, -1));
        this.i1 = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.h1 = fdgVarObtainTintedStyledAttributes.getResourceId(R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i4);
        setCounterOverflowTextAppearance(this.h1);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.i1);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_errorTextColor));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_helperTextTextColor));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_hintTextColor));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_counterTextColor));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(fdgVarObtainTintedStyledAttributes.getColorStateList(R.styleable.TextInputLayout_placeholderTextColor));
        }
        com.google.android.material.textfield.a aVar = new com.google.android.material.textfield.a(this, fdgVarObtainTintedStyledAttributes);
        this.c = aVar;
        boolean z5 = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.TextInputLayout_android_enabled, true);
        fdgVarObtainTintedStyledAttributes.recycle();
        vfh.setImportantForAccessibility(this, 2);
        vfh.setImportantForAutofill(this, 1);
        frameLayout.addView(kefVar);
        frameLayout.addView(aVar);
        addView(frameLayout);
        setEnabled(z5);
        setHelperTextEnabled(z3);
        setErrorEnabled(z);
        setCounterEnabled(z4);
        setHelperText(text2);
    }

    public void setHint(@tkf int i2) {
        setHint(i2 != 0 ? getResources().getText(i2) : null);
    }
}
