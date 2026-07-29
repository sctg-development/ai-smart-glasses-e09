package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class bm6 {
    public static int a = 9;
    public static int b = 14;

    public static void CloseHardWareAccelerate(View view) {
        if (Build.VERSION.SDK_INT >= b) {
            cm6.CloseHardWareAccelerate(view);
        }
    }

    public static boolean Lock(Context context, Boolean bool, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        if (!bool.booleanValue() || Build.VERSION.SDK_INT < a) {
            return false;
        }
        cm6.Lock(context, onAudioFocusChangeListener);
        return false;
    }

    public static boolean UnLock(Context context, Boolean bool, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        if (!bool.booleanValue() || Build.VERSION.SDK_INT < a) {
            return false;
        }
        return cm6.UnLock(context, onAudioFocusChangeListener);
    }
}
