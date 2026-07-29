package defpackage;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;

/* JADX INFO: loaded from: classes5.dex */
public final class aci implements Continuation<Object, Task<Object>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ eci b;
    public final /* synthetic */ RecaptchaAction c;
    public final /* synthetic */ Continuation d;

    public aci(String str, eci eciVar, RecaptchaAction recaptchaAction, Continuation continuation) {
        this.a = str;
        this.b = eciVar;
        this.c = recaptchaAction;
        this.d = continuation;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<Object> then(Task<Object> task) throws Exception {
        if (task.isSuccessful() || !zzaen.zzc((Exception) Preconditions.checkNotNull(task.getException()))) {
            return task;
        }
        if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
            Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + this.a);
        }
        return this.b.zza(this.a, Boolean.TRUE, this.c).continueWithTask(this.d);
    }
}
