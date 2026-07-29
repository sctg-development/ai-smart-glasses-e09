package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class b17 extends nrh {
    public b17(iu2 iu2Var) {
        super(iu2Var);
        iu2Var.e.d();
        iu2Var.f.d();
        this.f = ((a17) iu2Var).getOrientation();
    }

    private void addDependency(pz3 pz3Var) {
        this.h.k.add(pz3Var);
        pz3Var.l.add(this.h);
    }

    @Override // defpackage.nrh
    public void applyToWidget() {
        if (((a17) this.b).getOrientation() == 1) {
            this.b.setX(this.h.g);
        } else {
            this.b.setY(this.h.g);
        }
    }

    @Override // defpackage.nrh
    public void c() {
        a17 a17Var = (a17) this.b;
        int relativeBegin = a17Var.getRelativeBegin();
        int relativeEnd = a17Var.getRelativeEnd();
        a17Var.getRelativePercent();
        if (a17Var.getOrientation() == 1) {
            if (relativeBegin != -1) {
                this.h.l.add(this.b.c0.e.h);
                this.b.c0.e.h.k.add(this.h);
                this.h.f = relativeBegin;
            } else if (relativeEnd != -1) {
                this.h.l.add(this.b.c0.e.i);
                this.b.c0.e.i.k.add(this.h);
                this.h.f = -relativeEnd;
            } else {
                pz3 pz3Var = this.h;
                pz3Var.b = true;
                pz3Var.l.add(this.b.c0.e.i);
                this.b.c0.e.i.k.add(this.h);
            }
            addDependency(this.b.e.h);
            addDependency(this.b.e.i);
            return;
        }
        if (relativeBegin != -1) {
            this.h.l.add(this.b.c0.f.h);
            this.b.c0.f.h.k.add(this.h);
            this.h.f = relativeBegin;
        } else if (relativeEnd != -1) {
            this.h.l.add(this.b.c0.f.i);
            this.b.c0.f.i.k.add(this.h);
            this.h.f = -relativeEnd;
        } else {
            pz3 pz3Var2 = this.h;
            pz3Var2.b = true;
            pz3Var2.l.add(this.b.c0.f.i);
            this.b.c0.f.i.k.add(this.h);
        }
        addDependency(this.b.f.h);
        addDependency(this.b.f.i);
    }

    @Override // defpackage.nrh
    public void d() {
        this.h.clear();
    }

    @Override // defpackage.nrh
    public void h() {
        this.h.j = false;
        this.i.j = false;
    }

    @Override // defpackage.nrh
    public boolean i() {
        return false;
    }

    @Override // defpackage.nrh, defpackage.jz3
    public void update(jz3 jz3Var) {
        pz3 pz3Var = this.h;
        if (pz3Var.c && !pz3Var.j) {
            this.h.resolve((int) ((pz3Var.l.get(0).g * ((a17) this.b).getRelativePercent()) + 0.5f));
        }
    }
}
