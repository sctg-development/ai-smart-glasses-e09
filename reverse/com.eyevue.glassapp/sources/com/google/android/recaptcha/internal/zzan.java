package com.google.android.recaptcha.internal;

import android.content.Context;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import defpackage.bw3;
import defpackage.dza;
import defpackage.ff2;
import defpackage.ira;
import defpackage.k1b;
import defpackage.opd;
import defpackage.ora;
import defpackage.r13;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;

/* JADX INFO: loaded from: classes4.dex */
public final class zzan {
    public ff2 zza;

    @dza
    private final r13 zzb;

    @dza
    private final zzek zzc;

    @dza
    private final StandardIntegrityManager zzd;
    private long zzf;
    private boolean zzh;

    @dza
    private zzao zze = zzao.zza;

    @dza
    private final ira zzg = ora.Mutex$default(false, 1, null);

    public zzan(@dza Context context, @dza r13 r13Var, @dza zzek zzekVar, @dza StandardIntegrityManager standardIntegrityManager, long j) {
        this.zzb = r13Var;
        this.zzc = zzekVar;
        this.zzd = standardIntegrityManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzi(uy2 uy2Var) throws Exception {
        zzag zzagVar;
        if (uy2Var instanceof zzag) {
            zzagVar = (zzag) uy2Var;
            int i = zzagVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzagVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzagVar = new zzag(this, uy2Var);
            }
        } else {
            zzagVar = new zzag(this, uy2Var);
        }
        Object objAwait = zzagVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzagVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objAwait);
            bw3 bw3VarZza = zzbx.zza(this.zzd.prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.zzf).build()));
            zzagVar.zzc = 1;
            objAwait = bw3VarZza.await(zzagVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objAwait);
        }
        return objAwait;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
    
        if (r7 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzj(java.lang.String r6, defpackage.uy2 r7) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.google.android.recaptcha.internal.zzah
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.recaptcha.internal.zzah r0 = (com.google.android.recaptcha.internal.zzah) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzah r0 = new com.google.android.recaptcha.internal.zzah
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.zza
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzc
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.opd.throwOnFailure(r7)
            goto L6d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.String r6 = r0.zzd
            defpackage.opd.throwOnFailure(r7)
            goto L4b
        L3a:
            defpackage.opd.throwOnFailure(r7)
            ff2 r7 = r5.zzf()
            r0.zzd = r6
            r0.zzc = r4
            java.lang.Object r7 = r7.await(r0)
            if (r7 == r1) goto L74
        L4b:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenProvider r7 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenProvider) r7
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r2 = com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest.builder()
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest$Builder r6 = r2.setRequestHash(r6)
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityTokenRequest r6 = r6.build()
            com.google.android.gms.tasks.Task r6 = r7.request(r6)
            bw3 r6 = com.google.android.recaptcha.internal.zzbx.zza(r6)
            r7 = 0
            r0.zzd = r7
            r0.zzc = r3
            java.lang.Object r7 = r6.await(r0)
            if (r7 != r1) goto L6d
            goto L74
        L6d:
            com.google.android.play.core.integrity.StandardIntegrityManager$StandardIntegrityToken r7 = (com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken) r7
            java.lang.String r6 = r7.token()
            return r6
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzan.zzj(java.lang.String, uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object zzc(@dza String str, @dza uy2 uy2Var) throws Exception {
        zzaf zzafVar;
        zzan zzanVar;
        if (uy2Var instanceof zzaf) {
            zzafVar = (zzaf) uy2Var;
            int i = zzafVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzafVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzafVar = new zzaf(this, uy2Var);
            }
        } else {
            zzafVar = new zzaf(this, uy2Var);
        }
        Object objZzj = zzafVar.zza;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = zzafVar.zzc;
        if (i2 == 0) {
            opd.throwOnFailure(objZzj);
            try {
                zzafVar.zzd = this;
                zzafVar.zze = str;
                zzafVar.zzc = 1;
                objZzj = zzj(str, zzafVar);
                if (objZzj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzanVar = this;
            } catch (Exception unused) {
                zzanVar = this;
                zzafVar.zzd = zzanVar;
                zzafVar.zze = str;
                zzafVar.zzc = 2;
                if (zzanVar.zze(zzafVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzafVar.zzd = null;
                zzafVar.zze = null;
                zzafVar.zzc = 3;
                objZzj = zzanVar.zzj(str, zzafVar);
                if (objZzj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (String) objZzj;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    str = zzafVar.zze;
                    zzanVar = zzafVar.zzd;
                    opd.throwOnFailure(objZzj);
                    zzafVar.zzd = null;
                    zzafVar.zze = null;
                    zzafVar.zzc = 3;
                    objZzj = zzanVar.zzj(str, zzafVar);
                    if (objZzj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objZzj);
                }
                return (String) objZzj;
            }
            str = zzafVar.zze;
            zzanVar = zzafVar.zzd;
            try {
                opd.throwOnFailure(objZzj);
            } catch (Exception unused2) {
                zzafVar.zzd = zzanVar;
                zzafVar.zze = str;
                zzafVar.zzc = 2;
                if (zzanVar.zze(zzafVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzafVar.zzd = null;
                zzafVar.zze = null;
                zzafVar.zzc = 3;
                objZzj = zzanVar.zzj(str, zzafVar);
                if (objZzj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (String) objZzj;
            }
        }
        return (String) objZzj;
    }

    @k1b
    public final Object zzd(long j, @dza uy2 uy2Var) {
        this.zzf = j;
        return u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        if (r15 == r1) goto L36;
     */
    @defpackage.k1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zze(@defpackage.dza defpackage.uy2 r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.google.android.recaptcha.internal.zzak
            if (r0 == 0) goto L13
            r0 = r15
            com.google.android.recaptcha.internal.zzak r0 = (com.google.android.recaptcha.internal.zzak) r0
            int r1 = r0.zzd
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzd = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzak r0 = new com.google.android.recaptcha.internal.zzak
            r0.<init>(r14, r15)
        L18:
            java.lang.Object r15 = r0.zzb
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzd
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            defpackage.opd.throwOnFailure(r15)
            goto Lb3
        L2e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L36:
            java.lang.Object r2 = r0.zza
            ira r2 = (defpackage.ira) r2
            com.google.android.recaptcha.internal.zzan r6 = r0.zze
            defpackage.opd.throwOnFailure(r15)
            goto L52
        L40:
            defpackage.opd.throwOnFailure(r15)
            ira r2 = r14.zzg
            r0.zze = r14
            r0.zza = r2
            r0.zzd = r4
            java.lang.Object r15 = r2.lock(r5, r0)
            if (r15 == r1) goto Lba
            r6 = r14
        L52:
            com.google.android.recaptcha.internal.zzao r15 = r6.zze     // Catch: java.lang.Throwable -> L62
            com.google.android.recaptcha.internal.zzao r7 = com.google.android.recaptcha.internal.zzao.zza     // Catch: java.lang.Throwable -> L62
            boolean r15 = defpackage.t08.areEqual(r15, r7)     // Catch: java.lang.Throwable -> L62
            if (r15 != 0) goto L64
            u1h r15 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L62
            r2.unlock(r5)
            return r15
        L62:
            r15 = move-exception
            goto Lb6
        L64:
            com.google.android.recaptcha.internal.zzao r15 = com.google.android.recaptcha.internal.zzao.zzb     // Catch: java.lang.Throwable -> L62
            r6.zze = r15     // Catch: java.lang.Throwable -> L62
            u1h r15 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L62
            r2.unlock(r5)
            com.google.android.recaptcha.internal.zzek r2 = r6.zzc
            java.lang.String r7 = r2.zzd()
            r2.zzc(r7)
            r2.zzb(r3)
            r7 = 38
            com.google.android.recaptcha.internal.zzen r2 = r2.zzf(r7)
            ff2 r7 = defpackage.hf2.CompletableDeferred$default(r5, r4, r5)
            r6.zza = r7
            r13 r8 = r6.zzb
            com.google.android.recaptcha.internal.zzam r11 = new com.google.android.recaptcha.internal.zzam
            r11.<init>(r6, r2, r5)
            r12 = 3
            r13 = 0
            r9 = 0
            r10 = 0
            defpackage.mf1.launch$default(r8, r9, r10, r11, r12, r13)
            r0.zze = r5
            r0.zza = r5
            r0.zzd = r3
            boolean r0 = r6.zzh
            if (r0 != 0) goto Lb0
            java.util.Timer r7 = new java.util.Timer
            r7.<init>()
            com.google.android.recaptcha.internal.zzai r8 = new com.google.android.recaptcha.internal.zzai
            r8.<init>(r6)
            r11 = 28800000(0x1b77400, double:1.42290906E-316)
            r9 = r11
            r7.schedule(r8, r9, r11)
            r6.zzh = r4
        Lb0:
            if (r15 != r1) goto Lb3
            goto Lba
        Lb3:
            u1h r15 = defpackage.u1h.a
            return r15
        Lb6:
            r2.unlock(r5)
            throw r15
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzan.zze(uy2):java.lang.Object");
    }

    @dza
    public final ff2 zzf() {
        ff2 ff2Var = this.zza;
        if (ff2Var != null) {
            return ff2Var;
        }
        return null;
    }
}
