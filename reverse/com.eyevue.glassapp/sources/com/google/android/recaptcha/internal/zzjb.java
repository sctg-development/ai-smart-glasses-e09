package com.google.android.recaptcha.internal;

import android.os.Build;
import defpackage.dza;
import defpackage.pg9;
import defpackage.rtg;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjb {
    @dza
    public static final Map zza() {
        Map mapMutableMapOf = pg9.mutableMapOf(rtg.to(-4, zzba.zzo), rtg.to(-12, zzba.zzp), rtg.to(-6, zzba.zzk), rtg.to(-11, zzba.zzm), rtg.to(-13, zzba.zzq), rtg.to(-14, zzba.zzr), rtg.to(-2, zzba.zzl), rtg.to(-7, zzba.zzs), rtg.to(-5, zzba.zzt), rtg.to(-9, zzba.zzu), rtg.to(-8, zzba.zzE), rtg.to(-15, zzba.zzn), rtg.to(-1, zzba.zzv), rtg.to(-3, zzba.zzx), rtg.to(-10, zzba.zzy));
        int i = Build.VERSION.SDK_INT;
        mapMutableMapOf.put(-16, zzba.zzw);
        if (i >= 27) {
            mapMutableMapOf.put(1, zzba.zzA);
            mapMutableMapOf.put(2, zzba.zzB);
            mapMutableMapOf.put(0, zzba.zzC);
            mapMutableMapOf.put(3, zzba.zzD);
        }
        if (i >= 29) {
            mapMutableMapOf.put(4, zzba.zzz);
        }
        return mapMutableMapOf;
    }
}
