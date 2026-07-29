package defpackage;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjq;
import com.google.android.gms.measurement.internal.zzlk;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class tci implements zzlk {
    public final /* synthetic */ zzfb a;

    public tci(zzfb zzfbVar) {
        this.a = zzfbVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zza(String str, String str2, Bundle bundle) {
        this.a.zzi(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzb(String str, String str2, Bundle bundle, long j) {
        this.a.zzj(str, str2, bundle, j);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final Map zzd(@l1b String str, @l1b String str2, boolean z) {
        return this.a.zzC(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zze(zzjp zzjpVar) {
        this.a.zzd(zzjpVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzf(zzjq zzjqVar) {
        this.a.zzf(zzjqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzg(zzjq zzjqVar) {
        this.a.zzg(zzjqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    @l1b
    public final String zzh() {
        return this.a.zzA();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    @l1b
    public final String zzi() {
        return this.a.zzB();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    @l1b
    public final String zzj() {
        return this.a.zzy();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    @l1b
    public final String zzk() {
        return this.a.zzx();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final long zzl() {
        return this.a.zzz();
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzm(String str) {
        this.a.zzu(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzn(String str) {
        this.a.zzv(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzo(Bundle bundle) {
        this.a.zzl(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final void zzp(String str, @l1b String str2, @l1b Bundle bundle) {
        this.a.zzm(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final List zzq(@l1b String str, @l1b String str2) {
        return this.a.zzn(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    public final int zzr(String str) {
        return this.a.zzF(str);
    }

    @Override // com.google.android.gms.measurement.internal.zzlk
    @l1b
    public final Object zzx(int i) {
        return this.a.zzJ(i);
    }
}
