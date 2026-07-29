package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class hx implements qga, nw2 {

    @l1b
    public final yw a;

    @l1b
    public final jx<PointF, PointF> b;

    @l1b
    public final bx c;

    @l1b
    public final uw d;

    @l1b
    public final ww e;

    @l1b
    public final uw f;

    @l1b
    public final uw g;

    @l1b
    public final uw h;

    @l1b
    public final uw i;

    public hx() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public fng createAnimation() {
        return new fng(this);
    }

    @l1b
    public yw getAnchorPoint() {
        return this.a;
    }

    @l1b
    public uw getEndOpacity() {
        return this.i;
    }

    @l1b
    public ww getOpacity() {
        return this.e;
    }

    @l1b
    public jx<PointF, PointF> getPosition() {
        return this.b;
    }

    @l1b
    public uw getRotation() {
        return this.d;
    }

    @l1b
    public bx getScale() {
        return this.c;
    }

    @l1b
    public uw getSkew() {
        return this.f;
    }

    @l1b
    public uw getSkewAngle() {
        return this.g;
    }

    @l1b
    public uw getStartOpacity() {
        return this.h;
    }

    @Override // defpackage.nw2
    @l1b
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return null;
    }

    public hx(@l1b yw ywVar, @l1b jx<PointF, PointF> jxVar, @l1b bx bxVar, @l1b uw uwVar, @l1b ww wwVar, @l1b uw uwVar2, @l1b uw uwVar3, @l1b uw uwVar4, @l1b uw uwVar5) {
        this.a = ywVar;
        this.b = jxVar;
        this.c = bxVar;
        this.d = uwVar;
        this.e = wwVar;
        this.h = uwVar2;
        this.i = uwVar3;
        this.f = uwVar4;
        this.g = uwVar5;
    }
}
