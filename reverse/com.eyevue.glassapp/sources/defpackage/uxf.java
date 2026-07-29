package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class uxf {
    public final ui1 a;
    public final boolean b;
    public final cm7<fb4> c;
    public final cm7<fb4> d;
    public final cm7<fb4> e;

    public uxf(ui1 ui1Var, boolean z, cm7<fb4> cm7Var, cm7<fb4> cm7Var2, cm7<fb4> cm7Var3) {
        this.a = ui1Var;
        this.b = z;
        this.c = cm7Var;
        this.d = cm7Var2;
        this.e = cm7Var3;
    }

    public static uxf createSynthesizedTargetChangeForCurrentChange(boolean z, ui1 ui1Var) {
        return new uxf(ui1Var, z, fb4.emptyKeySet(), fb4.emptyKeySet(), fb4.emptyKeySet());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uxf.class != obj.getClass()) {
            return false;
        }
        uxf uxfVar = (uxf) obj;
        if (this.b == uxfVar.b && this.a.equals(uxfVar.a) && this.c.equals(uxfVar.c) && this.d.equals(uxfVar.d)) {
            return this.e.equals(uxfVar.e);
        }
        return false;
    }

    public cm7<fb4> getAddedDocuments() {
        return this.c;
    }

    public cm7<fb4> getModifiedDocuments() {
        return this.d;
    }

    public cm7<fb4> getRemovedDocuments() {
        return this.e;
    }

    public ui1 getResumeToken() {
        return this.a;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public boolean isCurrent() {
        return this.b;
    }
}
