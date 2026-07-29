package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.a2i;
import defpackage.b9i;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
abstract class bm extends b9i {
    final /* synthetic */ bn f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(@l1b bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f = bnVar;
    }

    @Override // defpackage.b9i
    public final void a(Exception exc) {
        if (!(exc instanceof a2i)) {
            super.a(exc);
        } else if (bn.k(this.f)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
