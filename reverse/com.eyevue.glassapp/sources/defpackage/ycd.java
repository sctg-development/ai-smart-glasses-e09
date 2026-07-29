package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class ycd implements nw2 {
    public final String a;
    public final jx<PointF, PointF> b;
    public final jx<PointF, PointF> c;
    public final uw d;
    public final boolean e;

    public ycd(String str, jx<PointF, PointF> jxVar, jx<PointF, PointF> jxVar2, uw uwVar, boolean z) {
        this.a = str;
        this.b = jxVar;
        this.c = jxVar2;
        this.d = uwVar;
        this.e = z;
    }

    public uw getCornerRadius() {
        return this.d;
    }

    public String getName() {
        return this.a;
    }

    public jx<PointF, PointF> getPosition() {
        return this.b;
    }

    public jx<PointF, PointF> getSize() {
        return this.c;
    }

    public boolean isHidden() {
        return this.e;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new xcd(xa9Var, rp0Var, this);
    }

    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
