package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzac;
import com.google.android.gms.internal.p002firebaseauthapi.zzahs;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaTasksClient;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class eci {
    public final Object a;
    public final Map<String, Task<RecaptchaTasksClient>> b;

    @l1b
    public zzahs c;
    public jl5 d;
    public FirebaseAuth e;
    public zbi f;

    public eci(jl5 jl5Var, FirebaseAuth firebaseAuth) {
        this(jl5Var, firebaseAuth, new cci());
    }

    public static /* synthetic */ void a(eci eciVar, zzahs zzahsVar, Task task, String str) {
        synchronized (eciVar.a) {
            eciVar.c = zzahsVar;
            eciVar.b.put(str, task);
        }
    }

    @l1b
    private final Task<RecaptchaTasksClient> zzc(String str) {
        Task<RecaptchaTasksClient> task;
        synchronized (this.a) {
            task = this.b.get(str);
        }
        return task;
    }

    private static String zzd(@l1b String str) {
        return zzac.zzc(str) ? "*" : str;
    }

    public final Task<String> zza(@l1b String str, Boolean bool, RecaptchaAction recaptchaAction) {
        String strZzd = zzd(str);
        Task<RecaptchaTasksClient> taskZzc = zzc(strZzd);
        if (bool.booleanValue() || taskZzc == null) {
            taskZzc = zza(strZzd, bool);
        }
        return taskZzc.continueWithTask(new gci(this, recaptchaAction));
    }

    public final boolean zzb(String str) {
        boolean z;
        synchronized (this.a) {
            try {
                zzahs zzahsVar = this.c;
                z = zzahsVar != null && zzahsVar.zzc(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    private eci(jl5 jl5Var, FirebaseAuth firebaseAuth, zbi zbiVar) {
        this.a = new Object();
        this.b = new HashMap();
        this.d = jl5Var;
        this.e = firebaseAuth;
        this.f = zbiVar;
    }

    public final Task<RecaptchaTasksClient> zza(@l1b String str, Boolean bool) {
        Task<RecaptchaTasksClient> taskZzc;
        String strZzd = zzd(str);
        return (bool.booleanValue() || (taskZzc = zzc(strZzd)) == null) ? this.e.zza("RECAPTCHA_ENTERPRISE").continueWithTask(new dci(this, strZzd)) : taskZzc;
    }

    public final boolean zza(String str) {
        String strZzb;
        Preconditions.checkNotNull(str);
        zzahs zzahsVar = this.c;
        if (zzahsVar == null || (strZzb = zzahsVar.zzb(str)) == null) {
            return false;
        }
        return strZzb.equals("AUDIT");
    }
}
