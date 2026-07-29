package im.zego.zegoexpress.utils;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoNativeHelper {
    public static native void initAppContext(Context context, String defaultLogPath);

    public static void initApplicationContext(Application application) {
        initAppContext(application, ZegoLogUtil.getLogPath(application));
    }
}
