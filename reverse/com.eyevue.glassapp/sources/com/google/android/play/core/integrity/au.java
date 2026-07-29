package com.google.android.play.core.integrity;

import defpackage.f2i;
import defpackage.i2i;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements f2i {
    private final i2i a;
    private final i2i b;

    public au(i2i i2iVar, i2i i2iVar2) {
        this.a = i2iVar;
        this.b = i2iVar2;
    }

    @Override // defpackage.i2i
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final at a() {
        return new at(this.a, this.b);
    }
}
