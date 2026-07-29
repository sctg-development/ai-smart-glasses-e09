package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.b9i;
import defpackage.d2i;

/* JADX INFO: loaded from: classes4.dex */
final class be extends b9i {
    final /* synthetic */ Context a;
    final /* synthetic */ bn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bn bnVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.b = bnVar;
        this.a = context;
    }

    @Override // defpackage.b9i
    public final void b() {
        this.b.d.trySetResult(Integer.valueOf(d2i.a(this.a)));
    }
}
