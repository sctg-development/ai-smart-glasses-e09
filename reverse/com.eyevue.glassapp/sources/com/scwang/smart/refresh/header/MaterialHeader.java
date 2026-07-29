package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.scwang.smart.refresh.header.material.CircleImageView;
import com.scwang.smart.refresh.header.material.R;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.ba2;
import defpackage.ded;
import defpackage.eed;
import defpackage.fed;
import defpackage.ged;
import defpackage.gx2;
import defpackage.kya;
import defpackage.m92;
import defpackage.mkh;
import defpackage.obf;
import defpackage.p5f;
import defpackage.pp9;

/* JADX INFO: loaded from: classes5.dex */
public class MaterialHeader extends SimpleComponent implements ded {
    public static final int i1 = 0;
    public static final int j1 = 1;
    public static final int k1 = -328966;
    public static final float l1 = 0.8f;

    @mkh
    public static final int m1 = 40;

    @mkh
    public static final int n1 = 56;
    public pp9 C;
    public int F;
    public int H;
    public int L;
    public Path M;
    public Paint N;
    public ged Q;
    public boolean d;
    public int e;
    public ImageView f;
    public boolean g1;
    public boolean h1;
    public eed m;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;
        public final /* synthetic */ boolean b;

        public a(View view, boolean z) {
            this.a = view;
            this.b = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.animate().setListener(null);
            MaterialHeader.this.C.start();
            MaterialHeader.this.m.onAutoRefreshAnimationEnd(animator, this.b);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ged.values().length];
            a = iArr;
            try {
                iArr[ged.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ged.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ged.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ged.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public boolean autoOpen(int i, float f, boolean z) {
        if (this.g1) {
            return false;
        }
        ImageView imageView = this.f;
        imageView.setAlpha(1.0f);
        imageView.setScaleX(0.0f);
        imageView.setScaleY(0.0f);
        imageView.setTranslationY((this.L / 2.0f) + (this.e / 2.0f));
        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(i).setListener(new a(imageView, z));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.g1) {
            this.M.reset();
            this.M.lineTo(0.0f, this.H);
            this.M.quadTo(getMeasuredWidth() / 2.0f, this.H + (this.F * 1.9f), getMeasuredWidth(), this.H);
            this.M.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.M, this.N);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public int onFinish(@kya fed fedVar, boolean z) {
        ImageView imageView = this.f;
        this.C.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.d = true;
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onInitialized(@kya eed eedVar, int i, int i2) {
        if (!this.g1) {
            eedVar.requestDefaultTranslationContentFor(this, false);
        }
        if (isInEditMode()) {
            int i3 = i / 2;
            this.H = i3;
            this.F = i3;
        }
        this.m = eedVar;
        this.L = i;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            return;
        }
        ImageView imageView = this.f;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        if (!isInEditMode() || (i5 = this.H) <= 0) {
            int i6 = measuredWidth / 2;
            int i7 = measuredWidth2 / 2;
            imageView.layout(i6 - i7, -measuredHeight, i6 + i7, 0);
            return;
        }
        int i8 = i5 - (measuredHeight / 2);
        int i9 = measuredWidth / 2;
        int i10 = measuredWidth2 / 2;
        imageView.layout(i9 - i10, i8, i9 + i10, measuredHeight + i8);
        this.C.showArrow(true);
        this.C.setStartEndTrim(0.0f, 0.8f);
        this.C.setArrowScale(1.0f);
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(this.e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.e, 1073741824));
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        ged gedVar = this.Q;
        ged gedVar2 = ged.Refreshing;
        if (gedVar == gedVar2) {
            return;
        }
        if (this.g1) {
            this.H = Math.min(i, i2);
            this.F = Math.max(0, i - i2);
            postInvalidate();
        }
        if (z || !(this.C.isRunning() || this.d)) {
            if (this.Q != gedVar2) {
                float f2 = i2;
                float fMax = (((float) Math.max(((double) Math.min(1.0f, Math.abs((i * 1.0f) / f2))) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                double dMax = Math.max(0.0f, Math.min(Math.abs(i) - i2, f2 * 2.0f) / f2) / 4.0f;
                float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                this.C.showArrow(true);
                this.C.setStartEndTrim(0.0f, Math.min(0.8f, fMax * 0.8f));
                this.C.setArrowScale(Math.min(1.0f, fMax));
                this.C.setProgressRotation((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
            }
            ImageView imageView = this.f;
            float f3 = i;
            imageView.setTranslationY(Math.min(f3, (f3 / 2.0f) + (this.e / 2.0f)));
            imageView.setAlpha(Math.min(1.0f, (f3 * 4.0f) / this.e));
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onStartAnimator(@kya fed fedVar, int i, int i2) {
        this.C.start();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.wnb
    public void onStateChanged(@kya fed fedVar, @kya ged gedVar, @kya ged gedVar2) {
        ImageView imageView = this.f;
        this.Q = gedVar2;
        if (b.a[gedVar2.ordinal()] != 4) {
            return;
        }
        this.d = false;
        imageView.setVisibility(0);
        imageView.setTranslationY(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public MaterialHeader setColorSchemeColors(@m92 int... iArr) {
        this.C.setColorSchemeColors(iArr);
        return this;
    }

    public MaterialHeader setColorSchemeResources(@ba2 int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = gx2.getColor(context, iArr[i]);
        }
        return setColorSchemeColors(iArr2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    @Deprecated
    public void setPrimaryColors(@m92 int... iArr) {
        if (iArr.length > 0) {
            this.N.setColor(iArr[0]);
        }
    }

    public MaterialHeader setProgressBackgroundColorSchemeColor(@m92 int i) {
        this.f.setBackgroundColor(i);
        return this;
    }

    public MaterialHeader setProgressBackgroundColorSchemeResource(@ba2 int i) {
        setProgressBackgroundColorSchemeColor(gx2.getColor(getContext(), i));
        return this;
    }

    public MaterialHeader setScrollableWhenRefreshing(boolean z) {
        this.h1 = z;
        return this;
    }

    public MaterialHeader setShowBezierWave(boolean z) {
        this.g1 = z;
        return this;
    }

    public MaterialHeader setSize(int i) {
        if (i != 0 && i != 1) {
            return this;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            this.e = (int) (displayMetrics.density * 56.0f);
        } else {
            this.e = (int) (displayMetrics.density * 40.0f);
        }
        this.f.setImageDrawable(null);
        this.C.updateSizes(i);
        this.f.setImageDrawable(this.C);
        return this;
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g1 = false;
        this.h1 = true;
        this.b = obf.h;
        setMinimumHeight(p5f.dp2px(100.0f));
        pp9 pp9Var = new pp9(this);
        this.C = pp9Var;
        pp9Var.setColorSchemeColors(-16737844, -48060, -10053376, -5609780, -30720);
        CircleImageView circleImageView = new CircleImageView(context, -328966);
        this.f = circleImageView;
        circleImageView.setImageDrawable(this.C);
        this.f.setAlpha(0.0f);
        addView(this.f);
        this.e = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.M = new Path();
        Paint paint = new Paint();
        this.N = paint;
        paint.setAntiAlias(true);
        this.N.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MaterialHeader);
        this.g1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialHeader_srlShowBezierWave, this.g1);
        this.h1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialHeader_srlScrollableWhenRefreshing, this.h1);
        this.N.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MaterialHeader_srlPrimaryColor, -15614977));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MaterialHeader_srlShadowRadius)) {
            this.N.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialHeader_srlShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R.styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        this.g1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialHeader_mhShowBezierWave, this.g1);
        this.h1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialHeader_mhScrollableWhenRefreshing, this.h1);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MaterialHeader_mhPrimaryColor)) {
            this.N.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MaterialHeader_mhPrimaryColor, -15614977));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.MaterialHeader_mhShadowRadius)) {
            this.N.setShadowLayer(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialHeader_mhShadowRadius, 0), 0.0f, 0.0f, typedArrayObtainStyledAttributes.getColor(R.styleable.MaterialHeader_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
