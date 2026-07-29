package com.eyevue.common.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.eyevue.common.R;
import defpackage.l1b;
import defpackage.nu7;

/* JADX INFO: loaded from: classes4.dex */
public class BatteryView extends View {
    public boolean C;
    public boolean F;
    public Paint H;
    public Context L;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public float f;
    public float m;

    public BatteryView(Context context) {
        super(context);
        this.a = 100;
        this.d = 1;
        this.e = 5;
        this.f = 6.0f;
        this.m = 5.0f;
        this.C = false;
    }

    public int getPower() {
        return this.a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.H.setColor(this.L.getResources().getColor(R.color.black_333));
        float f = this.b / 15.0f;
        this.H.setStyle(Paint.Style.STROKE);
        this.H.setStrokeWidth(this.e);
        int i = this.e;
        RectF rectF = new RectF(i / 2, i / 2, (this.b - f) - (i / 2), this.c - (i / 2));
        float f2 = this.f;
        canvas.drawRoundRect(rectF, f2, f2, this.H);
        this.H.setStyle(Paint.Style.FILL);
        this.H.setStrokeWidth(2.0f);
        int i2 = this.b;
        float f3 = (i2 - f) - (this.e / 2);
        int i3 = this.c;
        canvas.drawRect(new RectF(f3, i3 * 0.25f, i2, i3 * 0.65f), this.H);
        if (!this.C && this.a < 20) {
            this.H.setColor(this.L.getResources().getColor(R.color.base_common_red));
        } else {
            this.H.setColor(this.L.getResources().getColor(R.color.color_battery));
        }
        float f4 = ((((this.b - f) - this.e) - this.d) * this.a) / 100.0f;
        int i4 = this.e;
        int i5 = this.d;
        RectF rectF2 = new RectF(i4 + i5, i4 + i5, f4, (this.c - i4) - i5);
        float f5 = this.m;
        canvas.drawRoundRect(rectF2, f5, f5, this.H);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.b = getMeasuredWidth();
        this.c = getMeasuredHeight();
    }

    public void setPower(@nu7(from = 1, to = 100) int mPower) {
        this.a = mPower;
        if (mPower < 0) {
            this.a = 0;
        }
        if (this.a > 100) {
            this.a = 100;
        }
        postInvalidate();
    }

    public BatteryView(Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.a = 100;
        this.d = 1;
        this.e = 5;
        this.f = 6.0f;
        this.m = 5.0f;
        this.C = false;
        this.L = context;
        this.b = getMeasuredWidth();
        this.c = getMeasuredHeight();
        Paint paint = new Paint();
        this.H = paint;
        paint.setAntiAlias(true);
    }
}
