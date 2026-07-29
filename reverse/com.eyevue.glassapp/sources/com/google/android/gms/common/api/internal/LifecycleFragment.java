package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public interface LifecycleFragment {
    @KeepForSdk
    void addCallback(@kya String str, @kya LifecycleCallback lifecycleCallback);

    @KeepForSdk
    @l1b
    <T extends LifecycleCallback> T getCallbackOrNull(@kya String str, @kya Class<T> cls);

    @KeepForSdk
    @l1b
    Activity getLifecycleActivity();

    @KeepForSdk
    boolean isCreated();

    @KeepForSdk
    boolean isStarted();

    @KeepForSdk
    void startActivityForResult(@kya Intent intent, int i);
}
