package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class aj9 {
    public static final double A = Math.cos(Math.toRadians(45.0d));
    public static final float B = 1.5f;
    public static final int C = 2;
    public static final Drawable D;
    public static final int E = 300;
    public static final int z = -1;

    @kya
    public final MaterialCardView a;

    @kya
    public final rp9 c;

    @kya
    public final rp9 d;

    @a64
    public int e;

    @a64
    public int f;
    public int g;

    @a64
    public int h;

    @l1b
    public Drawable i;

    @l1b
    public Drawable j;

    @l1b
    public ColorStateList k;

    @l1b
    public ColorStateList l;

    @l1b
    public mpe m;

    @l1b
    public ColorStateList n;

    @l1b
    public Drawable o;

    @l1b
    public LayerDrawable p;

    @l1b
    public rp9 q;

    @l1b
    public rp9 r;
    public boolean t;

    @l1b
    public ValueAnimator u;
    public final TimeInterpolator v;
    public final int w;
    public final int x;

    @kya
    public final Rect b = new Rect();
    public boolean s = false;
    public float y = 0.0f;

    public class a extends InsetDrawable {
        public a(Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        D = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public aj9(@kya MaterialCardView materialCardView, AttributeSet attributeSet, int i, @qnf int i2) {
        this.a = materialCardView;
        rp9 rp9Var = new rp9(materialCardView.getContext(), attributeSet, i, i2);
        this.c = rp9Var;
        rp9Var.initializeElevationOverlay(materialCardView.getContext());
        rp9Var.setShadowColor(-12303292);
        mpe.b builder = rp9Var.getShapeAppearanceModel().toBuilder();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R.styleable.CardView, i, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CardView_cardCornerRadius)) {
            builder.setAllCornerSizes(typedArrayObtainStyledAttributes.getDimension(R.styleable.CardView_cardCornerRadius, 0.0f));
        }
        this.d = new rp9();
        I(builder.build());
        this.v = wja.resolveThemeInterpolator(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, qy.a);
        this.w = wja.resolveThemeDuration(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.x = wja.resolveThemeDuration(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    private float calculateActualCornerPadding() {
        return Math.max(Math.max(calculateCornerPaddingForCornerTreatment(this.m.getTopLeftCorner(), this.c.getTopLeftCornerResolvedSize()), calculateCornerPaddingForCornerTreatment(this.m.getTopRightCorner(), this.c.getTopRightCornerResolvedSize())), Math.max(calculateCornerPaddingForCornerTreatment(this.m.getBottomRightCorner(), this.c.getBottomRightCornerResolvedSize()), calculateCornerPaddingForCornerTreatment(this.m.getBottomLeftCorner(), this.c.getBottomLeftCornerResolvedSize())));
    }

    private float calculateCornerPaddingForCornerTreatment(u03 u03Var, float f) {
        if (u03Var instanceof ntd) {
            return (float) ((1.0d - A) * ((double) f));
        }
        if (u03Var instanceof vd3) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    private float calculateHorizontalBackgroundPadding() {
        return this.a.getMaxCardElevation() + (shouldAddCornerPaddingOutsideCardBackground() ? calculateActualCornerPadding() : 0.0f);
    }

    private float calculateVerticalBackgroundPadding() {
        return (this.a.getMaxCardElevation() * 1.5f) + (shouldAddCornerPaddingOutsideCardBackground() ? calculateActualCornerPadding() : 0.0f);
    }

    private boolean canClipToOutline() {
        return this.c.isRoundRect();
    }

    @kya
    private Drawable createCompatRippleDrawable() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        rp9 rp9VarCreateForegroundShapeDrawable = createForegroundShapeDrawable();
        this.q = rp9VarCreateForegroundShapeDrawable;
        rp9VarCreateForegroundShapeDrawable.setFillColor(this.k);
        stateListDrawable.addState(new int[]{16842919}, this.q);
        return stateListDrawable;
    }

    @kya
    private Drawable createForegroundRippleDrawable() {
        if (!zrd.a) {
            return createCompatRippleDrawable();
        }
        this.r = createForegroundShapeDrawable();
        return new RippleDrawable(this.k, null, this.r);
    }

    @kya
    private rp9 createForegroundShapeDrawable() {
        return new rp9(this.m);
    }

    @kya
    private Drawable getClickableForeground() {
        if (this.o == null) {
            this.o = createForegroundRippleDrawable();
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    private float getParentCardViewCalculatedCornerPadding() {
        if (this.a.getPreventCornerOverlap() && this.a.getUseCompatPadding()) {
            return (float) ((1.0d - A) * ((double) this.a.getCardViewRadius()));
        }
        return 0.0f;
    }

    @kya
    private Drawable insetDrawable(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(calculateVerticalBackgroundPadding());
            iCeil = (int) Math.ceil(calculateHorizontalBackgroundPadding());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean isCheckedIconBottom() {
        return (this.g & 80) == 80;
    }

    private boolean isCheckedIconEnd() {
        return (this.g & py6.c) == 8388613;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateCheckedIcon$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.j.setAlpha((int) (255.0f * fFloatValue));
        this.y = fFloatValue;
    }

    private boolean shouldAddCornerPaddingInsideCardBackground() {
        return this.a.getPreventCornerOverlap() && !canClipToOutline();
    }

    private boolean shouldAddCornerPaddingOutsideCardBackground() {
        return this.a.getPreventCornerOverlap() && canClipToOutline() && this.a.getUseCompatPadding();
    }

    private void updateInsetForeground(Drawable drawable) {
        if (this.a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.a.getForeground()).setDrawable(drawable);
        } else {
            this.a.setForeground(insetDrawable(drawable));
        }
    }

    private void updateRippleColor() {
        Drawable drawable;
        if (zrd.a && (drawable = this.o) != null) {
            ((RippleDrawable) drawable).setColor(this.k);
            return;
        }
        rp9 rp9Var = this.q;
        if (rp9Var != null) {
            rp9Var.setFillColor(this.k);
        }
    }

    public void A(@l1b Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = mi4.wrap(drawable).mutate();
            this.j = drawableMutate;
            mi4.setTintList(drawableMutate, this.l);
            setChecked(this.a.isChecked());
        } else {
            this.j = D;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.j);
        }
    }

    public void B(int i) {
        this.g = i;
        v(this.a.getMeasuredWidth(), this.a.getMeasuredHeight());
    }

    public void C(@a64 int i) {
        this.e = i;
    }

    public void D(@a64 int i) {
        this.f = i;
    }

    public void E(@l1b ColorStateList colorStateList) {
        this.l = colorStateList;
        Drawable drawable = this.j;
        if (drawable != null) {
            mi4.setTintList(drawable, colorStateList);
        }
    }

    public void F(float f) {
        I(this.m.withCornerSize(f));
        this.i.invalidateSelf();
        if (shouldAddCornerPaddingOutsideCardBackground() || shouldAddCornerPaddingInsideCardBackground()) {
            N();
        }
        if (shouldAddCornerPaddingOutsideCardBackground()) {
            P();
        }
    }

    public void G(@it5(from = 0.0d, to = 1.0d) float f) {
        this.c.setInterpolation(f);
        rp9 rp9Var = this.d;
        if (rp9Var != null) {
            rp9Var.setInterpolation(f);
        }
        rp9 rp9Var2 = this.r;
        if (rp9Var2 != null) {
            rp9Var2.setInterpolation(f);
        }
    }

    public void H(@l1b ColorStateList colorStateList) {
        this.k = colorStateList;
        updateRippleColor();
    }

    public void I(@kya mpe mpeVar) {
        this.m = mpeVar;
        this.c.setShapeAppearanceModel(mpeVar);
        rp9 rp9Var = this.c;
        rp9Var.setShadowBitmapDrawingEnable(!rp9Var.isRoundRect());
        rp9 rp9Var2 = this.d;
        if (rp9Var2 != null) {
            rp9Var2.setShapeAppearanceModel(mpeVar);
        }
        rp9 rp9Var3 = this.r;
        if (rp9Var3 != null) {
            rp9Var3.setShapeAppearanceModel(mpeVar);
        }
        rp9 rp9Var4 = this.q;
        if (rp9Var4 != null) {
            rp9Var4.setShapeAppearanceModel(mpeVar);
        }
    }

    public void J(ColorStateList colorStateList) {
        if (this.n == colorStateList) {
            return;
        }
        this.n = colorStateList;
        Q();
    }

    public void K(@a64 int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        Q();
    }

    public void L(int i, int i2, int i3, int i4) {
        this.b.set(i, i2, i3, i4);
        N();
    }

    public void M() {
        Drawable drawable = this.i;
        Drawable clickableForeground = this.a.isClickable() ? getClickableForeground() : this.d;
        this.i = clickableForeground;
        if (drawable != clickableForeground) {
            updateInsetForeground(clickableForeground);
        }
    }

    public void N() {
        int iCalculateActualCornerPadding = (int) (((shouldAddCornerPaddingInsideCardBackground() || shouldAddCornerPaddingOutsideCardBackground()) ? calculateActualCornerPadding() : 0.0f) - getParentCardViewCalculatedCornerPadding());
        MaterialCardView materialCardView = this.a;
        Rect rect = this.b;
        materialCardView.e(rect.left + iCalculateActualCornerPadding, rect.top + iCalculateActualCornerPadding, rect.right + iCalculateActualCornerPadding, rect.bottom + iCalculateActualCornerPadding);
    }

    public void O() {
        this.c.setElevation(this.a.getCardElevation());
    }

    public void P() {
        if (!s()) {
            this.a.setBackgroundInternal(insetDrawable(this.c));
        }
        this.a.setForeground(insetDrawable(this.i));
    }

    public void Q() {
        this.d.setStroke(this.h, this.n);
    }

    public void animateCheckedIcon(boolean z2) {
        float f = z2 ? 1.0f : 0.0f;
        float f2 = z2 ? 1.0f - this.y : this.y;
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.y, f);
        this.u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zi9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.a.lambda$animateCheckedIcon$0(valueAnimator2);
            }
        });
        this.u.setInterpolator(this.v);
        this.u.setDuration((long) ((z2 ? this.w : this.x) * f2));
        this.u.start();
    }

    @smd(api = 23)
    public void b() {
        Drawable drawable = this.o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.o.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    @kya
    public rp9 c() {
        return this.c;
    }

    public ColorStateList d() {
        return this.c.getFillColor();
    }

    public ColorStateList e() {
        return this.d.getFillColor();
    }

    @l1b
    public Drawable f() {
        return this.j;
    }

    public int g() {
        return this.g;
    }

    @a64
    public int h() {
        return this.e;
    }

    @a64
    public int i() {
        return this.f;
    }

    @l1b
    public ColorStateList j() {
        return this.l;
    }

    public float k() {
        return this.c.getTopLeftCornerResolvedSize();
    }

    @it5(from = 0.0d, to = 1.0d)
    public float l() {
        return this.c.getInterpolation();
    }

    @l1b
    public ColorStateList m() {
        return this.k;
    }

    public mpe n() {
        return this.m;
    }

    @m92
    public int o() {
        ColorStateList colorStateList = this.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @l1b
    public ColorStateList p() {
        return this.n;
    }

    @a64
    public int q() {
        return this.h;
    }

    @kya
    public Rect r() {
        return this.b;
    }

    public boolean s() {
        return this.s;
    }

    public void setChecked(boolean z2) {
        setChecked(z2, false);
    }

    public boolean t() {
        return this.t;
    }

    public void u(@kya TypedArray typedArray) {
        ColorStateList colorStateList = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialCardView_strokeColor);
        this.n = colorStateList;
        if (colorStateList == null) {
            this.n = ColorStateList.valueOf(-1);
        }
        this.h = typedArray.getDimensionPixelSize(R.styleable.MaterialCardView_strokeWidth, 0);
        boolean z2 = typedArray.getBoolean(R.styleable.MaterialCardView_android_checkable, false);
        this.t = z2;
        this.a.setLongClickable(z2);
        this.l = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialCardView_checkedIconTint);
        A(qp9.getDrawable(this.a.getContext(), typedArray, R.styleable.MaterialCardView_checkedIcon));
        D(typedArray.getDimensionPixelSize(R.styleable.MaterialCardView_checkedIconSize, 0));
        C(typedArray.getDimensionPixelSize(R.styleable.MaterialCardView_checkedIconMargin, 0));
        this.g = typedArray.getInteger(R.styleable.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateList2 = qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialCardView_rippleColor);
        this.k = colorStateList2;
        if (colorStateList2 == null) {
            this.k = ColorStateList.valueOf(ej9.getColor(this.a, R.attr.colorControlHighlight));
        }
        y(qp9.getColorStateList(this.a.getContext(), typedArray, R.styleable.MaterialCardView_cardForegroundColor));
        updateRippleColor();
        O();
        Q();
        this.a.setBackgroundInternal(insetDrawable(this.c));
        Drawable clickableForeground = this.a.isClickable() ? getClickableForeground() : this.d;
        this.i = clickableForeground;
        this.a.setForeground(insetDrawable(clickableForeground));
    }

    public void v(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.p != null) {
            if (this.a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(calculateVerticalBackgroundPadding() * 2.0f);
                iCeil2 = (int) Math.ceil(calculateHorizontalBackgroundPadding() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = isCheckedIconEnd() ? ((i - this.e) - this.f) - iCeil2 : this.e;
            int i6 = isCheckedIconBottom() ? this.e : ((i2 - this.e) - this.f) - iCeil;
            int i7 = isCheckedIconEnd() ? this.e : ((i - this.e) - this.f) - iCeil2;
            int i8 = isCheckedIconBottom() ? ((i2 - this.e) - this.f) - iCeil : this.e;
            if (vfh.getLayoutDirection(this.a) == 1) {
                i4 = i7;
                i3 = i5;
            } else {
                i3 = i7;
                i4 = i5;
            }
            this.p.setLayerInset(2, i4, i8, i3, i6);
        }
    }

    public void w(boolean z2) {
        this.s = z2;
    }

    public void x(ColorStateList colorStateList) {
        this.c.setFillColor(colorStateList);
    }

    public void y(@l1b ColorStateList colorStateList) {
        rp9 rp9Var = this.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        rp9Var.setFillColor(colorStateList);
    }

    public void z(boolean z2) {
        this.t = z2;
    }

    public void setChecked(boolean z2, boolean z3) {
        Drawable drawable = this.j;
        if (drawable != null) {
            if (z3) {
                animateCheckedIcon(z2);
            } else {
                drawable.setAlpha(z2 ? 255 : 0);
                this.y = z2 ? 1.0f : 0.0f;
            }
        }
    }
}
