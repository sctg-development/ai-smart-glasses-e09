package defpackage;

import android.content.Context;
import android.credentials.ClearCredentialStateException;
import android.credentials.ClearCredentialStateRequest;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialRequest;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.credentials.PrepareGetCredentialResponse;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.OutcomeReceiver;
import android.util.Log;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCredentialProviderFrameworkImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CredentialProviderFrameworkImpl.kt\nandroidx/credentials/CredentialProviderFrameworkImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,397:1\n1855#2,2:398\n*S KotlinDebug\n*F\n+ 1 CredentialProviderFrameworkImpl.kt\nandroidx/credentials/CredentialProviderFrameworkImpl\n*L\n243#1:398,2\n*E\n"})
@smd(34)
public final class w73 implements o63 {

    @dza
    public static final a b = new a(null);

    @dza
    public static final String c = "CredManProvService";

    @dza
    public static final String d = "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION";

    @dza
    public static final String e = "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION";

    @k1b
    public final CredentialManager a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ l63<Void, oz1> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l63<Void, oz1> l63Var) {
            super(0);
            this.a = l63Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onError(new tz1("Your device doesn't support credential manager"));
        }
    }

    public static final class c implements OutcomeReceiver {
        public final /* synthetic */ l63<Void, oz1> a;

        public c(l63<Void, oz1> l63Var) {
            this.a = l63Var;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th) {
            onError(x73.a(th));
        }

        public void onError(@dza ClearCredentialStateException clearCredentialStateException) {
            t08.checkNotNullParameter(clearCredentialStateException, "error");
            Log.i(w73.c, "ClearCredentialStateException error returned from framework");
            this.a.onError(new sz1(null, 1, null));
        }

        public void onResult(@dza Void r3) {
            t08.checkNotNullParameter(r3, "response");
            Log.i(w73.c, "Clear result returned from framework: ");
            this.a.onResult(r3);
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ l63<k53, f53> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(l63<k53, f53> l63Var) {
            super(0);
            this.a = l63Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onError(new m53("Your device doesn't support credential manager"));
        }
    }

    public static final class e implements OutcomeReceiver {
        public final /* synthetic */ l63<k53, f53> a;
        public final /* synthetic */ j53 b;
        public final /* synthetic */ w73 c;

        public e(l63<k53, f53> l63Var, j53 j53Var, w73 w73Var) {
            this.a = l63Var;
            this.b = j53Var;
            this.c = w73Var;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th) {
            onError(y73.a(th));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            onResult(a83.a(obj));
        }

        public void onError(@dza CreateCredentialException createCredentialException) {
            t08.checkNotNullParameter(createCredentialException, "error");
            Log.i(w73.c, "CreateCredentialResponse error returned from framework");
            this.a.onError(this.c.convertToJetpackCreateException$credentials_release(createCredentialException));
        }

        public void onResult(@dza CreateCredentialResponse createCredentialResponse) {
            t08.checkNotNullParameter(createCredentialResponse, "response");
            Log.i(w73.c, "Create Result returned from framework: ");
            l63<k53, f53> l63Var = this.a;
            k53.a aVar = k53.c;
            String type = this.b.getType();
            Bundle data = createCredentialResponse.getData();
            t08.checkNotNullExpressionValue(data, "response.data");
            l63Var.onResult(aVar.createFrom(type, data));
        }
    }

    public static final class f extends ah8 implements dm6<u1h> {
        public final /* synthetic */ l63<sr6, or6> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(l63<sr6, or6> l63Var) {
            super(0);
            this.a = l63Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onError(new ur6("Your device doesn't support credential manager"));
        }
    }

    public static final class g extends ah8 implements dm6<u1h> {
        public final /* synthetic */ l63<sr6, or6> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(l63<sr6, or6> l63Var) {
            super(0);
            this.a = l63Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onError(new ur6("Your device doesn't support credential manager"));
        }
    }

    public static final class h implements OutcomeReceiver {
        public final /* synthetic */ l63<sr6, or6> a;
        public final /* synthetic */ w73 b;

        public h(l63<sr6, or6> l63Var, w73 w73Var) {
            this.a = l63Var;
            this.b = w73Var;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th) {
            onError(c83.a(th));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            onResult(b83.a(obj));
        }

        public void onError(@dza GetCredentialException getCredentialException) {
            t08.checkNotNullParameter(getCredentialException, "error");
            this.a.onError(this.b.convertToJetpackGetException$credentials_release(getCredentialException));
        }

        public void onResult(@dza GetCredentialResponse getCredentialResponse) {
            t08.checkNotNullParameter(getCredentialResponse, "response");
            this.a.onResult(this.b.convertGetResponseToJetpackClass$credentials_release(getCredentialResponse));
        }
    }

    public static final class i implements OutcomeReceiver {
        public final /* synthetic */ l63<sr6, or6> a;
        public final /* synthetic */ w73 b;

        public i(l63<sr6, or6> l63Var, w73 w73Var) {
            this.a = l63Var;
            this.b = w73Var;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th) {
            onError(c83.a(th));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            onResult(b83.a(obj));
        }

        public void onError(@dza GetCredentialException getCredentialException) {
            t08.checkNotNullParameter(getCredentialException, "error");
            Log.i(w73.c, "GetCredentialResponse error returned from framework");
            this.a.onError(this.b.convertToJetpackGetException$credentials_release(getCredentialException));
        }

        public void onResult(@dza GetCredentialResponse getCredentialResponse) {
            t08.checkNotNullParameter(getCredentialResponse, "response");
            Log.i(w73.c, "GetCredentialResponse returned from framework");
            this.a.onResult(this.b.convertGetResponseToJetpackClass$credentials_release(getCredentialResponse));
        }
    }

    public static final class j extends ah8 implements dm6<u1h> {
        public final /* synthetic */ l63<qsc, or6> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(l63<qsc, or6> l63Var) {
            super(0);
            this.a = l63Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.onError(new ur6("Your device doesn't support credential manager"));
        }
    }

    public static final class k implements OutcomeReceiver {
        public final /* synthetic */ l63<qsc, or6> a;
        public final /* synthetic */ w73 b;

        public k(l63<qsc, or6> l63Var, w73 w73Var) {
            this.a = l63Var;
            this.b = w73Var;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th) {
            onError(c83.a(th));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            onResult(d83.a(obj));
        }

        public void onError(@dza GetCredentialException getCredentialException) {
            t08.checkNotNullParameter(getCredentialException, "error");
            this.a.onError(this.b.convertToJetpackGetException$credentials_release(getCredentialException));
        }

        public void onResult(@dza PrepareGetCredentialResponse prepareGetCredentialResponse) {
            t08.checkNotNullParameter(prepareGetCredentialResponse, "response");
            this.a.onResult(this.b.convertPrepareGetResponseToJetpackClass$credentials_release(prepareGetCredentialResponse));
        }
    }

    public w73(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.a = z63.a(context.getSystemService("credential"));
    }

    private final CreateCredentialRequest convertCreateRequestToFrameworkClass(j53 j53Var, Context context) {
        o73.a();
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = n73.a(j53Var.getType(), pj6.a.getFinalCreateCredentialData(j53Var, context), j53Var.getCandidateQueryData()).setIsSystemProviderRequired(j53Var.isSystemProviderRequired()).setAlwaysSendAppInfoToProvider(true);
        t08.checkNotNullExpressionValue(alwaysSendAppInfoToProvider, "Builder(request.type,\n  …ndAppInfoToProvider(true)");
        setOriginForCreateRequest(j53Var, alwaysSendAppInfoToProvider);
        CreateCredentialRequest createCredentialRequestBuild = alwaysSendAppInfoToProvider.build();
        t08.checkNotNullExpressionValue(createCredentialRequestBuild, "createCredentialRequestBuilder.build()");
        return createCredentialRequestBuild;
    }

    private final GetCredentialRequest convertGetRequestToFrameworkClass(rr6 rr6Var) {
        k73.a();
        GetCredentialRequest.Builder builderA = i73.a(rr6.f.toRequestDataBundle(rr6Var));
        for (n63 n63Var : rr6Var.getCredentialOptions()) {
            l73.a();
            builderA.addCredentialOption(j73.a(n63Var.getType(), n63Var.getRequestData(), n63Var.getCandidateQueryData()).setIsSystemProviderRequired(n63Var.isSystemProviderRequired()).setAllowedProviders(n63Var.getAllowedProviders()).build());
        }
        setOriginForGetRequest(rr6Var, builderA);
        GetCredentialRequest getCredentialRequestBuild = builderA.build();
        t08.checkNotNullExpressionValue(getCredentialRequestBuild, "builder.build()");
        return getCredentialRequestBuild;
    }

    private final ClearCredentialStateRequest createFrameworkClearCredentialRequest() {
        h73.a();
        return g73.a(new Bundle());
    }

    private final boolean isCredmanDisabled(dm6<u1h> dm6Var) {
        if (this.a != null) {
            return false;
        }
        dm6Var.invoke();
        return true;
    }

    @nrf({"MissingPermission"})
    private final void setOriginForCreateRequest(j53 j53Var, CreateCredentialRequest.Builder builder) {
        if (j53Var.getOrigin() != null) {
            builder.setOrigin(j53Var.getOrigin());
        }
    }

    @nrf({"MissingPermission"})
    private final void setOriginForGetRequest(rr6 rr6Var, GetCredentialRequest.Builder builder) {
        if (rr6Var.getOrigin() != null) {
            builder.setOrigin(rr6Var.getOrigin());
        }
    }

    @dza
    public final sr6 convertGetResponseToJetpackClass$credentials_release(@dza GetCredentialResponse getCredentialResponse) {
        t08.checkNotNullParameter(getCredentialResponse, "response");
        Credential credential = getCredentialResponse.getCredential();
        t08.checkNotNullExpressionValue(credential, "response.credential");
        f63.a aVar = f63.c;
        String type = credential.getType();
        t08.checkNotNullExpressionValue(type, "credential.type");
        Bundle data = credential.getData();
        t08.checkNotNullExpressionValue(data, "credential.data");
        return new sr6(aVar.createFrom(type, data));
    }

    @dza
    public final qsc convertPrepareGetResponseToJetpackClass$credentials_release(@dza PrepareGetCredentialResponse prepareGetCredentialResponse) {
        t08.checkNotNullParameter(prepareGetCredentialResponse, "response");
        return new qsc.a().setFrameworkResponse(prepareGetCredentialResponse).setPendingGetCredentialHandle(new qsc.b(prepareGetCredentialResponse.getPendingGetCredentialHandle())).build();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @dza
    public final f53 convertToJetpackCreateException$credentials_release(@dza CreateCredentialException createCredentialException) {
        t08.checkNotNullParameter(createCredentialException, "error");
        String type = createCredentialException.getType();
        switch (type.hashCode()) {
            case -2055374133:
                if (type.equals(d53.d)) {
                    return new d53(createCredentialException.getMessage());
                }
                break;
            case 1316905704:
                if (type.equals(l53.d)) {
                    return new l53(createCredentialException.getMessage());
                }
                break;
            case 2092588512:
                if (type.equals(g53.d)) {
                    return new g53(createCredentialException.getMessage());
                }
                break;
            case 2131915191:
                if (type.equals(h53.d)) {
                    return new h53(createCredentialException.getMessage());
                }
                break;
        }
        String type2 = createCredentialException.getType();
        t08.checkNotNullExpressionValue(type2, "error.type");
        if (!ulf.startsWith$default(type2, "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false, 2, null)) {
            String type3 = createCredentialException.getType();
            t08.checkNotNullExpressionValue(type3, "error.type");
            return new e53(type3, createCredentialException.getMessage());
        }
        w53.a aVar = w53.d;
        String type4 = createCredentialException.getType();
        t08.checkNotNullExpressionValue(type4, "error.type");
        return aVar.createFrom(type4, createCredentialException.getMessage());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @dza
    public final or6 convertToJetpackGetException$credentials_release(@dza GetCredentialException getCredentialException) {
        t08.checkNotNullParameter(getCredentialException, "error");
        String type = getCredentialException.getType();
        switch (type.hashCode()) {
            case -781118336:
                if (type.equals(tr6.d)) {
                    return new tr6(getCredentialException.getMessage());
                }
                break;
            case -45448328:
                if (type.equals(pr6.d)) {
                    return new pr6(getCredentialException.getMessage());
                }
                break;
            case 580557411:
                if (type.equals(mr6.d)) {
                    return new mr6(getCredentialException.getMessage());
                }
                break;
            case 627896683:
                if (type.equals(kwa.d)) {
                    return new kwa(getCredentialException.getMessage());
                }
                break;
        }
        String type2 = getCredentialException.getType();
        t08.checkNotNullExpressionValue(type2, "error.type");
        if (!ulf.startsWith$default(type2, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false, 2, null)) {
            String type3 = getCredentialException.getType();
            t08.checkNotNullExpressionValue(type3, "error.type");
            return new nr6(type3, getCredentialException.getMessage());
        }
        ns6.a aVar = ns6.d;
        String type4 = getCredentialException.getType();
        t08.checkNotNullExpressionValue(type4, "error.type");
        return aVar.createFrom(type4, getCredentialException.getMessage());
    }

    @Override // defpackage.o63
    public boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34;
    }

    @Override // defpackage.o63
    public void onClearCredential(@dza rz1 rz1Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<Void, oz1> l63Var) {
        t08.checkNotNullParameter(rz1Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        Log.i(c, "In CredentialProviderFrameworkImpl onClearCredential");
        if (isCredmanDisabled(new b(l63Var))) {
            return;
        }
        c cVar = new c(l63Var);
        CredentialManager credentialManager = this.a;
        t08.checkNotNull(credentialManager);
        credentialManager.clearCredentialState(createFrameworkClearCredentialRequest(), cancellationSignal, executor, rrb.a(cVar));
    }

    @Override // defpackage.o63
    public void onCreateCredential(@dza Context context, @dza j53 j53Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<k53, f53> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(j53Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (isCredmanDisabled(new d(l63Var))) {
            return;
        }
        e eVar = new e(l63Var, j53Var, this);
        CredentialManager credentialManager = this.a;
        t08.checkNotNull(credentialManager);
        credentialManager.createCredential(context, convertCreateRequestToFrameworkClass(j53Var, context), cancellationSignal, executor, rrb.a(eVar));
    }

    @Override // defpackage.o63
    public void onGetCredential(@dza Context context, @dza qsc.b bVar, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(bVar, "pendingGetCredentialHandle");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (isCredmanDisabled(new f(l63Var))) {
            return;
        }
        h hVar = new h(l63Var, this);
        CredentialManager credentialManager = this.a;
        t08.checkNotNull(credentialManager);
        PrepareGetCredentialResponse.PendingGetCredentialHandle frameworkHandle = bVar.getFrameworkHandle();
        t08.checkNotNull(frameworkHandle);
        credentialManager.getCredential(context, frameworkHandle, cancellationSignal, executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) rrb.a(hVar));
    }

    @Override // defpackage.o63
    public void onPrepareCredential(@dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<qsc, or6> l63Var) {
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (isCredmanDisabled(new j(l63Var))) {
            return;
        }
        k kVar = new k(l63Var, this);
        CredentialManager credentialManager = this.a;
        t08.checkNotNull(credentialManager);
        credentialManager.prepareGetCredential(convertGetRequestToFrameworkClass(rr6Var), cancellationSignal, executor, rrb.a(kVar));
    }

    @Override // defpackage.o63
    public void onGetCredential(@dza Context context, @dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (isCredmanDisabled(new g(l63Var))) {
            return;
        }
        i iVar = new i(l63Var, this);
        CredentialManager credentialManager = this.a;
        t08.checkNotNull(credentialManager);
        credentialManager.getCredential(context, convertGetRequestToFrameworkClass(rr6Var), cancellationSignal, executor, (OutcomeReceiver<GetCredentialResponse, GetCredentialException>) rrb.a(iVar));
    }
}
