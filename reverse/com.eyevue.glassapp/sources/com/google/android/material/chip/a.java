package com.google.android.material.chip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.b0i;
import defpackage.ba2;
import defpackage.bdg;
import defpackage.cz;
import defpackage.dp1;
import defpackage.ej9;
import defpackage.fj4;
import defpackage.g1g;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lz0;
import defpackage.m92;
import defpackage.mi4;
import defpackage.pxf;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.r20;
import defpackage.r81;
import defpackage.rp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.uja;
import defpackage.v1d;
import defpackage.z1g;
import defpackage.z54;
import defpackage.za2;
import defpackage.zrd;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class a extends rp9 implements bdg, Drawable.Callback, z1g.b {
    public static final boolean D2 = false;
    public static final String F2 = "http://schemas.android.com/apk/res-auto";
    public static final int G2 = 24;

    @l1b
    public CharSequence A1;
    public boolean A2;
    public boolean B1;
    public int B2;

    @l1b
    public Drawable C1;
    public boolean C2;

    @l1b
    public ColorStateList D1;
    public float E1;
    public boolean F1;
    public boolean G1;

    @l1b
    public Drawable H1;

    @l1b
    public Drawable I1;

    @l1b
    public ColorStateList J1;
    public float K1;

    @l1b
    public CharSequence L1;
    public boolean M1;
    public boolean N1;

    @l1b
    public Drawable O1;

    @l1b
    public ColorStateList P1;

    @l1b
    public uja Q1;

    @l1b
    public uja R1;
    public float S1;
    public float T1;
    public float U1;
    public float V1;
    public float W1;
    public float X1;
    public float Y1;
    public float Z1;

    @kya
    public final Context a2;
    public final Paint b2;

    @l1b
    public final Paint c2;
    public final Paint.FontMetrics d2;
    public final RectF e2;
    public final PointF f2;
    public final Path g2;

    @kya
    public final z1g h2;

    @m92
    public int i2;

    @m92
    public int j2;

    @m92
    public int k2;

    @m92
    public int l2;

    @m92
    public int m2;

    @m92
    public int n2;
    public boolean o2;

    @m92
    public int p2;
    public int q2;

    @l1b
    public ColorFilter r2;

    @l1b
    public PorterDuffColorFilter s2;

    @l1b
    public ColorStateList t1;

    @l1b
    public ColorStateList t2;

    @l1b
    public ColorStateList u1;

    @l1b
    public PorterDuff.Mode u2;
    public float v1;
    public int[] v2;
    public float w1;
    public boolean w2;

    @l1b
    public ColorStateList x1;

    @l1b
    public ColorStateList x2;
    public float y1;

    @kya
    public WeakReference<InterfaceC0247a> y2;

    @l1b
    public ColorStateList z1;
    public TextUtils.TruncateAt z2;
    public static final int[] E2 = {16842910};
    public static final ShapeDrawable H2 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0247a {
        void onChipDrawableSizeChange();
    }

    private a(@kya Context context, AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(context, attributeSet, i, i2);
        this.w1 = -1.0f;
        this.b2 = new Paint(1);
        this.d2 = new Paint.FontMetrics();
        this.e2 = new RectF();
        this.f2 = new PointF();
        this.g2 = new Path();
        this.q2 = 255;
        this.u2 = PorterDuff.Mode.SRC_IN;
        this.y2 = new WeakReference<>(null);
        initializeElevationOverlay(context);
        this.a2 = context;
        z1g z1gVar = new z1g(this);
        this.h2 = z1gVar;
        this.A1 = "";
        z1gVar.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        this.c2 = null;
        int[] iArr = E2;
        setState(iArr);
        setCloseIconState(iArr);
        this.A2 = true;
        if (zrd.a) {
            H2.setTint(-1);
        }
    }

    private void applyChildDrawable(@l1b Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        mi4.setLayoutDirection(drawable, mi4.getLayoutDirection(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.H1) {
            if (drawable.isStateful()) {
                drawable.setState(getCloseIconState());
            }
            mi4.setTintList(drawable, this.J1);
            return;
        }
        Drawable drawable2 = this.C1;
        if (drawable == drawable2 && this.F1) {
            mi4.setTintList(drawable2, this.D1);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void calculateChipIconBounds(@kya Rect rect, @kya RectF rectF) {
        rectF.setEmpty();
        if (showsChipIcon() || showsCheckedIcon()) {
            float f = this.S1 + this.T1;
            float currentChipIconWidth = getCurrentChipIconWidth();
            if (mi4.getLayoutDirection(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + currentChipIconWidth;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - currentChipIconWidth;
            }
            float currentChipIconHeight = getCurrentChipIconHeight();
            float fExactCenterY = rect.exactCenterY() - (currentChipIconHeight / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + currentChipIconHeight;
        }
    }

    private void calculateChipTouchBounds(@kya Rect rect, @kya RectF rectF) {
        rectF.set(rect);
        if (showsCloseIcon()) {
            float f = this.Z1 + this.Y1 + this.K1 + this.X1 + this.W1;
            if (mi4.getLayoutDirection(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    private void calculateCloseIconBounds(@kya Rect rect, @kya RectF rectF) {
        rectF.setEmpty();
        if (showsCloseIcon()) {
            float f = this.Z1 + this.Y1;
            if (mi4.getLayoutDirection(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.K1;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.K1;
            }
            float fExactCenterY = rect.exactCenterY();
            float f4 = this.K1;
            float f5 = fExactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    private void calculateCloseIconTouchBounds(@kya Rect rect, @kya RectF rectF) {
        rectF.setEmpty();
        if (showsCloseIcon()) {
            float f = this.Z1 + this.Y1 + this.K1 + this.X1 + this.W1;
            if (mi4.getLayoutDirection(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void calculateTextBounds(@kya Rect rect, @kya RectF rectF) {
        rectF.setEmpty();
        if (this.A1 != null) {
            float fJ = this.S1 + j() + this.V1;
            float fK = this.Z1 + k() + this.W1;
            if (mi4.getLayoutDirection(this) == 0) {
                rectF.left = rect.left + fJ;
                rectF.right = rect.right - fK;
            } else {
                rectF.left = rect.left + fK;
                rectF.right = rect.right - fJ;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private float calculateTextCenterFromBaseline() {
        this.h2.getTextPaint().getFontMetrics(this.d2);
        Paint.FontMetrics fontMetrics = this.d2;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private boolean canShowCheckedIcon() {
        return this.N1 && this.O1 != null && this.M1;
    }

    @kya
    public static a createFromAttributes(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        a aVar = new a(context, attributeSet, i, i2);
        aVar.loadFromAttributes(attributeSet, i, i2);
        return aVar;
    }

    @kya
    public static a createFromResource(@kya Context context, @b0i int i) {
        AttributeSet drawableXml = fj4.parseDrawableXml(context, i, "chip");
        int styleAttribute = drawableXml.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = R.style.Widget_MaterialComponents_Chip_Entry;
        }
        return createFromAttributes(context, drawableXml, R.attr.chipStandaloneStyle, styleAttribute);
    }

    private void drawCheckedIcon(@kya Canvas canvas, @kya Rect rect) {
        if (showsCheckedIcon()) {
            calculateChipIconBounds(rect, this.e2);
            RectF rectF = this.e2;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.O1.setBounds(0, 0, (int) this.e2.width(), (int) this.e2.height());
            this.O1.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void drawChipBackground(@kya Canvas canvas, @kya Rect rect) {
        if (this.C2) {
            return;
        }
        this.b2.setColor(this.j2);
        this.b2.setStyle(Paint.Style.FILL);
        this.b2.setColorFilter(getTintColorFilter());
        this.e2.set(rect);
        canvas.drawRoundRect(this.e2, getChipCornerRadius(), getChipCornerRadius(), this.b2);
    }

    private void drawChipIcon(@kya Canvas canvas, @kya Rect rect) {
        if (showsChipIcon()) {
            calculateChipIconBounds(rect, this.e2);
            RectF rectF = this.e2;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.C1.setBounds(0, 0, (int) this.e2.width(), (int) this.e2.height());
            this.C1.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void drawChipStroke(@kya Canvas canvas, @kya Rect rect) {
        if (this.y1 <= 0.0f || this.C2) {
            return;
        }
        this.b2.setColor(this.l2);
        this.b2.setStyle(Paint.Style.STROKE);
        if (!this.C2) {
            this.b2.setColorFilter(getTintColorFilter());
        }
        RectF rectF = this.e2;
        float f = rect.left;
        float f2 = this.y1;
        rectF.set(f + (f2 / 2.0f), rect.top + (f2 / 2.0f), rect.right - (f2 / 2.0f), rect.bottom - (f2 / 2.0f));
        float f3 = this.w1 - (this.y1 / 2.0f);
        canvas.drawRoundRect(this.e2, f3, f3, this.b2);
    }

    private void drawChipSurface(@kya Canvas canvas, @kya Rect rect) {
        if (this.C2) {
            return;
        }
        this.b2.setColor(this.i2);
        this.b2.setStyle(Paint.Style.FILL);
        this.e2.set(rect);
        canvas.drawRoundRect(this.e2, getChipCornerRadius(), getChipCornerRadius(), this.b2);
    }

    private void drawCloseIcon(@kya Canvas canvas, @kya Rect rect) {
        if (showsCloseIcon()) {
            calculateCloseIconBounds(rect, this.e2);
            RectF rectF = this.e2;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.H1.setBounds(0, 0, (int) this.e2.width(), (int) this.e2.height());
            if (zrd.a) {
                this.I1.setBounds(this.H1.getBounds());
                this.I1.jumpToCurrentState();
                this.I1.draw(canvas);
            } else {
                this.H1.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    private void drawCompatRipple(@kya Canvas canvas, @kya Rect rect) {
        this.b2.setColor(this.m2);
        this.b2.setStyle(Paint.Style.FILL);
        this.e2.set(rect);
        if (!this.C2) {
            canvas.drawRoundRect(this.e2, getChipCornerRadius(), getChipCornerRadius(), this.b2);
        } else {
            e(new RectF(rect), this.g2);
            super.g(canvas, this.b2, this.g2, i());
        }
    }

    private void drawDebug(@kya Canvas canvas, @kya Rect rect) {
        Paint paint = this.c2;
        if (paint != null) {
            paint.setColor(za2.setAlphaComponent(-16777216, 127));
            canvas.drawRect(rect, this.c2);
            if (showsChipIcon() || showsCheckedIcon()) {
                calculateChipIconBounds(rect, this.e2);
                canvas.drawRect(this.e2, this.c2);
            }
            if (this.A1 != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.c2);
            }
            if (showsCloseIcon()) {
                calculateCloseIconBounds(rect, this.e2);
                canvas.drawRect(this.e2, this.c2);
            }
            this.c2.setColor(za2.setAlphaComponent(-65536, 127));
            calculateChipTouchBounds(rect, this.e2);
            canvas.drawRect(this.e2, this.c2);
            this.c2.setColor(za2.setAlphaComponent(-16711936, 127));
            calculateCloseIconTouchBounds(rect, this.e2);
            canvas.drawRect(this.e2, this.c2);
        }
    }

    private void drawText(@kya Canvas canvas, @kya Rect rect) {
        if (this.A1 != null) {
            Paint.Align alignL = l(rect, this.f2);
            calculateTextBounds(rect, this.e2);
            if (this.h2.getTextAppearance() != null) {
                this.h2.getTextPaint().drawableState = getState();
                this.h2.updateTextPaintDrawState(this.a2);
            }
            this.h2.getTextPaint().setTextAlign(alignL);
            int iSave = 0;
            boolean z = Math.round(this.h2.getTextWidth(getText().toString())) > Math.round(this.e2.width());
            if (z) {
                iSave = canvas.save();
                canvas.clipRect(this.e2);
            }
            CharSequence charSequenceEllipsize = this.A1;
            if (z && this.z2 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.h2.getTextPaint(), this.e2.width(), this.z2);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f2;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.h2.getTextPaint());
            if (z) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private float getCurrentChipIconHeight() {
        Drawable drawable = this.o2 ? this.O1 : this.C1;
        float fCeil = this.E1;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(jjh.dpToPx(this.a2, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float getCurrentChipIconWidth() {
        Drawable drawable = this.o2 ? this.O1 : this.C1;
        float f = this.E1;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    @l1b
    private ColorFilter getTintColorFilter() {
        ColorFilter colorFilter = this.r2;
        return colorFilter != null ? colorFilter : this.s2;
    }

    private static boolean hasState(@l1b int[] iArr, @qb0 int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void loadFromAttributes(@l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(this.a2, attributeSet, R.styleable.Chip, i, i2, new int[0]);
        this.C2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.Chip_shapeAppearance);
        setChipSurfaceColor(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_chipSurfaceColor));
        setChipBackgroundColor(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_chipBackgroundColor));
        setChipMinHeight(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipMinHeight, 0.0f));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.Chip_chipCornerRadius)) {
            setChipCornerRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipCornerRadius, 0.0f));
        }
        setChipStrokeColor(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_chipStrokeColor));
        setChipStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipStrokeWidth, 0.0f));
        setRippleColor(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_rippleColor));
        setText(typedArrayObtainStyledAttributes.getText(R.styleable.Chip_android_text));
        g1g textAppearance = qp9.getTextAppearance(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_android_textAppearance);
        textAppearance.setTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_android_textSize, textAppearance.getTextSize()));
        setTextAppearance(textAppearance);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            setEllipsize(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            setEllipsize(TextUtils.TruncateAt.END);
        }
        setChipIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            setChipIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_chipIconEnabled, false));
        }
        setChipIcon(qp9.getDrawable(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_chipIcon));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.Chip_chipIconTint)) {
            setChipIconTint(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_chipIconTint));
        }
        setChipIconSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipIconSize, -1.0f));
        setCloseIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            setCloseIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_closeIconEnabled, false));
        }
        setCloseIcon(qp9.getDrawable(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_closeIcon));
        setCloseIconTint(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_closeIconTint));
        setCloseIconSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_closeIconSize, 0.0f));
        setCheckable(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_android_checkable, false));
        setCheckedIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            setCheckedIconVisible(typedArrayObtainStyledAttributes.getBoolean(R.styleable.Chip_checkedIconEnabled, false));
        }
        setCheckedIcon(qp9.getDrawable(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_checkedIcon));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.Chip_checkedIconTint)) {
            setCheckedIconTint(qp9.getColorStateList(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_checkedIconTint));
        }
        setShowMotionSpec(uja.createFromAttribute(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_showMotionSpec));
        setHideMotionSpec(uja.createFromAttribute(this.a2, typedArrayObtainStyledAttributes, R.styleable.Chip_hideMotionSpec));
        setChipStartPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipStartPadding, 0.0f));
        setIconStartPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_iconStartPadding, 0.0f));
        setIconEndPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_iconEndPadding, 0.0f));
        setTextStartPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_textStartPadding, 0.0f));
        setTextEndPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_textEndPadding, 0.0f));
        setCloseIconStartPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_closeIconStartPadding, 0.0f));
        setCloseIconEndPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_closeIconEndPadding, 0.0f));
        setChipEndPadding(typedArrayObtainStyledAttributes.getDimension(R.styleable.Chip_chipEndPadding, 0.0f));
        setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setChipSurfaceColor(@l1b ColorStateList colorStateList) {
        if (this.t1 != colorStateList) {
            this.t1 = colorStateList;
            onStateChange(getState());
        }
    }

    private boolean showsCheckedIcon() {
        return this.N1 && this.O1 != null && this.o2;
    }

    private boolean showsChipIcon() {
        return this.B1 && this.C1 != null;
    }

    private boolean showsCloseIcon() {
        return this.G1 && this.H1 != null;
    }

    private void unapplyChildDrawable(@l1b Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void updateCompatRippleColor() {
        this.x2 = this.w2 ? zrd.sanitizeRippleDrawableColor(this.z1) : null;
    }

    @pxf(21)
    private void updateFrameworkCloseIconRipple() {
        this.I1 = new RippleDrawable(zrd.sanitizeRippleDrawableColor(getRippleColor()), this.H1, H2);
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = this.q2;
        int iSaveLayerAlpha = i < 255 ? dp1.saveLayerAlpha(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
        drawChipSurface(canvas, bounds);
        drawChipBackground(canvas, bounds);
        if (this.C2) {
            super.draw(canvas);
        }
        drawChipStroke(canvas, bounds);
        drawCompatRipple(canvas, bounds);
        drawChipIcon(canvas, bounds);
        drawCheckedIcon(canvas, bounds);
        if (this.A2) {
            drawText(canvas, bounds);
        }
        drawCloseIcon(canvas, bounds);
        drawDebug(canvas, bounds);
        if (this.q2 < 255) {
            canvas.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.q2;
    }

    @l1b
    public Drawable getCheckedIcon() {
        return this.O1;
    }

    @l1b
    public ColorStateList getCheckedIconTint() {
        return this.P1;
    }

    @l1b
    public ColorStateList getChipBackgroundColor() {
        return this.u1;
    }

    public float getChipCornerRadius() {
        return this.C2 ? getTopLeftCornerResolvedSize() : this.w1;
    }

    public float getChipEndPadding() {
        return this.Z1;
    }

    @l1b
    public Drawable getChipIcon() {
        Drawable drawable = this.C1;
        if (drawable != null) {
            return mi4.unwrap(drawable);
        }
        return null;
    }

    public float getChipIconSize() {
        return this.E1;
    }

    @l1b
    public ColorStateList getChipIconTint() {
        return this.D1;
    }

    public float getChipMinHeight() {
        return this.v1;
    }

    public float getChipStartPadding() {
        return this.S1;
    }

    @l1b
    public ColorStateList getChipStrokeColor() {
        return this.x1;
    }

    public float getChipStrokeWidth() {
        return this.y1;
    }

    public void getChipTouchBounds(@kya RectF rectF) {
        calculateChipTouchBounds(getBounds(), rectF);
    }

    @l1b
    public Drawable getCloseIcon() {
        Drawable drawable = this.H1;
        if (drawable != null) {
            return mi4.unwrap(drawable);
        }
        return null;
    }

    @l1b
    public CharSequence getCloseIconContentDescription() {
        return this.L1;
    }

    public float getCloseIconEndPadding() {
        return this.Y1;
    }

    public float getCloseIconSize() {
        return this.K1;
    }

    public float getCloseIconStartPadding() {
        return this.X1;
    }

    @kya
    public int[] getCloseIconState() {
        return this.v2;
    }

    @l1b
    public ColorStateList getCloseIconTint() {
        return this.J1;
    }

    public void getCloseIconTouchBounds(@kya RectF rectF) {
        calculateCloseIconTouchBounds(getBounds(), rectF);
    }

    @Override // android.graphics.drawable.Drawable
    @l1b
    public ColorFilter getColorFilter() {
        return this.r2;
    }

    public TextUtils.TruncateAt getEllipsize() {
        return this.z2;
    }

    @l1b
    public uja getHideMotionSpec() {
        return this.R1;
    }

    public float getIconEndPadding() {
        return this.U1;
    }

    public float getIconStartPadding() {
        return this.T1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.v1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.S1 + j() + this.V1 + this.h2.getTextWidth(getText().toString()) + this.W1 + k() + this.Z1), this.B2);
    }

    @v1d
    public int getMaxWidth() {
        return this.B2;
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    @pxf(21)
    public void getOutline(@kya Outline outline) {
        if (this.C2) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.w1);
        } else {
            outline.setRoundRect(bounds, this.w1);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    @l1b
    public ColorStateList getRippleColor() {
        return this.z1;
    }

    @l1b
    public uja getShowMotionSpec() {
        return this.Q1;
    }

    @l1b
    public CharSequence getText() {
        return this.A1;
    }

    @l1b
    public g1g getTextAppearance() {
        return this.h2.getTextAppearance();
    }

    public float getTextEndPadding() {
        return this.W1;
    }

    public float getTextStartPadding() {
        return this.V1;
    }

    public boolean getUseCompatRipple() {
        return this.w2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@kya Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public boolean isCheckable() {
        return this.M1;
    }

    @Deprecated
    public boolean isCheckedIconEnabled() {
        return isCheckedIconVisible();
    }

    public boolean isCheckedIconVisible() {
        return this.N1;
    }

    @Deprecated
    public boolean isChipIconEnabled() {
        return isChipIconVisible();
    }

    public boolean isChipIconVisible() {
        return this.B1;
    }

    @Deprecated
    public boolean isCloseIconEnabled() {
        return isCloseIconVisible();
    }

    public boolean isCloseIconStateful() {
        return isStateful(this.H1);
    }

    public boolean isCloseIconVisible() {
        return this.G1;
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return isStateful(this.t1) || isStateful(this.u1) || isStateful(this.x1) || (this.w2 && isStateful(this.x2)) || isStateful(this.h2.getTextAppearance()) || canShowCheckedIcon() || isStateful(this.C1) || isStateful(this.O1) || isStateful(this.t2);
    }

    public float j() {
        if (showsChipIcon() || showsCheckedIcon()) {
            return this.T1 + getCurrentChipIconWidth() + this.U1;
        }
        return 0.0f;
    }

    public float k() {
        if (showsCloseIcon()) {
            return this.X1 + this.K1 + this.Y1;
        }
        return 0.0f;
    }

    @kya
    public Paint.Align l(@kya Rect rect, @kya PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.A1 != null) {
            float fJ = this.S1 + j() + this.V1;
            if (mi4.getLayoutDirection(this) == 0) {
                pointF.x = rect.left + fJ;
            } else {
                pointF.x = rect.right - fJ;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - calculateTextCenterFromBaseline();
        }
        return align;
    }

    public boolean m() {
        return this.C2;
    }

    public void n() {
        InterfaceC0247a interfaceC0247a = this.y2.get();
        if (interfaceC0247a != null) {
            interfaceC0247a.onChipDrawableSizeChange();
        }
    }

    public void o(boolean z) {
        this.A2 = z;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (showsChipIcon()) {
            zOnLayoutDirectionChanged |= mi4.setLayoutDirection(this.C1, i);
        }
        if (showsCheckedIcon()) {
            zOnLayoutDirectionChanged |= mi4.setLayoutDirection(this.O1, i);
        }
        if (showsCloseIcon()) {
            zOnLayoutDirectionChanged |= mi4.setLayoutDirection(this.H1, i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (showsChipIcon()) {
            zOnLevelChange |= this.C1.setLevel(i);
        }
        if (showsCheckedIcon()) {
            zOnLevelChange |= this.O1.setLevel(i);
        }
        if (showsCloseIcon()) {
            zOnLevelChange |= this.H1.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable, z1g.b
    public boolean onStateChange(@kya int[] iArr) {
        if (this.C2) {
            super.onStateChange(iArr);
        }
        return onStateChange(iArr, getCloseIconState());
    }

    @Override // z1g.b
    public void onTextSizeChange() {
        n();
        invalidateSelf();
    }

    public boolean p() {
        return this.A2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.q2 != i) {
            this.q2 = i;
            invalidateSelf();
        }
    }

    public void setCheckable(boolean z) {
        if (this.M1 != z) {
            this.M1 = z;
            float fJ = j();
            if (!z && this.o2) {
                this.o2 = false;
            }
            float fJ2 = j();
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    public void setCheckableResource(@r81 int i) {
        setCheckable(this.a2.getResources().getBoolean(i));
    }

    public void setCheckedIcon(@l1b Drawable drawable) {
        if (this.O1 != drawable) {
            float fJ = j();
            this.O1 = drawable;
            float fJ2 = j();
            unapplyChildDrawable(this.O1);
            applyChildDrawable(this.O1);
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@r81 int i) {
        setCheckedIconVisible(this.a2.getResources().getBoolean(i));
    }

    public void setCheckedIconResource(@ui4 int i) {
        setCheckedIcon(r20.getDrawable(this.a2, i));
    }

    public void setCheckedIconTint(@l1b ColorStateList colorStateList) {
        if (this.P1 != colorStateList) {
            this.P1 = colorStateList;
            if (canShowCheckedIcon()) {
                mi4.setTintList(this.O1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCheckedIconTintResource(@ba2 int i) {
        setCheckedIconTint(r20.getColorStateList(this.a2, i));
    }

    public void setCheckedIconVisible(@r81 int i) {
        setCheckedIconVisible(this.a2.getResources().getBoolean(i));
    }

    public void setChipBackgroundColor(@l1b ColorStateList colorStateList) {
        if (this.u1 != colorStateList) {
            this.u1 = colorStateList;
            onStateChange(getState());
        }
    }

    public void setChipBackgroundColorResource(@ba2 int i) {
        setChipBackgroundColor(r20.getColorStateList(this.a2, i));
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        if (this.w1 != f) {
            this.w1 = f;
            setShapeAppearanceModel(getShapeAppearanceModel().withCornerSize(f));
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@z54 int i) {
        setChipCornerRadius(this.a2.getResources().getDimension(i));
    }

    public void setChipEndPadding(float f) {
        if (this.Z1 != f) {
            this.Z1 = f;
            invalidateSelf();
            n();
        }
    }

    public void setChipEndPaddingResource(@z54 int i) {
        setChipEndPadding(this.a2.getResources().getDimension(i));
    }

    public void setChipIcon(@l1b Drawable drawable) {
        Drawable chipIcon = getChipIcon();
        if (chipIcon != drawable) {
            float fJ = j();
            this.C1 = drawable != null ? mi4.wrap(drawable).mutate() : null;
            float fJ2 = j();
            unapplyChildDrawable(chipIcon);
            if (showsChipIcon()) {
                applyChildDrawable(this.C1);
            }
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(@r81 int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(@ui4 int i) {
        setChipIcon(r20.getDrawable(this.a2, i));
    }

    public void setChipIconSize(float f) {
        if (this.E1 != f) {
            float fJ = j();
            this.E1 = f;
            float fJ2 = j();
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    public void setChipIconSizeResource(@z54 int i) {
        setChipIconSize(this.a2.getResources().getDimension(i));
    }

    public void setChipIconTint(@l1b ColorStateList colorStateList) {
        this.F1 = true;
        if (this.D1 != colorStateList) {
            this.D1 = colorStateList;
            if (showsChipIcon()) {
                mi4.setTintList(this.C1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipIconTintResource(@ba2 int i) {
        setChipIconTint(r20.getColorStateList(this.a2, i));
    }

    public void setChipIconVisible(@r81 int i) {
        setChipIconVisible(this.a2.getResources().getBoolean(i));
    }

    public void setChipMinHeight(float f) {
        if (this.v1 != f) {
            this.v1 = f;
            invalidateSelf();
            n();
        }
    }

    public void setChipMinHeightResource(@z54 int i) {
        setChipMinHeight(this.a2.getResources().getDimension(i));
    }

    public void setChipStartPadding(float f) {
        if (this.S1 != f) {
            this.S1 = f;
            invalidateSelf();
            n();
        }
    }

    public void setChipStartPaddingResource(@z54 int i) {
        setChipStartPadding(this.a2.getResources().getDimension(i));
    }

    public void setChipStrokeColor(@l1b ColorStateList colorStateList) {
        if (this.x1 != colorStateList) {
            this.x1 = colorStateList;
            if (this.C2) {
                setStrokeColor(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setChipStrokeColorResource(@ba2 int i) {
        setChipStrokeColor(r20.getColorStateList(this.a2, i));
    }

    public void setChipStrokeWidth(float f) {
        if (this.y1 != f) {
            this.y1 = f;
            this.b2.setStrokeWidth(f);
            if (this.C2) {
                super.setStrokeWidth(f);
            }
            invalidateSelf();
        }
    }

    public void setChipStrokeWidthResource(@z54 int i) {
        setChipStrokeWidth(this.a2.getResources().getDimension(i));
    }

    public void setCloseIcon(@l1b Drawable drawable) {
        Drawable closeIcon = getCloseIcon();
        if (closeIcon != drawable) {
            float fK = k();
            this.H1 = drawable != null ? mi4.wrap(drawable).mutate() : null;
            if (zrd.a) {
                updateFrameworkCloseIconRipple();
            }
            float fK2 = k();
            unapplyChildDrawable(closeIcon);
            if (showsCloseIcon()) {
                applyChildDrawable(this.H1);
            }
            invalidateSelf();
            if (fK != fK2) {
                n();
            }
        }
    }

    public void setCloseIconContentDescription(@l1b CharSequence charSequence) {
        if (this.L1 != charSequence) {
            this.L1 = lz0.getInstance().unicodeWrap(charSequence);
            invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@r81 int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        if (this.Y1 != f) {
            this.Y1 = f;
            invalidateSelf();
            if (showsCloseIcon()) {
                n();
            }
        }
    }

    public void setCloseIconEndPaddingResource(@z54 int i) {
        setCloseIconEndPadding(this.a2.getResources().getDimension(i));
    }

    public void setCloseIconResource(@ui4 int i) {
        setCloseIcon(r20.getDrawable(this.a2, i));
    }

    public void setCloseIconSize(float f) {
        if (this.K1 != f) {
            this.K1 = f;
            invalidateSelf();
            if (showsCloseIcon()) {
                n();
            }
        }
    }

    public void setCloseIconSizeResource(@z54 int i) {
        setCloseIconSize(this.a2.getResources().getDimension(i));
    }

    public void setCloseIconStartPadding(float f) {
        if (this.X1 != f) {
            this.X1 = f;
            invalidateSelf();
            if (showsCloseIcon()) {
                n();
            }
        }
    }

    public void setCloseIconStartPaddingResource(@z54 int i) {
        setCloseIconStartPadding(this.a2.getResources().getDimension(i));
    }

    public boolean setCloseIconState(@kya int[] iArr) {
        if (Arrays.equals(this.v2, iArr)) {
            return false;
        }
        this.v2 = iArr;
        if (showsCloseIcon()) {
            return onStateChange(getState(), iArr);
        }
        return false;
    }

    public void setCloseIconTint(@l1b ColorStateList colorStateList) {
        if (this.J1 != colorStateList) {
            this.J1 = colorStateList;
            if (showsCloseIcon()) {
                mi4.setTintList(this.H1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void setCloseIconTintResource(@ba2 int i) {
        setCloseIconTint(r20.getColorStateList(this.a2, i));
    }

    public void setCloseIconVisible(@r81 int i) {
        setCloseIconVisible(this.a2.getResources().getBoolean(i));
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        if (this.r2 != colorFilter) {
            this.r2 = colorFilter;
            invalidateSelf();
        }
    }

    public void setDelegate(@l1b InterfaceC0247a interfaceC0247a) {
        this.y2 = new WeakReference<>(interfaceC0247a);
    }

    public void setEllipsize(@l1b TextUtils.TruncateAt truncateAt) {
        this.z2 = truncateAt;
    }

    public void setHideMotionSpec(@l1b uja ujaVar) {
        this.R1 = ujaVar;
    }

    public void setHideMotionSpecResource(@cz int i) {
        setHideMotionSpec(uja.createFromResource(this.a2, i));
    }

    public void setIconEndPadding(float f) {
        if (this.U1 != f) {
            float fJ = j();
            this.U1 = f;
            float fJ2 = j();
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    public void setIconEndPaddingResource(@z54 int i) {
        setIconEndPadding(this.a2.getResources().getDimension(i));
    }

    public void setIconStartPadding(float f) {
        if (this.T1 != f) {
            float fJ = j();
            this.T1 = f;
            float fJ2 = j();
            invalidateSelf();
            if (fJ != fJ2) {
                n();
            }
        }
    }

    public void setIconStartPaddingResource(@z54 int i) {
        setIconStartPadding(this.a2.getResources().getDimension(i));
    }

    public void setMaxWidth(@v1d int i) {
        this.B2 = i;
    }

    public void setRippleColor(@l1b ColorStateList colorStateList) {
        if (this.z1 != colorStateList) {
            this.z1 = colorStateList;
            updateCompatRippleColor();
            onStateChange(getState());
        }
    }

    public void setRippleColorResource(@ba2 int i) {
        setRippleColor(r20.getColorStateList(this.a2, i));
    }

    public void setShowMotionSpec(@l1b uja ujaVar) {
        this.Q1 = ujaVar;
    }

    public void setShowMotionSpecResource(@cz int i) {
        setShowMotionSpec(uja.createFromResource(this.a2, i));
    }

    public void setText(@l1b CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.A1, charSequence)) {
            return;
        }
        this.A1 = charSequence;
        this.h2.setTextWidthDirty(true);
        invalidateSelf();
        n();
    }

    public void setTextAppearance(@l1b g1g g1gVar) {
        this.h2.setTextAppearance(g1gVar, this.a2);
    }

    public void setTextAppearanceResource(@qnf int i) {
        setTextAppearance(new g1g(this.a2, i));
    }

    public void setTextColor(@m92 int i) {
        setTextColor(ColorStateList.valueOf(i));
    }

    public void setTextEndPadding(float f) {
        if (this.W1 != f) {
            this.W1 = f;
            invalidateSelf();
            n();
        }
    }

    public void setTextEndPaddingResource(@z54 int i) {
        setTextEndPadding(this.a2.getResources().getDimension(i));
    }

    public void setTextResource(@tkf int i) {
        setText(this.a2.getResources().getString(i));
    }

    public void setTextSize(@a64 float f) {
        g1g textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.setTextSize(f);
            this.h2.getTextPaint().setTextSize(f);
            onTextSizeChange();
        }
    }

    public void setTextStartPadding(float f) {
        if (this.V1 != f) {
            this.V1 = f;
            invalidateSelf();
            n();
        }
    }

    public void setTextStartPaddingResource(@z54 int i) {
        setTextStartPadding(this.a2.getResources().getDimension(i));
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintList(@l1b ColorStateList colorStateList) {
        if (this.t2 != colorStateList) {
            this.t2 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintMode(@kya PorterDuff.Mode mode) {
        if (this.u2 != mode) {
            this.u2 = mode;
            this.s2 = fj4.updateTintFilter(this, this.t2, mode);
            invalidateSelf();
        }
    }

    public void setUseCompatRipple(boolean z) {
        if (this.w2 != z) {
            this.w2 = z;
            updateCompatRippleColor();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (showsChipIcon()) {
            visible |= this.C1.setVisible(z, z2);
        }
        if (showsCheckedIcon()) {
            visible |= this.O1.setVisible(z, z2);
        }
        if (showsCloseIcon()) {
            visible |= this.H1.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void setCheckedIconVisible(boolean z) {
        if (this.N1 != z) {
            boolean zShowsCheckedIcon = showsCheckedIcon();
            this.N1 = z;
            boolean zShowsCheckedIcon2 = showsCheckedIcon();
            if (zShowsCheckedIcon != zShowsCheckedIcon2) {
                if (zShowsCheckedIcon2) {
                    applyChildDrawable(this.O1);
                } else {
                    unapplyChildDrawable(this.O1);
                }
                invalidateSelf();
                n();
            }
        }
    }

    public void setChipIconVisible(boolean z) {
        if (this.B1 != z) {
            boolean zShowsChipIcon = showsChipIcon();
            this.B1 = z;
            boolean zShowsChipIcon2 = showsChipIcon();
            if (zShowsChipIcon != zShowsChipIcon2) {
                if (zShowsChipIcon2) {
                    applyChildDrawable(this.C1);
                } else {
                    unapplyChildDrawable(this.C1);
                }
                invalidateSelf();
                n();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        if (this.G1 != z) {
            boolean zShowsCloseIcon = showsCloseIcon();
            this.G1 = z;
            boolean zShowsCloseIcon2 = showsCloseIcon();
            if (zShowsCloseIcon != zShowsCloseIcon2) {
                if (zShowsCloseIcon2) {
                    applyChildDrawable(this.H1);
                } else {
                    unapplyChildDrawable(this.H1);
                }
                invalidateSelf();
                n();
            }
        }
    }

    public void setTextColor(@l1b ColorStateList colorStateList) {
        g1g textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.setTextColor(colorStateList);
            invalidateSelf();
        }
    }

    private boolean onStateChange(@kya int[] iArr, @kya int[] iArr2) {
        boolean z;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.t1;
        int iF = f(colorStateList != null ? colorStateList.getColorForState(iArr, this.i2) : 0);
        boolean state = true;
        if (this.i2 != iF) {
            this.i2 = iF;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.u1;
        int iF2 = f(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.j2) : 0);
        if (this.j2 != iF2) {
            this.j2 = iF2;
            zOnStateChange = true;
        }
        int iLayer = ej9.layer(iF, iF2);
        if ((this.k2 != iLayer) | (getFillColor() == null)) {
            this.k2 = iLayer;
            setFillColor(ColorStateList.valueOf(iLayer));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.x1;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.l2) : 0;
        if (this.l2 != colorForState) {
            this.l2 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.x2 == null || !zrd.shouldDrawRippleCompat(iArr)) ? 0 : this.x2.getColorForState(iArr, this.m2);
        if (this.m2 != colorForState2) {
            this.m2 = colorForState2;
            if (this.w2) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.h2.getTextAppearance() == null || this.h2.getTextAppearance().getTextColor() == null) ? 0 : this.h2.getTextAppearance().getTextColor().getColorForState(iArr, this.n2);
        if (this.n2 != colorForState3) {
            this.n2 = colorForState3;
            zOnStateChange = true;
        }
        boolean z2 = hasState(getState(), 16842912) && this.M1;
        if (this.o2 == z2 || this.O1 == null) {
            z = false;
        } else {
            float fJ = j();
            this.o2 = z2;
            if (fJ != j()) {
                zOnStateChange = true;
                z = true;
            } else {
                z = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.t2;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.p2) : 0;
        if (this.p2 != colorForState4) {
            this.p2 = colorForState4;
            this.s2 = fj4.updateTintFilter(this, this.t2, this.u2);
        } else {
            state = zOnStateChange;
        }
        if (isStateful(this.C1)) {
            state |= this.C1.setState(iArr);
        }
        if (isStateful(this.O1)) {
            state |= this.O1.setState(iArr);
        }
        if (isStateful(this.H1)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.H1.setState(iArr3);
        }
        if (zrd.a && isStateful(this.I1)) {
            state |= this.I1.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z) {
            n();
        }
        return state;
    }

    private static boolean isStateful(@l1b ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean isStateful(@l1b Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean isStateful(@l1b g1g g1gVar) {
        return (g1gVar == null || g1gVar.getTextColor() == null || !g1gVar.getTextColor().isStateful()) ? false : true;
    }
}
