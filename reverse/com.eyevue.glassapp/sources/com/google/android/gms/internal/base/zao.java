package com.google.android.gms.internal.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.gx2;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public final class zao extends gx2 {
    @ResultIgnorabilityUnspecified
    @l1b
    @Deprecated
    public static Intent zaa(Context context, @l1b BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (zan.zaa()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, true != zan.zaa() ? 0 : 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
