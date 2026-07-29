package defpackage;

import android.media.AudioManager;
import android.os.Build;
import com.blankj.utilcode.util.l;

/* JADX INFO: loaded from: classes3.dex */
public class pnh {
    public static int getMaxVolume(int i) {
        return ((AudioManager) l.getApp().getSystemService("audio")).getStreamMaxVolume(i);
    }

    public static int getMinVolume(int i) {
        AudioManager audioManager = (AudioManager) l.getApp().getSystemService("audio");
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i);
        }
        return 0;
    }

    public static int getVolume(int i) {
        return ((AudioManager) l.getApp().getSystemService("audio")).getStreamVolume(i);
    }

    public static void setVolume(int i, int i2, int i3) {
        try {
            ((AudioManager) l.getApp().getSystemService("audio")).setStreamVolume(i, i2, i3);
        } catch (SecurityException unused) {
        }
    }
}
