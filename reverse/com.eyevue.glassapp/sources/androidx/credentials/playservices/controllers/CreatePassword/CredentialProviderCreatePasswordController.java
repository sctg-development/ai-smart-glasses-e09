package androidx.credentials.playservices.controllers.CreatePassword;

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
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SignInPassword;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.f53;
import defpackage.k1b;
import defpackage.k53;
import defpackage.l53;
import defpackage.l63;
import defpackage.lb8;
import defpackage.mkh;
import defpackage.oo3;
import defpackage.t08;
import defpackage.t53;
import defpackage.u1h;
import defpackage.u53;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderCreatePasswordController extends CredentialProviderController<t53, SavePasswordRequest, u1h, k53, f53> {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String TAG = "CreatePassword";

    @k1b
    private static CredentialProviderCreatePasswordController controller;
    private l63<k53, f53> callback;

    @k1b
    private CancellationSignal cancellationSignal;

    @dza
    private final Context context;
    private Executor executor;

    @dza
    private final CredentialProviderCreatePasswordController$resultReceiver$1 resultReceiver;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final CredentialProviderCreatePasswordController getInstance(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            if (CredentialProviderCreatePasswordController.controller == null) {
                CredentialProviderCreatePasswordController.controller = new CredentialProviderCreatePasswordController(context);
            }
            CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.controller;
            t08.checkNotNull(credentialProviderCreatePasswordController);
            return credentialProviderCreatePasswordController;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$invokePlayServices$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements dm6<u1h> {
        public AnonymousClass1() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(CredentialProviderCreatePasswordController credentialProviderCreatePasswordController) {
            t08.checkNotNullParameter(credentialProviderCreatePasswordController, "this$0");
            l63 l63Var = credentialProviderCreatePasswordController.callback;
            if (l63Var == null) {
                t08.throwUninitializedPropertyAccessException("callback");
                l63Var = null;
            }
            l63Var.onError(new l53(CredentialProviderController.ERROR_MESSAGE_START_ACTIVITY_FAILED));
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = CredentialProviderCreatePasswordController.this.executor;
            if (executor == null) {
                t08.throwUninitializedPropertyAccessException("executor");
                executor = null;
            }
            final CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = CredentialProviderCreatePasswordController.this;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$invokePlayServices$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderCreatePasswordController.AnonymousClass1.invoke$lambda$0(credentialProviderCreatePasswordController);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1] */
    public CredentialProviderCreatePasswordController(@dza Context context) {
        super(context);
        t08.checkNotNullParameter(context, "context");
        this.context = context;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.resultReceiver = new ResultReceiver(handler) { // from class: androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController$resultReceiver$1
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, @dza Bundle bundle) {
                Executor executor;
                l63 l63Var;
                t08.checkNotNullParameter(bundle, "resultData");
                CredentialProviderCreatePasswordController credentialProviderCreatePasswordController = this.this$0;
                CredentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1 credentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1 = new CredentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1(CredentialProviderBaseController.Companion);
                Executor executor2 = this.this$0.executor;
                if (executor2 == null) {
                    t08.throwUninitializedPropertyAccessException("executor");
                    executor = null;
                } else {
                    executor = executor2;
                }
                l63 l63Var2 = this.this$0.callback;
                if (l63Var2 == null) {
                    t08.throwUninitializedPropertyAccessException("callback");
                    l63Var = null;
                } else {
                    l63Var = l63Var2;
                }
                if (credentialProviderCreatePasswordController.maybeReportErrorFromResultReceiver(bundle, credentialProviderCreatePasswordController$resultReceiver$1$onReceiveResult$1, executor, l63Var, this.this$0.cancellationSignal)) {
                    return;
                }
                this.this$0.handleResponse$credentials_play_services_auth_release(bundle.getInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG), i);
            }
        };
    }

    @mkh(otherwise = 2)
    private static /* synthetic */ void getCallback$annotations() {
    }

    @mkh(otherwise = 2)
    private static /* synthetic */ void getCancellationSignal$annotations() {
    }

    @lb8
    @dza
    public static final CredentialProviderCreatePasswordController getInstance(@dza Context context) {
        return Companion.getInstance(context);
    }

    public final void handleResponse$credentials_play_services_auth_release(int i, int i2) {
        if (i == CredentialProviderBaseController.getCONTROLLER_REQUEST_CODE()) {
            if (CredentialProviderController.maybeReportErrorResultCodeCreate(i2, CredentialProviderCreatePasswordController$handleResponse$1.INSTANCE, new CredentialProviderCreatePasswordController$handleResponse$2(this), this.cancellationSignal)) {
                return;
            }
            CredentialProviderController.cancelOrCallbackExceptionOrResult(this.cancellationSignal, new CredentialProviderCreatePasswordController$handleResponse$3(this, convertResponseToCredentialManager(u1h.a)));
            return;
        }
        Log.w(TAG, "Returned request code " + CredentialProviderBaseController.getCONTROLLER_REQUEST_CODE() + " which does not match what was given " + i);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @dza
    @mkh(otherwise = 4)
    public SavePasswordRequest convertRequestToPlayServices(@dza t53 t53Var) {
        t08.checkNotNullParameter(t53Var, "request");
        SavePasswordRequest savePasswordRequestBuild = SavePasswordRequest.builder().setSignInPassword(new SignInPassword(t53Var.getId(), t53Var.getPassword())).build();
        t08.checkNotNullExpressionValue(savePasswordRequestBuild, "builder().setSignInPassw…ssword)\n        ).build()");
        return savePasswordRequestBuild;
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @dza
    @mkh(otherwise = 4)
    public k53 convertResponseToCredentialManager(@dza u1h u1hVar) {
        t08.checkNotNullParameter(u1hVar, "response");
        return new u53();
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(@dza t53 t53Var, @dza l63<k53, f53> l63Var, @dza Executor executor, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(t53Var, "request");
        t08.checkNotNullParameter(l63Var, "callback");
        t08.checkNotNullParameter(executor, "executor");
        this.cancellationSignal = cancellationSignal;
        this.callback = l63Var;
        this.executor = executor;
        if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        SavePasswordRequest savePasswordRequestConvertRequestToPlayServices = convertRequestToPlayServices(t53Var);
        Intent intent = new Intent(this.context, (Class<?>) HiddenActivity.class);
        intent.putExtra(CredentialProviderBaseController.REQUEST_TAG, savePasswordRequestConvertRequestToPlayServices);
        generateHiddenActivityIntent(this.resultReceiver, intent, CredentialProviderBaseController.CREATE_PASSWORD_TAG);
        try {
            this.context.startActivity(intent);
        } catch (Exception unused) {
            CredentialProviderController.cancelOrCallbackExceptionOrResult(cancellationSignal, new AnonymousClass1());
        }
    }
}
