package com.google.firebase.sessions;

import defpackage.b0d;
import defpackage.de3;
import defpackage.eqc;
import defpackage.g40;
import defpackage.g8e;
import defpackage.jd5;
import defpackage.jl5;
import defpackage.l2d;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class c implements jd5<g40> {
    public final b0d<jl5> a;

    public c(b0d<jl5> b0dVar) {
        this.a = b0dVar;
    }

    public static g40 applicationInfo(jl5 jl5Var) {
        return (g40) eqc.checkNotNullFromProvides(b.InterfaceC0265b.a.applicationInfo(jl5Var));
    }

    public static c create(b0d<jl5> b0dVar) {
        return new c(b0dVar);
    }

    @Override // defpackage.b0d
    public g40 get() {
        return applicationInfo(this.a.get());
    }
}
