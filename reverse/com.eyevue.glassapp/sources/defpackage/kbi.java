package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class kbi extends BroadcastReceiver {
    public final WeakReference<Activity> a;
    public final TaskCompletionSource<AuthResult> b;
    public final FirebaseAuth c;
    public final FirebaseUser d;
    public final /* synthetic */ zai e;

    public kbi(zai zaiVar, Activity activity, TaskCompletionSource<AuthResult> taskCompletionSource, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        Objects.requireNonNull(zaiVar);
        this.e = zaiVar;
        this.a = new WeakReference<>(activity);
        this.b = taskCompletionSource;
        this.c = firebaseAuth;
        this.d = firebaseUser;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a.get() == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.b.setException(zzaen.zza(new Status(om5.y, "Activity that started the web operation is no longer alive; see logcat for details")));
            zai.a(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            if (qci.zzb(intent)) {
                this.b.setException(zzaen.zza(qci.zza(intent)));
                zai.a(context);
                return;
            } else {
                if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                    this.b.setException(zzaen.zza(jai.zza("WEB_CONTEXT_CANCELED")));
                    zai.a(context);
                    return;
                }
                return;
            }
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
            zai zaiVar = this.e;
            TaskCompletionSource<AuthResult> taskCompletionSource = this.b;
            this.c.signInWithCredential(zai.zza(intent)).addOnSuccessListener(new bbi(zaiVar, taskCompletionSource, context)).addOnFailureListener(new yai(zaiVar, taskCompletionSource, context));
            return;
        }
        if ("com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra)) {
            zai zaiVar2 = this.e;
            TaskCompletionSource<AuthResult> taskCompletionSource2 = this.b;
            this.d.linkWithCredential(zai.zza(intent)).addOnSuccessListener(new jbi(zaiVar2, taskCompletionSource2, context)).addOnFailureListener(new abi(zaiVar2, taskCompletionSource2, context));
        } else if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
            zai zaiVar3 = this.e;
            TaskCompletionSource<AuthResult> taskCompletionSource3 = this.b;
            this.d.reauthenticateAndRetrieveData(zai.zza(intent)).addOnSuccessListener(new lbi(zaiVar3, taskCompletionSource3, context)).addOnFailureListener(new ibi(zaiVar3, taskCompletionSource3, context));
        } else {
            this.b.setException(zzaen.zza(jai.zza("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + wja.d)));
        }
    }
}
