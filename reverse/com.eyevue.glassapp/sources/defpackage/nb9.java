package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes3.dex */
public class nb9 extends sb9<PointF> {
    public final PointF d;

    public nb9() {
        this.d = new PointF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PointF getOffset(za9<PointF> za9Var) {
        T t = this.c;
        if (t != 0) {
            return (PointF) t;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.sb9
    public final PointF getValue(za9<PointF> za9Var) {
        this.d.set(pfa.lerp(za9Var.getStartValue().x, za9Var.getEndValue().x, za9Var.getInterpolatedKeyframeProgress()), pfa.lerp(za9Var.getStartValue().y, za9Var.getEndValue().y, za9Var.getInterpolatedKeyframeProgress()));
        PointF offset = getOffset(za9Var);
        this.d.offset(offset.x, offset.y);
        return this.d;
    }

    public nb9(@kya PointF pointF) {
        super(pointF);
        this.d = new PointF();
    }
}
