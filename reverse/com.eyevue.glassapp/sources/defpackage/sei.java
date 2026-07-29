package defpackage;

import com.google.android.gms.internal.p002firebaseauthapi.zzaif;

/* JADX INFO: loaded from: classes5.dex */
public final class sei implements r8 {
    public final int j;
    public final String k;
    public final String l;
    public final p8 m;

    public sei(zzaif zzaifVar) {
        int i = 5;
        this.k = zzaifVar.zzg() ? zzaifVar.zzc() : zzaifVar.zzb();
        this.l = zzaifVar.zzb();
        p8 oeiVar = null;
        if (!zzaifVar.zzh()) {
            this.j = 3;
            this.m = null;
            return;
        }
        String strZzd = zzaifVar.zzd();
        strZzd.hashCode();
        switch (strZzd) {
            case "REVERT_SECOND_FACTOR_ADDITION":
                i = 6;
                break;
            case "PASSWORD_RESET":
                i = 0;
                break;
            case "VERIFY_EMAIL":
                i = 1;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                break;
            case "EMAIL_SIGNIN":
                i = 4;
                break;
            case "RECOVER_EMAIL":
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        this.j = i;
        if (i == 4 || i == 3) {
            this.m = null;
            return;
        }
        if (zzaifVar.zzf()) {
            oeiVar = new tei(zzaifVar.zzb(), rbi.zza(zzaifVar.zza()));
        } else if (zzaifVar.zzg()) {
            oeiVar = new qei(zzaifVar.zzc(), zzaifVar.zzb());
        } else if (zzaifVar.zze()) {
            oeiVar = new oei(zzaifVar.zzb());
        }
        this.m = oeiVar;
    }

    @Override // defpackage.r8
    @l1b
    public final String getData(int i) {
        if (this.j == 4) {
            return null;
        }
        if (i == 0) {
            return this.k;
        }
        if (i != 1) {
            return null;
        }
        return this.l;
    }

    @Override // defpackage.r8
    @l1b
    public final p8 getInfo() {
        return this.m;
    }

    @Override // defpackage.r8
    public final int getOperation() {
        return this.j;
    }
}
