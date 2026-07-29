package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: classes4.dex */
final class zzaw extends zzar {
    private final zzaz zza;

    public zzaw(zzaz zzazVar, int i) {
        super(zzazVar.size(), i);
        this.zza = zzazVar;
    }

    @Override // com.google.android.gms.internal.fido.zzar
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
