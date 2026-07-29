package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.b2i;

/* JADX INFO: loaded from: classes4.dex */
final class z {
    private static s a;

    public static synchronized s a(Context context) {
        try {
            if (a == null) {
                q qVar = new q(null);
                qVar.a(b2i.a(context));
                a = qVar.b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }
}
