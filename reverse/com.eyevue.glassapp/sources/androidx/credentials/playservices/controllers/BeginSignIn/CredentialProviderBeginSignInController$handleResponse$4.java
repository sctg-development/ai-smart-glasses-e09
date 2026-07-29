package androidx.credentials.playservices.controllers.BeginSignIn;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.gdd;
import defpackage.or6;
import defpackage.t08;
import defpackage.u1h;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderBeginSignInController$handleResponse$4 extends ah8 implements dm6<u1h> {
    final /* synthetic */ gdd.h<or6> $exception;
    final /* synthetic */ CredentialProviderBeginSignInController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderBeginSignInController$handleResponse$4(CredentialProviderBeginSignInController credentialProviderBeginSignInController, gdd.h<or6> hVar) {
        super(0);
        this.this$0 = credentialProviderBeginSignInController;
        this.$exception = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController, gdd.h hVar) {
        t08.checkNotNullParameter(credentialProviderBeginSignInController, "this$0");
        t08.checkNotNullParameter(hVar, "$exception");
        credentialProviderBeginSignInController.getCallback().onError(hVar.a);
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
        final gdd.h<or6> hVar = this.$exception;
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$handleResponse$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderBeginSignInController$handleResponse$4.invoke$lambda$0(credentialProviderBeginSignInController, hVar);
            }
        });
    }
}
