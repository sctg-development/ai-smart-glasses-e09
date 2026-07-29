package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzams<T> implements zzanb<T> {
    private final zzamm zza;
    private final zzanu<?, ?> zzb;
    private final boolean zzc;
    private final zzakw<?> zzd;

    private zzams(zzanu<?, ?> zzanuVar, zzakw<?> zzakwVar, zzamm zzammVar) {
        this.zzb = zzanuVar;
        this.zzc = zzakwVar.zza(zzammVar);
        this.zzd = zzakwVar;
        this.zza = zzammVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zza(T t) {
        zzanu<?, ?> zzanuVar = this.zzb;
        int iZzb = zzanuVar.zzb(zzanuVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zza(t).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zzd(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zze(T t) {
        return this.zzd.zza(t).zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    public static <T> zzams<T> zza(zzanu<?, ?> zzanuVar, zzakw<?> zzakwVar, zzamm zzammVar) {
        return new zzams<>(zzanuVar, zzakwVar, zzammVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final T zza() {
        zzamm zzammVar = this.zza;
        if (zzammVar instanceof zzalf) {
            return (T) ((zzalf) zzammVar).zzo();
        }
        return (T) zzammVar.zzq().zzf();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, T t2) {
        zzand.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzand.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:0: B:47:0x000c->B:55:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, zzanc zzancVar, zzaku zzakuVar) throws IOException {
        boolean zZzt;
        zzanu<?, ?> zzanuVar = this.zzb;
        zzakw<?> zzakwVar = this.zzd;
        Object objZzc = zzanuVar.zzc(t);
        zzakx<T> zzakxVarZzb = zzakwVar.zzb(t);
        while (zzancVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzancVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzakwVar.zza(zzakuVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzakwVar.zza(zzancVar, objZza, zzakuVar, zzakxVarZzb);
                        } else {
                            zZzt = zzanuVar.zza(objZzc, zzancVar, 0);
                        }
                    } else {
                        zZzt = zzancVar.zzt();
                    }
                    if (!zZzt) {
                        zzanuVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    zzajv zzajvVarZzp = null;
                    while (zzancVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzancVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzancVar.zzj();
                            objZza2 = zzakwVar.zza(zzakuVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzakwVar.zza(zzancVar, objZza2, zzakuVar, zzakxVarZzb);
                            } else {
                                zzajvVarZzp = zzancVar.zzp();
                            }
                        } else if (iZzd2 == 12 || !zzancVar.zzt()) {
                            break;
                        }
                    }
                    if (zzancVar.zzd() != 12) {
                        throw zzall.zzb();
                    }
                    if (zzajvVarZzp != null) {
                        if (objZza2 != null) {
                            zzakwVar.zza(zzajvVarZzp, objZza2, zzakuVar, zzakxVarZzb);
                        } else {
                            zzanuVar.zza(objZzc, iZzj, zzajvVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zzanuVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzanuVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzanuVar.zzb(t, objZzc);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[EDGE_INSN: B:56:0x0099->B:34:0x0099 BREAK  A[LOOP:1: B:18:0x0053->B:61:0x0053], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, byte[] bArr, int i, int i2, zzaju zzajuVar) throws IOException {
        zzalf zzalfVar = (zzalf) t;
        zzanx zzanxVarZzd = zzalfVar.zzb;
        if (zzanxVarZzd == zzanx.zzc()) {
            zzanxVarZzd = zzanx.zzd();
            zzalfVar.zzb = zzanxVarZzd;
        }
        ((zzalf.zzd) t).zza();
        zzalf.zzf zzfVar = null;
        while (i < i2) {
            int iZzc = zzajr.zzc(bArr, i, zzajuVar);
            int i3 = zzajuVar.zza;
            if (i3 == 11) {
                int i4 = 0;
                zzajv zzajvVar = null;
                while (iZzc < i2) {
                    iZzc = zzajr.zzc(bArr, iZzc, zzajuVar);
                    int i5 = zzajuVar.zza;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 == 2) {
                        if (i7 != 0) {
                            if (i5 != 12) {
                                break;
                                break;
                            }
                            iZzc = zzajr.zza(i5, bArr, iZzc, i2, zzajuVar);
                        } else {
                            iZzc = zzajr.zzc(bArr, iZzc, zzajuVar);
                            i4 = zzajuVar.zza;
                            zzfVar = (zzalf.zzf) this.zzd.zza(zzajuVar.zzd, this.zza, i4);
                        }
                    } else {
                        if (i6 == 3) {
                            if (zzfVar != null) {
                                zzamx.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i7 == 2) {
                                iZzc = zzajr.zza(bArr, iZzc, zzajuVar);
                                zzajvVar = (zzajv) zzajuVar.zzc;
                            }
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            iZzc = zzajr.zza(i5, bArr, iZzc, i2, zzajuVar);
                        }
                    }
                }
                if (zzajvVar != null) {
                    zzanxVarZzd.zza((i4 << 3) | 2, zzajvVar);
                }
                i = iZzc;
            } else if ((i3 & 7) == 2) {
                zzfVar = (zzalf.zzf) this.zzd.zza(zzajuVar.zzd, this.zza, i3 >>> 3);
                if (zzfVar == null) {
                    i = zzajr.zza(i3, bArr, iZzc, i2, zzanxVarZzd, zzajuVar);
                } else {
                    zzamx.zza();
                    throw new NoSuchMethodError();
                }
            } else {
                i = zzajr.zza(i3, bArr, iZzc, i2, zzajuVar);
            }
        }
        if (i != i2) {
            throw zzall.zzg();
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanb
    public final void zza(T t, zzaol zzaolVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzakz zzakzVar = (zzakz) entry.getKey();
            if (zzakzVar.zzc() == zzaoj.MESSAGE && !zzakzVar.zze() && !zzakzVar.zzd()) {
                if (entry instanceof zzalp) {
                    zzaolVar.zza(zzakzVar.zza(), (Object) ((zzalp) entry).zza().zzb());
                } else {
                    zzaolVar.zza(zzakzVar.zza(), entry.getValue());
                }
            } else {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
        }
        zzanu<?, ?> zzanuVar = this.zzb;
        zzanuVar.zza(zzanuVar.zzd(t), zzaolVar);
    }
}
