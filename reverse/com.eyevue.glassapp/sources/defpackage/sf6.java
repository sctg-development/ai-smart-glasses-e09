package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public abstract class sf6 implements sr2 {
    public abstract sr2 a();

    @Override // defpackage.sr2
    public cc0 getAttributes() {
        return a().getAttributes();
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return a().getLogId();
    }

    @Override // defpackage.ey7
    public lx8<kx7.l> getStats() {
        return a().getStats();
    }

    @Override // defpackage.g22
    public d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
        return a().newStream(heaVar, bdaVar, bm1Var, f22VarArr);
    }

    @Override // defpackage.g22
    public void ping(g22.a aVar, Executor executor) {
        a().ping(aVar, executor);
    }

    @Override // defpackage.pe9
    public void shutdown(fhf fhfVar) {
        a().shutdown(fhfVar);
    }

    @Override // defpackage.pe9
    public void shutdownNow(fhf fhfVar) {
        a().shutdownNow(fhfVar);
    }

    @Override // defpackage.pe9
    public Runnable start(pe9.a aVar) {
        return a().start(aVar);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
