package androidx.credentials.playservices.controllers.BeginSignIn;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.or6;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderBeginSignInController$handleResponse$2 extends ah8 implements gm6<or6, u1h> {
    final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$2(CredentialProviderBeginSignInController credentialProviderBeginSignInController) {
        super(1);
        this.this$0 = credentialProviderBeginSignInController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, or6 or6Var) {
        t08.checkNotNullParameter(credentialProviderBeginSignInController, "this$0");
        t08.checkNotNullParameter(or6Var, "$e");
        credentialProviderBeginSignInController.getCallback().onError(or6Var);
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(or6 or6Var) {
        invoke2(or6Var);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@dza final or6 or6Var) {
        t08.checkNotNullParameter(or6Var, "e");
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderBeginSignInController credentialProviderBeginSignInController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$2.invoke$lambda$0(credentialProviderBeginSignInController, or6Var);
            }
        });
    }
}
