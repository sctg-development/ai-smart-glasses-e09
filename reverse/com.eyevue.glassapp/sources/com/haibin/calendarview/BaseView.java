package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import defpackage.l1b;
import defpackage.ql1;
import defpackage.wl1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseView extends View implements View.OnClickListener, View.OnLongClickListener {
    public static final int o1 = 14;
    public Paint C;
    public Paint F;
    public Paint H;
    public Paint L;
    public Paint M;
    public Paint N;
    public CalendarLayout Q;
    public b a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public Paint f;
    public List<ql1> g1;
    public int h1;
    public int i1;
    public float j1;
    public float k1;
    public float l1;
    public Paint m;
    public boolean m1;
    public int n1;

    public BaseView(Context context) {
        this(context, null);
    }

    private void initPaint(Context context) {
        this.b.setAntiAlias(true);
        Paint paint = this.b;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.b.setColor(-15658735);
        this.b.setFakeBoldText(true);
        this.b.setTextSize(wl1.c(context, 14.0f));
        this.c.setAntiAlias(true);
        this.c.setTextAlign(align);
        this.c.setColor(-1973791);
        this.c.setFakeBoldText(true);
        this.c.setTextSize(wl1.c(context, 14.0f));
        this.d.setAntiAlias(true);
        this.d.setTextAlign(align);
        this.e.setAntiAlias(true);
        this.e.setTextAlign(align);
        this.f.setAntiAlias(true);
        this.f.setTextAlign(align);
        this.m.setAntiAlias(true);
        this.m.setTextAlign(align);
        this.H.setAntiAlias(true);
        Paint paint2 = this.H;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.H.setTextAlign(align);
        this.H.setColor(-1223853);
        this.H.setFakeBoldText(true);
        this.H.setTextSize(wl1.c(context, 14.0f));
        this.L.setAntiAlias(true);
        this.L.setStyle(style);
        this.L.setTextAlign(align);
        this.L.setColor(-1223853);
        this.L.setFakeBoldText(true);
        this.L.setTextSize(wl1.c(context, 14.0f));
        this.C.setAntiAlias(true);
        this.C.setStyle(style);
        this.C.setStrokeWidth(2.0f);
        this.C.setColor(-1052689);
        this.M.setAntiAlias(true);
        this.M.setTextAlign(align);
        this.M.setColor(-65536);
        this.M.setFakeBoldText(true);
        this.M.setTextSize(wl1.c(context, 14.0f));
        this.N.setAntiAlias(true);
        this.N.setTextAlign(align);
        this.N.setColor(-65536);
        this.N.setFakeBoldText(true);
        this.N.setTextSize(wl1.c(context, 14.0f));
        this.F.setAntiAlias(true);
        this.F.setStyle(style);
        this.F.setStrokeWidth(2.0f);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    public final void a() {
        Map<String, ql1> map = this.a.m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (ql1 ql1Var : this.g1) {
            if (this.a.m0.containsKey(ql1Var.toString())) {
                ql1 ql1Var2 = this.a.m0.get(ql1Var.toString());
                if (ql1Var2 != null) {
                    ql1Var.setScheme(TextUtils.isEmpty(ql1Var2.getScheme()) ? this.a.F() : ql1Var2.getScheme());
                    ql1Var.setSchemeColor(ql1Var2.getSchemeColor());
                    ql1Var.setSchemes(ql1Var2.getSchemes());
                }
            } else {
                ql1Var.setScheme("");
                ql1Var.setSchemeColor(0);
                ql1Var.setSchemes(null);
            }
        }
    }

    public void b() {
    }

    public final boolean c(ql1 ql1Var) {
        b bVar = this.a;
        return bVar != null && wl1.z(ql1Var, bVar);
    }

    public boolean d(ql1 ql1Var) {
        List<ql1> list = this.g1;
        return list != null && list.indexOf(ql1Var) == this.n1;
    }

    public final boolean e(ql1 ql1Var) {
        CalendarView.h hVar = this.a.n0;
        return hVar != null && hVar.onCalendarIntercept(ql1Var);
    }

    public abstract void f();

    public void g() {
    }

    public final void h() {
        for (ql1 ql1Var : this.g1) {
            ql1Var.setScheme("");
            ql1Var.setSchemeColor(0);
            ql1Var.setSchemes(null);
        }
    }

    public final void i() {
        Map<String, ql1> map = this.a.m0;
        if (map == null || map.size() == 0) {
            h();
            invalidate();
        } else {
            a();
            invalidate();
        }
    }

    public abstract void j();

    public void k() {
        this.h1 = this.a.f();
        Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
        this.j1 = ((this.h1 / 2) - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f);
    }

    public final void l() {
        b bVar = this.a;
        if (bVar == null) {
            return;
        }
        this.M.setColor(bVar.i());
        this.N.setColor(this.a.h());
        this.b.setColor(this.a.l());
        this.c.setColor(this.a.D());
        this.d.setColor(this.a.k());
        this.e.setColor(this.a.K());
        this.L.setColor(this.a.L());
        this.f.setColor(this.a.C());
        this.m.setColor(this.a.E());
        this.C.setColor(this.a.H());
        this.H.setColor(this.a.G());
        this.b.setTextSize(this.a.m());
        this.c.setTextSize(this.a.m());
        this.M.setTextSize(this.a.m());
        this.H.setTextSize(this.a.m());
        this.L.setTextSize(this.a.m());
        this.d.setTextSize(this.a.o());
        this.e.setTextSize(this.a.o());
        this.N.setTextSize(this.a.o());
        this.f.setTextSize(this.a.o());
        this.m.setTextSize(this.a.o());
        this.F.setStyle(Paint.Style.FILL);
        this.F.setColor(this.a.M());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.k1 = motionEvent.getX();
            this.l1 = motionEvent.getY();
            this.m1 = true;
        } else if (action == 1) {
            this.k1 = motionEvent.getX();
            this.l1 = motionEvent.getY();
        } else if (action == 2 && this.m1) {
            this.m1 = Math.abs(motionEvent.getY() - this.l1) <= 50.0f;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setup(b bVar) {
        this.a = bVar;
        l();
        k();
        b();
    }

    public BaseView(Context context, @l1b AttributeSet attributeSet) {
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
        this.m1 = true;
        this.n1 = -1;
        initPaint(context);
    }
}
