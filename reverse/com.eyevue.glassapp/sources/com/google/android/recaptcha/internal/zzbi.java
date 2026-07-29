package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.g84;
import defpackage.of1;
import defpackage.r05;
import defpackage.r13;
import defpackage.s13;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbi {

    @dza
    private final r13 zza = s13.MainScope();

    @dza
    private final r13 zzb;

    @dza
    private final r13 zzc;

    @dza
    private final r13 zzd;

    public zzbi() {
        r13 r13VarCoroutineScope = s13.CoroutineScope(r05.from(Executors.newSingleThreadExecutor()));
        of1.launch$default(r13VarCoroutineScope, null, null, new zzbh(null), 3, null);
        this.zzb = r13VarCoroutineScope;
        this.zzc = s13.CoroutineScope(g84.getIO());
        r13 r13VarCoroutineScope2 = s13.CoroutineScope(r05.from(Executors.newSingleThreadExecutor()));
        of1.launch$default(r13VarCoroutineScope2, null, null, new zzbg(null), 3, null);
        this.zzd = r13VarCoroutineScope2;
    }

    @dza
    public final r13 zza() {
        return this.zzc;
    }

    @dza
    public final r13 zzb() {
        return this.zza;
    }

    @dza
    public final r13 zzc() {
        return this.zzd;
    }

    @dza
    public final r13 zzd() {
        return this.zzb;
    }
}
