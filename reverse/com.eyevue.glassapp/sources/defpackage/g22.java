package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public interface g22 extends ey7<kx7.l> {

    public interface a {
        void onFailure(Throwable th);

        void onSuccess(long j);
    }

    d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr);

    void ping(a aVar, Executor executor);
}
