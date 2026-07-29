package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class uj1 extends Exception {
    public final String a;
    public final int b;
    public final String c;

    public uj1(String str, pj1 pj1Var) {
        this.a = str;
        if (pj1Var != null) {
            this.c = pj1Var.c();
            this.b = pj1Var.getLine();
        } else {
            this.c = "unknown";
            this.b = 0;
        }
    }

    public String reason() {
        return this.a + " (" + this.c + " at line " + this.b + wja.d;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + reason();
    }
}
