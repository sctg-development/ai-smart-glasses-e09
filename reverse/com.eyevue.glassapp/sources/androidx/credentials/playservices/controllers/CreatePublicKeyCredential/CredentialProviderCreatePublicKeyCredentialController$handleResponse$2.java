package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import defpackage.ah8;
import defpackage.dza;
import defpackage.f53;
import defpackage.gm6;
import defpackage.l63;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$2 extends ah8 implements gm6<f53, u1h> {
    final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePublicKeyCredentialController$handleResponse$2(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController) {
        super(1);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, f53 f53Var) {
        t08.checkNotNullParameter(credentialProviderCreatePublicKeyCredentialController, "this$0");
        t08.checkNotNullParameter(f53Var, "$e");
        l63 l63Var = credentialProviderCreatePublicKeyCredentialController.callback;
        if (l63Var == null) {
            t08.throwUninitializedPropertyAccessException("callback");
            l63Var = null;
        }
        l63Var.onError(f53Var);
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(f53 f53Var) {
        invoke2(f53Var);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@dza final f53 f53Var) {
        t08.checkNotNullParameter(f53Var, "e");
        Executor executor = this.this$0.executor;
        if (executor == null) {
            t08.throwUninitializedPropertyAccessException("executor");
            executor = null;
        }
        final CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController = this.this$0;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePublicKeyCredentialController$handleResponse$2.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, f53Var);
            }
        });
    }
}
