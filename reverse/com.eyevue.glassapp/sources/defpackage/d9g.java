package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.blankj.utilcode.util.f;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class d9g {
    public static final String a = "ThreadPoolUtil";
    public static final ExecutorService b = x8g.getInstance().buildAppStoreExecutor();
    public static Handler c = new Handler(Looper.getMainLooper());

    public static void post(Runnable runnable) {
        try {
            b.execute(runnable);
        } catch (Exception e) {
            f.e(a, "post:error:", e);
        }
    }

    public static void postDelayed(Runnable runnable, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = runnable;
        c.sendMessageDelayed(messageObtain, j);
    }

    public static void removeCallbacks(Runnable runnable) {
        c.removeCallbacksAndMessages(runnable);
    }
}
