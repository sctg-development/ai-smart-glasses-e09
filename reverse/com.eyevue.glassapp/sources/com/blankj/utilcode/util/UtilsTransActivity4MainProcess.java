package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public class UtilsTransActivity4MainProcess extends UtilsTransActivity {
    public static void start(UtilsTransActivity.a aVar) {
        UtilsTransActivity.d(null, null, aVar, UtilsTransActivity4MainProcess.class);
    }

    public static void start(l.b<Intent> bVar, UtilsTransActivity.a aVar) {
        UtilsTransActivity.d(null, bVar, aVar, UtilsTransActivity4MainProcess.class);
    }

    public static void start(Activity activity, UtilsTransActivity.a aVar) {
        UtilsTransActivity.d(activity, null, aVar, UtilsTransActivity4MainProcess.class);
    }

    public static void start(Activity activity, l.b<Intent> bVar, UtilsTransActivity.a aVar) {
        UtilsTransActivity.d(activity, bVar, aVar, UtilsTransActivity4MainProcess.class);
    }
}
