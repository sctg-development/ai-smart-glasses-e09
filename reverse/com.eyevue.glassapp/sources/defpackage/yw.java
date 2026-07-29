package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class yw implements jx<PointF, PointF> {
    public final List<pf8<PointF>> a;

    public yw(List<pf8<PointF>> list) {
        this.a = list;
    }

    @Override // defpackage.jx
    public pp0<PointF, PointF> createAnimation() {
        return this.a.get(0).isStatic() ? new ujc(this.a) : new l2c(this.a);
    }

    @Override // defpackage.jx
    public List<pf8<PointF>> getKeyframes() {
        return this.a;
    }

    @Override // defpackage.jx
    public boolean isStatic() {
        return this.a.size() == 1 && this.a.get(0).isStatic();
    }
}
