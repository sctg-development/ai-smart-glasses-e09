package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/* JADX INFO: loaded from: classes5.dex */
public final class sci {
    public static final sci c = new sci();
    public final sbi a;
    public final zai b;

    private sci() {
        this(sbi.zzc(), zai.zza());
    }

    public static sci zzc() {
        return c;
    }

    public final Task<AuthResult> zza() {
        return this.a.zza();
    }

    public final Task<String> zzb() {
        return this.a.zzb();
    }

    @mkh
    private sci(sbi sbiVar, zai zaiVar) {
        this.a = sbiVar;
        this.b = zaiVar;
    }

    public final void zza(Context context) {
        this.a.zza(context);
    }

    public final void zza(FirebaseAuth firebaseAuth) {
        this.a.zza(firebaseAuth);
    }

    public final boolean zza(Activity activity, TaskCompletionSource<AuthResult> taskCompletionSource, FirebaseAuth firebaseAuth) {
        return this.b.zza(activity, taskCompletionSource, firebaseAuth);
    }

    public final boolean zza(Activity activity, TaskCompletionSource<AuthResult> taskCompletionSource, FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        return this.b.zza(activity, taskCompletionSource, firebaseAuth, firebaseUser);
    }
}
