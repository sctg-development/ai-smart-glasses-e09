package com.eyevue.common.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.SeekBar;
import defpackage.nrf;

/* JADX INFO: loaded from: classes4.dex */
@nrf({"AppCompatCustomView"})
public class RoundedSeekBar extends SeekBar {
    public Paint a;
    public RectF b;
    public Paint c;

    public RoundedSeekBar(Context context) {
        super(context);
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.a.setColor(-16776961);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        paint3.setStyle(style);
        this.c.setColor(-16776961);
        this.b = new RectF();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.clipRect(rectF);
        canvas.drawRoundRect(rectF, 100.0f, 100.0f, this.c);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    public RoundedSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public RoundedSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }
}
