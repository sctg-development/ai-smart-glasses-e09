package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.k53;
import defpackage.l63;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$5 extends ah8 implements dm6<u1h> {
    final /* synthetic */ k53 $response;
    final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePublicKeyCredentialController$handleResponse$5(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, k53 k53Var) {
        super(0);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
        this.$response = k53Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, k53 k53Var) {
        t08.checkNotNullParameter(credentialProviderCreatePublicKeyCredentialController, "this$0");
        t08.checkNotNullParameter(k53Var, "$response");
        l63 l63Var = credentialProviderCreatePublicKeyCredentialController.callback;
        if (l63Var == null) {
            t08.throwUninitializedPropertyAccessException("callback");
            l63Var = null;
        }
        l63Var.onResult(k53Var);
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Executor executor = this.this$0.executor;
        if (executor == null) {
            t08.throwUninitializedPropertyAccessException("executor");
            executor = null;
        }
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        final k53 k53Var = this.$response;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$5$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePublicKeyCredentialController$handleResponse$5.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, k53Var);
            }
        });
    }
}
