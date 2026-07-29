package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class mm extends e77 {
    public float n0;

    public mm(yef yefVar) {
        super(yefVar, yef.e.ALIGN_VERTICALLY);
        this.n0 = 0.5f;
    }

    @Override // defpackage.e77, defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
        Iterator<Object> it = this.l0.iterator();
        while (it.hasNext()) {
            gu2 gu2VarConstraints = this.j0.constraints(it.next());
            gu2VarConstraints.clearHorizontal();
            Object obj = this.O;
            if (obj != null) {
                gu2VarConstraints.startToStart(obj);
            } else {
                Object obj2 = this.P;
                if (obj2 != null) {
                    gu2VarConstraints.startToEnd(obj2);
                } else {
                    gu2VarConstraints.startToStart(yef.j);
                }
            }
            Object obj3 = this.Q;
            if (obj3 != null) {
                gu2VarConstraints.endToStart(obj3);
            } else {
                Object obj4 = this.R;
                if (obj4 != null) {
                    gu2VarConstraints.endToEnd(obj4);
                } else {
                    gu2VarConstraints.endToEnd(yef.j);
                }
            }
            float f = this.n0;
            if (f != 0.5f) {
                gu2VarConstraints.horizontalBias(f);
            }
        }
    }
}
