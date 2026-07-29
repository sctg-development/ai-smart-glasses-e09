package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class LifecycleActivity {
    private final Object zza;

    public LifecycleActivity(@kya Activity activity) {
        Preconditions.checkNotNull(activity, "Activity must not be null");
        this.zza = activity;
    }

    public final boolean zza() {
        return this.zza instanceof FragmentActivity;
    }

    public final boolean zzb() {
        return this.zza instanceof Activity;
    }

    @kya
    public final Activity zzc() {
        return (Activity) this.zza;
    }

    @kya
    public final FragmentActivity zzd() {
        return (FragmentActivity) this.zza;
    }

    @KeepForSdk
    @Deprecated
    public LifecycleActivity(@kya ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
