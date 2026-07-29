package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import android.os.CancellationSignal;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderCreatePublicKeyCredentialController$handleResponse$1 extends ah8 implements wm6<CancellationSignal, dm6<? extends u1h>, u1h> {
    public static final CredentialProviderCreatePublicKeyCredentialController$handleResponse$1 INSTANCE = new CredentialProviderCreatePublicKeyCredentialController$handleResponse$1();

    public CredentialProviderCreatePublicKeyCredentialController$handleResponse$1() {
        super(2);
    }

    @Override // defpackage.wm6
    public /* bridge */ /* synthetic */ u1h invoke(CancellationSignal cancellationSignal, dm6<? extends u1h> dm6Var) {
        invoke2(cancellationSignal, (dm6<u1h>) dm6Var);
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@k1b CancellationSignal cancellationSignal, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "f");
        CredentialProviderController.Companion companion = CredentialProviderController.Companion;
        CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, dm6Var);
    }
}
