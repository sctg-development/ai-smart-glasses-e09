package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzpo implements Iterable<Object> {
    private final /* synthetic */ List zza;
    private final /* synthetic */ List zzb;

    public zzpo(zzpl zzplVar, List list, List list2) {
        this.zza = list;
        this.zzb = list2;
        Objects.requireNonNull(zzplVar);
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new zzpq(this.zza.iterator(), this.zzb.iterator());
    }
}
