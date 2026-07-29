package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ug1 implements bg1 {
    public final lxf a;
    public final d3d.a b;

    public ug1(lxf lxfVar, d3d.a aVar) {
        this.a = lxfVar;
        this.b = aVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ug1 ug1Var = (ug1) obj;
        return this.a.equals(ug1Var.a) && this.b == ug1Var.b;
    }

    public d3d.a getLimitType() {
        return this.b;
    }

    public lxf getTarget() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }
}
