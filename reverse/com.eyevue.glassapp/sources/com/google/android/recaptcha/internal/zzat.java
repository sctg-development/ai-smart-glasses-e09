package com.google.android.recaptcha.internal;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.og9;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzat extends ah8 implements dm6 {
    public static final zzat zza = new zzat();

    public zzat() {
        super(0);
    }

    public static final Map zza() {
        Map map = zzav.zzc;
        LinkedHashMap linkedHashMap = new LinkedHashMap(og9.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((zzaw) entry.getValue()).zzb());
        }
        return linkedHashMap;
    }

    @Override // defpackage.dm6
    public final /* bridge */ /* synthetic */ Object invoke() {
        return zza();
    }
}
