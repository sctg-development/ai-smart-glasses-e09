package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.ayh;
import defpackage.l1b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzh {

    @l1b
    private Long zzA;
    private long zzB;

    @l1b
    private String zzC;
    private int zzD;
    private int zzE;
    private long zzF;
    private String zzG;

    @l1b
    private byte[] zzH;
    private int zzI;
    private long zzJ;
    private long zzK;
    private long zzL;
    private long zzM;
    private long zzN;
    private long zzO;

    @l1b
    private String zzP;
    private boolean zzQ;
    private long zzR;
    private long zzS;
    private final zzic zza;
    private final String zzb;

    @l1b
    private String zzc;

    @l1b
    private String zzd;

    @l1b
    private String zze;

    @l1b
    private String zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    @l1b
    private String zzj;
    private long zzk;

    @l1b
    private String zzl;
    private long zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;

    @l1b
    private Boolean zzq;
    private long zzr;

    @l1b
    private List zzs;

    @l1b
    private String zzt;
    private boolean zzu;
    private long zzv;
    private long zzw;
    private int zzx;
    private boolean zzy;

    @l1b
    private Long zzz;

    @ayh
    public zzh(zzic zzicVar, String str) {
        Preconditions.checkNotNull(zzicVar);
        Preconditions.checkNotEmpty(str);
        this.zza = zzicVar;
        this.zzb = str;
        zzicVar.zzaW().zzg();
    }

    @ayh
    public final void zzA(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzn != j;
        this.zzn = j;
    }

    @ayh
    public final long zzB() {
        this.zza.zzaW().zzg();
        return this.zzr;
    }

    @ayh
    public final void zzC(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzr != j;
        this.zzr = j;
    }

    @ayh
    public final boolean zzD() {
        this.zza.zzaW().zzg();
        return this.zzo;
    }

    @ayh
    public final void zzE(boolean z) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzo != z;
        this.zzo = z;
    }

    @ayh
    public final void zzF(long j) {
        Preconditions.checkArgument(j >= 0);
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzg != j;
        this.zzg = j;
    }

    @ayh
    public final long zzG() {
        this.zza.zzaW().zzg();
        return this.zzg;
    }

    @ayh
    public final long zzH() {
        this.zza.zzaW().zzg();
        return this.zzR;
    }

    @ayh
    public final void zzI(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzR != j;
        this.zzR = j;
    }

    @ayh
    public final long zzJ() {
        this.zza.zzaW().zzg();
        return this.zzS;
    }

    @ayh
    public final void zzK(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzS != j;
        this.zzS = j;
    }

    @ayh
    public final void zzL() {
        zzic zzicVar = this.zza;
        zzicVar.zzaW().zzg();
        long j = this.zzg + 1;
        if (j > 2147483647L) {
            zzicVar.zzaV().zze().zzb("Bundle index overflow. appId", zzgu.zzl(this.zzb));
            j = 0;
        }
        this.zzQ = true;
        this.zzg = j;
    }

    @ayh
    public final void zzM(long j) {
        zzic zzicVar = this.zza;
        zzicVar.zzaW().zzg();
        long j2 = this.zzg + j;
        if (j2 > 2147483647L) {
            zzicVar.zzaV().zze().zzb("Bundle index overflow. appId", zzgu.zzl(this.zzb));
            j2 = (-1) + j;
        }
        long j3 = this.zzF + 1;
        if (j3 > 2147483647L) {
            zzicVar.zzaV().zze().zzb("Delivery index overflow. appId", zzgu.zzl(this.zzb));
            j3 = 0;
        }
        this.zzQ = true;
        this.zzg = j2;
        this.zzF = j3;
    }

    @ayh
    public final long zzN() {
        this.zza.zzaW().zzg();
        return this.zzJ;
    }

    @ayh
    public final void zzO(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzJ != j;
        this.zzJ = j;
    }

    @ayh
    public final long zzP() {
        this.zza.zzaW().zzg();
        return this.zzK;
    }

    @ayh
    public final void zzQ(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzK != j;
        this.zzK = j;
    }

    @ayh
    public final long zzR() {
        this.zza.zzaW().zzg();
        return this.zzL;
    }

    @ayh
    public final void zzS(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzL != j;
        this.zzL = j;
    }

    @ayh
    public final long zzT() {
        this.zza.zzaW().zzg();
        return this.zzM;
    }

    @ayh
    public final void zzU(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzM != j;
        this.zzM = j;
    }

    @ayh
    public final long zzV() {
        this.zza.zzaW().zzg();
        return this.zzO;
    }

    @ayh
    public final void zzW(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzO != j;
        this.zzO = j;
    }

    @ayh
    public final long zzX() {
        this.zza.zzaW().zzg();
        return this.zzN;
    }

    @ayh
    public final void zzY(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzN != j;
        this.zzN = j;
    }

    @l1b
    @ayh
    public final String zzZ() {
        this.zza.zzaW().zzg();
        return this.zzP;
    }

    @ayh
    public final boolean zza() {
        this.zza.zzaW().zzg();
        return this.zzQ;
    }

    @ayh
    public final int zzaA() {
        this.zza.zzaW().zzg();
        return this.zzD;
    }

    @ayh
    public final void zzaB(int i) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzD != i;
        this.zzD = i;
    }

    @ayh
    public final int zzaC() {
        this.zza.zzaW().zzg();
        return this.zzE;
    }

    @ayh
    public final void zzaD(int i) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzE != i;
        this.zzE = i;
    }

    @ayh
    public final void zzaE(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzF != j;
        this.zzF = j;
    }

    @ayh
    public final long zzaF() {
        this.zza.zzaW().zzg();
        return this.zzF;
    }

    @ayh
    public final void zzaG(String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzG != str;
        this.zzG = str;
    }

    @ayh
    public final String zzaH() {
        this.zza.zzaW().zzg();
        return this.zzG;
    }

    @ayh
    public final void zzaI(@l1b byte[] bArr) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzH != bArr;
        this.zzH = bArr;
    }

    @l1b
    @ayh
    public final byte[] zzaJ() {
        this.zza.zzaW().zzg();
        return this.zzH;
    }

    @ayh
    public final void zzaK(int i) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzI != i;
        this.zzI = i;
    }

    @ayh
    public final int zzaL() {
        this.zza.zzaW().zzg();
        return this.zzI;
    }

    @l1b
    @ayh
    public final String zzaa() {
        this.zza.zzaW().zzg();
        String str = this.zzP;
        zzab(null);
        return str;
    }

    @ayh
    public final void zzab(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzP, str);
        this.zzP = str;
    }

    @ayh
    public final boolean zzac() {
        this.zza.zzaW().zzg();
        return this.zzp;
    }

    @ayh
    public final void zzad(boolean z) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzp != z;
        this.zzp = z;
    }

    @l1b
    @ayh
    public final Boolean zzae() {
        this.zza.zzaW().zzg();
        return this.zzq;
    }

    @ayh
    public final void zzaf(@l1b Boolean bool) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzq, bool);
        this.zzq = bool;
    }

    @l1b
    @ayh
    public final List zzag() {
        this.zza.zzaW().zzg();
        return this.zzs;
    }

    @ayh
    public final void zzah(@l1b List list) {
        this.zza.zzaW().zzg();
        if (Objects.equals(this.zzs, list)) {
            return;
        }
        this.zzQ = true;
        this.zzs = list != null ? new ArrayList(list) : null;
    }

    @ayh
    public final boolean zzai() {
        this.zza.zzaW().zzg();
        return this.zzu;
    }

    @ayh
    public final void zzaj(boolean z) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzu != z;
        this.zzu = z;
    }

    @ayh
    public final long zzak() {
        this.zza.zzaW().zzg();
        return this.zzv;
    }

    @ayh
    public final void zzal(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzv != j;
        this.zzv = j;
    }

    @ayh
    public final long zzam() {
        this.zza.zzaW().zzg();
        return this.zzw;
    }

    @ayh
    public final void zzan(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzw != j;
        this.zzw = j;
    }

    @ayh
    public final int zzao() {
        this.zza.zzaW().zzg();
        return this.zzx;
    }

    @ayh
    public final void zzap(int i) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzx != i;
        this.zzx = i;
    }

    @ayh
    public final boolean zzaq() {
        this.zza.zzaW().zzg();
        return this.zzy;
    }

    @ayh
    public final void zzar(boolean z) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzy != z;
        this.zzy = z;
    }

    @l1b
    @ayh
    public final Long zzas() {
        this.zza.zzaW().zzg();
        return this.zzz;
    }

    @ayh
    public final void zzat(@l1b Long l) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzz, l);
        this.zzz = l;
    }

    @l1b
    @ayh
    public final Long zzau() {
        this.zza.zzaW().zzg();
        return this.zzA;
    }

    @ayh
    public final void zzav(@l1b Long l) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzA, l);
        this.zzA = l;
    }

    @ayh
    public final long zzaw() {
        this.zza.zzaW().zzg();
        return this.zzB;
    }

    @ayh
    public final void zzax(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzB != j;
        this.zzB = j;
    }

    @l1b
    @ayh
    public final String zzay() {
        this.zza.zzaW().zzg();
        return this.zzC;
    }

    @ayh
    public final void zzaz(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzC != str;
        this.zzC = str;
    }

    @ayh
    public final void zzb() {
        this.zza.zzaW().zzg();
        this.zzQ = false;
    }

    @ayh
    public final String zzc() {
        this.zza.zzaW().zzg();
        return this.zzb;
    }

    @l1b
    @ayh
    public final String zzd() {
        this.zza.zzaW().zzg();
        return this.zzc;
    }

    @ayh
    public final void zze(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzc, str);
        this.zzc = str;
    }

    @l1b
    @ayh
    public final String zzf() {
        this.zza.zzaW().zzg();
        return this.zzd;
    }

    @ayh
    public final void zzg(@l1b String str) {
        this.zza.zzaW().zzg();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzQ |= true ^ Objects.equals(this.zzd, str);
        this.zzd = str;
    }

    @l1b
    @ayh
    public final String zzh() {
        this.zza.zzaW().zzg();
        return this.zzt;
    }

    @ayh
    public final void zzi(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzt, str);
        this.zzt = str;
    }

    @l1b
    @ayh
    public final String zzj() {
        this.zza.zzaW().zzg();
        return this.zze;
    }

    @ayh
    public final void zzk(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zze, str);
        this.zze = str;
    }

    @l1b
    @ayh
    public final String zzl() {
        this.zza.zzaW().zzg();
        return this.zzf;
    }

    @ayh
    public final void zzm(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzf, str);
        this.zzf = str;
    }

    @ayh
    public final long zzn() {
        this.zza.zzaW().zzg();
        return this.zzh;
    }

    @ayh
    public final void zzo(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzh != j;
        this.zzh = j;
    }

    @ayh
    public final long zzp() {
        this.zza.zzaW().zzg();
        return this.zzi;
    }

    @ayh
    public final void zzq(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzi != j;
        this.zzi = j;
    }

    @l1b
    @ayh
    public final String zzr() {
        this.zza.zzaW().zzg();
        return this.zzj;
    }

    @ayh
    public final void zzs(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzj, str);
        this.zzj = str;
    }

    @ayh
    public final long zzt() {
        this.zza.zzaW().zzg();
        return this.zzk;
    }

    @ayh
    public final void zzu(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzk != j;
        this.zzk = j;
    }

    @l1b
    @ayh
    public final String zzv() {
        this.zza.zzaW().zzg();
        return this.zzl;
    }

    @ayh
    public final void zzw(@l1b String str) {
        this.zza.zzaW().zzg();
        this.zzQ |= !Objects.equals(this.zzl, str);
        this.zzl = str;
    }

    @ayh
    public final long zzx() {
        this.zza.zzaW().zzg();
        return this.zzm;
    }

    @ayh
    public final void zzy(long j) {
        this.zza.zzaW().zzg();
        this.zzQ |= this.zzm != j;
        this.zzm = j;
    }

    @ayh
    public final long zzz() {
        this.zza.zzaW().zzg();
        return this.zzn;
    }
}
