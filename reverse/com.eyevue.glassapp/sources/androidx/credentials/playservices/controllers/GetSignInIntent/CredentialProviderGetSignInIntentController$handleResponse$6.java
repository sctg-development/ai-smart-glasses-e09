package androidx.credentials.playservices.controllers.GetSignInIntent;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.t08;
import defpackage.tr6;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$6 extends ah8 implements dm6<u1h> {
    final /* synthetic */ tr6 $e;
    final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$6(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, tr6 tr6Var) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.$e = tr6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, tr6 tr6Var) {
        t08.checkNotNullParameter(credentialProviderGetSignInIntentController, "this$0");
        t08.checkNotNullParameter(tr6Var, "$e");
        credentialProviderGetSignInIntentController.getCallback().onError(tr6Var);
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Executor executor = this.this$0.getExecutor();
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        final tr6 tr6Var = this.$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$6$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$6.invoke$lambda$0(credentialProviderGetSignInIntentController, tr6Var);
            }
        });
    }
}
