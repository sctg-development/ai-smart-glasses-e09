package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@smd(16)
@nrf({"ObsoleteSdkInt"})
public final class m63 implements k63 {

    @dza
    public static final a c = new a(null);

    @dza
    public static final String d = "android.settings.CREDENTIAL_PROVIDER";

    @dza
    public final Context b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public m63(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // defpackage.k63
    public void clearCredentialStateAsync(@dza rz1 rz1Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<Void, oz1> l63Var) {
        t08.checkNotNullParameter(rz1Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        o63 bestAvailableProvider = p63.a.getBestAvailableProvider(this.b);
        if (bestAvailableProvider == null) {
            l63Var.onError(new qz1("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            bestAvailableProvider.onClearCredential(rz1Var, cancellationSignal, executor, l63Var);
        }
    }

    @Override // defpackage.k63
    public void createCredentialAsync(@dza Context context, @dza j53 j53Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<k53, f53> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(j53Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        o63 bestAvailableProvider = p63.a.getBestAvailableProvider(this.b);
        if (bestAvailableProvider == null) {
            l63Var.onError(new i53("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            bestAvailableProvider.onCreateCredential(context, j53Var, cancellationSignal, executor, l63Var);
        }
    }

    @Override // defpackage.k63
    @smd(34)
    @dza
    public PendingIntent createSettingsPendingIntent() {
        Intent intent = new Intent(d);
        intent.setData(Uri.parse("package:" + this.b.getPackageName()));
        PendingIntent activity = PendingIntent.getActivity(this.b, 0, intent, 67108864);
        t08.checkNotNullExpressionValue(activity, "getActivity(context, 0, …ingIntent.FLAG_IMMUTABLE)");
        return activity;
    }

    @Override // defpackage.k63
    public void getCredentialAsync(@dza Context context, @dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        o63 bestAvailableProvider = p63.a.getBestAvailableProvider(this.b);
        if (bestAvailableProvider == null) {
            l63Var.onError(new qr6("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
        } else {
            bestAvailableProvider.onGetCredential(context, rr6Var, cancellationSignal, executor, l63Var);
        }
    }

    @Override // defpackage.k63
    @smd(34)
    public void prepareGetCredentialAsync(@dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<qsc, or6> l63Var) {
        t08.checkNotNullParameter(rr6Var, "request");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        p63.a.getUAndAboveProvider(this.b).onPrepareCredential(rr6Var, cancellationSignal, executor, l63Var);
    }

    @Override // defpackage.k63
    @smd(34)
    public void getCredentialAsync(@dza Context context, @dza qsc.b bVar, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(bVar, "pendingGetCredentialHandle");
        t08.checkNotNullParameter(executor, "executor");
        t08.checkNotNullParameter(l63Var, "callback");
        p63.a.getUAndAboveProvider(context).onGetCredential(context, bVar, cancellationSignal, executor, l63Var);
    }
}
