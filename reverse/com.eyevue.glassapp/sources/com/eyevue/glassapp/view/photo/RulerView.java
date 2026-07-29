package com.eyevue.glassapp.view.photo;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.Scroller;
import com.eyevue.common.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fq9;
import defpackage.gb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;
import defpackage.u1h;
import defpackage.y6d;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nRulerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RulerView.kt\ncom/eyevue/glassapp/view/photo/RulerView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n+ 3 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,286:1\n470#2:287\n470#2:288\n470#2:289\n470#2:298\n470#2:299\n470#2:300\n52#3,8:290\n60#3:301\n*S KotlinDebug\n*F\n+ 1 RulerView.kt\ncom/eyevue/glassapp/view/photo/RulerView\n*L\n32#1:287\n33#1:288\n35#1:289\n80#1:298\n82#1:299\n85#1:300\n74#1:290,8\n74#1:301\n*E\n"})
public final class RulerView extends View {
    public static final int n1 = 8;
    public int C;
    public int F;
    public int H;
    public int L;
    public float M;
    public float N;

    @dza
    public final Scroller Q;
    public float a;
    public float b;
    public float c;
    public int d;
    public int e;
    public float f;
    public float g1;

    @k1b
    public VelocityTracker h1;
    public boolean i1;

    @dza
    public final Paint j1;

    @dza
    public final Paint k1;

    @dza
    public final Paint l1;
    public int m;

