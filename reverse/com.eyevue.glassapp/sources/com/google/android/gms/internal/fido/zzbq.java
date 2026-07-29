package com.google.android.gms.internal.fido;

import defpackage.tv1;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbq {
    public static Object zza(@tv1 Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    public static Object[] zzb(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            zza(objArr[i2], i2);
        }
        return objArr;
    }
}
