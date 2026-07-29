package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class rqb {
    public final a a;
    public final yg5 b;

    public enum a {
        ASCENDING(1),
        DESCENDING(-1);

        public final int a;

        a(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    private rqb(a aVar, yg5 yg5Var) {
        this.a = aVar;
        this.b = yg5Var;
    }

    public static rqb getInstance(a aVar, yg5 yg5Var) {
        return new rqb(aVar, yg5Var);
    }

    public int a(sa4 sa4Var, sa4 sa4Var2) {
        int iA;
        int iCompare;
        if (this.b.equals(yg5.b)) {
            iA = this.a.a();
            iCompare = sa4Var.getKey().compareTo(sa4Var2.getKey());
        } else {
            fah field = sa4Var.getField(this.b);
            fah field2 = sa4Var2.getField(this.b);
            n80.hardAssert((field == null || field2 == null) ? false : true, "Trying to compare documents on fields that don't exist.", new Object[0]);
            iA = this.a.a();
            iCompare = wah.compare(field, field2);
        }
        return iA * iCompare;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof rqb)) {
            return false;
        }
        rqb rqbVar = (rqb) obj;
        return this.a == rqbVar.a && this.b.equals(rqbVar.b);
    }

    public a getDirection() {
        return this.a;
    }

    public yg5 getField() {
        return this.b;
    }

    public int hashCode() {
        return ((899 + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a == a.ASCENDING ? "" : "-");
        sb.append(this.b.canonicalString());
        return sb.toString();
    }
}
