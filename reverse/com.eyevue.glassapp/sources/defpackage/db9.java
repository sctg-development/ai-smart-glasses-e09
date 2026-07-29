package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public class db9 extends eb9<PointF> {
    public final PointF g;

    public db9(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
        this.g = new PointF();
    }

    @Override // defpackage.eb9
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(PointF pointF, PointF pointF2, float f) {
        this.g.set(pfa.lerp(pointF.x, pointF2.x, f), pfa.lerp(pointF.y, pointF2.y, f));
        return this.g;
    }

    @Override // defpackage.eb9, defpackage.sb9
    public /* bridge */ /* synthetic */ Object getValue(za9 za9Var) {
        return super.getValue(za9Var);
    }

    public db9(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, interpolator);
        this.g = new PointF();
    }
}
