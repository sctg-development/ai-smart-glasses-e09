package com.watchfun.voicenotes.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.watchfun.voicenotes.R;

/* JADX INFO: loaded from: classes6.dex */
public class CustomSeekBar extends View {
    public Paint C;
    public float F;
    public a H;
    public float a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;
    public Paint m;

    public interface a {
        void onProgressChanged(float f);
    }

    public CustomSeekBar(Context context) {
        super(context);
        this.a = 0.0f;
        this.b = Color.parseColor("#EED99F");
        this.c = Color.parseColor("#E3BD7F");
        this.d = Color.parseColor("#F1F1F1");
        this.e = 0.0f;
        this.f = 0.0f;
        init();
    }

    private int dp2px(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void init() {
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setStyle(Paint.Style.FILL);
        this.m.setColor(this.c);
        Paint paint2 = new Paint(1);
        this.C = paint2;
        paint2.setColor(this.b);
    }

    private void initAttrs(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CustomSeekBar);
        this.b = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomSeekBar_ballColor, this.b);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CustomSeekBar_ballSize, (int) this.e);
        this.c = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomSeekBar_progressColor, this.c);
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomSeekBar_progressBgColor, this.d);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.F = this.a * (getWidth() - this.e);
        getWidth();
        this.m.setColor(this.d);
        float f = (this.e / 2.0f) + 0.0f;
        float height = (getHeight() - this.f) / 2.0f;
        float width = getWidth() - (this.e / 2.0f);
        float height2 = getHeight();
        float f2 = this.f;
        canvas.drawRoundRect(f, height, width, (height2 + f2) / 2.0f, f2 / 2.0f, f2 / 2.0f, this.m);
        this.m.setColor(this.c);
        float f3 = (this.e / 2.0f) + 0.0f;
        float height3 = (getHeight() - this.f) / 2.0f;
        float f4 = this.F + (this.e / 2.0f);
        float height4 = getHeight();
        float f5 = this.f;
        canvas.drawRoundRect(f3, height3, f4, (height4 + f5) / 2.0f, f5 / 2.0f, f5 / 2.0f, this.m);
        float width2 = getWidth();
        float f6 = this.e;
        float f7 = width2 - (f6 / 2.0f);
        float f8 = this.F + (f6 / 2.0f);
        if (f8 < f7) {
            f7 = f8;
        }
        canvas.drawCircle(f7, getHeight() / 2.0f, this.e / 2.0f, this.C);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                a aVar = this.H;
                if (aVar != null) {
                    aVar.onProgressChanged(this.a);
                }
                return true;
            }
            if (action != 2) {
                return super.onTouchEvent(motionEvent);
            }
        }
        float x = motionEvent.getX();
        if (x < 0.0f) {
            x = 0.0f;
        }
        if (x > getWidth() - this.e) {
            x = getWidth() - this.e;
        }
        this.a = ((this.e / 2.0f) + x) / (getWidth() - this.e);
        this.F = x;
        invalidate();
        return true;
    }

    public void setBallColor(int i) {
        this.b = i;
        this.C.setColor(i);
        invalidate();
    }

    public void setBallSize(int i) {
        this.e = i;
        requestLayout();
        invalidate();
    }

    public void setOnProgressChangeListener(a aVar) {
        this.H = aVar;
    }

    public void setProgress(float f) {
        this.a = f;
        invalidate();
    }

    public void setProgressColor(int i) {
        this.c = i;
        this.m.setColor(i);
        invalidate();
    }

    public void setSize(int i, int i2) {
        getLayoutParams().width = i;
        getLayoutParams().height = i2;
        requestLayout();
    }

    public CustomSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0.0f;
        this.b = Color.parseColor("#EED99F");
        this.c = Color.parseColor("#E3BD7F");
        this.d = Color.parseColor("#F1F1F1");
        this.e = 0.0f;
        this.f = 0.0f;
        this.e = dp2px(context, 16);
        this.f = dp2px(context, 10);
        initAttrs(attributeSet);
        init();
    }
}
