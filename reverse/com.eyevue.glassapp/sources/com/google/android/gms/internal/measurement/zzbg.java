package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbg extends zzav {
    public zzbg() {
        this.zza.add(zzbk.FOR_IN);
        this.zza.add(zzbk.FOR_IN_CONST);
        this.zza.add(zzbk.FOR_IN_LET);
        this.zza.add(zzbk.FOR_LET);
        this.zza.add(zzbk.FOR_OF);
        this.zza.add(zzbk.FOR_OF_CONST);
        this.zza.add(zzbk.FOR_OF_LET);
        this.zza.add(zzbk.WHILE);
    }

    private static zzao zzc(zzbe zzbeVar, zzao zzaoVar, zzao zzaoVar2) {
        return zze(zzbeVar, zzaoVar.zzf(), zzaoVar2);
    }

    private static zzao zzd(zzbe zzbeVar, zzao zzaoVar, zzao zzaoVar2) {
        if (zzaoVar instanceof Iterable) {
            return zze(zzbeVar, ((Iterable) zzaoVar).iterator(), zzaoVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    private static zzao zze(zzbe zzbeVar, Iterator it, zzao zzaoVar) {
        if (it != null) {
            while (it.hasNext()) {
                zzao zzaoVarZzb = zzbeVar.zza((zzao) it.next()).zzb((zzae) zzaoVar);
                if (zzaoVarZzb instanceof zzag) {
                    zzag zzagVar = (zzag) zzaoVarZzb;
                    if ("break".equals(zzagVar.zzg())) {
                        return zzao.zzf;
                    }
                    if ("return".equals(zzagVar.zzg())) {
                        return zzagVar;
                    }
                }
            }
        }
        return zzao.zzf;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x02de  */
    /* JADX WARN: Code duplicated, block: B:90:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzav
    public final zzao zza(String str, zzg zzgVar, List list) {
        zzao zzaoVarZzb;
        zzag zzagVar;
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = zzh.zze(str).ordinal();
        if (iOrdinal == 65) {
            zzh.zza(zzbk.WHILE.name(), 4, list);
            zzao zzaoVar = (zzao) list.get(0);
            zzao zzaoVar2 = (zzao) list.get(1);
            zzao zzaoVar3 = (zzao) list.get(2);
            zzao zzaoVarZza = zzgVar.zza((zzao) list.get(3));
            if (!zzgVar.zza(zzaoVar3).zze().booleanValue()) {
                while (zzgVar.zza(zzaoVar).zze().booleanValue()) {
                    zzaoVarZzb = zzgVar.zzb((zzae) zzaoVarZza);
                    if (zzaoVarZzb instanceof zzag) {
                        zzagVar = (zzag) zzaoVarZzb;
                        if ("break".equals(zzagVar.zzg())) {
                            return zzao.zzf;
                        }
                        if ("return".equals(zzagVar.zzg())) {
                        }
                    }
                    zzgVar.zza(zzaoVar2);
                }
                return zzao.zzf;
            }
            zzao zzaoVarZzb2 = zzgVar.zzb((zzae) zzaoVarZza);
            if (!(zzaoVarZzb2 instanceof zzag)) {
                while (zzgVar.zza(zzaoVar).zze().booleanValue()) {
                    zzaoVarZzb = zzgVar.zzb((zzae) zzaoVarZza);
                    if (zzaoVarZzb instanceof zzag) {
                        zzagVar = (zzag) zzaoVarZzb;
                        if ("break".equals(zzagVar.zzg())) {
                            return zzao.zzf;
                        }
                        if ("return".equals(zzagVar.zzg())) {
                        }
                    }
                    zzgVar.zza(zzaoVar2);
                }
                return zzao.zzf;
            }
            zzagVar = (zzag) zzaoVarZzb2;
            if ("break".equals(zzagVar.zzg())) {
                return zzao.zzf;
            }
            if (!"return".equals(zzagVar.zzg())) {
                while (zzgVar.zza(zzaoVar).zze().booleanValue()) {
                    zzaoVarZzb = zzgVar.zzb((zzae) zzaoVarZza);
                    if (zzaoVarZzb instanceof zzag) {
                        zzagVar = (zzag) zzaoVarZzb;
                        if ("break".equals(zzagVar.zzg())) {
                            return zzao.zzf;
                        }
                        if ("return".equals(zzagVar.zzg())) {
                        }
                    }
                    zzgVar.zza(zzaoVar2);
                }
                return zzao.zzf;
            }
            return zzagVar;
        }
        switch (iOrdinal) {
            case 26:
                zzh.zza(zzbk.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return zzc(new zzbf(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            case 27:
                zzh.zza(zzbk.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return zzc(new zzbc(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            case 28:
                zzh.zza(zzbk.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return zzc(new zzbd(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            case 29:
                zzh.zza(zzbk.FOR_LET.name(), 4, list);
                zzao zzaoVarZza2 = zzgVar.zza((zzao) list.get(0));
                if (!(zzaoVarZza2 instanceof zzae)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                zzae zzaeVar = (zzae) zzaoVarZza2;
                zzao zzaoVar4 = (zzao) list.get(1);
                zzao zzaoVar5 = (zzao) list.get(2);
                zzao zzaoVarZza3 = zzgVar.zza((zzao) list.get(3));
                zzg zzgVarZzc = zzgVar.zzc();
                for (int i = 0; i < zzaeVar.zzh(); i++) {
                    String strZzc = zzaeVar.zzl(i).zzc();
                    zzgVarZzc.zze(strZzc, zzgVar.zzh(strZzc));
                }
                while (zzgVar.zza(zzaoVar4).zze().booleanValue()) {
                    zzao zzaoVarZzb3 = zzgVar.zzb((zzae) zzaoVarZza3);
                    if (zzaoVarZzb3 instanceof zzag) {
                        zzag zzagVar2 = (zzag) zzaoVarZzb3;
                        if ("break".equals(zzagVar2.zzg())) {
                            return zzao.zzf;
                        }
                        if ("return".equals(zzagVar2.zzg())) {
                            return zzagVar2;
                        }
                    }
                    zzg zzgVarZzc2 = zzgVar.zzc();
                    for (int i2 = 0; i2 < zzaeVar.zzh(); i2++) {
                        String strZzc2 = zzaeVar.zzl(i2).zzc();
                        zzgVarZzc2.zze(strZzc2, zzgVarZzc.zzh(strZzc2));
                    }
                    zzgVarZzc2.zza(zzaoVar5);
                    zzgVarZzc = zzgVarZzc2;
                }
                return zzao.zzf;
            case 30:
                zzh.zza(zzbk.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return zzd(new zzbf(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            case 31:
                zzh.zza(zzbk.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return zzd(new zzbc(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            case 32:
                zzh.zza(zzbk.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof zzas)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return zzd(new zzbd(zzgVar, ((zzao) list.get(0)).zzc()), zzgVar.zza((zzao) list.get(1)), zzgVar.zza((zzao) list.get(2)));
            default:
                return super.zzb(str);
        }
    }
}
