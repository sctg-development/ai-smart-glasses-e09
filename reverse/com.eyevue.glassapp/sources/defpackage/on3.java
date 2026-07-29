package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class on3 implements zn3.d {
    public static final String c = "offloadVariableRateSupported";

    @l1b
    public final Context a;
    public Boolean b;

    @smd(29)
    public static final class a {
        private a() {
        }

        public static sd0 getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? sd0.d : new sd0.b().setIsFormatSupported(true).setIsSpeedChangeSupported(z).build();
        }
    }

    @smd(31)
    public static final class b {
        private b() {
        }

        public static sd0 getOffloadedPlaybackSupport(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
            if (playbackOffloadSupport == 0) {
                return sd0.d;
            }
            return new sd0.b().setIsFormatSupported(true).setIsGaplessSupported(Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2).setIsSpeedChangeSupported(z).build();
        }
    }

    public on3() {
        this(null);
    }

    private boolean isOffloadVariableRateSupported(@l1b Context context) {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = kd0.getAudioManager(context).getParameters(c);
            this.b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.b = Boolean.FALSE;
        }
        return this.b.booleanValue();
    }

    @Override // zn3.d
    public sd0 getAudioOffloadSupport(androidx.media3.common.a aVar, dc0 dc0Var) {
        r80.checkNotNull(aVar);
        r80.checkNotNull(dc0Var);
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || aVar.H == -1) {
            return sd0.d;
        }
        boolean zIsOffloadVariableRateSupported = isOffloadVariableRateSupported(this.a);
        int encoding = hfa.getEncoding((String) r80.checkNotNull(aVar.o), aVar.k);
        if (encoding == 0 || i < x8h.getApiLevelThatAudioFormatIntroducedAudioEncoding(encoding)) {
            return sd0.d;
        }
        int audioTrackChannelConfig = x8h.getAudioTrackChannelConfig(aVar.G);
        if (audioTrackChannelConfig == 0) {
            return sd0.d;
        }
        try {
            AudioFormat audioFormat = x8h.getAudioFormat(aVar.H, audioTrackChannelConfig, encoding);
            return i >= 31 ? b.getOffloadedPlaybackSupport(audioFormat, dc0Var.getAudioAttributesV21().a, zIsOffloadVariableRateSupported) : a.getOffloadedPlaybackSupport(audioFormat, dc0Var.getAudioAttributesV21().a, zIsOffloadVariableRateSupported);
        } catch (IllegalArgumentException unused) {
            return sd0.d;
        }
    }

    public on3(@l1b Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }
}
