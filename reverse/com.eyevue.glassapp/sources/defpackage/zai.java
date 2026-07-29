package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.zze;

/* JADX INFO: loaded from: classes5.dex */
public final class zai {
    public static zai c;
    public boolean a = false;
    public BroadcastReceiver b;

    private zai() {
    }

    @mkh
    public static void a(Context context) {
        zai zaiVar = c;
        zaiVar.a = false;
        if (zaiVar.b != null) {
            yz8.getInstance(context).unregisterReceiver(c.b);
        }
        c.b = null;
    }

    public static /* synthetic */ void b(zai zaiVar, Intent intent, TaskCompletionSource taskCompletionSource, Context context) {
        taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
        a(context);
    }

    private static AuthCredential zza(Intent intent) {
        Preconditions.checkNotNull(intent);
        return zze.zza(((zzajb) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.firebase.auth.internal.VERIFY_ASSERTION_REQUEST", zzajb.CREATOR)).zzc(true));
    }

    public static zai zza() {
        if (c == null) {
            c = new zai();
        }
        return c;
    }

    private final void zza(Activity activity, BroadcastReceiver broadcastReceiver) {
        this.b = broadcastReceiver;
        yz8.getInstance(activity).registerReceiver(broadcastReceiver, new IntentFilter("com.google.firebase.auth.ACTION_RECEIVE_FIREBASE_AUTH_INTENT"));
    }

    public final boolean zza(Activity activity, TaskCompletionSource<AuthResult> taskCompletionSource, FirebaseAuth firebaseAuth) {
        return zza(activity, taskCompletionSource, firebaseAuth, null);
    }

    public final boolean zza(Activity activity, TaskCompletionSource<AuthResult> taskCompletionSource, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (this.a) {
            return false;
        }
        zza(activity, new kbi(this, activity, taskCompletionSource, firebaseAuth, firebaseUser));
        this.a = true;
        return true;
    }

    public final boolean zza(Activity activity, TaskCompletionSource<String> taskCompletionSource) {
        if (this.a) {
            return false;
        }
        zza(activity, new mbi(this, activity, taskCompletionSource));
        this.a = true;
        return true;
    }
}
