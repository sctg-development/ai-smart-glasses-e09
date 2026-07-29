package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.l1b;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface zzgb extends IInterface {
    void zzA(zzr zzrVar) throws RemoteException;

    void zzB(zzr zzrVar, zzoo zzooVar, zzgh zzghVar) throws RemoteException;

    void zzC(zzr zzrVar, zzaf zzafVar) throws RemoteException;

    void zzD(zzr zzrVar, Bundle bundle, zzge zzgeVar) throws RemoteException;

    void zze(zzbg zzbgVar, zzr zzrVar) throws RemoteException;

    void zzf(zzpl zzplVar, zzr zzrVar) throws RemoteException;

    void zzg(zzr zzrVar) throws RemoteException;

    void zzh(zzbg zzbgVar, String str, @l1b String str2) throws RemoteException;

    void zzi(zzr zzrVar) throws RemoteException;

    @l1b
    List zzj(zzr zzrVar, boolean z) throws RemoteException;

    @l1b
    byte[] zzk(zzbg zzbgVar, String str) throws RemoteException;

    void zzl(long j, @l1b String str, @l1b String str2, String str3) throws RemoteException;

    @l1b
    String zzm(zzr zzrVar) throws RemoteException;

    void zzn(zzah zzahVar, zzr zzrVar) throws RemoteException;

    void zzo(zzah zzahVar) throws RemoteException;

    List zzp(@l1b String str, @l1b String str2, boolean z, zzr zzrVar) throws RemoteException;

    List zzq(String str, @l1b String str2, @l1b String str3, boolean z) throws RemoteException;

    List zzr(@l1b String str, @l1b String str2, zzr zzrVar) throws RemoteException;

    List zzs(String str, @l1b String str2, @l1b String str3) throws RemoteException;

    void zzt(zzr zzrVar) throws RemoteException;

    void zzu(Bundle bundle, zzr zzrVar) throws RemoteException;

    void zzv(zzr zzrVar) throws RemoteException;

    zzao zzw(zzr zzrVar) throws RemoteException;

    List zzx(zzr zzrVar, Bundle bundle) throws RemoteException;

    void zzy(zzr zzrVar) throws RemoteException;

    void zzz(zzr zzrVar) throws RemoteException;
}
