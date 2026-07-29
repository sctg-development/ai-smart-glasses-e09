package androidx.credentials.playservices.controllers.BeginSignIn;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.or6;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderBeginSignInController$handleResponse$5 extends ah8 implements dm6<u1h> {
    final /* synthetic */ or6 $e;
    final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$5(CredentialProviderBeginSignInController credentialProviderBeginSignInController, or6 or6Var) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.$e = or6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, or6 or6Var) {
        t08.checkNotNullParameter(credentialProviderBeginSignInController, "this$0");
        t08.checkNotNullParameter(or6Var, "$e");
        credentialProviderBeginSignInController.getCallback().onError(or6Var);
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        final or6 or6Var = this.$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$5.invoke$lambda$0(credentialProviderBeginSignInController, or6Var);
            }
        });
    }
}
