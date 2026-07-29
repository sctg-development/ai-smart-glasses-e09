package androidx.credentials.playservices.controllers;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import defpackage.ah8;
import defpackage.d53;
import defpackage.dm6;
import defpackage.dza;
import defpackage.f53;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.l53;
import defpackage.l63;
import defpackage.lb8;
import defpackage.mr6;
import defpackage.oo3;
import defpackage.or6;
import defpackage.t08;
import defpackage.tr6;
import defpackage.u1h;
import defpackage.wm6;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CredentialProviderController<T1, T2, R2, R1, E1> extends CredentialProviderBaseController {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    public static final String ERROR_MESSAGE_START_ACTIVITY_FAILED = "Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.";

    @dza
    private final Context context;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        public final void cancelOrCallbackExceptionOrResult(@k1b CancellationSignal cancellationSignal, @dza dm6<u1h> dm6Var) {
            t08.checkNotNullParameter(dm6Var, "onResultOrException");
            if (CredentialProviderPlayServicesImpl.Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            dm6Var.invoke();
        }

        @dza
        public final String generateErrorStringCanceled$credentials_play_services_auth_release() {
            return "activity is cancelled by the user.";
        }

        @dza
        public final String generateErrorStringUnknown$credentials_play_services_auth_release(int i) {
            return "activity with result code: " + i + " indicating not RESULT_OK";
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, l53] */
        /* JADX WARN: Type inference failed for: r4v4, types: [T, d53] */
        @lb8
        public final boolean maybeReportErrorResultCodeCreate(int i, @dza wm6<? super CancellationSignal, ? super dm6<u1h>, u1h> wm6Var, @dza gm6<? super f53, u1h> gm6Var, @k1b CancellationSignal cancellationSignal) {
            t08.checkNotNullParameter(wm6Var, "cancelOnError");
            t08.checkNotNullParameter(gm6Var, "onError");
            if (i == -1) {
                return false;
            }
            gdd.h hVar = new gdd.h();
            hVar.a = new l53(generateErrorStringUnknown$credentials_play_services_auth_release(i));
            if (i == 0) {
                hVar.a = new d53(generateErrorStringCanceled$credentials_play_services_auth_release());
            }
            wm6Var.invoke(cancellationSignal, new CredentialProviderController$Companion$maybeReportErrorResultCodeCreate$1(gm6Var, hVar));
            return true;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, tr6] */
        /* JADX WARN: Type inference failed for: r4v4, types: [T, mr6] */
        @lb8
        public final boolean maybeReportErrorResultCodeGet(int i, @dza wm6<? super CancellationSignal, ? super dm6<u1h>, u1h> wm6Var, @dza gm6<? super or6, u1h> gm6Var, @k1b CancellationSignal cancellationSignal) {
            t08.checkNotNullParameter(wm6Var, "cancelOnError");
            t08.checkNotNullParameter(gm6Var, "onError");
            if (i == -1) {
                return false;
            }
            gdd.h hVar = new gdd.h();
            hVar.a = new tr6(generateErrorStringUnknown$credentials_play_services_auth_release(i));
            if (i == 0) {
                hVar.a = new mr6(generateErrorStringCanceled$credentials_play_services_auth_release());
            }
            wm6Var.invoke(cancellationSignal, new CredentialProviderController$Companion$maybeReportErrorResultCodeGet$1(gm6Var, hVar));
            return true;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.controllers.CredentialProviderController$maybeReportErrorFromResultReceiver$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements dm6<u1h> {
        final /* synthetic */ l63<R1, E1> $callback;
        final /* synthetic */ E1 $exception;
        final /* synthetic */ Executor $executor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Executor executor, l63<R1, E1> l63Var, E1 e1) {
            super(0);
            this.$executor = executor;
            this.$callback = l63Var;
            this.$exception = e1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(l63 l63Var, Object obj) {
            t08.checkNotNullParameter(l63Var, "$callback");
            t08.checkNotNullParameter(obj, "$exception");
            l63Var.onError(obj);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Executor executor = this.$executor;
            final l63<R1, E1> l63Var = this.$callback;
            final E1 e1 = this.$exception;
            executor.execute(new Runnable() { // from class: androidx.credentials.playservices.controllers.CredentialProviderController$maybeReportErrorFromResultReceiver$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CredentialProviderController.AnonymousClass1.invoke$lambda$0(l63Var, e1);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderController(@dza Context context) {
        super(context);
        t08.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @lb8
    public static final void cancelOrCallbackExceptionOrResult(@k1b CancellationSignal cancellationSignal, @dza dm6<u1h> dm6Var) {
        Companion.cancelOrCallbackExceptionOrResult(cancellationSignal, dm6Var);
    }

    @lb8
    public static final boolean maybeReportErrorResultCodeCreate(int i, @dza wm6<? super CancellationSignal, ? super dm6<u1h>, u1h> wm6Var, @dza gm6<? super f53, u1h> gm6Var, @k1b CancellationSignal cancellationSignal) {
        return Companion.maybeReportErrorResultCodeCreate(i, wm6Var, gm6Var, cancellationSignal);
    }

    @lb8
    public static final boolean maybeReportErrorResultCodeGet(int i, @dza wm6<? super CancellationSignal, ? super dm6<u1h>, u1h> wm6Var, @dza gm6<? super or6, u1h> gm6Var, @k1b CancellationSignal cancellationSignal) {
        return Companion.maybeReportErrorResultCodeGet(i, wm6Var, gm6Var, cancellationSignal);
    }

    @dza
    public abstract T2 convertRequestToPlayServices(@dza T1 t1);

    @dza
    public abstract R1 convertResponseToCredentialManager(@dza R2 r2);

    public abstract void invokePlayServices(@dza T1 t1, @dza l63<R1, E1> l63Var, @dza Executor executor, @k1b CancellationSignal cancellationSignal);

    public final boolean maybeReportErrorFromResultReceiver(@dza Bundle bundle, @dza wm6<? super String, ? super String, ? extends E1> wm6Var, @dza Executor executor, @dza l63<R1, E1> l63Var, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(bundle, "resultData");
        t08.checkNotNullParameter(wm6Var, "conversionFn");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (!bundle.getBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG)) {
            return false;
        }
        cancelOrCallbackExceptionOrResult(cancellationSignal, new AnonymousClass1(executor, l63Var, wm6Var.invoke(bundle.getString(CredentialProviderBaseController.EXCEPTION_TYPE_TAG), bundle.getString(CredentialProviderBaseController.EXCEPTION_MESSAGE_TAG))));
        return true;
    }
}
