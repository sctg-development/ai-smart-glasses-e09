package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaen;
import com.google.android.gms.internal.p002firebaseauthapi.zzafz;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: loaded from: classes5.dex */
public class gbi {
    public static final String b = "gbi";
    public static final gbi c = new gbi();
    public String a;

    private gbi() {
    }

    public final Task<xdi> zza(final FirebaseAuth firebaseAuth, @l1b final String str, @l1b final Activity activity, final boolean z, boolean z2, boolean z3, final RecaptchaAction recaptchaAction) {
        q9i q9iVar = (q9i) firebaseAuth.getFirebaseAuthSettings();
        final sci sciVarZzc = sci.zzc();
        if (zzagl.zza(firebaseAuth.getApp()) || q9iVar.zze()) {
            return Tasks.forResult(new eei().zza());
        }
        String str2 = b;
        Log.i(str2, "ForceRecaptchaV2Flow from phoneAuthOptions = " + z2 + ", ForceRecaptchav2Flow from firebaseSettings = " + q9iVar.zzc());
        boolean z4 = z2 || q9iVar.zzc();
        final TaskCompletionSource<xdi> taskCompletionSource = new TaskCompletionSource<>();
        Task<String> taskZzb = sciVarZzc.zzb();
        if (taskZzb != null) {
            if (taskZzb.isSuccessful()) {
                return Tasks.forResult(new eei().zzc(taskZzb.getResult()).zza());
            }
            Log.e(str2, "Error in previous reCAPTCHAV2 flow: " + taskZzb.getException().getMessage());
            Log.e(str2, "Continuing with application verification as normal");
        }
        if (z4 || z3) {
            zza(firebaseAuth, str, activity, z, z4, sciVarZzc, taskCompletionSource);
        } else {
            final boolean z5 = false;
            firebaseAuth.initializeRecaptchaConfig().addOnCompleteListener(new OnCompleteListener() { // from class: m9i
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    gbi.zza(this.a, taskCompletionSource, firebaseAuth, recaptchaAction, str, activity, z, z5, sciVarZzc, task);
                }
            });
        }
        return taskCompletionSource.getTask();
    }

    public static gbi zza() {
        return c;
    }

    public static /* synthetic */ void zza(gbi gbiVar, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, RecaptchaAction recaptchaAction, String str, Activity activity, boolean z, boolean z2, sci sciVar, Task task) {
        if (!task.isSuccessful()) {
            Log.e(b, "Failed to initialize reCAPTCHA config: " + task.getException().getMessage());
        }
        if (firebaseAuth.zzb() != null && firebaseAuth.zzb().zzb("PHONE_PROVIDER")) {
            firebaseAuth.zzb().zza(firebaseAuth.getTenantId(), Boolean.FALSE, recaptchaAction).addOnSuccessListener(new idi(gbiVar, taskCompletionSource)).addOnFailureListener(new kci(gbiVar, firebaseAuth, str, activity, z, z2, sciVar, taskCompletionSource));
        } else {
            gbiVar.zza(firebaseAuth, str, activity, z, z2, sciVar, (TaskCompletionSource<xdi>) taskCompletionSource);
        }
    }

    public static /* synthetic */ void zza(gbi gbiVar, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, sci sciVar, Activity activity, Task task) {
        if (task.isSuccessful() && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new eei().zza(((IntegrityTokenResponse) task.getResult()).token()).zza());
            return;
        }
        String message = task.getException() == null ? "" : task.getException().getMessage();
        Log.e(b, "Play Integrity Token fetch failed, falling back to Recaptcha" + message);
        gbiVar.zza(firebaseAuth, sciVar, activity, taskCompletionSource);
    }

    private final void zza(FirebaseAuth firebaseAuth, sci sciVar, Activity activity, TaskCompletionSource<xdi> taskCompletionSource) {
        Task<String> task;
        if (activity == null) {
            taskCompletionSource.setException(new yl5());
            return;
        }
        sbi.zza(firebaseAuth.getApp().getApplicationContext(), firebaseAuth);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource<String> taskCompletionSource2 = new TaskCompletionSource<>();
        if (!zai.zza().zza(activity, taskCompletionSource2)) {
            task = Tasks.forException(zzaen.zza(new Status(17057, "reCAPTCHA flow already in progress")));
        } else {
            new zzafz(firebaseAuth, activity).zza();
            task = taskCompletionSource2.getTask();
        }
        task.addOnSuccessListener(new mdi(this, taskCompletionSource)).addOnFailureListener(new odi(this, taskCompletionSource));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(final FirebaseAuth firebaseAuth, String str, final Activity activity, boolean z, boolean z2, final sci sciVar, final TaskCompletionSource<xdi> taskCompletionSource) {
        Task<zzahr> taskZza;
        if (z && !z2) {
            IntegrityManager integrityManagerCreate = IntegrityManagerFactory.create(firebaseAuth.getApp().getApplicationContext());
            if (!TextUtils.isEmpty(this.a)) {
                taskZza = Tasks.forResult(new zzahr(this.a));
            } else {
                taskZza = firebaseAuth.zza();
            }
            taskZza.continueWithTask(firebaseAuth.zzf(), new zci(this, str, integrityManagerCreate)).addOnCompleteListener(new OnCompleteListener() { // from class: wci
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    gbi.zza(this.a, taskCompletionSource, firebaseAuth, sciVar, activity, task);
                }
            });
            return;
        }
        zza(firebaseAuth, sciVar, activity, taskCompletionSource);
    }

    public static boolean zza(Exception exc) {
        if (exc instanceof yl5) {
            return true;
        }
        return (exc instanceof vl5) && ((vl5) exc).getErrorCode().endsWith("UNAUTHORIZED_DOMAIN");
    }
}