    @k1b
    public gm6<? super Integer, u1h> m1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public RulerView(@dza Context context) {
        this(context, null, 0, 6, null);
        t08.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void b(RulerView rulerView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        rulerView.updateCenterPosition(z);
    }

    private final float calculateScrollXForPosition(int i) {
        return i * (this.a + this.c);
    }

    private final float dpToPx(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    private final void drawIndicator(Canvas canvas) {
        float height = getHeight() - this.f;
        float height2 = getHeight();
        float f = this.N;
        float f2 = this.a;
        canvas.drawRect(f - f2, height, f + f2, height2, this.k1);
    }

    private final void drawLines(Canvas canvas) {
        float height = getHeight() - this.b;
        float f = (-this.M) + this.N;
        int totalLines = getTotalLines();
        for (int i = 0; i < totalLines; i++) {
            float f2 = this.a;
            float f3 = f + (i * (this.c + f2));
            if (f2 + f3 >= 0.0f && f3 <= getWidth()) {
                this.j1.setColor((this.F + i) % this.C == 0 ? this.e : this.d);
                canvas.drawRect(f3, height, f3 + this.a, height + this.b, this.j1);
            }
        }
    }

    private final int getTotalLines() {
        return (this.H - this.F) + 1;
    }

    private final float getTotalWidth() {
        return ((this.a + this.c) * getTotalLines()) - this.c;
    }

    private final void initAttributes(AttributeSet attributeSet) {
        if (attributeSet != null) {
            Context context = getContext();
            t08.checkNotNullExpressionValue(context, "getContext(...)");
            int[] iArr = R.styleable.RulerView;
            t08.checkNotNullExpressionValue(iArr, "RulerView");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            this.a = typedArrayObtainStyledAttributes.getDimension(R.styleable.RulerView_lineWidth, dpToPx(1.0f));
            this.b = typedArrayObtainStyledAttributes.getDimension(R.styleable.RulerView_lineHeight, dpToPx(8.0f));
            this.c = typedArrayObtainStyledAttributes.getDimension(R.styleable.RulerView_lineSpacing, dpToPx(8.0f));
            this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.RulerView_normalLineColor, Color.parseColor("#818588"));
            this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.RulerView_specialLineColor, Color.parseColor("#ECF3F3"));
            this.f = typedArrayObtainStyledAttributes.getDimension(R.styleable.RulerView_indicatorHeight, dpToPx(24.0f));
            this.m = typedArrayObtainStyledAttributes.getColor(R.styleable.RulerView_indicatorColor, Color.parseColor("#FFD100"));
            this.F = typedArrayObtainStyledAttributes.getInt(R.styleable.RulerView_minValue, -100);
            int i = typedArrayObtainStyledAttributes.getInt(R.styleable.RulerView_maxValue, 100);
            this.H = i;
            this.L = typedArrayObtainStyledAttributes.getInt(R.styleable.RulerView_defaultValue, (this.F + i) / 2);
            this.C = typedArrayObtainStyledAttributes.getInt(R.styleable.RulerView_specialLineInterval, 10);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final void setDefaultPosition() {
        this.M = calculateScrollXForPosition(this.L - this.F);
        post(new Runnable() { // from class: iud
            @Override // java.lang.Runnable
            public final void run() {
                this.a.updateCenterPosition(true);
            }
        });
    }

    private final void setupPaints() {
        Paint paint = this.j1;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.k1.setStyle(style);
        this.k1.setColor(this.m);
    }

    private final void snapToNearestLine() {
        float fCalculateScrollXForPosition = calculateScrollXForPosition(y6d.coerceIn(fq9.roundToInt(this.M / (this.a + this.c)), 0, getTotalLines() - 1));
        Scroller scroller = this.Q;
        float f = this.M;
        scroller.startScroll((int) f, 0, (int) (fCalculateScrollXForPosition - f), 0, 300);
        invalidate();
        updateCenterPosition(true);
    }

    private final void startFling(int i) {
        this.Q.fling((int) this.M, 0, -i, 0, 0, (int) getTotalWidth(), 0, 0);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCenterPosition(boolean z) {
        gm6<? super Integer, u1h> gm6Var;
        int iCoerceIn = this.F + y6d.coerceIn(fq9.roundToInt(this.M / (this.a + this.c)), 0, getTotalLines() - 1);
        if (z && this.i1 && (gm6Var = this.m1) != null) {
            gm6Var.invoke(Integer.valueOf(iCoerceIn));
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.Q.computeScrollOffset()) {
            this.M = this.Q.getCurrX();
            invalidate();
            if (this.i1) {
                updateCenterPosition(true);
            }
            if (!this.Q.isFinished()) {
                postInvalidateOnAnimation();
            } else {
                snapToNearestLine();
                this.i1 = false;
            }
        }
    }

    public final int getCurrentValue() {
        return this.F + y6d.coerceIn(fq9.roundToInt(this.M / (this.a + this.c)), 0, getTotalLines() - 1);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VelocityTracker velocityTracker = this.h1;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.h1 = null;
    }

    @Override // android.view.View
    public void onDraw(@dza Canvas canvas) {
        t08.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawLines(canvas);
        drawIndicator(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.N = i / 2.0f;
        setDefaultPosition();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    @Override // android.view.View
    public boolean onTouchEvent(@dza MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        float xVelocity;
        t08.checkNotNullParameter(motionEvent, "event");
        if (this.h1 == null) {
            this.h1 = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.h1;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.i1 = true;
            if (!this.Q.isFinished()) {
                this.Q.abortAnimation();
            }
            this.g1 = motionEvent.getX();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            velocityTracker = this.h1;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                xVelocity = velocityTracker.getXVelocity();
                if (Math.abs(xVelocity) > 50.0f) {
                    startFling((int) xVelocity);
                } else {
                    snapToNearestLine();
                    this.i1 = false;
                }
                velocityTracker.clear();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            this.M -= motionEvent.getX() - this.g1;
            this.M = y6d.coerceIn(this.M, 0.0f, Math.max(0.0f, getTotalWidth()));
            this.g1 = motionEvent.getX();
            invalidate();
            updateCenterPosition(true);
        } else if (action == 3) {
            velocityTracker = this.h1;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000);
                xVelocity = velocityTracker.getXVelocity();
                if (Math.abs(xVelocity) > 50.0f) {
                    startFling((int) xVelocity);
                } else {
                    snapToNearestLine();
                    this.i1 = false;
                }
                velocityTracker.clear();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    public final void setCurrentValue(int i) {
        int iCoerceIn = y6d.coerceIn(i, this.F, this.H);
        float fCalculateScrollXForPosition = calculateScrollXForPosition(iCoerceIn - this.F);
        Scroller scroller = this.Q;
        float f = this.M;
        scroller.startScroll((int) f, 0, (int) (fCalculateScrollXForPosition - f), 0, 300);
        invalidate();
        gm6<? super Integer, u1h> gm6Var = this.m1;
        if (gm6Var != null) {
            gm6Var.invoke(Integer.valueOf(iCoerceIn));
        }
    }

    public final void setOnValueChangeListener(@dza gm6<? super Integer, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.m1 = gm6Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public RulerView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        t08.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RulerView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public RulerView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t08.checkNotNullParameter(context, "context");
        this.a = dpToPx(1.0f);
        this.b = dpToPx(8.0f);
        this.c = dpToPx(8.0f);
        this.d = Color.parseColor("#818588");
        this.e = Color.parseColor("#ECF3F3");
        this.f = dpToPx(24.0f);
        this.m = Color.parseColor("#FFD100");
        this.C = 10;
        this.F = -100;
        this.H = 100;
        this.Q = new Scroller(context);
        this.j1 = new Paint(1);
        this.k1 = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(this.m);
        paint.setStrokeWidth(this.a);
        this.l1 = paint;
        initAttributes(attributeSet);
        setupPaints();
        setDefaultPosition();
    }
}
