package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    @kya
    public static IntegrityManager create(Context context) {
        return z.a(context).a();
    }

    @kya
    public static StandardIntegrityManager createStandard(Context context) {
        return ax.a(context).a();
    }
}
