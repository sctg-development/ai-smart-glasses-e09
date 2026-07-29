package com.google.android.recaptcha.internal;

import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import defpackage.opd;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes4.dex */
final class zzac extends yrf implements wm6 {
    Object zza;
    int zzb;
    final /* synthetic */ zzae zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzac(zzae zzaeVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzc = zzaeVar;
        this.zzd = str;
    }

    @Override // defpackage.wo0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzac(this.zzc, this.zzd, uy2Var);
    }

    @Override // defpackage.wm6
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzac) create((r13) obj, (uy2) obj2)).invokeSuspend(u1h.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzen] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.wo0
    public final Object invokeSuspend(Object obj) {
        zzy zzyVar;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        zzen zzenVar = this.zzb;
        try {
            if (zzenVar == 0) {
                opd.throwOnFailure(obj);
                zzen zzenVarZzb = zzz.zzb(this.zzc, this.zzd);
                zzae zzaeVar = this.zzc;
                zzan zzanVar = zzaeVar.zzc;
                String str = zzaeVar.zze;
                this.zza = zzenVarZzb;
                this.zzb = 1;
                obj = zzanVar.zzc(str, this);
                zzenVar = zzenVarZzb;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (zzenVar != 1) {
                    zzyVar = (zzy) this.zza;
                    opd.throwOnFailure(obj);
                    int iZza = zzyVar.zza();
                    zztd zztdVar = (zztd) ((zzte) obj).zzr();
                    zztdVar.zzf(zzyVar.zza());
                    return new zzw(iZza, (zzte) zztdVar.zzk());
                }
                zzen zzenVar2 = (zzen) this.zza;
                opd.throwOnFailure(obj);
                zzenVar = zzenVar2;
            }
            zzenVar.zza();
            zzae zzaeVar2 = this.zzc;
            zztf zztfVarZzf = zzti.zzf();
            zztg zztgVarZzf = zzth.zzf();
            zztgVarZzf.zzw((String) obj);
            zztfVarZzf.zzf((zzth) zztgVarZzf.zzk());
            return zzz.zza(zzaeVar2, (zzti) zztfVarZzf.zzk());
        } catch (Exception e) {
            zzenVar.zzb(new zzbd(zzbb.zzb, zzba.zzaa, e.getMessage()));
            zzae zzaeVar3 = this.zzc;
            this.zza = zzaeVar3;
            int i = 2;
            this.zzb = 2;
            if (e instanceof StandardIntegrityException) {
                int errorCode = ((StandardIntegrityException) e).getErrorCode();
                if (errorCode == -100) {
                    i = 44;
                } else if (errorCode == -12) {
                    i = 39;
                } else if (errorCode == -3) {
                    i = 30;
                } else if (errorCode == -2) {
                    i = 29;
                } else if (errorCode != -1) {
                    switch (errorCode) {
                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                            i = 54;
                            break;
                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                            i = 53;
                            break;
                        case -17:
                            i = 52;
                            break;
                        case -16:
                            i = 43;
                            break;
                        case -15:
                            i = 42;
                            break;
                        case -14:
                            i = 41;
                            break;
                        default:
                            switch (errorCode) {
                                case -9:
                                    i = 36;
                                    break;
                                case -8:
                                    i = 35;
                                    break;
                                case -7:
                                    i = 34;
                                    break;
                                case -6:
                                    i = 33;
                                    break;
                                case -5:
                                    i = 32;
                                    break;
                            }
                            break;
                    }
                } else {
                    i = 28;
                }
            } else {
                i = 45;
            }
            zztd zztdVarZzf = zzte.zzf();
            zztdVarZzf.zzq(i);
            zztdVarZzf.zzr(15);
            obj = zztdVarZzf.zzk();
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzyVar = zzaeVar3;
        }
    }
}
