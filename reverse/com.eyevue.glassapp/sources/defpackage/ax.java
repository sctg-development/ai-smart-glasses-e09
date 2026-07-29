package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ax extends ho0<PointF, PointF> {
    public ax(List<pf8<PointF>> list) {
        super((List) list);
    }

    @Override // defpackage.jx
    public pp0<PointF, PointF> createAnimation() {
        return new ujc(this.a);
    }

    @Override // defpackage.ho0, defpackage.jx
    public /* bridge */ /* synthetic */ List getKeyframes() {
        return super.getKeyframes();
    }

    @Override // defpackage.ho0, defpackage.jx
    public /* bridge */ /* synthetic */ boolean isStatic() {
        return super.isStatic();
    }

    @Override // defpackage.ho0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
