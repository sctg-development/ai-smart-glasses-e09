package com.google.android.gms.internal.common;

import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class zzi {
    private final Class zza;

    @l1b
    private final Object zzb;

    private zzi(Class cls, @l1b Object obj) {
        this.zza = cls;
        this.zzb = obj;
    }

    public static zzi zzb(Class cls, @l1b Object obj) {
        return new zzi(cls, obj);
    }

    public final Class zzc() {
        return this.zza;
    }

    @l1b
    public final Object zzd() {
        return this.zzb;
    }

    public /* synthetic */ zzi(Class cls, Object obj, byte[] bArr) {
        this(cls, obj);
    }
}
