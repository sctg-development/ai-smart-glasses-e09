package com.google.android.gms.common.api.internal;

import defpackage.mkh;
import defpackage.vn1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class zab extends ActivityLifecycleObserver {
    private final WeakReference zaa;

    @mkh(otherwise = 2)
    public zab(zaa zaaVar) {
        this.zaa = new WeakReference(zaaVar);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    @vn1
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        zaa zaaVar = (zaa) this.zaa.get();
        if (zaaVar == null) {
            throw new IllegalStateException("The target activity has already been GC'd");
        }
        zaaVar.zac(runnable);
        return this;
    }
}
