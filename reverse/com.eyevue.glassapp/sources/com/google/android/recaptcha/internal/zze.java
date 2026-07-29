package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.lpd;
import defpackage.opd;
import defpackage.pcg;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zze {
    private boolean zza;

    @k1b
    public zzen zza(@dza String str) {
        throw null;
    }

    @k1b
    public zzen zzb() {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @k1b
    public final Object zzc(@dza String str, long j, @dza uy2 uy2Var) throws zzbd {
        zza zzaVar;
        zzen zzenVarZza;
        Exception exc;
        long j2;
        zzen zzenVar;
        zze zzeVar;
        zze zzeVar2;
        zzbd zzbdVarZza;
        long j3;
        String str2 = str;
        long j4 = j;
        if (uy2Var instanceof zza) {
            zzaVar = (zza) uy2Var;
            int i = zzaVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzaVar = new zza(this, uy2Var);
            }
        } else {
            zzaVar = new zza(this, uy2Var);
        }
        Object objWithTimeout = zzaVar.zzc;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzaVar.zze;
        if (i2 == 0) {
            opd.throwOnFailure(objWithTimeout);
            zzenVarZza = zza(str);
            try {
                zzb zzbVar = new zzb(this, str2, null);
                zzaVar.zza = this;
                zzaVar.zzf = str2;
                zzaVar.zzg = zzenVarZza;
                zzaVar.zzb = j4;
                zzaVar.zze = 1;
                objWithTimeout = pcg.withTimeout(j4, zzbVar, zzaVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzeVar2 = this;
            } catch (Exception e) {
                exc = e;
                j2 = j4;
                zzenVar = zzenVarZza;
                zzeVar = this;
                zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVarZza);
                }
                zzaVar.zza = zzeVar;
                zzaVar.zzf = str2;
                zzaVar.zzg = null;
                zzaVar.zze = 2;
                if (zzeVar.zzi(str2, j2, exc, zzaVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lpd.a aVar = lpd.b;
                zzaVar.zza = null;
                zzaVar.zzf = null;
                zzaVar.zze = 3;
                objWithTimeout = zzeVar.zzd(str2, zzaVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return lpd.m3125constructorimpl(objWithTimeout);
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    str2 = zzaVar.zzf;
                    zzeVar = (zze) zzaVar.zza;
                    opd.throwOnFailure(objWithTimeout);
                    lpd.a aVar2 = lpd.b;
                    zzaVar.zza = null;
                    zzaVar.zzf = null;
                    zzaVar.zze = 3;
                    objWithTimeout = zzeVar.zzd(str2, zzaVar);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objWithTimeout);
                }
                return lpd.m3125constructorimpl(objWithTimeout);
            }
            long j5 = zzaVar.zzb;
            zzenVar = zzaVar.zzg;
            String str3 = zzaVar.zzf;
            zzeVar2 = (zze) zzaVar.zza;
            try {
                opd.throwOnFailure(objWithTimeout);
                zzenVarZza = zzenVar;
                j4 = j5;
                str2 = str3;
            } catch (Exception e2) {
                exc = e2;
                j3 = j5;
                str2 = str3;
                zzeVar = zzeVar2;
                j2 = j3;
                zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVarZza);
                }
                zzaVar.zza = zzeVar;
                zzaVar.zzf = str2;
                zzaVar.zzg = null;
                zzaVar.zze = 2;
                if (zzeVar.zzi(str2, j2, exc, zzaVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lpd.a aVar3 = lpd.b;
                zzaVar.zza = null;
                zzaVar.zzf = null;
                zzaVar.zze = 3;
                objWithTimeout = zzeVar.zzd(str2, zzaVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return lpd.m3125constructorimpl(objWithTimeout);
            }
        }
        try {
            Object objM3134unboximpl = ((lpd) objWithTimeout).m3134unboximpl();
            opd.throwOnFailure(objM3134unboximpl);
            zzsi zzsiVar = (zzsi) objM3134unboximpl;
            if (zzenVarZza != null) {
                zzenVarZza.zza();
            }
            return lpd.m3125constructorimpl(zzsiVar);
        } catch (Exception e3) {
            exc = e3;
            j3 = j4;
            zzenVar = zzenVarZza;
            zzeVar = zzeVar2;
            j2 = j3;
            zzbdVarZza = zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzaa, exc.getMessage()));
            if (zzenVar != null) {
                zzenVar.zzb(zzbdVarZza);
            }
            zzaVar.zza = zzeVar;
            zzaVar.zzf = str2;
            zzaVar.zzg = null;
            zzaVar.zze = 2;
            if (zzeVar.zzi(str2, j2, exc, zzaVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lpd.a aVar4 = lpd.b;
            zzaVar.zza = null;
            zzaVar.zzf = null;
            zzaVar.zze = 3;
            objWithTimeout = zzeVar.zzd(str2, zzaVar);
            if (objWithTimeout == coroutine_suspended) {
                return coroutine_suspended;
            }
            return lpd.m3125constructorimpl(objWithTimeout);
        }
    }

    @k1b
    public abstract Object zzd(@dza String str, @dza uy2 uy2Var);

    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[PHI: r9 r10 r12
      0x00a9: PHI (r9v12 com.google.android.recaptcha.internal.zzen) = (r9v8 com.google.android.recaptcha.internal.zzen), (r9v19 com.google.android.recaptcha.internal.zzen) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r10v5 com.google.android.recaptcha.internal.zze) = (r10v2 com.google.android.recaptcha.internal.zze), (r10v10 com.google.android.recaptcha.internal.zze) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r12v8 java.lang.Object) = (r12v5 java.lang.Object), (r12v1 java.lang.Object) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zze(long j, @dza zzsc zzscVar, @dza uy2 uy2Var) throws zzbd {
        zzc zzcVar;
        Exception e;
        zze zzeVar;
        zzen zzenVar;
        zzbd zzbdVar;
        zzbd zzbdVar2;
        if (uy2Var instanceof zzc) {
            zzcVar = (zzc) uy2Var;
            int i = zzcVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzcVar = new zzc(this, uy2Var);
            }
        } else {
            zzcVar = new zzc(this, uy2Var);
        }
        Object objZzj = zzcVar.zzb;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzcVar.zzd;
        if (i2 == 0) {
            opd.throwOnFailure(objZzj);
            zzen zzenVarZzb = zzb();
            if (this.zza) {
                zzenVarZzb.zza();
                lpd.a aVar = lpd.b;
                return lpd.m3125constructorimpl(u1h.a);
            }
            try {
                zzd zzdVar = new zzd(this, zzscVar, null);
                zzcVar.zza = this;
                zzcVar.zze = zzenVarZzb;
                zzcVar.zzd = 1;
                Object objWithTimeout = pcg.withTimeout(j, zzdVar, zzcVar);
                if (objWithTimeout != coroutine_suspended) {
                    zzeVar = this;
                    objZzj = objWithTimeout;
                    zzenVar = zzenVarZzb;
                }
            } catch (Exception e2) {
                e = e2;
                zzeVar = this;
                zzenVar = zzenVarZzb;
                zzeVar.zza = false;
                zzcVar.zza = zzeVar;
                zzcVar.zze = zzenVar;
                zzcVar.zzd = 2;
                objZzj = zzeVar.zzj(e, zzcVar);
                if (objZzj != coroutine_suspended) {
                    zzbdVar = (zzbd) objZzj;
                    if (zzenVar != null) {
                        zzenVar.zzb(zzbdVar);
                    }
                    zzcVar.zza = zzbdVar;
                    zzcVar.zze = null;
                    zzcVar.zzd = 3;
                    if (zzeVar.zzg(zzbdVar, zzcVar) != coroutine_suspended) {
                        zzbdVar2 = zzbdVar;
                        lpd.a aVar2 = lpd.b;
                        return lpd.m3125constructorimpl(opd.createFailure(zzbdVar2));
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                zzenVar = zzcVar.zze;
                zzeVar = (zze) zzcVar.zza;
                opd.throwOnFailure(objZzj);
                zzbdVar = (zzbd) objZzj;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzcVar.zza = zzbdVar;
                zzcVar.zze = null;
                zzcVar.zzd = 3;
                if (zzeVar.zzg(zzbdVar, zzcVar) != coroutine_suspended) {
                    zzbdVar2 = zzbdVar;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbdVar2 = (zzbd) zzcVar.zza;
            opd.throwOnFailure(objZzj);
            lpd.a aVar3 = lpd.b;
            return lpd.m3125constructorimpl(opd.createFailure(zzbdVar2));
        }
        zzenVar = zzcVar.zze;
        zzeVar = (zze) zzcVar.zza;
        try {
            opd.throwOnFailure(objZzj);
        } catch (Exception e3) {
            e = e3;
            zzeVar.zza = false;
            zzcVar.zza = zzeVar;
            zzcVar.zze = zzenVar;
            zzcVar.zzd = 2;
            objZzj = zzeVar.zzj(e, zzcVar);
            if (objZzj != coroutine_suspended) {
                zzbdVar = (zzbd) objZzj;
                if (zzenVar != null) {
                    zzenVar.zzb(zzbdVar);
                }
                zzcVar.zza = zzbdVar;
                zzcVar.zze = null;
                zzcVar.zzd = 3;
                if (zzeVar.zzg(zzbdVar, zzcVar) != coroutine_suspended) {
                    zzbdVar2 = zzbdVar;
                    lpd.a aVar4 = lpd.b;
                    return lpd.m3125constructorimpl(opd.createFailure(zzbdVar2));
                }
            }
            return coroutine_suspended;
        }
        opd.throwOnFailure(((lpd) objZzj).m3134unboximpl());
        u1h u1hVar = u1h.a;
        zzeVar.zza = true;
        if (zzenVar != null) {
            zzenVar.zza();
        }
        return lpd.m3125constructorimpl(u1hVar);
    }

    @k1b
    public abstract Object zzf(@dza String str, @dza uy2 uy2Var) throws zzbd;

    @k1b
    public Object zzg(@dza zzbd zzbdVar, @dza uy2 uy2Var) {
        return u1h.a;
    }

    @k1b
    public abstract Object zzh(@dza zzsc zzscVar, @dza uy2 uy2Var) throws zzbd;

    @k1b
    public Object zzi(@dza String str, long j, @dza Exception exc, @dza uy2 uy2Var) {
        return u1h.a;
    }

    @k1b
    public Object zzj(@dza Exception exc, @dza uy2 uy2Var) {
        return zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzap, exc.getMessage()));
    }

    public void zzk(@dza zzsr zzsrVar) {
    }

    public final boolean zzl() {
        return this.zza;
    }
}
