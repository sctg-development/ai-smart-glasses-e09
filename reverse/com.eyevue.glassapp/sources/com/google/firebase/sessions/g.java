package com.google.firebase.sessions;

import defpackage.de3;
import defpackage.eqc;
import defpackage.g8e;
import defpackage.jd5;
import defpackage.l2d;
import defpackage.q9h;

/* JADX INFO: loaded from: classes5.dex */
@de3
@l2d
@g8e("javax.inject.Singleton")
public final class g implements jd5<q9h> {

    public static final class a {
        public static final g a = new g();

        private a() {
        }
    }

    public static g create() {
        return a.a;
    }

    public static q9h uuidGenerator() {
        return (q9h) eqc.checkNotNullFromProvides(b.InterfaceC0265b.a.uuidGenerator());
    }

    @Override // defpackage.b0d
    public q9h get() {
        return uuidGenerator();
    }
}
