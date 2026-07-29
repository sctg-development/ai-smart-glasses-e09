package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class wpe extends pp0<qpe, Path> {
    public final qpe i;
    public final Path j;
    public List<ype> k;

    public wpe(List<pf8<qpe>> list) {
        super(list);
        this.i = new qpe();
        this.j = new Path();
    }

    public void setShapeModifiers(@l1b List<ype> list) {
        this.k = list;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pp0
    public Path getValue(pf8<qpe> pf8Var, float f) {
        this.i.interpolateBetween(pf8Var.b, pf8Var.c, f);
        qpe qpeVarModifyShape = this.i;
        List<ype> list = this.k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                qpeVarModifyShape = this.k.get(size).modifyShape(qpeVarModifyShape);
            }
        }
        pfa.getPathFromData(qpeVarModifyShape, this.j);
        return this.j;
    }
}
