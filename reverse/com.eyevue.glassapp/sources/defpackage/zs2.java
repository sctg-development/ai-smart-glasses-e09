package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
public final class zs2 {
    public final ys2 a;
    public final fhf b;

    private zs2(ys2 ys2Var, fhf fhfVar) {
        this.a = (ys2) bqc.checkNotNull(ys2Var, "state is null");
        this.b = (fhf) bqc.checkNotNull(fhfVar, "status is null");
    }

    public static zs2 forNonError(ys2 ys2Var) {
        bqc.checkArgument(ys2Var != ys2.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new zs2(ys2Var, fhf.e);
    }

    public static zs2 forTransientFailure(fhf fhfVar) {
        bqc.checkArgument(!fhfVar.isOk(), "The error status must not be OK");
        return new zs2(ys2.TRANSIENT_FAILURE, fhfVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof zs2)) {
            return false;
        }
        zs2 zs2Var = (zs2) obj;
        return this.a.equals(zs2Var.a) && this.b.equals(zs2Var.b);
    }

    public ys2 getState() {
        return this.a;
    }

    public fhf getStatus() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public String toString() {
        if (this.b.isOk()) {
            return this.a.toString();
        }
        return this.a + wja.c + this.b + wja.d;
    }
}
