package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class c64 extends pz3 {
    public int m;

    public c64(nrh nrhVar) {
        super(nrhVar);
        if (nrhVar instanceof a97) {
            this.e = pz3.a.HORIZONTAL_DIMENSION;
        } else {
            this.e = pz3.a.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.pz3
    public void resolve(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (jz3 jz3Var : this.k) {
            jz3Var.update(jz3Var);
        }
    }
}
