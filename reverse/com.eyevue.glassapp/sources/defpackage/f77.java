package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f77 extends nrh {
    public f77(iu2 iu2Var) {
        super(iu2Var);
    }

    private void addDependency(pz3 pz3Var) {
        this.h.k.add(pz3Var);
        pz3Var.l.add(this.h);
    }

    @Override // defpackage.nrh
    public void applyToWidget() {
        iu2 iu2Var = this.b;
        if (iu2Var instanceof ao0) {
            int barrierType = ((ao0) iu2Var).getBarrierType();
            if (barrierType == 0 || barrierType == 1) {
                this.b.setX(this.h.g);
            } else {
                this.b.setY(this.h.g);
            }
        }
    }

    @Override // defpackage.nrh
    public void c() {
        iu2 iu2Var = this.b;
        if (iu2Var instanceof ao0) {
            this.h.b = true;
            ao0 ao0Var = (ao0) iu2Var;
            int barrierType = ao0Var.getBarrierType();
            boolean allowsGoneWidget = ao0Var.getAllowsGoneWidget();
            int i = 0;
            if (barrierType == 0) {
                this.h.e = pz3.a.LEFT;
                while (i < ao0Var.B1) {
                    iu2 iu2Var2 = ao0Var.A1[i];
                    if (allowsGoneWidget || iu2Var2.getVisibility() != 8) {
                        pz3 pz3Var = iu2Var2.e.h;
                        pz3Var.k.add(this.h);
                        this.h.l.add(pz3Var);
                    }
                    i++;
                }
                addDependency(this.b.e.h);
                addDependency(this.b.e.i);
                return;
            }
            if (barrierType == 1) {
                this.h.e = pz3.a.RIGHT;
                while (i < ao0Var.B1) {
                    iu2 iu2Var3 = ao0Var.A1[i];
                    if (allowsGoneWidget || iu2Var3.getVisibility() != 8) {
                        pz3 pz3Var2 = iu2Var3.e.i;
                        pz3Var2.k.add(this.h);
                        this.h.l.add(pz3Var2);
                    }
                    i++;
                }
                addDependency(this.b.e.h);
                addDependency(this.b.e.i);
                return;
            }
            if (barrierType == 2) {
                this.h.e = pz3.a.TOP;
                while (i < ao0Var.B1) {
                    iu2 iu2Var4 = ao0Var.A1[i];
                    if (allowsGoneWidget || iu2Var4.getVisibility() != 8) {
                        pz3 pz3Var3 = iu2Var4.f.h;
                        pz3Var3.k.add(this.h);
                        this.h.l.add(pz3Var3);
                    }
                    i++;
                }
                addDependency(this.b.f.h);
                addDependency(this.b.f.i);
                return;
            }
            if (barrierType != 3) {
                return;
            }
            this.h.e = pz3.a.BOTTOM;
            while (i < ao0Var.B1) {
                iu2 iu2Var5 = ao0Var.A1[i];
                if (allowsGoneWidget || iu2Var5.getVisibility() != 8) {
                    pz3 pz3Var4 = iu2Var5.f.i;
                    pz3Var4.k.add(this.h);
                    this.h.l.add(pz3Var4);
                }
                i++;
            }
            addDependency(this.b.f.h);
            addDependency(this.b.f.i);
        }
    }

    @Override // defpackage.nrh
    public void d() {
        this.c = null;
        this.h.clear();
    }

    @Override // defpackage.nrh
    public void h() {
        this.h.j = false;
    }

    @Override // defpackage.nrh
    public boolean i() {
        return false;
    }

    @Override // defpackage.nrh, defpackage.jz3
    public void update(jz3 jz3Var) {
        ao0 ao0Var = (ao0) this.b;
        int barrierType = ao0Var.getBarrierType();
        Iterator<pz3> it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = it.next().g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (barrierType == 0 || barrierType == 2) {
            this.h.resolve(i2 + ao0Var.getMargin());
        } else {
            this.h.resolve(i + ao0Var.getMargin());
        }
    }
}
