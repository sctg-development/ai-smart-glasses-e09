package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class fw8 {
    public static final String c = "   ";
    public static final String d = "";
    public final fw8 a;
    public final String b;

    public fw8(fw8 fw8Var) {
        this.a = fw8Var;
        if (fw8Var == null) {
            this.b = "";
            return;
        }
        this.b = fw8Var.b + c;
    }

    public String getIndent() {
        return this.b;
    }

    public fw8 getParent() {
        return this.a;
    }
}
