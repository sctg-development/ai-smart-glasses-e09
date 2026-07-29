package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.f2i;
import defpackage.i2i;
import defpackage.z8i;

/* JADX INFO: loaded from: classes4.dex */
public final class al implements f2i {
    private final i2i a;
    private final i2i b;
    private final i2i c;
    private final i2i d;

    public al(i2i i2iVar, i2i i2iVar2, i2i i2iVar3, i2i i2iVar4) {
        this.a = i2iVar;
        this.b = i2iVar2;
        this.c = i2iVar3;
        this.d = i2iVar4;
    }

    @Override // defpackage.i2i
    public final /* bridge */ /* synthetic */ Object a() {
        return new aj((Context) this.a.a(), (z8i) this.b.a(), ((au) this.c).a(), new i());
    }
}
