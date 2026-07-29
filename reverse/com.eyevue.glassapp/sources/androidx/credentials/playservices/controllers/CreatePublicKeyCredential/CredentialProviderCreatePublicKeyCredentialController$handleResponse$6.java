package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.kt4;
import defpackage.l63;
import defpackage.t08;
import defpackage.u1h;
import defpackage.v53;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$6 extends ah8 implements dm6<u1h> {
    final /* synthetic */ JSONException $e;
    final /* synthetic */ CredentialProviderCreatePublicKeyCredentialController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreatePublicKeyCredentialController$handleResponse$6(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, JSONException jSONException) {
        super(0);
        this.this$0 = credentialProviderCreatePublicKeyCredentialController;
        this.$e = jSONException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(CredentialProviderCreatePublicKeyCredentialController credentialProviderCreatePublicKeyCredentialController, JSONException jSONException) {
        t08.checkNotNullParameter(credentialProviderCreatePublicKeyCredentialController, "this$0");
        t08.checkNotNullParameter(jSONException, "$e");
        l63 l63Var = credentialProviderCreatePublicKeyCredentialController.callback;
        if (l63Var == null) {
            t08.throwUninitializedPropertyAccessException("callback");
            l63Var = null;
        }
        l63Var.onError(new v53(new kt4(), jSONException.getMessage()));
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
        final JSONException jSONException = this.$e;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController$handleResponse$6$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreatePublicKeyCredentialController$handleResponse$6.invoke$lambda$0(credentialProviderCreatePublicKeyCredentialController, jSONException);
            }
        });
    }
}
