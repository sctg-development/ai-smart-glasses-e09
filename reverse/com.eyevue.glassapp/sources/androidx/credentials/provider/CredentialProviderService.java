package androidx.credentials.provider;

import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.ClearCredentialStateRequest;
import defpackage.d0d;
import defpackage.dza;
import defpackage.f53;
import defpackage.fpd;
import defpackage.g83;
import defpackage.h83;
import defpackage.i83;
import defpackage.iw0;
import defpackage.j83;
import defpackage.k1b;
import defpackage.k83;
import defpackage.kv0;
import defpackage.l83;
import defpackage.lv0;
import defpackage.mkh;
import defpackage.nw0;
import defpackage.or6;
import defpackage.ow0;
import defpackage.oz1;
import defpackage.rrb;
import defpackage.smd;
import defpackage.t08;
import defpackage.vz1;
import defpackage.zx0;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
public abstract class CredentialProviderService extends android.service.credentials.CredentialProviderService {
    public boolean a;

    @k1b
    public kv0 b;

    @k1b
    public nw0 c;

    @k1b
    public d0d d;

    public static final class a implements OutcomeReceiver {
        public final /* synthetic */ OutcomeReceiver a;

        public a(OutcomeReceiver outcomeReceiver) {
            this.a = outcomeReceiver;
        }

        public void onError(@dza f53 f53Var) {
            t08.checkNotNullParameter(f53Var, "error");
            OutcomeReceiver outcomeReceiver = this.a;
            h83.a();
            outcomeReceiver.onError(g83.a(f53Var.getType(), f53Var.getMessage()));
        }

        public void onResult(@dza lv0 lv0Var) {
            t08.checkNotNullParameter(lv0Var, "response");
            this.a.onResult(iw0.a.convertToFrameworkResponse(lv0Var));
        }
    }

    public static final class b implements OutcomeReceiver {
        public final /* synthetic */ OutcomeReceiver a;

        public b(OutcomeReceiver outcomeReceiver) {
            this.a = outcomeReceiver;
        }

        public void onError(@dza or6 or6Var) {
            t08.checkNotNullParameter(or6Var, "error");
            OutcomeReceiver outcomeReceiver = this.a;
            j83.a();
            outcomeReceiver.onError(i83.a(or6Var.getType(), or6Var.getMessage()));
        }

        public void onResult(@dza ow0 ow0Var) {
            t08.checkNotNullParameter(ow0Var, "response");
            this.a.onResult(zx0.a.convertToFrameworkResponse(ow0Var));
        }
    }

    public static final class c implements OutcomeReceiver {
        public final /* synthetic */ OutcomeReceiver a;

        public c(OutcomeReceiver outcomeReceiver) {
            this.a = outcomeReceiver;
        }

        public void onError(@dza oz1 oz1Var) {
            t08.checkNotNullParameter(oz1Var, "error");
            OutcomeReceiver outcomeReceiver = this.a;
            l83.a();
            outcomeReceiver.onError(k83.a(oz1Var.getType(), oz1Var.getMessage()));
        }

        public void onResult(@k1b Void r2) {
            this.a.onResult(r2);
        }
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    @mkh
    public final d0d getLastClearRequest() {
        return this.d;
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    @mkh
    public final kv0 getLastCreateRequest() {
        return this.b;
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    @mkh
    public final nw0 getLastGetRequest() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public final boolean isTestMode() {
        return this.a;
    }

    public final void onBeginCreateCredential(@dza BeginCreateCredentialRequest beginCreateCredentialRequest, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver) {
        t08.checkNotNullParameter(beginCreateCredentialRequest, "request");
        t08.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        t08.checkNotNullParameter(outcomeReceiver, "callback");
        a aVar = new a(outcomeReceiver);
        kv0 kv0VarConvertToJetpackRequest$credentials_release = iw0.a.convertToJetpackRequest$credentials_release(beginCreateCredentialRequest);
        if (this.a) {
            this.b = kv0VarConvertToJetpackRequest$credentials_release;
        }
        onBeginCreateCredentialRequest(kv0VarConvertToJetpackRequest$credentials_release, cancellationSignal, rrb.a(aVar));
    }

    public abstract void onBeginCreateCredentialRequest(@dza kv0 kv0Var, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver);

    public final void onBeginGetCredential(@dza BeginGetCredentialRequest beginGetCredentialRequest, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver) {
        t08.checkNotNullParameter(beginGetCredentialRequest, "request");
        t08.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        t08.checkNotNullParameter(outcomeReceiver, "callback");
        nw0 nw0VarConvertToJetpackRequest$credentials_release = zx0.a.convertToJetpackRequest$credentials_release(beginGetCredentialRequest);
        b bVar = new b(outcomeReceiver);
        if (this.a) {
            this.c = nw0VarConvertToJetpackRequest$credentials_release;
        }
        onBeginGetCredentialRequest(nw0VarConvertToJetpackRequest$credentials_release, cancellationSignal, rrb.a(bVar));
    }

    public abstract void onBeginGetCredentialRequest(@dza nw0 nw0Var, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver);

    public final void onClearCredentialState(@dza ClearCredentialStateRequest clearCredentialStateRequest, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver) {
        t08.checkNotNullParameter(clearCredentialStateRequest, "request");
        t08.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        t08.checkNotNullParameter(outcomeReceiver, "callback");
        c cVar = new c(outcomeReceiver);
        d0d d0dVarConvertToJetpackRequest$credentials_release = vz1.a.convertToJetpackRequest$credentials_release(clearCredentialStateRequest);
        if (this.a) {
            this.d = d0dVarConvertToJetpackRequest$credentials_release;
        }
        onClearCredentialStateRequest(d0dVarConvertToJetpackRequest$credentials_release, cancellationSignal, rrb.a(cVar));
    }

    public abstract void onClearCredentialStateRequest(@dza d0d d0dVar, @dza CancellationSignal cancellationSignal, @dza OutcomeReceiver outcomeReceiver);

    @fpd({fpd.a.LIBRARY})
    @mkh
    public final void setLastClearRequest(@k1b d0d d0dVar) {
        this.d = d0dVar;
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public final void setLastCreateRequest(@k1b kv0 kv0Var) {
        this.b = kv0Var;
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public final void setLastGetRequest(@k1b nw0 nw0Var) {
        this.c = nw0Var;
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public final void setTestMode(boolean z) {
        this.a = z;
    }
}
