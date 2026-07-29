package im.zego.zegoexpress.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoJniUtil {
    public static void showToastMsg(final String msg, final Context context) {
        if (context != null) {
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    Toast.makeText(context, msg, 1).show();
                } else {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: im.zego.zegoexpress.utils.ZegoJniUtil.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(context, msg, 1).show();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }
}
