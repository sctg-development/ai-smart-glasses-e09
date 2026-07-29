package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class uzf extends l80 implements ozf {
    public ozf a;

    public uzf(ozf ozfVar) {
        this.a = ozfVar;
    }

    public void basicRun(d0g d0gVar) {
        this.a.run(d0gVar);
    }

    @Override // defpackage.ozf
    public int countTestCases() {
        return this.a.countTestCases();
    }

    public ozf getTest() {
        return this.a;
    }

    public void run(d0g d0gVar) {
        basicRun(d0gVar);
    }

    public String toString() {
        return this.a.toString();
    }
}
