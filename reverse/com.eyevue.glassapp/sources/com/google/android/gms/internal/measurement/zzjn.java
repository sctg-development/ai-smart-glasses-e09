package com.google.android.gms.internal.measurement;

import android.content.Context;
import defpackage.i1b;
import defpackage.qqf;
import defpackage.qqh;
import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
final class zzjn extends zzkh {
    private final Context zza;

    @i1b
    private final qqf zzb;

    public zzjn(Context context, @i1b qqf qqfVar) {
        this.zza = context;
        this.zzb = qqfVar;
    }

    public final boolean equals(Object obj) {
        qqf qqfVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkh) {
            zzkh zzkhVar = (zzkh) obj;
            if (this.zza.equals(zzkhVar.zza()) && ((qqfVar = this.zzb) != null ? qqfVar.equals(zzkhVar.zzb()) : zzkhVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
        qqf qqfVar = this.zzb;
        return (iHashCode * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (qqfVar == null ? 0 : qqfVar.hashCode());
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(string);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf);
        sb.append(qqh.e);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    @i1b
    public final qqf zzb() {
        return this.zzb;
    }
}
