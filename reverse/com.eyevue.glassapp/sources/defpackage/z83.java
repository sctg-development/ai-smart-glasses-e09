package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class z83 {
    public String a;
    public String b;

    public void a(@kya String str, @kya String str2) {
        this.a = str;
        this.b = str2;
    }

    @kya
    public String key() {
        return this.a;
    }

    @kya
    public z83 mutate() {
        z83 z83Var = new z83();
        z83Var.a(this.a, this.b);
        return z83Var;
    }

    public String toString() {
        return "CssProperty{key='" + this.a + "', value='" + this.b + "'}";
    }

    @kya
    public String value() {
        return this.b;
    }
}
