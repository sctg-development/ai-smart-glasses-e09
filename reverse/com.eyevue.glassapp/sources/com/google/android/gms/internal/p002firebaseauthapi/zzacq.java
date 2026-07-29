package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzab;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzah;
import com.google.firebase.auth.internal.zzam;
import defpackage.am5;
import defpackage.bei;
import defpackage.ete;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.om5;
import defpackage.r8;
import defpackage.rbi;
import defpackage.rci;
import defpackage.sfg;
import defpackage.vai;
import defpackage.vbc;
import defpackage.xai;
import defpackage.xs6;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class zzacq extends zzafo {
    public zzacq(jl5 jl5Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzaeo(jl5Var, scheduledExecutorService);
        this.zzb = executor;
    }

    public final Task<Void> zza(jl5 jl5Var, String str, @l1b String str2) {
        return zza((zzacp) new zzacp(str, str2).zza(jl5Var));
    }

    public final Task<r8> zzb(jl5 jl5Var, String str, @l1b String str2) {
        return zza((zzacs) new zzacs(str, str2).zza(jl5Var));
    }

    public final Task<ete> zzc(jl5 jl5Var, String str, @l1b String str2) {
        return zza((zzacw) new zzacw(str, str2).zza(jl5Var));
    }

    public final Task<Void> zzd(jl5 jl5Var, FirebaseUser firebaseUser, String str, rci rciVar) {
        return zza((zzaeg) new zzaeg(str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, String str, String str2, @l1b String str3) {
        return zza((zzacr) new zzacr(str, str2, str3).zza(jl5Var));
    }

    public final Task<Void> zzb(jl5 jl5Var, FirebaseUser firebaseUser, AuthCredential authCredential, @l1b String str, rci rciVar) {
        return zza((zzadg) new zzadg(authCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<AuthResult> zzc(jl5 jl5Var, FirebaseUser firebaseUser, AuthCredential authCredential, @l1b String str, rci rciVar) {
        return zza((zzadf) new zzadf(authCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, String str, String str2, String str3, @l1b String str4, bei beiVar) {
        return zza((zzacu) new zzacu(str, str2, str3, str4).zza(jl5Var).zza(beiVar));
    }

    public final Task<String> zzd(jl5 jl5Var, String str, @l1b String str2) {
        return zza((zzaek) new zzaek(str, str2).zza(jl5Var));
    }

    public final Task<AuthResult> zzb(jl5 jl5Var, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, @l1b String str, rci rciVar) {
        return zza((zzadh) new zzadh(emailAuthCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zzc(jl5 jl5Var, FirebaseUser firebaseUser, String str, rci rciVar) {
        return zza((zzaed) new zzaed(str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    @kya
    public final Task<Void> zza(FirebaseUser firebaseUser, xai xaiVar) {
        return zza((zzact) new zzact().zza(firebaseUser).zza(xaiVar).zza((vai) xaiVar));
    }

    public final Task<Void> zza(jl5 jl5Var, vbc vbcVar, FirebaseUser firebaseUser, @l1b String str, bei beiVar) {
        zzagb.zza();
        zzacv zzacvVar = new zzacv(vbcVar, firebaseUser.zze(), str, null);
        zzacvVar.zza(jl5Var).zza(beiVar);
        return zza(zzacvVar);
    }

    public final Task<AuthResult> zzb(jl5 jl5Var, FirebaseUser firebaseUser, String str, String str2, @l1b String str3, @l1b String str4, rci rciVar) {
        return zza((zzadj) new zzadj(str, str2, str3, str4).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, sfg sfgVar, FirebaseUser firebaseUser, @l1b String str, @l1b String str2, bei beiVar) {
        zzacv zzacvVar = new zzacv(sfgVar, firebaseUser.zze(), str, str2);
        zzacvVar.zza(jl5Var).zza(beiVar);
        return zza(zzacvVar);
    }

    public final Task<AuthResult> zzb(jl5 jl5Var, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, @l1b String str, rci rciVar) {
        zzagb.zza();
        return zza((zzadl) new zzadl(phoneAuthCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, @l1b FirebaseUser firebaseUser, vbc vbcVar, String str, bei beiVar) {
        zzagb.zza();
        zzacy zzacyVar = new zzacy(vbcVar, str, null);
        zzacyVar.zza(jl5Var).zza(beiVar);
        if (firebaseUser != null) {
            zzacyVar.zza(firebaseUser);
        }
        return zza(zzacyVar);
    }

    public final Task<Void> zzb(jl5 jl5Var, String str, ActionCodeSettings actionCodeSettings, @l1b String str2, @l1b String str3) {
        actionCodeSettings.zza(6);
        return zza((zzadp) new zzadp(str, actionCodeSettings, str2, str3, "sendSignInLinkToEmail").zza(jl5Var));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, @l1b FirebaseUser firebaseUser, sfg sfgVar, String str, @l1b String str2, bei beiVar) {
        zzacy zzacyVar = new zzacy(sfgVar, str, str2);
        zzacyVar.zza(jl5Var).zza(beiVar);
        if (firebaseUser != null) {
            zzacyVar.zza(firebaseUser);
        }
        return zza(zzacyVar);
    }

    public final Task<AuthResult> zzb(jl5 jl5Var, String str, String str2, @l1b String str3, @l1b String str4, bei beiVar) {
        return zza((zzadw) new zzadw(str, str2, str3, str4).zza(jl5Var).zza(beiVar));
    }

    public final Task<xs6> zza(jl5 jl5Var, FirebaseUser firebaseUser, String str, rci rciVar) {
        return zza((zzacx) new zzacx(str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<AuthResult> zzb(jl5 jl5Var, FirebaseUser firebaseUser, String str, rci rciVar) {
        Preconditions.checkNotNull(jl5Var);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(rciVar);
        List<String> listZzg = firebaseUser.zzg();
        if ((listZzg != null && !listZzg.contains(str)) || firebaseUser.isAnonymous()) {
            return Tasks.forException(zzaen.zza(new Status(om5.o, str)));
        }
        str.hashCode();
        if (!str.equals("password")) {
            return zza((zzaee) new zzaee(str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
        }
        return zza((zzaeb) new zzaeb().zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<zzahr> zza() {
        return zza(new zzada());
    }

    public final Task<zzahs> zza(@l1b String str, String str2) {
        return zza(new zzacz(str, str2));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, FirebaseUser firebaseUser, AuthCredential authCredential, @l1b String str, rci rciVar) {
        Preconditions.checkNotNull(jl5Var);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(rciVar);
        List<String> listZzg = firebaseUser.zzg();
        if (listZzg != null && listZzg.contains(authCredential.getProvider())) {
            return Tasks.forException(zzaen.zza(new Status(om5.n)));
        }
        if (authCredential instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredential;
            if (!emailAuthCredential.zzf()) {
                return zza((zzadc) new zzadc(emailAuthCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
            }
            return zza((zzadd) new zzadd(emailAuthCredential).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
        }
        if (authCredential instanceof PhoneAuthCredential) {
            zzagb.zza();
            return zza((zzade) new zzade((PhoneAuthCredential) authCredential).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
        }
        Preconditions.checkNotNull(jl5Var);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(rciVar);
        return zza((zzadb) new zzadb(authCredential).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, @l1b String str, rci rciVar) {
        return zza((zzadi) new zzadi(emailAuthCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, String str, String str2, @l1b String str3, @l1b String str4, rci rciVar) {
        return zza((zzadk) new zzadk(str, str2, str3, str4).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, @l1b String str, rci rciVar) {
        zzagb.zza();
        return zza((zzadm) new zzadm(phoneAuthCredential, str).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    @kya
    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, rci rciVar) {
        return zza((zzado) new zzado().zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(String str, String str2, String str3, @l1b String str4) {
        return zza(new zzadn(str, str2, str3, str4));
    }

    public final Task<Void> zza(jl5 jl5Var, @l1b ActionCodeSettings actionCodeSettings, String str) {
        return zza((zzadq) new zzadq(str, actionCodeSettings).zza(jl5Var));
    }

    public final Task<Void> zza(jl5 jl5Var, String str, ActionCodeSettings actionCodeSettings, @l1b String str2, @l1b String str3) {
        actionCodeSettings.zza(1);
        return zza((zzadp) new zzadp(str, actionCodeSettings, str2, str3, "sendPasswordResetEmail").zza(jl5Var));
    }

    @kya
    public final Task<Void> zza(@l1b String str) {
        return zza(new zzads(str));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, bei beiVar, @l1b String str) {
        return zza((zzadr) new zzadr(str).zza(jl5Var).zza(beiVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, AuthCredential authCredential, @l1b String str, bei beiVar) {
        return zza((zzadu) new zzadu(authCredential, str).zza(jl5Var).zza(beiVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, String str, @l1b String str2, bei beiVar) {
        return zza((zzadt) new zzadt(str, str2).zza(jl5Var).zza(beiVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, EmailAuthCredential emailAuthCredential, @l1b String str, bei beiVar) {
        return zza((zzadv) new zzadv(emailAuthCredential, str).zza(jl5Var).zza(beiVar));
    }

    public final Task<AuthResult> zza(jl5 jl5Var, PhoneAuthCredential phoneAuthCredential, @l1b String str, bei beiVar) {
        zzagb.zza();
        return zza((zzady) new zzady(phoneAuthCredential, str).zza(jl5Var).zza(beiVar));
    }

    public final Task<Void> zza(zzam zzamVar, String str, @l1b String str2, long j, boolean z, boolean z2, @l1b String str3, @l1b String str4, @l1b String str5, boolean z3, PhoneAuthProvider.a aVar, Executor executor, @l1b Activity activity) {
        zzadx zzadxVar = new zzadx(zzamVar, str, str2, j, z, z2, str3, str4, str5, z3);
        zzadxVar.zza(aVar, activity, executor, str);
        return zza(zzadxVar);
    }

    public final Task<zzair> zza(zzam zzamVar, @l1b String str) {
        return zza(new zzaea(zzamVar, str));
    }

    public final Task<Void> zza(zzam zzamVar, PhoneMultiFactorInfo phoneMultiFactorInfo, @l1b String str, long j, boolean z, boolean z2, @l1b String str2, @l1b String str3, @l1b String str4, boolean z3, PhoneAuthProvider.a aVar, Executor executor, @l1b Activity activity) {
        zzadz zzadzVar = new zzadz(phoneMultiFactorInfo, Preconditions.checkNotEmpty(zzamVar.zzc()), str, j, z, z2, str2, str3, str4, z3);
        zzadzVar.zza(aVar, activity, executor, phoneMultiFactorInfo.getUid());
        return zza(zzadzVar);
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, String str, @l1b String str2, rci rciVar) {
        return zza((zzaec) new zzaec(firebaseUser.zze(), str, str2).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, rci rciVar) {
        zzagb.zza();
        return zza((zzaef) new zzaef(phoneAuthCredential).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(jl5 jl5Var, FirebaseUser firebaseUser, UserProfileChangeRequest userProfileChangeRequest, rci rciVar) {
        return zza((zzaei) new zzaei(userProfileChangeRequest).zza(jl5Var).zza(firebaseUser).zza(rciVar).zza((vai) rciVar));
    }

    public final Task<Void> zza(String str, String str2, ActionCodeSettings actionCodeSettings) {
        actionCodeSettings.zza(7);
        return zza(new zzaeh(str, str2, actionCodeSettings));
    }

    @kya
    @mkh
    public static zzaf zza(jl5 jl5Var, zzahk zzahkVar) {
        Preconditions.checkNotNull(jl5Var);
        Preconditions.checkNotNull(zzahkVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzab(zzahkVar, am5.a));
        List<zzaib> listZzl = zzahkVar.zzl();
        if (listZzl != null && !listZzl.isEmpty()) {
            for (int i = 0; i < listZzl.size(); i++) {
                arrayList.add(new zzab(listZzl.get(i)));
            }
        }
        zzaf zzafVar = new zzaf(jl5Var, arrayList);
        zzafVar.zza(new zzah(zzahkVar.zzb(), zzahkVar.zza()));
        zzafVar.zza(zzahkVar.zzn());
        zzafVar.zza(zzahkVar.zze());
        zzafVar.zzc(rbi.zza(zzahkVar.zzk()));
        zzafVar.zzb(zzahkVar.zzd());
        return zzafVar;
    }

    public final void zza(jl5 jl5Var, zzaij zzaijVar, PhoneAuthProvider.a aVar, @l1b Activity activity, Executor executor) {
        zza((zzaej) new zzaej(zzaijVar).zza(jl5Var).zza(aVar, activity, executor, zzaijVar.zzd()));
    }
}
