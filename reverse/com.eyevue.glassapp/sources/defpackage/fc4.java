package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class fc4 {
    public final a a;
    public final sa4 b;

    public enum a {
        REMOVED,
        ADDED,
        MODIFIED,
        METADATA
    }

    private fc4(a aVar, sa4 sa4Var) {
        this.a = aVar;
        this.b = sa4Var;
    }

    public static fc4 create(a aVar, sa4 sa4Var) {
        return new fc4(aVar, sa4Var);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof fc4)) {
            return false;
        }
        fc4 fc4Var = (fc4) obj;
        return this.a.equals(fc4Var.a) && this.b.equals(fc4Var.b);
    }

    public sa4 getDocument() {
        return this.b;
    }

    public a getType() {
        return this.a;
    }

    public int hashCode() {
        return ((((1891 + this.a.hashCode()) * 31) + this.b.getKey().hashCode()) * 31) + this.b.getData().hashCode();
    }

    public String toString() {
        return "DocumentViewChange(" + this.b + "," + this.a + wja.d;
    }
}
