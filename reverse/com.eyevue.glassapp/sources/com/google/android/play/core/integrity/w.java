package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.e2i;
import defpackage.f2i;
import defpackage.g2i;
import defpackage.i2i;

/* JADX INFO: loaded from: classes4.dex */
final class w implements aw {
    private final w a = this;
    private final i2i b;
    private final i2i c;
    private final i2i d;
    private final i2i e;
    private final i2i f;
    private final i2i g;

    public /* synthetic */ w(Context context, v vVar) {
        f2i f2iVarB = g2i.b(context);
        this.b = f2iVarB;
        i2i i2iVarB = e2i.b(bb.a);
        this.c = i2iVarB;
        au auVar = new au(f2iVarB, n.a);
        this.d = auVar;
        i2i i2iVarB2 = e2i.b(new bp(f2iVarB, i2iVarB, auVar, n.a));
        this.e = i2iVarB2;
        i2i i2iVarB3 = e2i.b(new bu(i2iVarB2));
        this.f = i2iVarB3;
        this.g = e2i.b(new ba(i2iVarB2, i2iVarB3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.g.a();
    }
}
