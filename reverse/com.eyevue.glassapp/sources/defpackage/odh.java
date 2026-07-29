package defpackage;

import android.os.Vibrator;
import com.blankj.utilcode.util.l;

/* JADX INFO: loaded from: classes3.dex */
public final class odh {
    public static Vibrator a;

    private odh() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @zmd("android.permission.VIBRATE")
    public static void cancel() {
        Vibrator vibrator = getVibrator();
        if (vibrator == null) {
            return;
        }
        vibrator.cancel();
    }

    private static Vibrator getVibrator() {
        if (a == null) {
            a = (Vibrator) l.getApp().getSystemService("vibrator");
        }
        return a;
    }

    @zmd("android.permission.VIBRATE")
    public static void vibrate(long j) {
        Vibrator vibrator = getVibrator();
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(j);
    }

    @zmd("android.permission.VIBRATE")
    public static void vibrate(long[] jArr, int i) {
        Vibrator vibrator = getVibrator();
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(jArr, i);
    }
}
