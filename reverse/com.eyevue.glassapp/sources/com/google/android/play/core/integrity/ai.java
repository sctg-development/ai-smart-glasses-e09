package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.b4i;
import defpackage.if7;
import defpackage.z8i;

/* JADX INFO: loaded from: classes4.dex */
final class ai extends b4i {
    final /* synthetic */ aj a;
    private final z8i b = new z8i("OnRequestIntegrityTokenCallback");
    private final TaskCompletionSource c;

    public ai(aj ajVar, TaskCompletionSource taskCompletionSource) {
        this.a = ajVar;
        this.c = taskCompletionSource;
    }

    @Override // defpackage.c4i
    public final void b(Bundle bundle) {
        this.a.a.v(this.c);
        this.b.d("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = this.a.e.a(bundle);
        if (apiExceptionA != null) {
            this.c.trySetException(apiExceptionA);
            return;
        }
        String string = bundle.getString(if7.h);
        if (string == null) {
            this.c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        ah ahVar = new ah(this, this.a.c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.c;
        a aVar = new a();
        aVar.b(string);
        aVar.a(ahVar);
        taskCompletionSource.trySetResult(aVar.c());
    }
}
