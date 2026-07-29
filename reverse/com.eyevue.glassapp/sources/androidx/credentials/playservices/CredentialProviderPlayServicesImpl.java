package androidx.credentials.playservices;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.controllers.BeginSignIn.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.CreatePassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.GetSignInIntent.CredentialProviderGetSignInIntentController;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.f53;
import defpackage.fpd;
import defpackage.gm6;
import defpackage.j53;
import defpackage.k1b;
import defpackage.k53;
import defpackage.l63;
import defpackage.mkh;
import defpackage.n63;
import defpackage.o63;
import defpackage.oo3;
import defpackage.or6;
import defpackage.oz1;
import defpackage.rr6;
import defpackage.rs6;
import defpackage.rz1;
import defpackage.sr6;
import defpackage.t08;
import defpackage.t53;
import defpackage.u1h;
import defpackage.x53;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class CredentialProviderPlayServicesImpl implements o63 {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String TAG = "PlayServicesImpl";

    @dza
    private final Context context;

    @dza
    private GoogleApiAvailability googleApiAvailability;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public final boolean cancellationReviewer$credentials_play_services_auth_release(@k1b CancellationSignal cancellationSignal) {
            if (cancellationSignal == null) {
                Log.i(CredentialProviderPlayServicesImpl.TAG, "No cancellationSignal found");
                return false;
            }
            if (!cancellationSignal.isCanceled()) {
                return false;
            }
            Log.i(CredentialProviderPlayServicesImpl.TAG, "the flow has been canceled");
            return true;
        }

        public final void cancellationReviewerWithCallback$credentials_play_services_auth_release(@k1b CancellationSignal cancellationSignal, @dza dm6<u1h> dm6Var) {
            t08.checkNotNullParameter(dm6Var, "callback");
            if (cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            dm6Var.invoke();
        }

        public final boolean isGetSignInIntentRequest$credentials_play_services_auth_release(@dza rr6 rr6Var) {
            t08.checkNotNullParameter(rr6Var, "request");
            Iterator<n63> it = rr6Var.getCredentialOptions().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof rs6) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements gm6<Void, u1h> {
        final /* synthetic */ l63<Void, oz1> $callback;
        final /* synthetic */ CancellationSignal $cancellationSignal;
        final /* synthetic */ Executor $executor;

        /* JADX INFO: renamed from: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C01241 extends ah8 implements dm6<u1h> {
            final /* synthetic */ l63<Void, oz1> $callback;
            final /* synthetic */ Executor $executor;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01241(Executor executor, l63<Void, oz1> l63Var) {
                super(0);
                this.$executor = executor;
                this.$callback = l63Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$0(l63 l63Var) {
                t08.checkNotNullParameter(l63Var, "$callback");
                l63Var.onResult(null);
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Log.i(CredentialProviderPlayServicesImpl.TAG, "During clear credential, signed out successfully!");
                Executor executor = this.$executor;
                final l63<Void, oz1> l63Var = this.$callback;
                executor.execute(new Runnable() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$onClearCredential$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CredentialProviderPlayServicesImpl.AnonymousClass1.C01241.invoke$lambda$0(l63Var);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CancellationSignal cancellationSignal, Executor executor, l63<Void, oz1> l63Var) {
            super(1);
            this.$cancellationSignal = cancellationSignal;
            this.$executor = executor;
            this.$callback = l63Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Void r1) {
            invoke2(r1);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Void r5) {
            CredentialProviderPlayServicesImpl.Companion.cancellationReviewerWithCallback$credentials_play_services_auth_release(this.$cancellationSignal, new C01241(this.$executor, this.$callback));
        }
    }

    public CredentialProviderPlayServicesImpl(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.context = context;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        t08.checkNotNullExpressionValue(googleApiAvailability, "getInstance()");
        this.googleApiAvailability = googleApiAvailability;
    }

    @mkh
    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    private final int isGooglePlayServicesAvailable(Context context) {
        return this.googleApiAvailability.isGooglePlayServicesAvailable(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$0(gm6 gm6Var, Object obj) {
        t08.checkNotNullParameter(gm6Var, "$tmp0");
        gm6Var.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, l63 l63Var, Exception exc) {
        t08.checkNotNullParameter(credentialProviderPlayServicesImpl, "this$0");
        t08.checkNotNullParameter(executor, "$executor");
        t08.checkNotNullParameter(l63Var, "$callback");
        t08.checkNotNullParameter(exc, "e");
        Companion.cancellationReviewerWithCallback$credentials_play_services_auth_release(cancellationSignal, new CredentialProviderPlayServicesImpl$onClearCredential$2$1$1(exc, executor, l63Var));
    }

    @dza
    public final GoogleApiAvailability getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // defpackage.o63
    public boolean isAvailableOnDevice() {
        return isGooglePlayServicesAvailable(this.context) == 0;
    }

    @Override // defpackage.o63
    public void onClearCredential(@dza rz1 rz1Var, @k1b final CancellationSignal cancellationSignal, @dza final Executor executor, @dza final l63<Void, oz1> l63Var) {
        t08.checkNotNullParameter(rz1Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        Task<Void> taskSignOut = Identity.getSignInClient(this.context).signOut();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(cancellationSignal, executor, l63Var);
        taskSignOut.addOnSuccessListener(new OnSuccessListener() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0(anonymousClass1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: androidx.credentials.playservices.CredentialProviderPlayServicesImpl$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$2(this.f$0, cancellationSignal, executor, l63Var, exc);
            }
        });
    }

    @Override // defpackage.o63
    public void onCreateCredential(@dza Context context, @dza j53 j53Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<k53, f53> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(j53Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        if (Companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (j53Var instanceof t53) {
            CredentialProviderCreatePasswordController.Companion.getInstance(context).invokePlayServices((t53) j53Var, l63Var, executor, cancellationSignal);
        } else {
            if (!(j53Var instanceof x53)) {
                throw new UnsupportedOperationException("Create Credential request is unsupported, not password or publickeycredential");
            }
            CredentialProviderCreatePublicKeyCredentialController.Companion.getInstance(context).invokePlayServices((x53) j53Var, l63Var, executor, cancellationSignal);
        }
    }

    @Override // defpackage.o63
    public void onGetCredential(@dza Context context, @dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        Companion companion = Companion;
        if (companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (companion.isGetSignInIntentRequest$credentials_play_services_auth_release(rr6Var)) {
            new CredentialProviderGetSignInIntentController(context).invokePlayServices(rr6Var, l63Var, executor, cancellationSignal);
        } else {
            new CredentialProviderBeginSignInController(context).invokePlayServices(rr6Var, l63Var, executor, cancellationSignal);
        }
    }

    public final void setGoogleApiAvailability(@dza GoogleApiAvailability googleApiAvailability) {
        t08.checkNotNullParameter(googleApiAvailability, "<set-?>");
        this.googleApiAvailability = googleApiAvailability;
    }
}
