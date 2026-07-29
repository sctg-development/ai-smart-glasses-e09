package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.b2i;

/* JADX INFO: loaded from: classes4.dex */
final class ax {
    private static aw a;

    public static synchronized aw a(Context context) {
        try {
            if (a == null) {
                u uVar = new u(null);
                uVar.a(b2i.a(context));
                a = uVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
