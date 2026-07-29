package androidx.credentials.playservices.controllers.GetSignInIntent;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.HiddenActivity;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gdd;
import defpackage.k1b;
import defpackage.l63;
import defpackage.lb8;
import defpackage.mkh;
import defpackage.mr6;
import defpackage.n63;
import defpackage.oo3;
import defpackage.or6;
import defpackage.pr6;
import defpackage.rr6;
import defpackage.rs6;
import defpackage.sr6;
import defpackage.t08;
import defpackage.tr6;
import defpackage.u1h;
import defpackage.ur6;
import defpackage.wv6;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderGetSignInIntentController extends CredentialProviderController<rr6, GetSignInIntentRequest, SignInCredential, sr6, or6> {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String TAG = "GetSignInIntent";

    @k1b
    private static CredentialProviderGetSignInIntentController controller;
    public l63<sr6, or6> callback;

    @k1b
    private CancellationSignal cancellationSignal;

    @dza
    private final Context context;
    public Executor executor;

    @dza
    private final CredentialProviderGetSignInIntentController$resultReceiver$1 resultReceiver;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final CredentialProviderGetSignInIntentController getInstance(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            if (CredentialProviderGetSignInIntentController.controller == null) {
                CredentialProviderGetSignInIntentController.controller = new CredentialProviderGetSignInIntentController(context);
            }
            CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = CredentialProviderGetSignInIntentController.controller;
            t08.checkNotNull(credentialProviderGetSignInIntentController);
            return credentialProviderGetSignInIntentController;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements dm6<u1h> {
        final /* synthetic */ Exception $e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Exception exc) {
            super(0);
            this.$e = exc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController, Exception exc) {
            t08.checkNotNullParameter(credentialProviderGetSignInIntentController, "this$0");
            t08.checkNotNullParameter(exc, "$e");
            credentialProviderGetSignInIntentController.getCallback().onError(exc);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderGetSignInIntentController.this.getExecutor();
            final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = CredentialProviderGetSignInIntentController.this;
            final Exception exc = this.$e;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderGetSignInIntentController.AnonymousClass1.invoke$lambda$0(credentialProviderGetSignInIntentController, exc);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ah8 implements dm6<u1h> {
        public AnonymousClass2() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController) {
            t08.checkNotNullParameter(credentialProviderGetSignInIntentController, "this$0");
            credentialProviderGetSignInIntentController.getCallback().onError(new tr6(CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderGetSignInIntentController.this.getExecutor();
            final CredentialProviderGetSignInIntentController credentialProviderGetSignInIntentController = CredentialProviderGetSignInIntentController.this;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$invokePlayServices$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderGetSignInIntentController.AnonymousClass2.invoke$lambda$0(credentialProviderGetSignInIntentController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$resultReceiver$1] */
    public CredentialProviderGetSignInIntentController(@dza Context context) {
        super(context);
        t08.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, @dza Bundle bundle) {
                t08.checkNotNullParameter(bundle, "resultData");
                if (this.this$0.maybeReportErrorFromResultReceiver(bundle, new CredentialProviderGetSignInIntentController$resultReceiver$1$onReceiveResult$1(CredentialProviderBaseController.Companion), this.this$0.getExecutor(), this.this$0.getCallback(), this.this$0.cancellationSignal)) {
                    return;
                }
                this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i, (Intent) bundle.getParcelable(CredentialProviderBaseController.RESULT_DATA_TAG));
            }
        };
    }

    @mkh
    public static /* synthetic */ void getCallback$annotations() {
    }

    @mkh
    private static /* synthetic */ void getCancellationSignal$annotations() {
    }

    @mkh
    public static /* synthetic */ void getExecutor$annotations() {
    }

    @lb8
    @dza
    public static final CredentialProviderGetSignInIntentController getInstance(@dza Context context) {
        return Companion.getInstance(context);
    }

    @dza
    @mkh
    public final wv6 createGoogleIdCredential(@dza SignInCredential signInCredential) throws tr6 {
        t08.checkNotNullParameter(signInCredential, "response");
        wv6.a aVar = new wv6.a();
        String id = signInCredential.getId();
        t08.checkNotNullExpressionValue(id, "response.id");
        wv6.a id2 = aVar.setId(id);
        try {
            String googleIdToken = signInCredential.getGoogleIdToken();
            t08.checkNotNull(googleIdToken);
            id2.setIdToken(googleIdToken);
            if (signInCredential.getDisplayName() != null) {
                id2.setDisplayName(signInCredential.getDisplayName());
            }
            if (signInCredential.getGivenName() != null) {
                id2.setGivenName(signInCredential.getGivenName());
            }
            if (signInCredential.getFamilyName() != null) {
                id2.setFamilyName(signInCredential.getFamilyName());
            }
            if (signInCredential.getPhoneNumber() != null) {
                id2.setPhoneNumber(signInCredential.getPhoneNumber());
            }
            if (signInCredential.getProfilePictureUri() != null) {
                id2.setProfilePictureUri(signInCredential.getProfilePictureUri());
            }
            return id2.build();
        } catch (Exception unused) {
            throw new tr6("When attempting to convert get response, null Google ID Token found");
        }
    }

    @dza
    public final l63<sr6, or6> getCallback() {
        l63<sr6, or6> l63Var = this.callback;
        if (l63Var != null) {
            return l63Var;
        }
        t08.throwUninitializedPropertyAccessException("callback");
        return null;
    }

    @dza
    public final Executor getExecutor() {
        Executor executor = this.executor;
        if (executor != null) {
            return executor;
        }
        t08.throwUninitializedPropertyAccessException("executor");
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [T, mr6] */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, tr6] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, pr6] */
    public final void handleResponse$credentials_play_services_auth_release(int i, int i2, @k1b Intent intent) {
        if (i != CredentialProviderBaseController.getCONTROLLER_REQUEST_CODE()) {
            Log.w(TAG, "Returned request code " + CredentialProviderBaseController.getCONTROLLER_REQUEST_CODE() + " which  does not match what was given " + i);
            return;
        }
        if (CredentialProviderController.maybeReportErrorResultCodeGet(i2, CredentialProviderGetSignInIntentController$handleResponse$1.INSTANCE, new CredentialProviderGetSignInIntentController$handleResponse$2(this), this.cancellationSignal)) {
            return;
        }
        try {
            SignInCredential signInCredentialFromIntent = Identity.getSignInClient(this.context).getSignInCredentialFromIntent(intent);
            t08.checkNotNullExpressionValue(signInCredentialFromIntent, "getSignInClient(context)…redentialFromIntent(data)");
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$3(this, convertResponseToCredentialManager(signInCredentialFromIntent)));
        } catch (ApiException e) {
            gdd.h hVar = new gdd.h();
            hVar.a = new tr6(e.getMessage());
            if (e.getStatusCode() == 16) {
                hVar.a = new mr6(e.getMessage());
            } else if (CredentialProviderBaseController.Companion.getRetryables().contains(Integer.valueOf(e.getStatusCode()))) {
                hVar.a = new pr6(e.getMessage());
            }
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$4(this, hVar));
        } catch (or6 e2) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$5(this, e2));
        } catch (Throwable th) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderGetSignInIntentController$handleResponse$6(this, new tr6(th.getMessage())));
        }
    }

    public final void setCallback(@dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(l63Var, "<set-?>");
        this.callback = l63Var;
    }

    public final void setExecutor(@dza Executor executor) {
        t08.checkNotNullParameter(executor, "<set-?>");
        this.executor = executor;
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @dza
    @mkh
    public GetSignInIntentRequest convertRequestToPlayServices(@dza rr6 rr6Var) throws ur6 {
        t08.checkNotNullParameter(rr6Var, "request");
        if (rr6Var.getCredentialOptions().size() != 1) {
            throw new ur6("GetSignInWithGoogleOption cannot be combined with other options.");
        }
        n63 n63Var = rr6Var.getCredentialOptions().get(0);
        t08.checkNotNull(n63Var, "null cannot be cast to non-null type com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption");
        rs6 rs6Var = (rs6) n63Var;
        GetSignInIntentRequest getSignInIntentRequestBuild = GetSignInIntentRequest.builder().setServerClientId(rs6Var.getServerClientId()).filterByHostedDomain(rs6Var.getHostedDomainFilter()).setNonce(rs6Var.getNonce()).build();
        t08.checkNotNullExpressionValue(getSignInIntentRequestBuild, "builder()\n            .s…nce)\n            .build()");
        return getSignInIntentRequestBuild;
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @dza
    public sr6 convertResponseToCredentialManager(@dza SignInCredential signInCredential) throws tr6 {
        wv6 wv6VarCreateGoogleIdCredential;
        t08.checkNotNullParameter(signInCredential, "response");
        if (signInCredential.getGoogleIdToken() != null) {
            wv6VarCreateGoogleIdCredential = createGoogleIdCredential(signInCredential);
        } else {
            Log.w(TAG, "Credential returned but no google Id found");
            wv6VarCreateGoogleIdCredential = null;
        }
        if (wv6VarCreateGoogleIdCredential != null) {
            return new sr6(wv6VarCreateGoogleIdCredential);
        }
        throw new tr6("When attempting to convert get response, null credential found");
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(@dza rr6 rr6Var, @dza l63<sr6, or6> l63Var, @dza Executor executor, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(l63Var, "callback");
        t08.checkNotNullParameter(executor, "executor");
        this.cancellationSignal = cancellationSignal;
        setCallback(l63Var);
        setExecutor(executor);
        if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        try {
            GetSignInIntentRequest getSignInIntentRequestConvertRequestToPlayServices = convertRequestToPlayServices(rr6Var);
            Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
            intent.putExtra(CredentialProviderBaseController.REQUEST_TAG, getSignInIntentRequestConvertRequestToPlayServices);
            generateHiddenActivityIntent(this.resultReceiver, intent, CredentialProviderBaseController.SIGN_IN_INTENT_TAG);
            this.context.startActivity(intent);
        } catch (Exception e) {
            if (e instanceof ur6) {
                CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new AnonymousClass1(e));
            } else {
                CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new AnonymousClass2());
            }
        }
    }
}
