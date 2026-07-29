package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class kd0 {
    public static final String a = "AudioManagerCompat";
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;

    @l1b
    public static AudioManager g;
    public static Context h;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private kd0() {
    }

    public static int abandonAudioFocusRequest(AudioManager audioManager, fd0 fd0Var) {
        return audioManager.abandonAudioFocusRequest(fd0Var.a());
    }

    public static synchronized AudioManager getAudioManager(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (h != applicationContext) {
                g = null;
            }
            AudioManager audioManager = g;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final zp2 zp2Var = new zp2();
                gm0.get().execute(new Runnable() { // from class: jd0
                    @Override // java.lang.Runnable
                    public final void run() {
                        kd0.lambda$getAudioManager$0(applicationContext, zp2Var);
                    }
                });
                zp2Var.blockUninterruptible();
                return (AudioManager) r80.checkNotNull(g);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            g = audioManager2;
            return (AudioManager) r80.checkNotNull(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    @nu7(from = 0)
    public static int getStreamMaxVolume(AudioManager audioManager, int i) {
        return audioManager.getStreamMaxVolume(i);
    }

    @nu7(from = 0)
    public static int getStreamMinVolume(AudioManager audioManager, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i);
        }
        return 0;
    }

    public static int getStreamVolume(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e2) {
            q49.w(a, "Could not retrieve stream volume for stream type " + i, e2);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    public static boolean isStreamMute(AudioManager audioManager, int i) {
        return audioManager.isStreamMute(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAudioManager$0(Context context, zp2 zp2Var) {
        g = (AudioManager) context.getSystemService("audio");
        zp2Var.open();
    }

    public static int requestAudioFocus(AudioManager audioManager, fd0 fd0Var) {
        return audioManager.requestAudioFocus(fd0Var.a());
    }
}
