package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dx implements jx<PointF, PointF> {
    public final uw a;
    public final uw b;

    public dx(uw uwVar, uw uwVar2) {
        this.a = uwVar;
        this.b = uwVar2;
    }

    @Override // defpackage.jx
    public pp0<PointF, PointF> createAnimation() {
        return new bcf(this.a.createAnimation(), this.b.createAnimation());
    }

    @Override // defpackage.jx
    public List<pf8<PointF>> getKeyframes() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.jx
    public boolean isStatic() {
        return this.a.isStatic() && this.b.isStatic();
    }
}
