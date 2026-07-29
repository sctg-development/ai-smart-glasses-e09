package com.google.android.recaptcha.internal;

import defpackage.oo3;
import defpackage.ulf;
import defpackage.zlf;

/* JADX INFO: loaded from: classes4.dex */
public final class zzeg {
    private zzeg() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int zzc(String str) {
        return Integer.parseInt(zlf.substringBefore$default(ulf.replace$default("18.6.1", ".", "", false, 4, (Object) null), "-", (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzd(String str) {
        return "cesdb".concat(String.valueOf(zlf.substringAfter("18.6.1", "-", "")));
    }

    public /* synthetic */ zzeg(oo3 oo3Var) {
    }
}
