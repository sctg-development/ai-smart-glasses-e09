package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import defpackage.dc0;
import defpackage.dd0;
import defpackage.fd0;
import defpackage.kd0;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.q49;
import defpackage.qqf;
import defpackage.r80;
import defpackage.uqf;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final int j = -1;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = 4;
    public static final String r = "AudioFocusManager";
    public static final float s = 0.2f;
    public static final float t = 1.0f;
    public final qqf<AudioManager> a;
    public final Handler b;

    @l1b
    public InterfaceC0145b c;

    @l1b
    public dc0 d;
    public int f;
    public fd0 h;
    public boolean i;
    public float g = 1.0f;
    public int e = 0;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.b$b, reason: collision with other inner class name */
    public interface InterfaceC0145b {
        void executePlayerCommand(int i);

        void setVolumeMultiplier(float f);
    }

    public b(final Context context, Looper looper, InterfaceC0145b interfaceC0145b) {
        this.a = uqf.memoize(new qqf() { // from class: ed0
            @Override // defpackage.qqf
            public final Object get() {
                return kd0.getAudioManager(context);
            }
        });
        this.c = interfaceC0145b;
        this.b = new Handler(looper);
    }

    private void abandonAudioFocusIfHeld() {
        int i = this.e;
        if (i == 1 || i == 0 || this.h == null) {
            return;
        }
        kd0.abandonAudioFocusRequest(this.a.get(), this.h);
    }

    private static int convertAudioAttributesToFocusGain(@l1b dc0 dc0Var) {
        if (dc0Var == null) {
            return 0;
        }
        switch (dc0Var.c) {
            case 0:
                q49.w(r, "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (dc0Var.a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                q49.w(r, "Unidentified audio usage: " + dc0Var.c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void executePlayerCommand(int i) {
        InterfaceC0145b interfaceC0145b = this.c;
        if (interfaceC0145b != null) {
            interfaceC0145b.executePlayerCommand(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePlatformAudioFocusChange(int i) {
        if (i == -3 || i == -2) {
            if (i != -2 && !willPauseWhenDucked()) {
                setAudioFocusState(4);
                return;
            } else {
                executePlayerCommand(0);
                setAudioFocusState(3);
                return;
            }
        }
        if (i == -1) {
            executePlayerCommand(-1);
            abandonAudioFocusIfHeld();
            setAudioFocusState(1);
        } else if (i == 1) {
            setAudioFocusState(2);
            executePlayerCommand(1);
        } else {
            q49.w(r, "Unknown focus change type: " + i);
        }
    }

    private int requestAudioFocus() {
        if (this.e == 2) {
            return 1;
        }
        if (requestAudioFocusInternal() == 1) {
            setAudioFocusState(2);
            return 1;
        }
        setAudioFocusState(1);
        return -1;
    }

    private int requestAudioFocusInternal() {
        fd0 fd0Var = this.h;
        if (fd0Var == null || this.i) {
            this.h = (fd0Var == null ? new fd0.b(this.f) : fd0Var.buildUpon()).setAudioAttributes((dc0) r80.checkNotNull(this.d)).setWillPauseWhenDucked(willPauseWhenDucked()).setOnAudioFocusChangeListener(new dd0(this), this.b).build();
            this.i = false;
        }
        return kd0.requestAudioFocus(this.a.get(), this.h);
    }

    private void setAudioFocusState(int i) {
        if (this.e == i) {
            return;
        }
        this.e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.g == f) {
            return;
        }
        this.g = f;
        InterfaceC0145b interfaceC0145b = this.c;
        if (interfaceC0145b != null) {
            interfaceC0145b.setVolumeMultiplier(f);
        }
    }

    private boolean shouldHandleAudioFocus(int i) {
        return i != 1 && this.f == 1;
    }

    private boolean willPauseWhenDucked() {
        dc0 dc0Var = this.d;
        return dc0Var != null && dc0Var.a == 1;
    }

    @mkh
    public AudioManager.OnAudioFocusChangeListener c() {
        return new dd0(this);
    }

    public float getVolumeMultiplier() {
        return this.g;
    }

    public void release() {
        this.c = null;
        abandonAudioFocusIfHeld();
        setAudioFocusState(0);
    }

    public void setAudioAttributes(@l1b dc0 dc0Var) {
        if (Objects.equals(this.d, dc0Var)) {
            return;
        }
        this.d = dc0Var;
        int iConvertAudioAttributesToFocusGain = convertAudioAttributesToFocusGain(dc0Var);
        this.f = iConvertAudioAttributesToFocusGain;
        boolean z = true;
        if (iConvertAudioAttributesToFocusGain != 1 && iConvertAudioAttributesToFocusGain != 0) {
            z = false;
        }
        r80.checkArgument(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int updateAudioFocus(boolean z, int i) {
        if (!shouldHandleAudioFocus(i)) {
            abandonAudioFocusIfHeld();
            setAudioFocusState(0);
            return 1;
        }
        if (z) {
            return requestAudioFocus();
        }
        int i2 = this.e;
        if (i2 != 1) {
            return i2 != 3 ? 1 : 0;
        }
        return -1;
    }
}
