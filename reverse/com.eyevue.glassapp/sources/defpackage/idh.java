package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class idh extends rr1 {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yef.b.values().length];
            a = iArr;
            try {
                iArr[yef.b.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yef.b.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[yef.b.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public idh(yef yefVar) {
        super(yefVar, yef.e.VERTICAL_CHAIN);
    }

    @Override // defpackage.e77, defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
        Iterator<Object> it = this.l0.iterator();
        while (it.hasNext()) {
            this.j0.constraints(it.next()).clearVertical();
        }
        Iterator<Object> it2 = this.l0.iterator();
        gu2 gu2Var = null;
        gu2 gu2Var2 = null;
        while (it2.hasNext()) {
            gu2 gu2VarConstraints = this.j0.constraints(it2.next());
            if (gu2Var2 == null) {
                Object obj = this.S;
                if (obj != null) {
                    gu2VarConstraints.topToTop(obj).margin(this.o).marginGone(this.u);
                } else {
                    Object obj2 = this.T;
                    if (obj2 != null) {
                        gu2VarConstraints.topToBottom(obj2).margin(this.o).marginGone(this.u);
                    } else {
                        gu2VarConstraints.topToTop(yef.j);
                    }
                }
                gu2Var2 = gu2VarConstraints;
            }
            if (gu2Var != null) {
                gu2Var.bottomToTop(gu2VarConstraints.getKey());
                gu2VarConstraints.topToBottom(gu2Var.getKey());
            }
            gu2Var = gu2VarConstraints;
        }
        if (gu2Var != null) {
            Object obj3 = this.U;
            if (obj3 != null) {
                gu2Var.bottomToTop(obj3).margin(this.p).marginGone(this.v);
            } else {
                Object obj4 = this.V;
                if (obj4 != null) {
                    gu2Var.bottomToBottom(obj4).margin(this.p).marginGone(this.v);
                } else {
                    gu2Var.bottomToBottom(yef.j);
                }
            }
        }
        if (gu2Var2 == null) {
            return;
        }
        float f = this.n0;
        if (f != 0.5f) {
            gu2Var2.verticalBias(f);
        }
        int i = a.a[this.o0.ordinal()];
        if (i == 1) {
            gu2Var2.setVerticalChainStyle(0);
        } else if (i == 2) {
            gu2Var2.setVerticalChainStyle(1);
        } else {
            if (i != 3) {
                return;
            }
            gu2Var2.setVerticalChainStyle(2);
        }
    }
}
