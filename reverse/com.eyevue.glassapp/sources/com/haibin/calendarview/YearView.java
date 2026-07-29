package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import defpackage.l1b;
import defpackage.ql1;
import defpackage.wl1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class YearView extends View {
    public Paint C;
    public Paint F;
    public Paint H;
    public Paint L;
    public Paint M;
    public Paint N;
    public Paint Q;
    public b a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public Paint g1;
    public List<ql1> h1;
    public int i1;
    public int j1;
    public float k1;
    public float l1;
    public Paint m;
    public float m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;

    public YearView(Context context) {
        this(context, null);
    }

    private void addSchemesFromMap() {
        Map<String, ql1> map = this.a.m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (ql1 ql1Var : this.h1) {
            if (this.a.m0.containsKey(ql1Var.toString())) {
                ql1 ql1Var2 = this.a.m0.get(ql1Var.toString());
                ql1Var.setScheme(TextUtils.isEmpty(ql1Var2.getScheme()) ? this.a.F() : ql1Var2.getScheme());
                ql1Var.setSchemeColor(ql1Var2.getSchemeColor());
                ql1Var.setSchemes(ql1Var2.getSchemes());
            } else {
                ql1Var.setScheme("");
                ql1Var.setSchemeColor(0);
                ql1Var.setSchemes(null);
            }
        }
    }

    private void draw(Canvas canvas, ql1 ql1Var, int i, int i2, int i3) {
        int iH0 = (i2 * this.j1) + this.a.h0();
        int monthViewTop = (i * this.i1) + getMonthViewTop();
        boolean zEquals = ql1Var.equals(this.a.y0);
        boolean zHasScheme = ql1Var.hasScheme();
        if (zHasScheme) {
            if ((zEquals ? e(canvas, ql1Var, iH0, monthViewTop, true) : false) || !zEquals) {
                this.C.setColor(ql1Var.getSchemeColor() != 0 ? ql1Var.getSchemeColor() : this.a.H());
                d(canvas, ql1Var, iH0, monthViewTop);
            }
        } else if (zEquals) {
            e(canvas, ql1Var, iH0, monthViewTop, false);
        }
        f(canvas, ql1Var, iH0, monthViewTop, zHasScheme, zEquals);
    }

    private int getMonthViewTop() {
        return this.a.e0() + this.a.c0() + this.a.d0() + this.a.k0();
    }

    private void initPaint() {
        this.b.setAntiAlias(true);
        Paint paint = this.b;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.b.setColor(-15658735);
        this.b.setFakeBoldText(true);
        this.c.setAntiAlias(true);
        this.c.setTextAlign(align);
        this.c.setColor(-1973791);
        this.c.setFakeBoldText(true);
        this.d.setAntiAlias(true);
        this.d.setTextAlign(align);
        this.e.setAntiAlias(true);
        this.e.setTextAlign(align);
        this.f.setAntiAlias(true);
        this.f.setTextAlign(align);
        this.Q.setAntiAlias(true);
        this.Q.setFakeBoldText(true);
        this.g1.setAntiAlias(true);
        this.g1.setFakeBoldText(true);
        this.g1.setTextAlign(align);
        this.m.setAntiAlias(true);
        this.m.setTextAlign(align);
        this.H.setAntiAlias(true);
        Paint paint2 = this.H;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.H.setTextAlign(align);
        this.H.setColor(-1223853);
        this.H.setFakeBoldText(true);
        this.L.setAntiAlias(true);
        this.L.setStyle(style);
        this.L.setTextAlign(align);
        this.L.setColor(-1223853);
        this.L.setFakeBoldText(true);
        this.C.setAntiAlias(true);
        this.C.setStyle(style);
        this.C.setStrokeWidth(2.0f);
        this.C.setColor(-1052689);
        this.M.setAntiAlias(true);
        this.M.setTextAlign(align);
        this.M.setColor(-65536);
        this.M.setFakeBoldText(true);
        this.N.setAntiAlias(true);
        this.N.setTextAlign(align);
        this.N.setColor(-65536);
        this.N.setFakeBoldText(true);
        this.F.setAntiAlias(true);
        this.F.setStyle(style);
        this.F.setStrokeWidth(2.0f);
    }

    private void onDrawMonth(Canvas canvas) {
        c(canvas, this.n1, this.o1, this.a.h0(), this.a.e0(), getWidth() - (this.a.h0() * 2), this.a.c0() + this.a.e0());
    }

    private void onDrawMonthView(Canvas canvas) {
        int i = 0;
        int i2 = 0;
        while (i2 < this.r1) {
            int i3 = i;
            for (int i4 = 0; i4 < 7; i4++) {
                ql1 ql1Var = this.h1.get(i3);
                if (i3 > this.h1.size() - this.p1) {
                    return;
                }
                if (ql1Var.isCurrentMonth()) {
                    draw(canvas, ql1Var, i2, i4, i3);
                }
                i3++;
            }
            i2++;
            i = i3;
        }
    }

    private void onDrawWeek(Canvas canvas) {
        if (this.a.k0() <= 0) {
            return;
        }
        int iS = this.a.S();
        if (iS > 0) {
            iS--;
        }
        int width = (getWidth() - (this.a.h0() * 2)) / 7;
        for (int i = 0; i < 7; i++) {
            g(canvas, iS, this.a.h0() + (i * width), this.a.c0() + this.a.e0() + this.a.d0(), width, this.a.k0());
            iS++;
            if (iS >= 7) {
                iS = 0;
            }
        }
    }

    public final void a(int i, int i2) {
        this.n1 = i;
        this.o1 = i2;
        this.p1 = wl1.h(i, i2, this.a.S());
        wl1.l(this.n1, this.o1, this.a.S());
        this.h1 = wl1.w(this.n1, this.o1, this.a.j(), this.a.S());
        this.r1 = 6;
        addSchemesFromMap();
    }

    public final void b(int i, int i2) {
        Rect rect = new Rect();
        this.b.getTextBounds("1", 0, 1, rect);
        int iHeight = (rect.height() * 12) + getMonthViewTop();
        if (i2 < iHeight) {
            i2 = iHeight;
        }
        getLayoutParams().width = i;
        getLayoutParams().height = i2;
        this.i1 = (i2 - getMonthViewTop()) / 6;
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.k1 = ((this.i1 / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
        Paint.FontMetrics fontMetrics2 = this.Q.getFontMetrics();
        this.l1 = ((this.a.c0() / 2) - fontMetrics2.descent) + ((fontMetrics2.bottom - fontMetrics2.top) / 2.0f);
        Paint.FontMetrics fontMetrics3 = this.g1.getFontMetrics();
        this.m1 = ((this.a.k0() / 2) - fontMetrics3.descent) + ((fontMetrics3.bottom - fontMetrics3.top) / 2.0f);
        invalidate();
    }

    public abstract void c(Canvas canvas, int i, int i2, int i3, int i4, int i5, int i6);

    public abstract void d(Canvas canvas, ql1 ql1Var, int i, int i2);

    public abstract boolean e(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z);

    public abstract void f(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2);

    public abstract void g(Canvas canvas, int i, int i2, int i3, int i4, int i5);

    public void h() {
    }

    public final void i() {
        b bVar = this.a;
        if (bVar == null) {
            return;
        }
        this.b.setTextSize(bVar.b0());
        this.H.setTextSize(this.a.b0());
        this.c.setTextSize(this.a.b0());
        this.M.setTextSize(this.a.b0());
        this.L.setTextSize(this.a.b0());
        this.H.setColor(this.a.i0());
        this.b.setColor(this.a.a0());
        this.c.setColor(this.a.a0());
        this.M.setColor(this.a.Z());
        this.L.setColor(this.a.j0());
        this.Q.setTextSize(this.a.g0());
        this.Q.setColor(this.a.f0());
        this.g1.setColor(this.a.l0());
        this.g1.setTextSize(this.a.m0());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.j1 = (getWidth() - (this.a.h0() * 2)) / 7;
        h();
        onDrawMonth(canvas);
        onDrawWeek(canvas);
        onDrawMonthView(canvas);
    }

    public final void setup(b bVar) {
        this.a = bVar;
        i();
    }

    public YearView(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Paint();
        this.c = new Paint();
        this.d = new Paint();
        this.e = new Paint();
        this.f = new Paint();
        this.m = new Paint();
        this.C = new Paint();
        this.F = new Paint();
        this.H = new Paint();
        this.L = new Paint();
        this.M = new Paint();
        this.N = new Paint();
        this.Q = new Paint();
        this.g1 = new Paint();
        initPaint();
    }
}
