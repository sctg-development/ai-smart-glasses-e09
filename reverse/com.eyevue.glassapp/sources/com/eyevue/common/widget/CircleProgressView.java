package com.eyevue.common.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.eyevue.common.R;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class CircleProgressView extends View {
    public ValueAnimator C;
    public int F;
    public b H;
    public int a;
    public Paint b;
    public Paint c;
    public float d;
    public int e;
    public int f;
    public float m;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            int iIntValue = ((Integer) animation.getAnimatedValue()).intValue();
            if (CircleProgressView.this.F != iIntValue) {
                CircleProgressView.this.F = iIntValue;
                CircleProgressView.this.setCurrent(iIntValue);
                if (CircleProgressView.this.H != null) {
                    CircleProgressView.this.H.valueUpdate(iIntValue);
                }
            }
        }
    }

    public interface b {
        void valueUpdate(int progress);
    }

    public CircleProgressView(Context context) {
        this(context, null);
    }

    public static int dp2px(Context context, float dpValue) {
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.CircleProgressView);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.CircleProgressView_location_start, 1);
        this.d = typedArrayObtainStyledAttributes.getDimension(R.styleable.CircleProgressView_progress_width, dp2px(context, 4.0f));
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleProgressView_progress_color, this.e);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setStrokeWidth(this.d);
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b.setColor(Color.parseColor("#818588"));
        Paint paint3 = this.b;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.c = paint4;
        paint4.setAntiAlias(true);
        this.c.setStyle(style);
        this.c.setStrokeWidth(this.d);
        this.c.setColor(this.e);
        this.c.setStrokeCap(cap);
        int i = this.f;
        if (i == 1) {
            this.m = -180.0f;
            return;
        }
        if (i == 2) {
            this.m = -90.0f;
        } else if (i == 3) {
            this.m = 0.0f;
        } else if (i == 4) {
            this.m = 90.0f;
        }
    }

    public void destroy() {
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public int getCurrent() {
        return this.a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f = this.d;
        RectF rectF = new RectF(f / 2.0f, f / 2.0f, getWidth() - (this.d / 2.0f), getHeight() - (this.d / 2.0f));
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.b);
        canvas.drawArc(rectF, this.m, (this.a * 360) / 100, false, this.c);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (size >= size2) {
            size = size2;
        }
        setMeasuredDimension(size, size);
    }

    public void setCurrent(int current) {
        this.a = current;
        invalidate();
    }

    public void setOnAnimProgressListener(b onAnimProgressListener) {
        this.H = onAnimProgressListener;
    }

    public void startAnimProgress(int current, int duration) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, current);
        this.C = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(duration);
        this.C.setInterpolator(new LinearInterpolator());
        this.C.addUpdateListener(new a());
        this.C.start();
    }

    public CircleProgressView(Context context, @l1b AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CircleProgressView(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.e = -65536;
        this.F = -1;
        init(context, attrs);
    }
}
