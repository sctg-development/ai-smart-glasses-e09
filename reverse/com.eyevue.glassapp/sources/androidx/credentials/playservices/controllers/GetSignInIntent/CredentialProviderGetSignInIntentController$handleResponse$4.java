package androidx.credentials.playservices.controllers.GetSignInIntent;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.gdd;
import defpackage.or6;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderGetSignInIntentController$handleResponse$4 extends ah8 implements dm6<u1h> {
    final /* synthetic */ gdd.h<or6> $exception;
    final /* synthetic */ CredentialProviderGetSignInIntentController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetSignInIntentController$handleResponse$4(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, gdd.h<or6> hVar) {
        super(0);
        this.this$0 = credentialProviderGetSignInIntentController;
        this.$exception = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, gdd.h hVar) {
        t08.checkNotNullParameter(credentialProviderGetSignInIntentController, "this$0");
        t08.checkNotNullParameter(hVar, "$exception");
        credentialProviderGetSignInIntentController.getCallback().onError(hVar.a);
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
        final gdd.h<or6> hVar = this.$exception;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$handleResponse$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetSignInIntentController$handleResponse$4.invoke$lambda$0(credentialProviderGetSignInIntentController, hVar);
            }
        });
    }
}
