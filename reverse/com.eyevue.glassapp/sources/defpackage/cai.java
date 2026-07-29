package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.internal.zzaf;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class cai extends tla {
    public final zzaf a;

    public cai(zzaf zzafVar) {
        Preconditions.checkNotNull(zzafVar);
        this.a = zzafVar;
    }

    @Override // defpackage.tla
    public final Task<Void> enroll(ula ulaVar, @l1b String str) {
        Preconditions.checkNotNull(ulaVar);
        zzaf zzafVar = this.a;
        return FirebaseAuth.getInstance(zzafVar.zza()).zza(zzafVar, ulaVar, str);
    }

    @Override // defpackage.tla
    public final List<MultiFactorInfo> getEnrolledFactors() {
        return this.a.zzi();
    }

    @Override // defpackage.tla
    public final Task<MultiFactorSession> getSession() {
        return this.a.getIdToken(false).continueWithTask(new aai(this));
    }

    @Override // defpackage.tla
    public final Task<Void> unenroll(MultiFactorInfo multiFactorInfo) {
        Preconditions.checkNotNull(multiFactorInfo);
        return unenroll(multiFactorInfo.getUid());
    }

    @Override // defpackage.tla
    public final Task<Void> unenroll(String str) {
        Preconditions.checkNotEmpty(str);
        zzaf zzafVar = this.a;
        return FirebaseAuth.getInstance(zzafVar.zza()).zza(zzafVar, str);
    }
}
