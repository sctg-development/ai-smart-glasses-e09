package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class wjd extends uzf {
    public int b;

    public wjd(ozf ozfVar, int i) {
        super(ozfVar);
        if (i < 0) {
            throw new IllegalArgumentException("Repetition count must be >= 0");
        }
        this.b = i;
    }

    @Override // defpackage.uzf, defpackage.ozf
    public int countTestCases() {
        return super.countTestCases() * this.b;
    }

    @Override // defpackage.uzf, defpackage.ozf
    public void run(d0g d0gVar) {
        for (int i = 0; i < this.b && !d0gVar.shouldStop(); i++) {
            super.run(d0gVar);
        }
    }

    @Override // defpackage.uzf
    public String toString() {
        return super.toString() + "(repeated)";
    }
}
