package androidx.credentials.playservices;

import android.util.Log;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.l63;
import defpackage.oz1;
import defpackage.sz1;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderPlayServicesImpl$onClearCredential$2$1$1 extends ah8 implements dm6<u1h> {
    final /* synthetic */ l63<Void, oz1> $callback;
    final /* synthetic */ Exception $e;
    final /* synthetic */ Executor $executor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(Exception exc, Executor executor, l63<Void, oz1> l63Var) {
        super(0);
        this.$e = exc;
        this.$executor = executor;
        this.$callback = l63Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(l63 l63Var, Exception exc) {
        t08.checkNotNullParameter(l63Var, "$callback");
        t08.checkNotNullParameter(exc, "$e");
        l63Var.onError(new sz1(exc.getMessage()));
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Log.w("PlayServicesImpl", "During clear credential sign out failed with " + this.$e);
        Executor executor = this.$executor;
        final l63<Void, oz1> l63Var = this.$callback;
        final Exception exc = this.$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$2$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl$onClearCredential$2$1$1.invoke$lambda$0(l63Var, exc);
            }
        });
    }
}
