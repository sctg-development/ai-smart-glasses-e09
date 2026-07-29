package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class ux1 implements nw2 {
    public final String a;
    public final jx<PointF, PointF> b;
    public final ax c;
    public final boolean d;
    public final boolean e;

    public ux1(String str, jx<PointF, PointF> jxVar, ax axVar, boolean z, boolean z2) {
        this.a = str;
        this.b = jxVar;
        this.c = axVar;
        this.d = z;
        this.e = z2;
    }

    public String getName() {
        return this.a;
    }

    public jx<PointF, PointF> getPosition() {
        return this.b;
    }

    public ax getSize() {
        return this.c;
    }

    public boolean isHidden() {
        return this.e;
    }

    public boolean isReversed() {
        return this.d;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new dq4(xa9Var, rp0Var, this);
    }
}
