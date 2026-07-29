package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.h2i;

/* JADX INFO: loaded from: classes4.dex */
final class u implements av {
    private Context a;

    public /* synthetic */ u(t tVar) {
    }

    public final u a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.av
    public final aw b() {
        h2i.a(this.a, Context.class);
        return new w(this.a, null);
    }

    private u() {
    }
}
