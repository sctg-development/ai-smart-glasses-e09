package com.google.firebase.sessions;

import android.content.Context;
import defpackage.ame;
import defpackage.b0d;
import defpackage.de3;
import defpackage.eqc;
import defpackage.g8e;
import defpackage.jd5;
import defpackage.l2d;
import defpackage.sg3;
import defpackage.y03;
import defpackage.zle;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Blocking"})
public final class e implements jd5<sg3<zle>> {
    public final b0d<Context> a;
    public final b0d<y03> b;
    public final b0d<ame> c;

    public e(b0d<Context> b0dVar, b0d<y03> b0dVar2, b0d<ame> b0dVar3) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
    }

    public static e create(b0d<Context> b0dVar, b0d<y03> b0dVar2, b0d<ame> b0dVar3) {
        return new e(b0dVar, b0dVar2, b0dVar3);
    }

    public static sg3<zle> sessionDataStore(Context context, y03 y03Var, ame ameVar) {
        return (sg3) eqc.checkNotNullFromProvides(b.InterfaceC0265b.a.sessionDataStore(context, y03Var, ameVar));
    }

    @Override // defpackage.b0d
    public sg3<zle> get() {
        return sessionDataStore(this.a.get(), this.b.get(), this.c.get());
    }
}
