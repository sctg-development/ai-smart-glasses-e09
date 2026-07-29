package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class dh5 {
    public final yg5 a;
    public final gng b;

    public dh5(yg5 yg5Var, gng gngVar) {
        this.a = yg5Var;
        this.b = gngVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dh5.class != obj.getClass()) {
            return false;
        }
        dh5 dh5Var = (dh5) obj;
        if (this.a.equals(dh5Var.a)) {
            return this.b.equals(dh5Var.b);
        }
        return false;
    }

    public yg5 getFieldPath() {
        return this.a;
    }

    public gng getOperation() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }
}
