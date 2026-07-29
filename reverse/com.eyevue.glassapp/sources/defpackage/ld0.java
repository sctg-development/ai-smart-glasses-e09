package defpackage;

import android.media.AudioManager;
import android.os.Build;
import androidx.media.a;

/* JADX INFO: loaded from: classes3.dex */
public final class ld0 {
    public static final String a = "AudioManCompat";
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;

    private ld0() {
    }

    public static int abandonAudioFocusRequest(@kya AudioManager audioManager, @kya a aVar) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (aVar != null) {
            return audioManager.abandonAudioFocusRequest(aVar.b());
        }
        throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
    }

    @nu7(from = 0)
    public static int getStreamMaxVolume(@kya AudioManager audioManager, int i) {
        return audioManager.getStreamMaxVolume(i);
    }

    @nu7(from = 0)
    public static int getStreamMinVolume(@kya AudioManager audioManager, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i);
        }
        return 0;
    }

    public static int requestAudioFocus(@kya AudioManager audioManager, @kya a aVar) {
        if (audioManager == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if (aVar != null) {
            return audioManager.requestAudioFocus(aVar.b());
        }
        throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
    }
}
