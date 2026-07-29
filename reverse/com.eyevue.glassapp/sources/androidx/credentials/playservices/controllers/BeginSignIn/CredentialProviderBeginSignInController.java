package androidx.credentials.playservices.controllers.BeginSignIn;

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
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.PublicKeyCredentialControllerUtility;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.f63;
import defpackage.gdd;
import defpackage.k1b;
import defpackage.l63;
import defpackage.lb8;
import defpackage.mkh;
import defpackage.mr6;
import defpackage.oo3;
import defpackage.or6;
import defpackage.p1c;
import defpackage.pr6;
import defpackage.rr6;
import defpackage.sr6;
import defpackage.t08;
import defpackage.tr6;
import defpackage.u1h;
import defpackage.wv6;
import defpackage.z0d;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderBeginSignInController extends CredentialProviderController<rr6, BeginSignInRequest, SignInCredential, sr6, or6> {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String TAG = "BeginSignIn";

    @k1b
    private static CredentialProviderBeginSignInController controller;
    public l63<sr6, or6> callback;

    @k1b
    private CancellationSignal cancellationSignal;

    @dza
    private final Context context;
    public Executor executor;

    @dza
    private final CredentialProviderBeginSignInController$resultReceiver$1 resultReceiver;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final CredentialProviderBeginSignInController getInstance(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            if (CredentialProviderBeginSignInController.controller == null) {
                CredentialProviderBeginSignInController.controller = new CredentialProviderBeginSignInController(context);
            }
            CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.controller;
            t08.checkNotNull(credentialProviderBeginSignInController);
            return credentialProviderBeginSignInController;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$invokePlayServices$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements dm6<u1h> {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(CredentialProviderBeginSignInController credentialProviderBeginSignInController) {
            t08.checkNotNullParameter(credentialProviderBeginSignInController, "this$0");
            credentialProviderBeginSignInController.getCallback().onError(new tr6(CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderBeginSignInController.this.getExecutor();
            final CredentialProviderBeginSignInController credentialProviderBeginSignInController = CredentialProviderBeginSignInController.this;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderBeginSignInController.AnonymousClass1.invoke$lambda$0(credentialProviderBeginSignInController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1] */
    public CredentialProviderBeginSignInController(@dza Context context) {
        super(context);
        t08.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, @dza Bundle bundle) {
                t08.checkNotNullParameter(bundle, "resultData");
                if (this.this$0.maybeReportErrorFromResultReceiver(bundle, new CredentialProviderBeginSignInController$resultReceiver$1$onReceiveResult$1(CredentialProviderBaseController.Companion), this.this$0.getExecutor(), this.this$0.getCallback(), this.this$0.cancellationSignal)) {
                    return;
                }
                this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i, (Intent) bundle.getParcelable(CredentialProviderBaseController.RESULT_DATA_TAG));
            }
        };
    }

    private final wv6 createGoogleIdCredential(SignInCredential signInCredential) {
        wv6.a aVar = new wv6.a();
        String id = signInCredential.getId();
        t08.checkNotNullExpressionValue(id, "response.id");
        wv6.a id2 = aVar.setId(id);
        String googleIdToken = signInCredential.getGoogleIdToken();
        t08.checkNotNull(googleIdToken);
        wv6.a idToken = id2.setIdToken(googleIdToken);
        if (signInCredential.getDisplayName() != null) {
            idToken.setDisplayName(signInCredential.getDisplayName());
        }
        if (signInCredential.getGivenName() != null) {
            idToken.setGivenName(signInCredential.getGivenName());
        }
        if (signInCredential.getFamilyName() != null) {
            idToken.setFamilyName(signInCredential.getFamilyName());
        }
        if (signInCredential.getPhoneNumber() != null) {
            idToken.setPhoneNumber(signInCredential.getPhoneNumber());
        }
        if (signInCredential.getProfilePictureUri() != null) {
            idToken.setProfilePictureUri(signInCredential.getProfilePictureUri());
        }
        return idToken.build();
    }

    @mkh(otherwise = 2)
    public static /* synthetic */ void getCallback$annotations() {
    }

    @mkh(otherwise = 2)
    private static /* synthetic */ void getCancellationSignal$annotations() {
    }

    @mkh(otherwise = 2)
    public static /* synthetic */ void getExecutor$annotations() {
    }

    @lb8
    @dza
    public static final CredentialProviderBeginSignInController getInstance(@dza Context context) {
        return Companion.getInstance(context);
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
        if (CredentialProviderController.maybeReportErrorResultCodeGet(i2, CredentialProviderBeginSignInController$handleResponse$1.INSTANCE, new CredentialProviderBeginSignInController$handleResponse$2(this), this.cancellationSignal)) {
            return;
        }
        try {
            SignInCredential signInCredentialFromIntent = Identity.getSignInClient(this.context).getSignInCredentialFromIntent(intent);
            t08.checkNotNullExpressionValue(signInCredentialFromIntent, "getSignInClient(context)…redentialFromIntent(data)");
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderBeginSignInController$handleResponse$3(this, convertResponseToCredentialManager(signInCredentialFromIntent)));
        } catch (ApiException e) {
            gdd.h hVar = new gdd.h();
            hVar.a = new tr6(e.getMessage());
            if (e.getStatusCode() == 16) {
                hVar.a = new mr6(e.getMessage());
            } else if (CredentialProviderBaseController.Companion.getRetryables().contains(Integer.valueOf(e.getStatusCode()))) {
                hVar.a = new pr6(e.getMessage());
            }
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderBeginSignInController$handleResponse$4(this, hVar));
        } catch (or6 e2) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderBeginSignInController$handleResponse$5(this, e2));
        } catch (Throwable th) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderBeginSignInController$handleResponse$6(this, new tr6(th.getMessage())));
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
    @mkh(otherwise = 4)
    public BeginSignInRequest convertRequestToPlayServices(@dza rr6 rr6Var) {
        t08.checkNotNullParameter(rr6Var, "request");
        return BeginSignInControllerUtility.Companion.constructBeginSignInRequest$credentials_play_services_auth_release(rr6Var, this.context);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @dza
    @mkh(otherwise = 4)
    public sr6 convertResponseToCredentialManager(@dza SignInCredential signInCredential) throws tr6 {
        f63 z0dVar;
        t08.checkNotNullParameter(signInCredential, "response");
        if (signInCredential.getPassword() != null) {
            String id = signInCredential.getId();
            t08.checkNotNullExpressionValue(id, "response.id");
            String password = signInCredential.getPassword();
            t08.checkNotNull(password);
            z0dVar = new p1c(id, password);
        } else if (signInCredential.getGoogleIdToken() != null) {
            z0dVar = createGoogleIdCredential(signInCredential);
        } else if (signInCredential.getPublicKeyCredential() != null) {
            z0dVar = new z0d(PublicKeyCredentialControllerUtility.Companion.toAssertPasskeyResponse(signInCredential));
        } else {
            Log.w(TAG, "Credential returned but no google Id or password or passkey found");
            z0dVar = null;
        }
        if (z0dVar != null) {
            return new sr6(z0dVar);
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
        BeginSignInRequest beginSignInRequestConvertRequestToPlayServices = convertRequestToPlayServices(rr6Var);
        Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
        intent.putExtra(CredentialProviderBaseController.REQUEST_TAG, beginSignInRequestConvertRequestToPlayServices);
        generateHiddenActivityIntent(this.resultReceiver, intent, CredentialProviderBaseController.BEGIN_SIGN_IN_TAG);
        try {
            this.context.startActivity(intent);
        } catch (Exception unused) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new AnonymousClass1());
        }
    }
}
