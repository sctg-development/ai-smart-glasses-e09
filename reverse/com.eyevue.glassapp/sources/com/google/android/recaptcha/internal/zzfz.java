package com.google.android.recaptcha.internal;

import defpackage.d92;
import defpackage.dza;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfz {

    @dza
    private final zzjj zza;

    public zzfz() {
        this(1);
    }

    @dza
    public final List zwk() {
        return zza();
    }

    @dza
    public final List zza() {
        return d92.toList(this.zza);
    }

    public final boolean zzb(@dza List list) {
        this.zza.add(list);
        return true;
    }

    public zzfz(int i) {
        this.zza = zzjj.zza(i);
    }
}
