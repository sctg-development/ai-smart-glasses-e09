package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ksa implements bg1 {
    public final String a;
    public final ug1 b;
    public final v7f c;

    public ksa(String str, ug1 ug1Var, v7f v7fVar) {
        this.a = str;
        this.b = ug1Var;
        this.c = v7fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ksa ksaVar = (ksa) obj;
        if (this.a.equals(ksaVar.a) && this.b.equals(ksaVar.b)) {
            return this.c.equals(ksaVar.c);
        }
        return false;
    }

    public ug1 getBundledQuery() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public v7f getReadTime() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
