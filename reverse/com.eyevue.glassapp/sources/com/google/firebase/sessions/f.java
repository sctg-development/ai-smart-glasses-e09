package com.google.firebase.sessions;

import defpackage.de3;
import defpackage.eqc;
import defpackage.g8e;
import defpackage.jd5;
import defpackage.kbg;
import defpackage.l2d;

/* JADX INFO: loaded from: classes5.dex */
@de3
@l2d
@g8e("javax.inject.Singleton")
public final class f implements jd5<kbg> {

    public static final class a {
        public static final f a = new f();

        private a() {
        }
    }

    public static f create() {
        return a.a;
    }

    public static kbg timeProvider() {
        return (kbg) eqc.checkNotNullFromProvides(b.InterfaceC0265b.a.timeProvider());
    }

    @Override // defpackage.b0d
    public kbg get() {
        return timeProvider();
    }
}
