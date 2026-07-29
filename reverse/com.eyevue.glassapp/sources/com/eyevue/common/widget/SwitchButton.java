package com.eyevue.common.widget;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import defpackage.bb2;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchButton extends CompoundButton {
    public static final float V1 = 1.8f;
    public static final int W1 = 20;
    public static final int X1 = 2;
    public static final int Y1 = 250;
    public static final int Z1 = 3309506;
    public static final int[] a2 = {16842912, 16842910, 16842919};
    public static final int[] b2 = {-16842912, 16842910, 16842919};
    public float A1;
    public float B1;
    public float C;
    public float C1;
    public int D1;
    public int E1;
    public long F;
    public Paint F1;
    public CharSequence G1;
    public boolean H;
    public CharSequence H1;
    public TextPaint I1;
    public Layout J1;
    public Layout K1;
    public int L;
    public float L1;
    public int M;
    public float M1;
    public int N;
    public int N1;
    public int O1;
    public int P1;
    public int Q;
    public boolean Q1;
    public boolean R1;
    public boolean S1;
    public b T1;
    public CompoundButton.OnCheckedChangeListener U1;
    public Drawable a;
    public Drawable b;
    public ColorStateList c;
    public ColorStateList d;
    public float e;
    public float f;
    public int g1;
    public int h1;
    public int i1;
    public int j1;
    public int k1;
    public int l1;
    public RectF m;
    public Drawable m1;
    public Drawable n1;
    public RectF o1;
    public RectF p1;
    public RectF q1;
    public RectF r1;
    public RectF s1;
    public Paint t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public ValueAnimator x1;
    public float y1;
    public RectF z1;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public CharSequence a;
        public CharSequence b;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            super.writeToParcel(out, flags);
            TextUtils.writeToParcel(this.a, out, flags);
            TextUtils.writeToParcel(this.b, out, flags);
        }

        public SavedState(Parcelable superState) {
            super(superState);
        }

        private SavedState(Parcel in) {
            super(in);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.a = (CharSequence) creator.createFromParcel(in);
            this.b = (CharSequence) creator.createFromParcel(in);
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SwitchButton.this.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SwitchButton.this.setPressed(false);
        }

        public /* synthetic */ b(SwitchButton switchButton, a aVar) {
            this();
        }
    }

    public SwitchButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.w1 = false;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        init(attrs);
    }

    private void catchView() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.S1 = true;
    }

    private int ceil(double dimen) {
        return (int) Math.ceil(dimen);
    }

    private ColorStateList getColorStateListCompat(Context context, int id) {
        return context.getColorStateList(id);
    }

    private Drawable getDrawableCompat(Context context, int id) {
        return context.getDrawable(id);
    }

    private float getProgress() {
        return this.y1;
    }

    private boolean getStatusBasedOnPos() {
        return getProgress() > 0.5f;
    }

    private static int getThemeAccentColorOrDefault(Context context, int defaultColor) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R.attr.colorAccent, typedValue, true) ? typedValue.data : defaultColor;
    }

    private void init(AttributeSet attrs) {
        int i;
        float f;
        float f2;
        float f3;
        String str;
        float f4;
        String str2;
        int i2;
        int i3;
        int i4;
        int i5;
        Drawable drawable;
        float f5;
        float f6;
        ColorStateList colorStateList;
        Drawable drawable2;
        float f7;
        ColorStateList colorStateList2;
        boolean z;
        float f8;
        float f9;
        boolean z2;
        this.D1 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.E1 = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
        this.t1 = new Paint(1);
        Paint paint = new Paint(1);
        this.F1 = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.F1.setStrokeWidth(getResources().getDisplayMetrics().density);
        this.I1 = getPaint();
        this.o1 = new RectF();
        this.p1 = new RectF();
        this.q1 = new RectF();
        this.m = new RectF();
        this.r1 = new RectF();
        this.s1 = new RectF();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 0.0f).setDuration(250L);
        this.x1 = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.x1.addUpdateListener(new a());
        this.z1 = new RectF();
        float f10 = getResources().getDisplayMetrics().density * 2.0f;
        TypedArray typedArrayObtainStyledAttributes = attrs == null ? null : getContext().obtainStyledAttributes(attrs, com.eyevue.common.R.styleable.SwitchButton);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(com.eyevue.common.R.styleable.SwitchButton_kswThumbDrawable);
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(com.eyevue.common.R.styleable.SwitchButton_kswThumbColor);
            float dimension = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbMargin, f10);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbMarginLeft, dimension);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbMarginRight, dimension);
            float dimension4 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbMarginTop, dimension);
            float dimension5 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbMarginBottom, dimension);
            float dimension6 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbWidth, 0.0f);
            float dimension7 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbHeight, 0.0f);
            float dimension8 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswThumbRadius, -1.0f);
            float dimension9 = typedArrayObtainStyledAttributes.getDimension(com.eyevue.common.R.styleable.SwitchButton_kswBackRadius, -1.0f);
            Drawable drawable4 = typedArrayObtainStyledAttributes.getDrawable(com.eyevue.common.R.styleable.SwitchButton_kswBackDrawable);
            ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(com.eyevue.common.R.styleable.SwitchButton_kswBackColor);
            float f11 = typedArrayObtainStyledAttributes.getFloat(com.eyevue.common.R.styleable.SwitchButton_kswThumbRangeRatio, 1.8f);
            int integer = typedArrayObtainStyledAttributes.getInteger(com.eyevue.common.R.styleable.SwitchButton_kswAnimationDuration, 250);
            boolean z3 = typedArrayObtainStyledAttributes.getBoolean(com.eyevue.common.R.styleable.SwitchButton_kswFadeBack, true);
            int color = typedArrayObtainStyledAttributes.getColor(com.eyevue.common.R.styleable.SwitchButton_kswTintColor, 0);
            String string = typedArrayObtainStyledAttributes.getString(com.eyevue.common.R.styleable.SwitchButton_kswTextOn);
            String string2 = typedArrayObtainStyledAttributes.getString(com.eyevue.common.R.styleable.SwitchButton_kswTextOff);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.eyevue.common.R.styleable.SwitchButton_kswTextThumbInset, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.eyevue.common.R.styleable.SwitchButton_kswTextExtra, 0);
            int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.eyevue.common.R.styleable.SwitchButton_kswTextAdjust, 0);
            typedArrayObtainStyledAttributes.recycle();
            f4 = dimension7;
            f8 = dimension3;
            f9 = dimension4;
            i3 = dimensionPixelSize2;
            f5 = dimension5;
            colorStateList2 = colorStateList3;
            f7 = dimension2;
            drawable = drawable4;
            str2 = string;
            f = dimension9;
            drawable2 = drawable3;
            i4 = dimensionPixelSize3;
            f6 = dimension6;
            str = string2;
            i2 = dimensionPixelSize;
            f3 = f11;
            i5 = color;
            i = integer;
            z = z3;
            f2 = dimension8;
        } else {
            i = 250;
            f = -1.0f;
            f2 = -1.0f;
            f3 = 1.8f;
            str = null;
            f4 = 0.0f;
            str2 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            drawable = null;
            f5 = 0.0f;
            f6 = 0.0f;
            colorStateList = null;
            drawable2 = null;
            f7 = 0.0f;
            colorStateList2 = null;
            z = true;
            f8 = 0.0f;
            f9 = 0.0f;
        }
        float f12 = f5;
        TypedArray typedArrayObtainStyledAttributes2 = attrs == null ? null : getContext().obtainStyledAttributes(attrs, new int[]{R.attr.focusable, R.attr.clickable});
        if (typedArrayObtainStyledAttributes2 != null) {
            z2 = true;
            boolean z4 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            boolean z5 = typedArrayObtainStyledAttributes2.getBoolean(1, z4);
            setFocusable(z4);
            setClickable(z5);
            typedArrayObtainStyledAttributes2.recycle();
        } else {
            z2 = true;
            setFocusable(true);
            setClickable(true);
        }
        this.G1 = str2;
        this.H1 = str;
        this.N1 = i2;
        this.O1 = i3;
        this.P1 = i4;
        this.a = drawable2;
        this.d = colorStateList;
        this.u1 = drawable2 != null ? z2 : false;
        this.L = i5;
        if (i5 == 0) {
            this.L = getThemeAccentColorOrDefault(getContext(), Z1);
        }
        if (!this.u1 && this.d == null) {
            ColorStateList colorStateListGenerateThumbColorWithTintColor = bb2.generateThumbColorWithTintColor(this.L);
            this.d = colorStateListGenerateThumbColorWithTintColor;
            this.h1 = colorStateListGenerateThumbColorWithTintColor.getDefaultColor();
        }
        this.M = ceil(f6);
        this.N = ceil(f4);
        this.b = drawable;
        ColorStateList colorStateList4 = colorStateList2;
        this.c = colorStateList4;
        boolean z6 = drawable != null ? z2 : false;
        this.v1 = z6;
        if (!z6 && colorStateList4 == null) {
            ColorStateList colorStateListGenerateBackColorWithTintColor = bb2.generateBackColorWithTintColor(this.L);
            this.c = colorStateListGenerateBackColorWithTintColor;
            int defaultColor = colorStateListGenerateBackColorWithTintColor.getDefaultColor();
            this.i1 = defaultColor;
            this.j1 = this.c.getColorForState(a2, defaultColor);
        }
        this.m.set(f7, f9, f8, f12);
        float f13 = f3;
        this.C = this.m.width() >= 0.0f ? Math.max(f13, 1.0f) : f13;
        this.e = f2;
        this.f = f;
        long j = i;
        this.F = j;
        this.H = z;
        this.x1.setDuration(j);
        if (isChecked()) {
            setProgress(1.0f);
        }
    }

    private Layout makeLayout(CharSequence text) {
        TextPaint textPaint = this.I1;
        return new StaticLayout(text, textPaint, (int) Math.ceil(Layout.getDesiredWidth(text, textPaint)), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    private int measureHeight(int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (this.N == 0 && this.u1) {
            this.N = this.a.getIntrinsicHeight();
        }
        if (mode != 1073741824) {
            if (this.N == 0) {
                this.N = ceil(getResources().getDisplayMetrics().density * 20.0f);
            }
            float f = this.N;
            RectF rectF = this.m;
            int iCeil = ceil(f + rectF.top + rectF.bottom);
            this.g1 = iCeil;
            if (iCeil < 0) {
                this.g1 = 0;
                this.N = 0;
                return size;
            }
            int iCeil2 = ceil(this.M1 - iCeil);
            if (iCeil2 > 0) {
                this.g1 += iCeil2;
                this.N += iCeil2;
            }
            int iMax = Math.max(this.N, this.g1);
            return Math.max(Math.max(iMax, getPaddingTop() + iMax + getPaddingBottom()), getSuggestedMinimumHeight());
        }
        int i = this.N;
        if (i != 0) {
            RectF rectF2 = this.m;
            int iCeil3 = ceil(i + rectF2.top + rectF2.bottom);
            this.g1 = iCeil3;
            int iCeil4 = ceil(Math.max(iCeil3, this.M1));
            this.g1 = iCeil4;
            if ((((iCeil4 + getPaddingTop()) + getPaddingBottom()) - Math.min(0.0f, this.m.top)) - Math.min(0.0f, this.m.bottom) > size) {
                this.N = 0;
            }
        }
        if (this.N == 0) {
            int iCeil5 = ceil(((size - getPaddingTop()) - getPaddingBottom()) + Math.min(0.0f, this.m.top) + Math.min(0.0f, this.m.bottom));
            this.g1 = iCeil5;
            if (iCeil5 < 0) {
                this.g1 = 0;
                this.N = 0;
                return size;
            }
            RectF rectF3 = this.m;
            this.N = ceil((iCeil5 - rectF3.top) - rectF3.bottom);
        }
        if (this.N >= 0) {
            return size;
        }
        this.g1 = 0;
        this.N = 0;
        return size;
    }

    private int measureWidth(int widthMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        if (this.M == 0 && this.u1) {
            this.M = this.a.getIntrinsicWidth();
        }
        int iCeil = ceil(this.L1);
        if (this.C == 0.0f) {
            this.C = 1.8f;
        }
        if (mode != 1073741824) {
            if (this.M == 0) {
                this.M = ceil(getResources().getDisplayMetrics().density * 20.0f);
            }
            if (this.C == 0.0f) {
                this.C = 1.8f;
            }
            int iCeil2 = ceil(this.M * this.C);
            float f = iCeil + this.O1;
            float f2 = iCeil2 - this.M;
            RectF rectF = this.m;
            int iCeil3 = ceil(f - ((f2 + Math.max(rectF.left, rectF.right)) + this.N1));
            float f3 = iCeil2;
            RectF rectF2 = this.m;
            int iCeil4 = ceil(rectF2.left + f3 + rectF2.right + Math.max(0, iCeil3));
            this.Q = iCeil4;
            if (iCeil4 >= 0) {
                int iCeil5 = ceil(f3 + Math.max(0.0f, this.m.left) + Math.max(0.0f, this.m.right) + Math.max(0, iCeil3));
                return Math.max(iCeil5, getPaddingLeft() + iCeil5 + getPaddingRight());
            }
            this.M = 0;
            this.Q = 0;
            return size;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i = this.M;
        if (i != 0) {
            int iCeil6 = ceil(i * this.C);
            int i2 = this.O1 + iCeil;
            int i3 = iCeil6 - this.M;
            RectF rectF3 = this.m;
            int iCeil7 = i2 - (i3 + ceil(Math.max(rectF3.left, rectF3.right)));
            float f4 = iCeil6;
            RectF rectF4 = this.m;
            int iCeil8 = ceil(rectF4.left + f4 + rectF4.right + Math.max(iCeil7, 0));
            this.Q = iCeil8;
            if (iCeil8 < 0) {
                this.M = 0;
            }
            if (f4 + Math.max(this.m.left, 0.0f) + Math.max(this.m.right, 0.0f) + Math.max(iCeil7, 0) > paddingLeft) {
                this.M = 0;
            }
        }
        if (this.M != 0) {
            return size;
        }
        int iCeil9 = ceil((((size - getPaddingLeft()) - getPaddingRight()) - Math.max(this.m.left, 0.0f)) - Math.max(this.m.right, 0.0f));
        if (iCeil9 < 0) {
            this.M = 0;
            this.Q = 0;
            return size;
        }
        float f5 = iCeil9;
        this.M = ceil(f5 / this.C);
        RectF rectF5 = this.m;
        int iCeil10 = ceil(f5 + rectF5.left + rectF5.right);
        this.Q = iCeil10;
        if (iCeil10 < 0) {
            this.M = 0;
            this.Q = 0;
            return size;
        }
        int i4 = iCeil + this.O1;
        int i5 = iCeil9 - this.M;
        RectF rectF6 = this.m;
        int iCeil11 = i4 - (i5 + ceil(Math.max(rectF6.left, rectF6.right)));
        if (iCeil11 > 0) {
            this.M -= iCeil11;
        }
        if (this.M >= 0) {
            return size;
        }
        this.M = 0;
        this.Q = 0;
        return size;
    }

    private void setDrawableState(Drawable drawable) {
        if (drawable != null) {
            drawable.setState(getDrawableState());
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
      0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public void setProgress(final float progress) {
        float f = 1.0f;
        if (progress > 1.0f) {
            progress = f;
        } else {
            f = 0.0f;
            if (progress < 0.0f) {
                progress = f;
            }
        }
        this.y1 = progress;
        invalidate();
    }

    private void setup() {
        int i;
        int i2 = this.M;
        if (i2 == 0 || (i = this.N) == 0 || this.Q == 0 || this.g1 == 0) {
            return;
        }
        if (this.e == -1.0f) {
            this.e = Math.min(i2, i) / 2.0f;
        }
        if (this.f == -1.0f) {
            this.f = Math.min(this.Q, this.g1) / 2.0f;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int iCeil = ceil((this.Q - Math.min(0.0f, this.m.left)) - Math.min(0.0f, this.m.right));
        int iCeil2 = ceil((this.g1 - Math.min(0.0f, this.m.top)) - Math.min(0.0f, this.m.bottom));
        float paddingTop = measuredHeight <= iCeil2 ? getPaddingTop() + Math.max(0.0f, this.m.top) : (((measuredHeight - iCeil2) + 1) / 2.0f) + getPaddingTop() + Math.max(0.0f, this.m.top);
        float paddingLeft = measuredWidth <= this.Q ? getPaddingLeft() + Math.max(0.0f, this.m.left) : (((measuredWidth - iCeil) + 1) / 2.0f) + getPaddingLeft() + Math.max(0.0f, this.m.left);
        this.o1.set(paddingLeft, paddingTop, this.M + paddingLeft, this.N + paddingTop);
        RectF rectF = this.o1;
        float f = rectF.left;
        RectF rectF2 = this.m;
        float f2 = f - rectF2.left;
        RectF rectF3 = this.p1;
        float f3 = rectF.top;
        float f4 = rectF2.top;
        rectF3.set(f2, f3 - f4, this.Q + f2, (f3 - f4) + this.g1);
        RectF rectF4 = this.q1;
        RectF rectF5 = this.o1;
        rectF4.set(rectF5.left, 0.0f, (this.p1.right - this.m.right) - rectF5.width(), 0.0f);
        this.f = Math.min(Math.min(this.p1.width(), this.p1.height()) / 2.0f, this.f);
        Drawable drawable = this.b;
        if (drawable != null) {
            RectF rectF6 = this.p1;
            drawable.setBounds((int) rectF6.left, (int) rectF6.top, ceil(rectF6.right), ceil(this.p1.bottom));
        }
        if (this.J1 != null) {
            RectF rectF7 = this.p1;
            float fWidth = (rectF7.left + (((((rectF7.width() + this.N1) - this.M) - this.m.right) - this.J1.getWidth()) / 2.0f)) - this.P1;
            RectF rectF8 = this.p1;
            float fHeight = rectF8.top + ((rectF8.height() - this.J1.getHeight()) / 2.0f);
            this.r1.set(fWidth, fHeight, this.J1.getWidth() + fWidth, this.J1.getHeight() + fHeight);
        }
        if (this.K1 != null) {
            RectF rectF9 = this.p1;
            float fWidth2 = ((rectF9.right - (((((rectF9.width() + this.N1) - this.M) - this.m.left) - this.K1.getWidth()) / 2.0f)) - this.K1.getWidth()) + this.P1;
            RectF rectF10 = this.p1;
            float fHeight2 = rectF10.top + ((rectF10.height() - this.K1.getHeight()) / 2.0f);
            this.s1.set(fWidth2, fHeight2, this.K1.getWidth() + fWidth2, this.K1.getHeight() + fHeight2);
        }
        this.R1 = true;
    }

    public void b(boolean checked) {
        ValueAnimator valueAnimator = this.x1;
        if (valueAnimator == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.x1.cancel();
        }
        this.x1.setDuration(this.F);
        if (checked) {
            this.x1.setFloatValues(this.y1, 1.0f);
        } else {
            this.x1.setFloatValues(this.y1, 0.0f);
        }
        this.x1.start();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        super.drawableStateChanged();
        if (this.u1 || (colorStateList2 = this.d) == null) {
            setDrawableState(this.a);
        } else {
            this.h1 = colorStateList2.getColorForState(getDrawableState(), this.h1);
        }
        int[] iArr = isChecked() ? b2 : a2;
        ColorStateList textColors = getTextColors();
        if (textColors != null) {
            int defaultColor = textColors.getDefaultColor();
            this.k1 = textColors.getColorForState(a2, defaultColor);
            this.l1 = textColors.getColorForState(b2, defaultColor);
        }
        if (!this.v1 && (colorStateList = this.c) != null) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), this.i1);
            this.i1 = colorForState;
            this.j1 = this.c.getColorForState(iArr, colorForState);
            return;
        }
        Drawable drawable = this.b;
        if ((drawable instanceof StateListDrawable) && this.H) {
            drawable.setState(iArr);
            this.n1 = this.b.getCurrent().mutate();
        } else {
            this.n1 = null;
        }
        setDrawableState(this.b);
        Drawable drawable2 = this.b;
        if (drawable2 != null) {
            this.m1 = drawable2.getCurrent().mutate();
        }
    }

    public long getAnimationDuration() {
        return this.F;
    }

    public ColorStateList getBackColor() {
        return this.c;
    }

    public Drawable getBackDrawable() {
        return this.b;
    }

    public float getBackRadius() {
        return this.f;
    }

    public PointF getBackSizeF() {
        return new PointF(this.p1.width(), this.p1.height());
    }

    public CharSequence getTextOff() {
        return this.H1;
    }

    public CharSequence getTextOn() {
        return this.G1;
    }

    public ColorStateList getThumbColor() {
        return this.d;
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    public float getThumbHeight() {
        return this.N;
    }

    public RectF getThumbMargin() {
        return this.m;
    }

    public float getThumbRadius() {
        return this.e;
    }

    public float getThumbRangeRatio() {
        return this.C;
    }

    public float getThumbWidth() {
        return this.M;
    }

    public int getTintColor() {
        return this.L;
    }

    public boolean isDrawDebugRect() {
        return this.w1;
    }

    public boolean isFadeBack() {
        return this.H;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float progress;
        super.onDraw(canvas);
        if (!this.R1) {
            setup();
        }
        if (this.R1) {
            if (this.v1) {
                if (!this.H || this.m1 == null || this.n1 == null) {
                    this.b.setAlpha(255);
                    this.b.draw(canvas);
                } else {
                    Drawable drawable = isChecked() ? this.m1 : this.n1;
                    Drawable drawable2 = isChecked() ? this.n1 : this.m1;
                    int progress2 = (int) (getProgress() * 255.0f);
                    drawable.setAlpha(progress2);
                    drawable.draw(canvas);
                    drawable2.setAlpha(255 - progress2);
                    drawable2.draw(canvas);
                }
            } else if (this.H) {
                int i = isChecked() ? this.i1 : this.j1;
                int i2 = isChecked() ? this.j1 : this.i1;
                int progress3 = (int) (getProgress() * 255.0f);
                this.t1.setARGB((Color.alpha(i) * progress3) / 255, Color.red(i), Color.green(i), Color.blue(i));
                RectF rectF = this.p1;
                float f = this.f;
                canvas.drawRoundRect(rectF, f, f, this.t1);
                this.t1.setARGB((Color.alpha(i2) * (255 - progress3)) / 255, Color.red(i2), Color.green(i2), Color.blue(i2));
                RectF rectF2 = this.p1;
                float f2 = this.f;
                canvas.drawRoundRect(rectF2, f2, f2, this.t1);
                this.t1.setAlpha(255);
            } else {
                this.t1.setColor(this.i1);
                RectF rectF3 = this.p1;
                float f3 = this.f;
                canvas.drawRoundRect(rectF3, f3, f3, this.t1);
            }
            Layout layout = ((double) getProgress()) > 0.5d ? this.J1 : this.K1;
            RectF rectF4 = ((double) getProgress()) > 0.5d ? this.r1 : this.s1;
            if (layout != null && rectF4 != null) {
                if (getProgress() >= 0.75d) {
                    progress = (getProgress() * 4.0f) - 3.0f;
                } else {
                    progress = ((double) getProgress()) < 0.25d ? 1.0f - (getProgress() * 4.0f) : 0.0f;
                }
                int i3 = (int) (progress * 255.0f);
                int i4 = ((double) getProgress()) > 0.5d ? this.k1 : this.l1;
                layout.getPaint().setARGB((Color.alpha(i4) * i3) / 255, Color.red(i4), Color.green(i4), Color.blue(i4));
                canvas.save();
                canvas.translate(rectF4.left, rectF4.top);
                layout.draw(canvas);
                canvas.restore();
            }
            this.z1.set(this.o1);
            this.z1.offset(this.y1 * this.q1.width(), 0.0f);
            if (this.u1) {
                Drawable drawable3 = this.a;
                RectF rectF5 = this.z1;
                drawable3.setBounds((int) rectF5.left, (int) rectF5.top, ceil(rectF5.right), ceil(this.z1.bottom));
                this.a.draw(canvas);
            } else {
                this.t1.setColor(this.h1);
                RectF rectF6 = this.z1;
                float f4 = this.e;
                canvas.drawRoundRect(rectF6, f4, f4, this.t1);
            }
            if (this.w1) {
                this.F1.setColor(Color.parseColor("#AA0000"));
                canvas.drawRect(this.p1, this.F1);
                this.F1.setColor(Color.parseColor("#0000FF"));
                canvas.drawRect(this.z1, this.F1);
                this.F1.setColor(Color.parseColor("#000000"));
                RectF rectF7 = this.q1;
                float f5 = rectF7.left;
                float f6 = this.o1.top;
                canvas.drawLine(f5, f6, rectF7.right, f6, this.F1);
                this.F1.setColor(Color.parseColor("#00CC00"));
                canvas.drawRect(((double) getProgress()) > 0.5d ? this.r1 : this.s1, this.F1);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.J1 == null && !TextUtils.isEmpty(this.G1)) {
            this.J1 = makeLayout(this.G1);
        }
        if (this.K1 == null && !TextUtils.isEmpty(this.H1)) {
            this.K1 = makeLayout(this.H1);
        }
        Layout layout = this.J1;
        float width = layout != null ? layout.getWidth() : 0.0f;
        Layout layout2 = this.K1;
        float width2 = layout2 != null ? layout2.getWidth() : 0.0f;
        if (width == 0.0f && width2 == 0.0f) {
            this.L1 = 0.0f;
        } else {
            this.L1 = Math.max(width, width2);
        }
        Layout layout3 = this.J1;
        float height = layout3 != null ? layout3.getHeight() : 0.0f;
        Layout layout4 = this.K1;
        float height2 = layout4 != null ? layout4.getHeight() : 0.0f;
        if (height == 0.0f && height2 == 0.0f) {
            this.M1 = 0.0f;
        } else {
            this.M1 = Math.max(height, height2);
        }
        setMeasuredDimension(measureWidth(widthMeasureSpec), measureHeight(heightMeasureSpec));
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        setText(savedState.a, savedState.b);
        this.Q1 = true;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.Q1 = false;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.G1;
        savedState.b = this.H1;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (w == oldw && h == oldh) {
            return;
        }
        setup();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean statusBasedOnPos;
        if (!isEnabled() || !isClickable() || !isFocusable() || !this.R1) {
            return false;
        }
        int action = event.getAction();
        float x = event.getX() - this.A1;
        float y = event.getY() - this.B1;
        if (action == 0) {
            this.A1 = event.getX();
            this.B1 = event.getY();
            this.C1 = this.A1;
            setPressed(true);
        } else if (action == 1) {
            this.S1 = false;
            float eventTime = event.getEventTime() - event.getDownTime();
            if (Math.abs(x) < this.D1 || Math.abs(y) >= this.D1 || eventTime >= this.E1) {
                statusBasedOnPos = getStatusBasedOnPos();
                if (statusBasedOnPos != isChecked()) {
                    playSoundEffect(0);
                    setChecked(statusBasedOnPos);
                } else {
                    b(statusBasedOnPos);
                }
            } else {
                performClick();
            }
            if (isPressed()) {
                if (this.T1 == null) {
                    this.T1 = new b(this, null);
                }
                if (!post(this.T1)) {
                    this.T1.run();
                }
            }
        } else if (action == 2) {
            float x2 = event.getX();
            setProgress(getProgress() + ((x2 - this.C1) / this.q1.width()));
            this.C1 = x2;
            if (!this.S1 && (Math.abs(x) > this.D1 / 2.0f || Math.abs(y) > this.D1 / 2.0f)) {
                if (y == 0.0f || Math.abs(x) > Math.abs(y)) {
                    catchView();
                } else if (Math.abs(y) > Math.abs(x)) {
                    return false;
                }
            }
        } else if (action == 3) {
            this.S1 = false;
            float eventTime2 = event.getEventTime() - event.getDownTime();
            if (Math.abs(x) < this.D1) {
                statusBasedOnPos = getStatusBasedOnPos();
                if (statusBasedOnPos != isChecked()) {
                    playSoundEffect(0);
                    setChecked(statusBasedOnPos);
                } else {
                    b(statusBasedOnPos);
                }
            } else {
                statusBasedOnPos = getStatusBasedOnPos();
                if (statusBasedOnPos != isChecked()) {
                    playSoundEffect(0);
                    setChecked(statusBasedOnPos);
                } else {
                    b(statusBasedOnPos);
                }
            }
            if (isPressed()) {
                if (this.T1 == null) {
                    this.T1 = new b(this, null);
                }
                if (!post(this.T1)) {
                    this.T1.run();
                }
            }
        }
        return true;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public void setAnimationDuration(long animationDuration) {
        this.F = animationDuration;
    }

    public void setBackColor(ColorStateList backColor) {
        this.c = backColor;
        if (backColor != null) {
            setBackDrawable(null);
        }
        invalidate();
    }

    public void setBackColorRes(int backColorRes) {
        setBackColor(getColorStateListCompat(getContext(), backColorRes));
    }

    public void setBackDrawable(Drawable backDrawable) {
        this.b = backDrawable;
        this.v1 = backDrawable != null;
        refreshDrawableState();
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setBackDrawableRes(int backDrawableRes) {
        setBackDrawable(getDrawableCompat(getContext(), backDrawableRes));
    }

    public void setBackRadius(float backRadius) {
        this.f = backRadius;
        if (this.v1) {
            return;
        }
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(final boolean checked) {
        if (isChecked() != checked) {
            b(checked);
        }
        if (this.Q1) {
            setCheckedImmediatelyNoEvent(checked);
        } else {
            super.setChecked(checked);
        }
    }

    public void setCheckedImmediately(boolean checked) {
        super.setChecked(checked);
        ValueAnimator valueAnimator = this.x1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.x1.cancel();
        }
        setProgress(checked ? 1.0f : 0.0f);
        invalidate();
    }

    public void setCheckedImmediatelyNoEvent(boolean checked) {
        if (this.U1 == null) {
            setCheckedImmediately(checked);
            return;
        }
        super.setOnCheckedChangeListener(null);
        setCheckedImmediately(checked);
        super.setOnCheckedChangeListener(this.U1);
    }

    public void setCheckedNoEvent(final boolean checked) {
        if (this.U1 == null) {
            setChecked(checked);
            return;
        }
        super.setOnCheckedChangeListener(null);
        setChecked(checked);
        super.setOnCheckedChangeListener(this.U1);
    }

    public void setDrawDebugRect(boolean drawDebugRect) {
        this.w1 = drawDebugRect;
        invalidate();
    }

    public void setFadeBack(boolean fadeBack) {
        this.H = fadeBack;
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.U1 = onCheckedChangeListener;
    }

    public void setText(CharSequence onText, CharSequence offText) {
        this.G1 = onText;
        this.H1 = offText;
        this.J1 = null;
        this.K1 = null;
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setTextAdjust(int textAdjust) {
        this.P1 = textAdjust;
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setTextExtra(int textExtra) {
        this.O1 = textExtra;
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setTextThumbInset(int textThumbInset) {
        this.N1 = textThumbInset;
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setThumbColor(ColorStateList thumbColor) {
        this.d = thumbColor;
        if (thumbColor != null) {
            setThumbDrawable(null);
        }
        invalidate();
    }

    public void setThumbColorRes(int thumbColorRes) {
        setThumbColor(getColorStateListCompat(getContext(), thumbColorRes));
    }

    public void setThumbDrawable(Drawable thumbDrawable) {
        this.a = thumbDrawable;
        this.u1 = thumbDrawable != null;
        refreshDrawableState();
        this.R1 = false;
        requestLayout();
        invalidate();
    }

    public void setThumbDrawableRes(int thumbDrawableRes) {
        setThumbDrawable(getDrawableCompat(getContext(), thumbDrawableRes));
    }

    public void setThumbMargin(RectF thumbMargin) {
        if (thumbMargin == null) {
            setThumbMargin(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            setThumbMargin(thumbMargin.left, thumbMargin.top, thumbMargin.right, thumbMargin.bottom);
        }
    }

    public void setThumbRadius(float thumbRadius) {
        this.e = thumbRadius;
        if (this.u1) {
            return;
        }
        invalidate();
    }

    public void setThumbRangeRatio(float thumbRangeRatio) {
        this.C = thumbRangeRatio;
        this.R1 = false;
        requestLayout();
    }

    public void setThumbSize(int width, int height) {
        this.M = width;
        this.N = height;
        this.R1 = false;
        requestLayout();
    }

    public void setTintColor(int tintColor) {
        this.L = tintColor;
        this.d = bb2.generateThumbColorWithTintColor(tintColor);
        this.c = bb2.generateBackColorWithTintColor(this.L);
        this.v1 = false;
        this.u1 = false;
        refreshDrawableState();
        invalidate();
    }

    public void toggleImmediately() {
        setCheckedImmediately(!isChecked());
    }

    public void toggleImmediatelyNoEvent() {
        if (this.U1 == null) {
            toggleImmediately();
            return;
        }
        super.setOnCheckedChangeListener(null);
        toggleImmediately();
        super.setOnCheckedChangeListener(this.U1);
    }

    public void toggleNoEvent() {
        if (this.U1 == null) {
            toggle();
            return;
        }
        super.setOnCheckedChangeListener(null);
        toggle();
        super.setOnCheckedChangeListener(this.U1);
    }

    public void setThumbMargin(float left, float top, float right, float bottom) {
        this.m.set(left, top, right, bottom);
        this.R1 = false;
        requestLayout();
    }

    public SwitchButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.w1 = false;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        init(attrs);
    }

    public SwitchButton(Context context) {
        super(context);
        this.w1 = false;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        init(null);
    }
}
