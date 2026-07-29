package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import defpackage.b63;
import defpackage.dr1;
import defpackage.lqg;
import defpackage.wl0;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class CctBackendFactory implements wl0 {
    @Override // defpackage.wl0
    public lqg create(b63 b63Var) {
        return new dr1(b63Var.getApplicationContext(), b63Var.getWallClock(), b63Var.getMonotonicClock());
    }
}
