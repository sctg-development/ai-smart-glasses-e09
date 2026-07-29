package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vn1;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class HashAccumulator {
    private int zaa = 1;

    @vn1
    @kya
    @KeepForSdk
    public HashAccumulator addObject(@l1b Object obj) {
        this.zaa = (this.zaa * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    @KeepForSdk
    public int hash() {
        return this.zaa;
    }

    @vn1
    @kya
    public final HashAccumulator zaa(boolean z) {
        this.zaa = (this.zaa * 31) + (z ? 1 : 0);
        return this;
    }
}
