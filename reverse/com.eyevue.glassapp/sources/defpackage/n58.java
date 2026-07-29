package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class n58 implements ozf, g04 {
    public final j04 a;

    public n58(j04 j04Var) {
        this.a = j04Var;
    }

    @Override // defpackage.ozf
    public int countTestCases() {
        return 1;
    }

    @Override // defpackage.g04
    public j04 getDescription() {
        return this.a;
    }

    @Override // defpackage.ozf
    public void run(d0g d0gVar) {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public String toString() {
        return getDescription().toString();
    }
}
