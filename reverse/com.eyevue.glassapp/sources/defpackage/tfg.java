package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.internal.zzam;

/* JADX INFO: loaded from: classes5.dex */
public final class tfg {

    @kya
    public static final String a = "totp";

    private tfg() {
    }

    @kya
    public static Task<ufg> generateSecret(@kya MultiFactorSession multiFactorSession) {
        Preconditions.checkNotNull(multiFactorSession);
        zzam zzamVar = (zzam) multiFactorSession;
        return FirebaseAuth.getInstance(zzamVar.zza().zza()).zza(zzamVar);
    }

    @kya
    public static sfg getAssertionForEnrollment(@kya ufg ufgVar, @kya String str) {
        return new sfg((String) Preconditions.checkNotNull(str), (ufg) Preconditions.checkNotNull(ufgVar), null);
    }

    @kya
    public static sfg getAssertionForSignIn(@kya String str, @kya String str2) {
        return new sfg((String) Preconditions.checkNotNull(str2), null, (String) Preconditions.checkNotNull(str));
    }
}
