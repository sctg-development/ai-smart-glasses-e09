package com.google.android.recaptcha;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.internal.zzcq;
import com.google.android.recaptcha.internal.zzdc;
import defpackage.bkd;
import defpackage.dza;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lb8;
import defpackage.lpd;
import defpackage.opd;
import defpackage.qz3;
import defpackage.uy2;
import defpackage.w08;

/* JADX INFO: loaded from: classes4.dex */
public final class Recaptcha {

    @dza
    public static final Recaptcha INSTANCE = new Recaptcha();

    private Recaptcha() {
    }

    @lb8
    @dza
    public static final Task<RecaptchaTasksClient> fetchTaskClient(@kya Application application, @kya String str) {
        return zzcq.zze(application, str);
    }

    @kya
    /* JADX INFO: renamed from: getClient-BWLJW6A$default, reason: not valid java name */
    public static /* synthetic */ Object m1050getClientBWLJW6A$default(@kya Recaptcha recaptcha, @kya Application application, @kya String str, long j, @kya uy2 uy2Var, int i, @kya Object obj) {
        if ((i & 4) != 0) {
            j = 10000;
        }
        return recaptcha.m1051getClientBWLJW6A(application, str, j, uy2Var);
    }

    @lb8
    @qz3(message = "Use fetchTaskClient(Application, siteKey) instead.", replaceWith = @bkd(expression = "fetchTaskClient", imports = {}))
    @dza
    public static final Task<RecaptchaTasksClient> getTasksClient(@kya Application application, @kya String str) {
        return zzcq.zzc(application, str, 10000L);
    }

    @l1b
    public final Object fetchClient(@kya Application application, @kya String str, @kya uy2<? super RecaptchaClient> uy2Var) {
        return zzcq.zzd(application, str, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @qz3(message = "Use fetchClient(Application, siteKey) instead.", replaceWith = @bkd(expression = "fetchClient", imports = {}))
    @l1b
    /* JADX INFO: renamed from: getClient-BWLJW6A, reason: not valid java name */
    public final Object m1051getClientBWLJW6A(@kya Application application, @kya String str, long j, @kya uy2<? super lpd<? extends RecaptchaClient>> uy2Var) {
        Recaptcha$getClient$1 recaptcha$getClient$1;
        if (uy2Var instanceof Recaptcha$getClient$1) {
            recaptcha$getClient$1 = (Recaptcha$getClient$1) uy2Var;
            int i = recaptcha$getClient$1.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                recaptcha$getClient$1.zzc = i - Integer.MIN_VALUE;
            } else {
                recaptcha$getClient$1 = new Recaptcha$getClient$1(this, uy2Var);
            }
        } else {
            recaptcha$getClient$1 = new Recaptcha$getClient$1(this, uy2Var);
        }
        Object objZzb = recaptcha$getClient$1.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = recaptcha$getClient$1.zzc;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objZzb);
                lpd.a aVar = lpd.b;
                recaptcha$getClient$1.zzc = 1;
                objZzb = zzcq.zzb(application, str, j, recaptcha$getClient$1);
                if (objZzb == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(objZzb);
            }
            return lpd.m3125constructorimpl((zzdc) objZzb);
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            return lpd.m3125constructorimpl(opd.createFailure(th));
        }
    }

    @lb8
    @qz3(message = "Use fetchTaskClient(Application, siteKey) instead", replaceWith = @bkd(expression = "fetchTaskClient", imports = {}))
    @dza
    public static final Task<RecaptchaTasksClient> getTasksClient(@kya Application application, @kya String str, long j) {
        return zzcq.zzc(application, str, j);
    }
}
