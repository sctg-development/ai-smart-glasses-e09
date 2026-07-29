package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class mbi extends BroadcastReceiver {
    public final WeakReference<Activity> a;
    public final TaskCompletionSource<String> b;
    public final /* synthetic */ zai c;

    public mbi(zai zaiVar, Activity activity, TaskCompletionSource<String> taskCompletionSource) {
        Objects.requireNonNull(zaiVar);
        this.c = zaiVar;
        this.a = new WeakReference<>(activity);
        this.b = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a.get() == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            this.b.setException(zzaen.zza(new Status(om5.y, "Activity that started the web operation is no longer alive; see logcat for details")));
            zai.a(context);
            return;
        }
        if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
            if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
                zai.b(this.c, intent, this.b, context);
                return;
            }
            this.b.setException(zzaen.zza(jai.zza("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + wja.d)));
            return;
        }
        if (qci.zzb(intent)) {
            this.b.setException(zzaen.zza(qci.zza(intent)));
            zai.a(context);
        } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
            this.b.setException(zzaen.zza(jai.zza("WEB_CONTEXT_CANCELED")));
            zai.a(context);
        }
    }
}
