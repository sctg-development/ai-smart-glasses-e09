package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class yg6 extends yra {
    public final yra a;

    public yg6(yra yraVar) {
        bqc.checkNotNull(yraVar, "delegate can not be null");
        this.a = yraVar;
    }

    @Override // defpackage.yra
    public String getServiceAuthority() {
        return this.a.getServiceAuthority();
    }

    @Override // defpackage.yra
    public void refresh() {
        this.a.refresh();
    }

    @Override // defpackage.yra
    public void shutdown() {
        this.a.shutdown();
    }

    @Override // defpackage.yra
    @Deprecated
    public void start(yra.f fVar) {
        this.a.start(fVar);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", this.a).toString();
    }

    @Override // defpackage.yra
    public void start(yra.e eVar) {
        this.a.start(eVar);
    }
}
