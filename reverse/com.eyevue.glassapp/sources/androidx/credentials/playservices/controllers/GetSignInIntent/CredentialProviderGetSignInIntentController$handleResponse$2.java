package androidx.credentials.playservices.controllers.GetSignInIntent;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.or6;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$2 extends ah8 implements gm6<or6, u1h> {
    final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$2(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController) {
        super(1);
        this.this$0 = credentialProviderGetSignInIntentController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, or6 or6Var) {
        t08.checkNotNullParameter(credentialProviderGetSignInIntentController, "this$0");
        t08.checkNotNullParameter(or6Var, "$e");
        credentialProviderGetSignInIntentController.getCallback().onError(or6Var);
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
        final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$2.invoke$lambda$0(credentialProviderGetSignInIntentController, or6Var);
            }
        });
    }
}
