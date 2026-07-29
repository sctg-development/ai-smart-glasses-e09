package com.eyevue.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class RoundProgressBar extends View {
    public int C;
    public int F;
    public final RectF H;
    public final RectF L;
    public Paint a;
    public Paint b;
    public Paint c;
    public float d;
    public int e;
    public int f;
    public float m;

    public RoundProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.C = 100;
        this.F = 0;
        this.H = new RectF();
        this.L = new RectF();
        initAttrs(context, attrs);
        initPaint();
    }

    private int dp2px(float dp) {
        return (int) ((dp * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void initAttrs(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.RoundProgressBar);
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundProgressBar_rpbColor, -3355444);
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundProgressBar_rpbBgColor, -16776961);
        this.m = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundProgressBar_rpbRadius, dp2px(4.0f));
        this.C = typedArrayObtainStyledAttributes.getInteger(R.styleable.RoundProgressBar_rpbMax, 100);
        this.F = typedArrayObtainStyledAttributes.getInteger(R.styleable.RoundProgressBar_rpbProgress, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initPaint() {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(this.e);
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.b = paint3;
        paint3.setColor(this.f);
        this.b.setStyle(style);
        Paint paint4 = new Paint();
        this.c = paint4;
        paint4.setColor(getResources().getColor(com.watchfun.transphoto.R.color.gray_666666, null));
        this.c.setFlags(1);
        this.c.setTextAlign(Paint.Align.CENTER);
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sp_12);
        this.d = dimensionPixelSize;
        this.c.setTextSize(dimensionPixelSize);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.H;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getWidth();
        this.H.bottom = getHeight();
        RectF rectF2 = this.H;
        float f = this.m;
        canvas.drawRoundRect(rectF2, f, f, this.a);
        float width = ((this.F * 1.0f) / this.C) * getWidth();
        RectF rectF3 = this.L;
        rectF3.left = 0.0f;
        rectF3.top = 0.0f;
        rectF3.right = width;
        rectF3.bottom = getHeight();
        RectF rectF4 = this.L;
        float f2 = this.m;
        canvas.drawRoundRect(rectF4, f2, f2, this.b);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        if (View.MeasureSpec.getMode(heightMeasureSpec) == Integer.MIN_VALUE) {
            size = dp2px(8.0f);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), size);
    }

    public void setProgress(int progress) {
        this.F = Math.min(progress, this.C);
        invalidate();
    }
}
