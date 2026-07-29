package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class nm extends e77 {
    public float n0;

    public nm(yef yefVar) {
        super(yefVar, yef.e.ALIGN_VERTICALLY);
        this.n0 = 0.5f;
    }

    @Override // defpackage.e77, defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
        Iterator<Object> it = this.l0.iterator();
        while (it.hasNext()) {
            gu2 gu2VarConstraints = this.j0.constraints(it.next());
            gu2VarConstraints.clearVertical();
            Object obj = this.S;
            if (obj != null) {
                gu2VarConstraints.topToTop(obj);
            } else {
                Object obj2 = this.T;
                if (obj2 != null) {
                    gu2VarConstraints.topToBottom(obj2);
                } else {
                    gu2VarConstraints.topToTop(yef.j);
                }
            }
            Object obj3 = this.U;
            if (obj3 != null) {
                gu2VarConstraints.bottomToTop(obj3);
            } else {
                Object obj4 = this.V;
                if (obj4 != null) {
                    gu2VarConstraints.bottomToBottom(obj4);
                } else {
                    gu2VarConstraints.bottomToBottom(yef.j);
                }
            }
            float f = this.n0;
            if (f != 0.5f) {
                gu2VarConstraints.verticalBias(f);
            }
        }
    }
}
