package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.g3i;

/* JADX INFO: loaded from: classes4.dex */
class bi extends g3i {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // defpackage.h3i
    public final void b(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // defpackage.h3i
    public void c(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // defpackage.h3i
    public final void d(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // defpackage.h3i
    public void e(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }
}
