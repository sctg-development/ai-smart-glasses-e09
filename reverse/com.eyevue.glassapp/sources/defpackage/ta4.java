package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ta4 extends j0 {
    public final ra4 a = new ra4();

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canContain(f41 f41Var) {
        return true;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean isContainer() {
        return true;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        return h41.atIndex(c1cVar.getIndex());
    }

    @Override // defpackage.q41
    public ra4 getBlock() {
        return this.a;
    }
}
