package com.google.firebase.sessions;

import android.content.Context;
import defpackage.b0d;
import defpackage.de3;
import defpackage.eqc;
import defpackage.g8e;
import defpackage.jd5;
import defpackage.l2d;
import defpackage.sg3;
import defpackage.xle;
import defpackage.y03;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Blocking"})
public final class d implements jd5<sg3<xle>> {
    public final b0d<Context> a;
    public final b0d<y03> b;

    public d(b0d<Context> b0dVar, b0d<y03> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static d create(b0d<Context> b0dVar, b0d<y03> b0dVar2) {
        return new d(b0dVar, b0dVar2);
    }

    public static sg3<xle> sessionConfigsDataStore(Context context, y03 y03Var) {
        return (sg3) eqc.checkNotNullFromProvides(b.InterfaceC0265b.a.sessionConfigsDataStore(context, y03Var));
    }

    @Override // defpackage.b0d
    public sg3<xle> get() {
        return sessionConfigsDataStore(this.a.get(), this.b.get());
    }
}
