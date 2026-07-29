package com.google.android.gms.common.api.internal;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public final class zaci {
    public final RegisterListenerMethod zaa;
    public final UnregisterListenerMethod zab;
    public final Runnable zac;

    public zaci(@kya RegisterListenerMethod registerListenerMethod, @kya UnregisterListenerMethod unregisterListenerMethod, @kya Runnable runnable) {
        this.zaa = registerListenerMethod;
        this.zab = unregisterListenerMethod;
        this.zac = runnable;
    }
}
