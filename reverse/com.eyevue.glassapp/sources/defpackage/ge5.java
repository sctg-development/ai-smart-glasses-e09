package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class ge5 implements g22 {

    @nkh
    public final fhf a;
    public final e22.a b;

    public class a implements Runnable {
        public final /* synthetic */ g22.a a;

        public a(g22.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFailure(ge5.this.a.asException());
        }
    }

    public ge5(fhf fhfVar, e22.a aVar) {
        bqc.checkArgument(!fhfVar.isOk(), "error must not be OK");
        this.a = fhfVar;
        this.b = aVar;
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // defpackage.ey7
    public lx8<kx7.l> getStats() {
        xne xneVarCreate = xne.create();
        xneVarCreate.set(null);
        return xneVarCreate;
    }

    @Override // defpackage.g22
    public d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
        return new fe5(this.a, this.b, f22VarArr);
    }

    @Override // defpackage.g22
    public void ping(g22.a aVar, Executor executor) {
        executor.execute(new a(aVar));
    }
}
