package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.i2i;
import defpackage.z1i;

/* JADX INFO: loaded from: classes4.dex */
final class at {
    private final i2i a;
    private final i2i b;

    public at(i2i i2iVar, i2i i2iVar2) {
        this.a = i2iVar;
        this.b = i2iVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, z1i z1iVar) {
        Object objA = this.a.a();
        objA.getClass();
        k kVar = (k) this.b.a();
        kVar.getClass();
        activity.getClass();
        z1iVar.getClass();
        return new as((Context) objA, kVar, activity, taskCompletionSource, z1iVar);
    }
}
