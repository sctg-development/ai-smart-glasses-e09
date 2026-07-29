package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class vs8 {
    public final a a;
    public final fb4 b;

    public enum a {
        ADDED,
        REMOVED
    }

    public vs8(a aVar, fb4 fb4Var) {
        this.a = aVar;
        this.b = fb4Var;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof vs8)) {
            return false;
        }
        vs8 vs8Var = (vs8) obj;
        return this.a.equals(vs8Var.getType()) && this.b.equals(vs8Var.getKey());
    }

    public fb4 getKey() {
        return this.b;
    }

    public a getType() {
        return this.a;
    }

    public int hashCode() {
        return ((2077 + this.a.hashCode()) * 31) + this.b.hashCode();
    }
}
