package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class v87 extends rr1 {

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

    public v87(yef yefVar) {
        super(yefVar, yef.e.HORIZONTAL_CHAIN);
    }

    @Override // defpackage.e77, defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
        Iterator<Object> it = this.l0.iterator();
        while (it.hasNext()) {
            this.j0.constraints(it.next()).clearHorizontal();
        }
        Iterator<Object> it2 = this.l0.iterator();
        gu2 gu2Var = null;
        gu2 gu2Var2 = null;
        while (it2.hasNext()) {
            gu2 gu2VarConstraints = this.j0.constraints(it2.next());
            if (gu2Var2 == null) {
                Object obj = this.O;
                if (obj != null) {
                    gu2VarConstraints.startToStart(obj).margin(this.m).marginGone(this.s);
                } else {
                    Object obj2 = this.P;
                    if (obj2 != null) {
                        gu2VarConstraints.startToEnd(obj2).margin(this.m).marginGone(this.s);
                    } else {
                        Object obj3 = this.K;
                        if (obj3 != null) {
                            gu2VarConstraints.startToStart(obj3).margin(this.k).marginGone(this.q);
                        } else {
                            Object obj4 = this.L;
                            if (obj4 != null) {
                                gu2VarConstraints.startToEnd(obj4).margin(this.k).marginGone(this.q);
                            } else {
                                gu2VarConstraints.startToStart(yef.j);
                            }
                        }
                    }
                }
                gu2Var2 = gu2VarConstraints;
            }
            if (gu2Var != null) {
                gu2Var.endToStart(gu2VarConstraints.getKey());
                gu2VarConstraints.startToEnd(gu2Var.getKey());
            }
            gu2Var = gu2VarConstraints;
        }
        if (gu2Var != null) {
            Object obj5 = this.Q;
            if (obj5 != null) {
                gu2Var.endToStart(obj5).margin(this.n).marginGone(this.t);
            } else {
                Object obj6 = this.R;
                if (obj6 != null) {
                    gu2Var.endToEnd(obj6).margin(this.n).marginGone(this.t);
                } else {
                    Object obj7 = this.M;
                    if (obj7 != null) {
                        gu2Var.endToStart(obj7).margin(this.l).marginGone(this.r);
                    } else {
                        Object obj8 = this.N;
                        if (obj8 != null) {
                            gu2Var.endToEnd(obj8).margin(this.l).marginGone(this.r);
                        } else {
                            gu2Var.endToEnd(yef.j);
                        }
                    }
                }
            }
        }
        if (gu2Var2 == null) {
            return;
        }
        float f = this.n0;
        if (f != 0.5f) {
            gu2Var2.horizontalBias(f);
        }
        int i = a.a[this.o0.ordinal()];
        if (i == 1) {
            gu2Var2.setHorizontalChainStyle(0);
        } else if (i == 2) {
            gu2Var2.setHorizontalChainStyle(1);
        } else {
            if (i != 3) {
                return;
            }
            gu2Var2.setHorizontalChainStyle(2);
        }
    }
}
