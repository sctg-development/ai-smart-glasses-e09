package defpackage;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public interface o63 {
    boolean isAvailableOnDevice();

    void onClearCredential(@dza rz1 rz1Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<Void, oz1> l63Var);

    void onCreateCredential(@dza Context context, @dza j53 j53Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<k53, f53> l63Var);

    @smd(34)
    default void onGetCredential(@dza Context context, @dza qsc.b bVar, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(bVar, "pendingGetCredentialHandle");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
    }

    void onGetCredential(@dza Context context, @dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var);

    @smd(34)
    default void onPrepareCredential(@dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<qsc, or6> l63Var) {
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
    }
}
