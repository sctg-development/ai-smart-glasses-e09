package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;

/* JADX INFO: loaded from: classes4.dex */
public final class zzej {

    @dza
    private final String zza;
    private final long zzb;
    private final int zzc;

    public zzej(@dza String str, long j, int i) {
        this.zza = str;
        this.zzb = j;
        this.zzc = i;
    }

    public final boolean equals(@k1b Object obj) {
        if (!(obj instanceof zzej)) {
            return false;
        }
        zzej zzejVar = (zzej) obj;
        return t08.areEqual(zzejVar.zza, this.zza) && zzejVar.zzb == this.zzb && zzejVar.zzc == this.zzc;
    }

    public final int zza() {
        return this.zzc;
    }

    public final long zzb() {
        return this.zzb;
    }

    @dza
    public final String zzc() {
        return this.zza;
    }
}
