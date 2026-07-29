package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.h2i;

/* JADX INFO: loaded from: classes4.dex */
final class q implements x {
    private Context a;

    public /* synthetic */ q(p pVar) {
    }

    public final q a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.x
    public final s b() {
        h2i.a(this.a, Context.class);
        return new s(this.a, null);
    }

    private q() {
    }
}
