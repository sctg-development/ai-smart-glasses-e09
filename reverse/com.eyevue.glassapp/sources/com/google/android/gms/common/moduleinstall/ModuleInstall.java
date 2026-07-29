package com.google.android.gms.common.moduleinstall;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.moduleinstall.internal.zay;
import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public final class ModuleInstall {
    private ModuleInstall() {
    }

    @kya
    public static ModuleInstallClient getClient(@kya Activity activity) {
        return new zay(activity);
    }

    @kya
    public static ModuleInstallClient getClient(@kya Context context) {
        return new zay(context);
    }
}
