package defpackage;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes5.dex */
public abstract class vbi<T> {
    public static /* synthetic */ Task a(RecaptchaAction recaptchaAction, FirebaseAuth firebaseAuth, String str, Continuation continuation, Task task) throws Exception {
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exc = (Exception) Preconditions.checkNotNull(task.getException());
        if (zzaen.zzd(exc)) {
            if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action " + String.valueOf(recaptchaAction));
            }
            if (firebaseAuth.zzb() == null) {
                firebaseAuth.zza(new eci(firebaseAuth.getApp(), firebaseAuth));
            }
            return zza(firebaseAuth.zzb(), recaptchaAction, str, continuation);
        }
        Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exc.getMessage());
        return Tasks.forException(exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> Task<T> zza(eci eciVar, RecaptchaAction recaptchaAction, @l1b String str, Continuation<String, Task<T>> continuation) {
        Task<String> taskZza = eciVar.zza(str, Boolean.FALSE, recaptchaAction);
        return taskZza.continueWithTask(continuation).continueWithTask(new aci(str, eciVar, recaptchaAction, continuation));
    }

    public abstract Task<T> zza(@l1b String str);

    public final Task<T> zza(final FirebaseAuth firebaseAuth, @l1b final String str, final RecaptchaAction recaptchaAction, String str2) {
        final Continuation continuation = new Continuation() { // from class: xbi
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                vbi vbiVar = this.a;
                if (task.isSuccessful()) {
                    return vbiVar.zza((String) task.getResult());
                }
                Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + ((Exception) Preconditions.checkNotNull(task.getException())).getMessage() + "\n\n Failing open with a fake token.");
                return vbiVar.zza("NO_RECAPTCHA");
            }
        };
        eci eciVarZzb = firebaseAuth.zzb();
        if (eciVarZzb != null && eciVarZzb.zzb(str2)) {
            return zza(eciVarZzb, recaptchaAction, str, continuation);
        }
        return (Task<T>) zza(null).continueWithTask(new Continuation() { // from class: ybi
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return vbi.a(recaptchaAction, firebaseAuth, str, continuation, task);
            }
        });
    }
}
