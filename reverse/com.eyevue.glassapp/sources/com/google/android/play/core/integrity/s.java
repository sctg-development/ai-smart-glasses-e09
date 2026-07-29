package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.e2i;
import defpackage.f2i;
import defpackage.g2i;
import defpackage.i2i;

/* JADX INFO: loaded from: classes4.dex */
final class s {
    private final s a = this;
    private final i2i b;
    private final i2i c;
    private final i2i d;
    private final i2i e;
    private final i2i f;

    public /* synthetic */ s(Context context, r rVar) {
        f2i f2iVarB = g2i.b(context);
        this.b = f2iVarB;
        i2i i2iVarB = e2i.b(ac.a);
        this.c = i2iVarB;
        au auVar = new au(f2iVarB, l.a);
        this.d = auVar;
        i2i i2iVarB2 = e2i.b(new al(f2iVarB, i2iVarB, auVar, l.a));
        this.e = i2iVarB2;
        this.f = e2i.b(new ab(i2iVarB2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f.a();
    }
}
