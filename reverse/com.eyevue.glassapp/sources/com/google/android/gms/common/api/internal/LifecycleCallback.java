package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.be9;
import defpackage.kya;
import defpackage.l1b;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class LifecycleCallback {

    @kya
    @KeepForSdk
    protected final LifecycleFragment mLifecycleFragment;

    @KeepForSdk
    public LifecycleCallback(@kya LifecycleFragment lifecycleFragment) {
        this.mLifecycleFragment = lifecycleFragment;
    }

    @kya
    @KeepForSdk
    public static LifecycleFragment getFragment(@kya Activity activity) {
        return getFragment(new LifecycleActivity(activity));
    }

    @be9
    @KeepForSdk
    public void dump(@kya String str, @l1b FileDescriptor fileDescriptor, @kya PrintWriter printWriter, @l1b String[] strArr) {
    }

    @kya
    @KeepForSdk
    public Activity getActivity() {
        Activity lifecycleActivity = this.mLifecycleFragment.getLifecycleActivity();
        Preconditions.checkNotNull(lifecycleActivity);
        return lifecycleActivity;
    }

    @be9
    @KeepForSdk
    public void onActivityResult(int i, int i2, @l1b Intent intent) {
    }

    @be9
    @KeepForSdk
    public void onCreate(@l1b Bundle bundle) {
    }

    @be9
    @KeepForSdk
    public void onDestroy() {
    }

    @be9
    @KeepForSdk
    public void onResume() {
    }

    @be9
    @KeepForSdk
    public void onSaveInstanceState(@kya Bundle bundle) {
    }

    @be9
    @KeepForSdk
    public void onStart() {
    }

    @be9
    @KeepForSdk
    public void onStop() {
    }

    @kya
    @KeepForSdk
    public static LifecycleFragment getFragment(@kya ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    @kya
    @KeepForSdk
    public static LifecycleFragment getFragment(@kya LifecycleActivity lifecycleActivity) {
        if (lifecycleActivity.zza()) {
            return zzd.zza(lifecycleActivity.zzd());
        }
        if (lifecycleActivity.zzb()) {
            return zza.zza(lifecycleActivity.zzc());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }
}
