package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzrb;
import defpackage.p23;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class zzit implements Callable {
    final /* synthetic */ zzbg zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzjd zzc;

    public zzit(zzjd zzjdVar, zzbg zzbgVar, String str) {
        this.zza = zzbgVar;
        this.zzb = str;
        Objects.requireNonNull(zzjdVar);
        this.zzc = zzjdVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x03e2 A[Catch: all -> 0x03fe, TryCatch #6 {all -> 0x03fe, blocks: (B:102:0x03bf, B:103:0x03dc, B:105:0x03e2, B:107:0x03f3, B:110:0x0401, B:112:0x0449, B:113:0x0457, B:115:0x045f, B:116:0x0462, B:118:0x046a, B:121:0x0473, B:124:0x048a, B:125:0x048d, B:120:0x0470, B:133:0x0513, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0449 A[Catch: all -> 0x03fe, TryCatch #6 {all -> 0x03fe, blocks: (B:102:0x03bf, B:103:0x03dc, B:105:0x03e2, B:107:0x03f3, B:110:0x0401, B:112:0x0449, B:113:0x0457, B:115:0x045f, B:116:0x0462, B:118:0x046a, B:121:0x0473, B:124:0x048a, B:125:0x048d, B:120:0x0470, B:133:0x0513, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x045f A[Catch: all -> 0x03fe, TryCatch #6 {all -> 0x03fe, blocks: (B:102:0x03bf, B:103:0x03dc, B:105:0x03e2, B:107:0x03f3, B:110:0x0401, B:112:0x0449, B:113:0x0457, B:115:0x045f, B:116:0x0462, B:118:0x046a, B:121:0x0473, B:124:0x048a, B:125:0x048d, B:120:0x0470, B:133:0x0513, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x046a A[Catch: all -> 0x03fe, TryCatch #6 {all -> 0x03fe, blocks: (B:102:0x03bf, B:103:0x03dc, B:105:0x03e2, B:107:0x03f3, B:110:0x0401, B:112:0x0449, B:113:0x0457, B:115:0x045f, B:116:0x0462, B:118:0x046a, B:121:0x0473, B:124:0x048a, B:125:0x048d, B:120:0x0470, B:133:0x0513, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x046e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0470 A[Catch: all -> 0x03fe, TryCatch #6 {all -> 0x03fe, blocks: (B:102:0x03bf, B:103:0x03dc, B:105:0x03e2, B:107:0x03f3, B:110:0x0401, B:112:0x0449, B:113:0x0457, B:115:0x045f, B:116:0x0462, B:118:0x046a, B:121:0x0473, B:124:0x048a, B:125:0x048d, B:120:0x0470, B:133:0x0513, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0488 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01bc A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01f5 A[Catch: all -> 0x007d, SecurityException -> 0x0213, TryCatch #2 {SecurityException -> 0x0213, blocks: (B:59:0x01ed, B:61:0x01f5, B:63:0x01fb), top: B:142:0x01ed, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0222 A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0247 A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x025f A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0263 A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0295 A[Catch: all -> 0x007d, LOOP:1: B:84:0x028f->B:86:0x0295, LOOP_END, TryCatch #5 {all -> 0x007d, blocks: (B:8:0x0058, B:10:0x0063, B:15:0x0081, B:17:0x0087, B:18:0x0099, B:20:0x00b0, B:21:0x00b7, B:23:0x00c1, B:24:0x00ce, B:26:0x00d8, B:27:0x00e5, B:29:0x00f0, B:30:0x00f8, B:32:0x0110, B:33:0x0113, B:35:0x012d, B:37:0x013d, B:39:0x0145, B:41:0x014b, B:42:0x014e, B:44:0x015d, B:46:0x0163, B:48:0x0175, B:50:0x017f, B:51:0x0190, B:53:0x0194, B:55:0x019f, B:58:0x01bc, B:59:0x01ed, B:61:0x01f5, B:63:0x01fb, B:67:0x0218, B:69:0x0222, B:70:0x022f, B:71:0x0241, B:73:0x0247, B:80:0x025f, B:83:0x0288, B:84:0x028f, B:86:0x0295, B:87:0x02c9, B:82:0x0263), top: B:148:0x0058, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0330 A[Catch: all -> 0x0345, TryCatch #3 {all -> 0x0345, blocks: (B:89:0x0304, B:91:0x0330, B:94:0x034a, B:96:0x0356, B:98:0x03a7, B:97:0x038d), top: B:144:0x0304 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0356 A[Catch: all -> 0x0345, TryCatch #3 {all -> 0x0345, blocks: (B:89:0x0304, B:91:0x0330, B:94:0x034a, B:96:0x0356, B:98:0x03a7, B:97:0x038d), top: B:144:0x0304 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x038d A[Catch: all -> 0x0345, TryCatch #3 {all -> 0x0345, blocks: (B:89:0x0304, B:91:0x0330, B:94:0x034a, B:96:0x0356, B:98:0x03a7, B:97:0x038d), top: B:144:0x0304 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.gms.measurement.internal.zzol] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        ?? r4;
        byte[] bArr;
        zzpg zzpgVar;
        String strZzc;
        zzpg zzpgVar2;
        List listZzn;
        Iterator it;
        zzpn zzpnVar;
        com.google.android.gms.internal.measurement.zziu[] zziuVarArr;
        int i;
        zzic zzicVar;
        Bundle bundle;
        String str;
        zzbc zzbcVarZzf;
        zzh zzhVar;
        Object obj;
        zzbc zzbcVarZza;
        long j;
        com.google.android.gms.internal.measurement.zzhr zzhrVarZzk;
        zzbe zzbeVar;
        zzbd zzbdVar;
        long jZzp;
        long jZzn;
        String strZzh;
        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn;
        Object objZza;
        zzav zzavVarZzj;
        zzjd zzjdVar = this.zzc;
        zzjdVar.zzL().zzZ();
        zzlp zzlpVarZzn = zzjdVar.zzL().zzn();
        zzlpVarZzn.zzg();
        zzic zzicVar2 = zzlpVarZzn.zzu;
        zzic.zzL();
        zzbg zzbgVar = this.zza;
        Preconditions.checkNotNull(zzbgVar);
        String str2 = this.zzb;
        Preconditions.checkNotEmpty(str2);
        String str3 = zzbgVar.zza;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            zzlpVarZzn.zzu.zzaV().zzj().zzc("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        zzpg zzpgVar3 = zzlpVarZzn.zzg;
        com.google.android.gms.internal.measurement.zzhz zzhzVarZzh = com.google.android.gms.internal.measurement.zzib.zzh();
        zzpgVar3.zzj().zzb();
        try {
            zzh zzhVarZzu = zzpgVar3.zzj().zzu(str2);
            if (zzhVarZzu != null) {
                if (zzhVarZzu.zzD()) {
                    com.google.android.gms.internal.measurement.zzic zzicVarZzaE = com.google.android.gms.internal.measurement.zzid.zzaE();
                    zzicVarZzaE.zza(1);
                    zzicVarZzaE.zzC("android");
                    if (!TextUtils.isEmpty(zzhVarZzu.zzc())) {
                        zzicVarZzaE.zzL(zzhVarZzu.zzc());
                    }
                    if (!TextUtils.isEmpty(zzhVarZzu.zzv())) {
                        zzicVarZzaE.zzJ((String) Preconditions.checkNotNull(zzhVarZzu.zzv()));
                    }
                    if (!TextUtils.isEmpty(zzhVarZzu.zzr())) {
                        zzicVarZzaE.zzM((String) Preconditions.checkNotNull(zzhVarZzu.zzr()));
                    }
                    if (zzhVarZzu.zzt() != -2147483648L) {
                        zzicVarZzaE.zzaj((int) zzhVarZzu.zzt());
                    }
                    zzicVarZzaE.zzN(zzhVarZzu.zzx());
                    zzicVarZzaE.zzar(zzhVarZzu.zzB());
                    String strZzf = zzhVarZzu.zzf();
                    if (!TextUtils.isEmpty(strZzf)) {
                        zzicVarZzaE.zzad(strZzf);
                    }
                    zzicVarZzaE.zzay(zzhVarZzu.zzak());
                    zzjl zzjlVarZzB = zzlpVarZzn.zzg.zzB(str2);
                    zzicVarZzaE.zzY(zzhVarZzu.zzz());
                    if (zzicVar2.zzB() && zzlpVarZzn.zzu.zzc().zzC(zzicVarZzaE.zzK()) && zzjlVarZzB.zzo(zzjk.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        zzicVarZzaE.zzam(null);
                    }
                    zzicVarZzaE.zzat(zzjlVarZzB.zzk());
                    if (zzjlVarZzB.zzo(zzjk.AD_STORAGE) && zzhVarZzu.zzac()) {
                        Pair pairZzc = zzpgVar3.zzq().zzc(zzhVarZzu.zzc(), zzjlVarZzB);
                        if (!zzhVarZzu.zzac() || TextUtils.isEmpty((CharSequence) pairZzc.first)) {
                            zzic zzicVar3 = zzlpVarZzn.zzu;
                            zzicVar3.zzu().zzw();
                            zzicVarZzaE.zzF(Build.MODEL);
                            zzicVar3.zzu().zzw();
                            zzicVarZzaE.zzE(Build.VERSION.RELEASE);
                            zzicVarZzaE.zzI((int) zzicVar3.zzu().zzb());
                            zzicVarZzaE.zzH(zzicVar3.zzu().zzc());
                            if (zzjlVarZzB.zzo(zzjk.ANALYTICS_STORAGE)) {
                                zzicVarZzaE.zzW(zzlp.zzc((String) Preconditions.checkNotNull(zzhVarZzu.zzd()), Long.toString(zzbgVar.zzd)));
                            }
                            if (!TextUtils.isEmpty(zzhVarZzu.zzl())) {
                                zzicVarZzaE.zzah((String) Preconditions.checkNotNull(zzhVarZzu.zzl()));
                            }
                            strZzc = zzhVarZzu.zzc();
                            zzpgVar2 = zzlpVarZzn.zzg;
                            listZzn = zzpgVar2.zzj().zzn(strZzc);
                            it = listZzn.iterator();
                            do {
                                if (!it.hasNext()) {
                                    zzpnVar = null;
                                    break;
                                }
                                zzpnVar = (zzpn) it.next();
                            } while (!"_lte".equals(zzpnVar.zzc));
                            if (zzpnVar != null) {
                                zzpn zzpnVar2 = new zzpn(strZzc, "auto", "_lte", zzlpVarZzn.zzu.zzaZ().currentTimeMillis(), 0L);
                                listZzn.add(zzpnVar2);
                                zzpgVar2.zzj().zzl(zzpnVar2);
                            } else {
                                zzpn zzpnVar3 = new zzpn(strZzc, "auto", "_lte", zzlpVarZzn.zzu.zzaZ().currentTimeMillis(), 0L);
                                listZzn.add(zzpnVar3);
                                zzpgVar2.zzj().zzl(zzpnVar3);
                            }
                            zziuVarArr = new com.google.android.gms.internal.measurement.zziu[listZzn.size()];
                            for (i = 0; i < listZzn.size(); i++) {
                                com.google.android.gms.internal.measurement.zzit zzitVarZzm = com.google.android.gms.internal.measurement.zziu.zzm();
                                zzitVarZzm.zzb(((zzpn) listZzn.get(i)).zzc);
                                zzitVarZzm.zza(((zzpn) listZzn.get(i)).zzd);
                                zzpgVar2.zzp().zzc(zzitVarZzm, ((zzpn) listZzn.get(i)).zze);
                                zziuVarArr[i] = (com.google.android.gms.internal.measurement.zziu) zzitVarZzm.zzbc();
                            }
                            zzicVarZzaE.zzq(Arrays.asList(zziuVarArr));
                            zzpg zzpgVar4 = zzlpVarZzn.zzg;
                            zzpgVar4.zzI(zzhVarZzu, zzicVarZzaE);
                            zzpgVar4.zzJ(zzhVarZzu, zzicVarZzaE);
                            zzgv zzgvVarZza = zzgv.zza(zzbgVar);
                            zzicVar = zzlpVarZzn.zzu;
                            zzpp zzppVarZzk = zzicVar.zzk();
                            bundle = zzgvVarZza.zzd;
                            zzppVarZzk.zzI(bundle, zzpgVar2.zzj().zzU(str2));
                            zzicVar.zzk().zzG(zzgvVarZza, zzicVar.zzc().zzd(str2));
                            bundle.putLong("_c", 1L);
                            zzicVar.zzaV().zzj().zza("Marking in-app purchase as real-time");
                            bundle.putLong("_r", 1L);
                            String str4 = zzbgVar.zzc;
                            bundle.putString(p23.c, str4);
                            if (zzicVar.zzk().zzaa(zzicVarZzaE.zzK(), zzhVarZzu.zzay())) {
                                zzicVar.zzk().zzM(bundle, "_dbg", 1L);
                                zzicVar.zzk().zzM(bundle, "_r", 1L);
                            }
                            zzav zzavVarZzj2 = zzpgVar2.zzj();
                            str = zzbgVar.zza;
                            zzbcVarZzf = zzavVarZzj2.zzf(str2, str);
                            if (zzbcVarZzf == null) {
                                zzhVar = zzhVarZzu;
                                obj = null;
                                zzbcVarZza = new zzbc(str2, str, 0L, 0L, 0L, zzbgVar.zzd, 0L, null, null, null, null);
                                j = 0;
                            } else {
                                zzhVar = zzhVarZzu;
                                obj = null;
                                long j2 = zzbcVarZzf.zzf;
                                zzbcVarZza = zzbcVarZzf.zza(zzbgVar.zzd);
                                j = j2;
                            }
                            zzpgVar2.zzj().zzh(zzbcVarZza);
                            zzbb zzbbVar = new zzbb(zzlpVarZzn.zzu, str4, str2, str, zzbgVar.zzd, j, bundle);
                            zzhrVarZzk = com.google.android.gms.internal.measurement.zzhs.zzk();
                            zzhrVarZzk.zzo(zzbbVar.zzd);
                            zzhrVarZzk.zzl(zzbbVar.zzb);
                            zzhrVarZzk.zzq(zzbbVar.zze);
                            zzbeVar = zzbbVar.zzf;
                            zzbdVar = new zzbd(zzbeVar);
                            while (zzbdVar.hasNext()) {
                                String next = zzbdVar.next();
                                zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzhvVarZzn.zzb(next);
                                objZza = zzbeVar.zza(next);
                                if (objZza != null) {
                                    zzpgVar2.zzp().zzd(zzhvVarZzn, objZza);
                                    zzhrVarZzk.zzg(zzhvVarZzn);
                                }
                            }
                            zzicVarZzaE.zzg(zzhrVarZzk);
                            com.google.android.gms.internal.measurement.zzie zzieVarZza = com.google.android.gms.internal.measurement.zzig.zza();
                            com.google.android.gms.internal.measurement.zzht zzhtVarZza = com.google.android.gms.internal.measurement.zzhu.zza();
                            zzhtVarZza.zzb(zzbcVarZza.zzc);
                            zzhtVarZza.zza(str);
                            zzieVarZza.zza(zzhtVarZza);
                            zzicVarZzaE.zzap(zzieVarZza);
                            zzicVarZzaE.zzaf(zzpgVar2.zzm().zzb(zzhVar.zzc(), Collections.emptyList(), zzicVarZzaE.zzk(), Long.valueOf(zzhrVarZzk.zzn()), Long.valueOf(zzhrVarZzk.zzn()), false));
                            if (zzhrVarZzk.zzm()) {
                                zzicVarZzaE.zzv(zzhrVarZzk.zzn());
                                zzicVarZzaE.zzx(zzhrVarZzk.zzn());
                            }
                            jZzp = zzhVar.zzp();
                            if (jZzp != 0) {
                                zzicVarZzaE.zzA(jZzp);
                            }
                            jZzn = zzhVar.zzn();
                            if (jZzn != 0) {
                                zzicVarZzaE.zzy(jZzn);
                            } else if (jZzp != 0) {
                                zzicVarZzaE.zzy(jZzp);
                            }
                            strZzh = zzhVar.zzh();
                            zzrb.zza();
                            if (zzicVar.zzc().zzp(str2, zzfy.zzaM)) {
                                zzicVarZzaE.zzau(strZzh);
                            }
                            zzhVar.zzL();
                            zzicVarZzaE.zzZ((int) zzhVar.zzG());
                            zzicVar.zzc().zzi();
                            zzicVarZzaE.zzO(133005L);
                            zzicVarZzaE.zzs(zzicVar.zzaZ().currentTimeMillis());
                            zzicVarZzaE.zzae(true);
                            zzpgVar4.zzS(zzicVarZzaE.zzK(), zzicVarZzaE);
                            zzhzVarZzh.zze(zzicVarZzaE);
                            zzh zzhVar2 = zzhVar;
                            zzhVar2.zzo(zzicVarZzaE.zzu());
                            zzhVar2.zzq(zzicVarZzaE.zzw());
                            zzpgVar2.zzj().zzv(zzhVar2, false, false);
                            zzpgVar2.zzj().zzc();
                            zzpgVar2.zzj().zzd();
                            return zzpgVar2.zzp().zzv(((com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc()).zzcc());
                        }
                        try {
                            zzicVarZzaE.zzQ(zzlp.zzc((String) pairZzc.first, Long.toString(zzbgVar.zzd)));
                            Object obj2 = pairZzc.second;
                            if (obj2 != null) {
                                zzicVarZzaE.zzT(((Boolean) obj2).booleanValue());
                            }
                            zzic zzicVar4 = zzlpVarZzn.zzu;
                            zzicVar4.zzu().zzw();
                            zzicVarZzaE.zzF(Build.MODEL);
                            zzicVar4.zzu().zzw();
                            zzicVarZzaE.zzE(Build.VERSION.RELEASE);
                            zzicVarZzaE.zzI((int) zzicVar4.zzu().zzb());
                            zzicVarZzaE.zzH(zzicVar4.zzu().zzc());
                            if (zzjlVarZzB.zzo(zzjk.ANALYTICS_STORAGE)) {
                                zzicVarZzaE.zzW(zzlp.zzc((String) Preconditions.checkNotNull(zzhVarZzu.zzd()), Long.toString(zzbgVar.zzd)));
                            }
                            if (!TextUtils.isEmpty(zzhVarZzu.zzl())) {
                                zzicVarZzaE.zzah((String) Preconditions.checkNotNull(zzhVarZzu.zzl()));
                            }
                            strZzc = zzhVarZzu.zzc();
                            zzpgVar2 = zzlpVarZzn.zzg;
                            listZzn = zzpgVar2.zzj().zzn(strZzc);
                            it = listZzn.iterator();
                            do {
                                if (!it.hasNext()) {
                                    zzpnVar = null;
                                    break;
                                }
                                zzpnVar = (zzpn) it.next();
                            } while (!"_lte".equals(zzpnVar.zzc));
                            if (zzpnVar != null) {
                                zzpn zzpnVar4 = new zzpn(strZzc, "auto", "_lte", zzlpVarZzn.zzu.zzaZ().currentTimeMillis(), 0L);
                                listZzn.add(zzpnVar4);
                                zzpgVar2.zzj().zzl(zzpnVar4);
                            } else {
                                zzpn zzpnVar5 = new zzpn(strZzc, "auto", "_lte", zzlpVarZzn.zzu.zzaZ().currentTimeMillis(), 0L);
                                listZzn.add(zzpnVar5);
                                zzpgVar2.zzj().zzl(zzpnVar5);
                            }
                            zziuVarArr = new com.google.android.gms.internal.measurement.zziu[listZzn.size()];
                            while (i < listZzn.size()) {
                                com.google.android.gms.internal.measurement.zzit zzitVarZzm2 = com.google.android.gms.internal.measurement.zziu.zzm();
                                zzitVarZzm2.zzb(((zzpn) listZzn.get(i)).zzc);
                                zzitVarZzm2.zza(((zzpn) listZzn.get(i)).zzd);
                                zzpgVar2.zzp().zzc(zzitVarZzm2, ((zzpn) listZzn.get(i)).zze);
                                zziuVarArr[i] = (com.google.android.gms.internal.measurement.zziu) zzitVarZzm2.zzbc();
                            }
                            zzicVarZzaE.zzq(Arrays.asList(zziuVarArr));
                            zzpg zzpgVar5 = zzlpVarZzn.zzg;
                            zzpgVar5.zzI(zzhVarZzu, zzicVarZzaE);
                            zzpgVar5.zzJ(zzhVarZzu, zzicVarZzaE);
                            zzgv zzgvVarZza2 = zzgv.zza(zzbgVar);
                            zzicVar = zzlpVarZzn.zzu;
                            zzpp zzppVarZzk2 = zzicVar.zzk();
                            bundle = zzgvVarZza2.zzd;
                            zzppVarZzk2.zzI(bundle, zzpgVar2.zzj().zzU(str2));
                            zzicVar.zzk().zzG(zzgvVarZza2, zzicVar.zzc().zzd(str2));
                            bundle.putLong("_c", 1L);
                            zzicVar.zzaV().zzj().zza("Marking in-app purchase as real-time");
                            bundle.putLong("_r", 1L);
                            String str5 = zzbgVar.zzc;
                            bundle.putString(p23.c, str5);
                            if (zzicVar.zzk().zzaa(zzicVarZzaE.zzK(), zzhVarZzu.zzay())) {
                                zzicVar.zzk().zzM(bundle, "_dbg", 1L);
                                zzicVar.zzk().zzM(bundle, "_r", 1L);
                            }
                            zzav zzavVarZzj3 = zzpgVar2.zzj();
                            str = zzbgVar.zza;
                            zzbcVarZzf = zzavVarZzj3.zzf(str2, str);
                            if (zzbcVarZzf == null) {
                                zzhVar = zzhVarZzu;
                                obj = null;
                                zzbcVarZza = new zzbc(str2, str, 0L, 0L, 0L, zzbgVar.zzd, 0L, null, null, null, null);
                                j = 0;
                            } else {
                                zzhVar = zzhVarZzu;
                                obj = null;
                                long j3 = zzbcVarZzf.zzf;
                                zzbcVarZza = zzbcVarZzf.zza(zzbgVar.zzd);
                                j = j3;
                            }
                            zzpgVar2.zzj().zzh(zzbcVarZza);
                            zzbb zzbbVar2 = new zzbb(zzlpVarZzn.zzu, str5, str2, str, zzbgVar.zzd, j, bundle);
                            zzhrVarZzk = com.google.android.gms.internal.measurement.zzhs.zzk();
                            zzhrVarZzk.zzo(zzbbVar2.zzd);
                            zzhrVarZzk.zzl(zzbbVar2.zzb);
                            zzhrVarZzk.zzq(zzbbVar2.zze);
                            zzbeVar = zzbbVar2.zzf;
                            zzbdVar = new zzbd(zzbeVar);
                            while (zzbdVar.hasNext()) {
                                String next2 = zzbdVar.next();
                                zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzhvVarZzn.zzb(next2);
                                objZza = zzbeVar.zza(next2);
                                if (objZza != null) {
                                    zzpgVar2.zzp().zzd(zzhvVarZzn, objZza);
                                    zzhrVarZzk.zzg(zzhvVarZzn);
                                }
                            }
                            zzicVarZzaE.zzg(zzhrVarZzk);
                            com.google.android.gms.internal.measurement.zzie zzieVarZza2 = com.google.android.gms.internal.measurement.zzig.zza();
                            com.google.android.gms.internal.measurement.zzht zzhtVarZza2 = com.google.android.gms.internal.measurement.zzhu.zza();
                            zzhtVarZza2.zzb(zzbcVarZza.zzc);
                            zzhtVarZza2.zza(str);
                            zzieVarZza2.zza(zzhtVarZza2);
                            zzicVarZzaE.zzap(zzieVarZza2);
                            zzicVarZzaE.zzaf(zzpgVar2.zzm().zzb(zzhVar.zzc(), Collections.emptyList(), zzicVarZzaE.zzk(), Long.valueOf(zzhrVarZzk.zzn()), Long.valueOf(zzhrVarZzk.zzn()), false));
                            if (zzhrVarZzk.zzm()) {
                                zzicVarZzaE.zzv(zzhrVarZzk.zzn());
                                zzicVarZzaE.zzx(zzhrVarZzk.zzn());
                            }
                            jZzp = zzhVar.zzp();
                            if (jZzp != 0) {
                                zzicVarZzaE.zzA(jZzp);
                            }
                            jZzn = zzhVar.zzn();
                            if (jZzn != 0) {
                                zzicVarZzaE.zzy(jZzn);
                            } else if (jZzp != 0) {
                                zzicVarZzaE.zzy(jZzp);
                            }
                            strZzh = zzhVar.zzh();
                            zzrb.zza();
                            if (zzicVar.zzc().zzp(str2, zzfy.zzaM)) {
                                zzicVarZzaE.zzau(strZzh);
                            }
                            zzhVar.zzL();
                            zzicVarZzaE.zzZ((int) zzhVar.zzG());
                            zzicVar.zzc().zzi();
                            zzicVarZzaE.zzO(133005L);
                            zzicVarZzaE.zzs(zzicVar.zzaZ().currentTimeMillis());
                            zzicVarZzaE.zzae(true);
                            zzpgVar5.zzS(zzicVarZzaE.zzK(), zzicVarZzaE);
                            zzhzVarZzh.zze(zzicVarZzaE);
                            zzh zzhVar3 = zzhVar;
                            zzhVar3.zzo(zzicVarZzaE.zzu());
                            zzhVar3.zzq(zzicVarZzaE.zzw());
                            zzpgVar2.zzj().zzv(zzhVar3, false, false);
                            zzpgVar2.zzj().zzc();
                            zzpgVar2.zzj().zzd();
                            return zzpgVar2.zzp().zzv(((com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc()).zzcc());
                        } catch (SecurityException e) {
                            zzlpVarZzn.zzu.zzaV().zzj().zzb("Resettable device id encryption failed", e.getMessage());
                            bArr = new byte[0];
                            zzpgVar = zzlpVarZzn.zzg;
                            zzavVarZzj = zzpgVar.zzj();
                            zzavVarZzj.zzd();
                            return bArr;
                        }
                    }
                    zzic zzicVar5 = zzlpVarZzn.zzu;
                    zzicVar5.zzu().zzw();
                    zzicVarZzaE.zzF(Build.MODEL);
                    zzicVar5.zzu().zzw();
                    zzicVarZzaE.zzE(Build.VERSION.RELEASE);
                    zzicVarZzaE.zzI((int) zzicVar5.zzu().zzb());
                    zzicVarZzaE.zzH(zzicVar5.zzu().zzc());
                    try {
                        try {
                            if (zzjlVarZzB.zzo(zzjk.ANALYTICS_STORAGE) && zzhVarZzu.zzd() != null) {
                                zzicVarZzaE.zzW(zzlp.zzc((String) Preconditions.checkNotNull(zzhVarZzu.zzd()), Long.toString(zzbgVar.zzd)));
                            }
                            if (!TextUtils.isEmpty(zzhVarZzu.zzl())) {
                                zzicVarZzaE.zzah((String) Preconditions.checkNotNull(zzhVarZzu.zzl()));
                            }
                            strZzc = zzhVarZzu.zzc();
                            zzpgVar2 = zzlpVarZzn.zzg;
                            listZzn = zzpgVar2.zzj().zzn(strZzc);
                            it = listZzn.iterator();
                            do {
                                if (!it.hasNext()) {
                                    zzpnVar = null;
                                    break;
                                }
                                zzpnVar = (zzpn) it.next();
                            } while (!"_lte".equals(zzpnVar.zzc));
                            if (zzpnVar != null || zzpnVar.zze == null) {
                                zzpn zzpnVar6 = new zzpn(strZzc, "auto", "_lte", zzlpVarZzn.zzu.zzaZ().currentTimeMillis(), 0L);
                                listZzn.add(zzpnVar6);
                                zzpgVar2.zzj().zzl(zzpnVar6);
                            }
                            zziuVarArr = new com.google.android.gms.internal.measurement.zziu[listZzn.size()];
                            while (i < listZzn.size()) {
                                com.google.android.gms.internal.measurement.zzit zzitVarZzm3 = com.google.android.gms.internal.measurement.zziu.zzm();
                                zzitVarZzm3.zzb(((zzpn) listZzn.get(i)).zzc);
                                zzitVarZzm3.zza(((zzpn) listZzn.get(i)).zzd);
                                zzpgVar2.zzp().zzc(zzitVarZzm3, ((zzpn) listZzn.get(i)).zze);
                                zziuVarArr[i] = (com.google.android.gms.internal.measurement.zziu) zzitVarZzm3.zzbc();
                            }
                            zzicVarZzaE.zzq(Arrays.asList(zziuVarArr));
                            zzpg zzpgVar6 = zzlpVarZzn.zzg;
                            zzpgVar6.zzI(zzhVarZzu, zzicVarZzaE);
                            zzpgVar6.zzJ(zzhVarZzu, zzicVarZzaE);
                            zzgv zzgvVarZza3 = zzgv.zza(zzbgVar);
                            zzicVar = zzlpVarZzn.zzu;
                            zzpp zzppVarZzk3 = zzicVar.zzk();
                            bundle = zzgvVarZza3.zzd;
                            zzppVarZzk3.zzI(bundle, zzpgVar2.zzj().zzU(str2));
                            zzicVar.zzk().zzG(zzgvVarZza3, zzicVar.zzc().zzd(str2));
                            try {
                                bundle.putLong("_c", 1L);
                                zzicVar.zzaV().zzj().zza("Marking in-app purchase as real-time");
                                bundle.putLong("_r", 1L);
                                String str6 = zzbgVar.zzc;
                                bundle.putString(p23.c, str6);
                                if (zzicVar.zzk().zzaa(zzicVarZzaE.zzK(), zzhVarZzu.zzay())) {
                                    zzicVar.zzk().zzM(bundle, "_dbg", 1L);
                                    zzicVar.zzk().zzM(bundle, "_r", 1L);
                                }
                                zzav zzavVarZzj4 = zzpgVar2.zzj();
                                str = zzbgVar.zza;
                                zzbcVarZzf = zzavVarZzj4.zzf(str2, str);
                                if (zzbcVarZzf == null) {
                                    zzhVar = zzhVarZzu;
                                    obj = null;
                                    zzbcVarZza = new zzbc(str2, str, 0L, 0L, 0L, zzbgVar.zzd, 0L, null, null, null, null);
                                    j = 0;
                                } else {
                                    zzhVar = zzhVarZzu;
                                    obj = null;
                                    long j4 = zzbcVarZzf.zzf;
                                    zzbcVarZza = zzbcVarZzf.zza(zzbgVar.zzd);
                                    j = j4;
                                }
                                zzpgVar2.zzj().zzh(zzbcVarZza);
                                try {
                                    zzbb zzbbVar3 = new zzbb(zzlpVarZzn.zzu, str6, str2, str, zzbgVar.zzd, j, bundle);
                                    zzhrVarZzk = com.google.android.gms.internal.measurement.zzhs.zzk();
                                    zzhrVarZzk.zzo(zzbbVar3.zzd);
                                    zzhrVarZzk.zzl(zzbbVar3.zzb);
                                    zzhrVarZzk.zzq(zzbbVar3.zze);
                                    zzbeVar = zzbbVar3.zzf;
                                    zzbdVar = new zzbd(zzbeVar);
                                    while (zzbdVar.hasNext()) {
                                        String next3 = zzbdVar.next();
                                        zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                                        zzhvVarZzn.zzb(next3);
                                        objZza = zzbeVar.zza(next3);
                                        if (objZza != null) {
                                            zzpgVar2.zzp().zzd(zzhvVarZzn, objZza);
                                            zzhrVarZzk.zzg(zzhvVarZzn);
                                        }
                                    }
                                    zzicVarZzaE.zzg(zzhrVarZzk);
                                    com.google.android.gms.internal.measurement.zzie zzieVarZza3 = com.google.android.gms.internal.measurement.zzig.zza();
                                    com.google.android.gms.internal.measurement.zzht zzhtVarZza3 = com.google.android.gms.internal.measurement.zzhu.zza();
                                    zzhtVarZza3.zzb(zzbcVarZza.zzc);
                                    zzhtVarZza3.zza(str);
                                    zzieVarZza3.zza(zzhtVarZza3);
                                    zzicVarZzaE.zzap(zzieVarZza3);
                                    zzicVarZzaE.zzaf(zzpgVar2.zzm().zzb(zzhVar.zzc(), Collections.emptyList(), zzicVarZzaE.zzk(), Long.valueOf(zzhrVarZzk.zzn()), Long.valueOf(zzhrVarZzk.zzn()), false));
                                    if (zzhrVarZzk.zzm()) {
                                        zzicVarZzaE.zzv(zzhrVarZzk.zzn());
                                        zzicVarZzaE.zzx(zzhrVarZzk.zzn());
                                    }
                                    jZzp = zzhVar.zzp();
                                    if (jZzp != 0) {
                                        zzicVarZzaE.zzA(jZzp);
                                    }
                                    jZzn = zzhVar.zzn();
                                    if (jZzn != 0) {
                                        zzicVarZzaE.zzy(jZzn);
                                    } else if (jZzp != 0) {
                                        zzicVarZzaE.zzy(jZzp);
                                    }
                                    strZzh = zzhVar.zzh();
                                    zzrb.zza();
                                    if (zzicVar.zzc().zzp(str2, zzfy.zzaM) && strZzh != null) {
                                        zzicVarZzaE.zzau(strZzh);
                                    }
                                    zzhVar.zzL();
                                    zzicVarZzaE.zzZ((int) zzhVar.zzG());
                                    zzicVar.zzc().zzi();
                                    zzicVarZzaE.zzO(133005L);
                                    zzicVarZzaE.zzs(zzicVar.zzaZ().currentTimeMillis());
                                    zzicVarZzaE.zzae(true);
                                    zzpgVar6.zzS(zzicVarZzaE.zzK(), zzicVarZzaE);
                                    zzhzVarZzh.zze(zzicVarZzaE);
                                    zzh zzhVar4 = zzhVar;
                                    zzhVar4.zzo(zzicVarZzaE.zzu());
                                    zzhVar4.zzq(zzicVarZzaE.zzw());
                                    zzpgVar2.zzj().zzv(zzhVar4, false, false);
                                    zzpgVar2.zzj().zzc();
                                    zzpgVar2.zzj().zzd();
                                    try {
                                        return zzpgVar2.zzp().zzv(((com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc()).zzcc());
                                    } catch (IOException e2) {
                                        zzlpVarZzn.zzu.zzaV().zzb().zzc("Data loss. Failed to bundle and serialize. appId", zzgu.zzl(str2), e2);
                                        return obj;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r4 = zzlpVarZzn;
                                    r4.zzg.zzj().zzd();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = zzlpVarZzn;
                            }
                        } catch (SecurityException e3) {
                            zzlpVarZzn.zzu.zzaV().zzj().zzb("app instance id encryption failed", e3.getMessage());
                            bArr = new byte[0];
                            zzpgVar = zzlpVarZzn.zzg;
                            zzavVarZzj = zzpgVar.zzj();
                            zzavVarZzj.zzd();
                            return bArr;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r4 = zzbgVar;
                    }
                } else {
                    zzlpVarZzn.zzu.zzaV().zzj().zzb("Log and bundle disabled. package_name", str2);
                    bArr = new byte[0];
                }
                zzavVarZzj.zzd();
                return bArr;
            }
            zzlpVarZzn.zzu.zzaV().zzj().zzb("Log and bundle not available. package_name", str2);
            bArr = new byte[0];
            zzavVarZzj = zzpgVar3.zzj();
            zzavVarZzj.zzd();
            return bArr;
        } catch (Throwable th4) {
            th = th4;
            r4 = zzlpVarZzn;
            r4.zzg.zzj().zzd();
            throw th;
        }
    }
}
