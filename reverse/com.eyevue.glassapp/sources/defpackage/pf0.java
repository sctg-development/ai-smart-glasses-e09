package defpackage;

import android.media.AudioDeviceInfo;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface pf0 {
    public static final int a = 2;
    public static final int b = 1;
    public static final int c = 0;
    public static final long d = Long.MIN_VALUE;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final boolean d;
        public final boolean e;
        public final int f;

        public a(int i, int i2, int i3, boolean z, boolean z2, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = z;
            this.e = z2;
            this.f = i4;
        }
    }

    public interface d {
        default void onAudioCapabilitiesChanged() {
        }

        default void onAudioSessionIdChanged(int i) {
        }

        default void onAudioSinkError(Exception exc) {
        }

        default void onAudioTrackInitialized(a aVar) {
        }

        default void onAudioTrackReleased(a aVar) {
        }

        default void onOffloadBufferEmptying() {
        }

        default void onOffloadBufferFull() {
        }

        default void onPositionAdvancing(long j) {
        }

        void onPositionDiscontinuity();

        default void onSilenceSkipped() {
        }

        void onSkipSilenceEnabledChanged(boolean z);

        void onUnderrun(int i, long j, long j2);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public static final class g extends Exception {
        public final long a;
        public final long b;

        public g(long j, long j2) {
            super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
            this.a = j;
            this.b = j2;
        }
    }

    public static final class h extends Exception {
        public final int a;
        public final boolean b;
        public final androidx.media3.common.a c;

        public h(int i, androidx.media3.common.a aVar, boolean z) {
            super("AudioTrack write failed: " + i);
            this.b = z;
            this.a = i;
            this.c = aVar;
        }
    }

    void configure(androidx.media3.common.a aVar, int i, @l1b int[] iArr) throws b;

    void disableTunneling();

    void enableTunnelingV21();

    void flush();

    @l1b
    dc0 getAudioAttributes();

    long getAudioTrackBufferSizeUs();

    long getCurrentPositionUs(boolean z);

    default sd0 getFormatOffloadSupport(androidx.media3.common.a aVar) {
        return sd0.d;
    }

    int getFormatSupport(androidx.media3.common.a aVar);

    khc getPlaybackParameters();

    boolean getSkipSilenceEnabled();

    boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) throws c, h;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws h;

    default void release() {
    }

    void reset();

    void setAudioAttributes(dc0 dc0Var);

    void setAudioSessionId(int i);

    void setAuxEffectInfo(zk0 zk0Var);

    default void setClock(v22 v22Var) {
    }

    void setListener(d dVar);

    @smd(29)
    default void setOffloadDelayPadding(int i, int i2) {
    }

    @smd(29)
    default void setOffloadMode(int i) {
    }

    default void setOutputStreamOffsetUs(long j) {
    }

    void setPlaybackParameters(khc khcVar);

    default void setPlayerId(@l1b uic uicVar) {
    }

    @smd(23)
    default void setPreferredDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
    }

    void setSkipSilenceEnabled(boolean z);

    void setVolume(float f2);

    boolean supportsFormat(androidx.media3.common.a aVar);

    public static final class b extends Exception {
        public final androidx.media3.common.a a;

        public b(Throwable th, androidx.media3.common.a aVar) {
            super(th);
            this.a = aVar;
        }

        public b(String str, androidx.media3.common.a aVar) {
            super(str);
            this.a = aVar;
        }
    }

    public static final class c extends Exception {
        public final int a;
        public final boolean b;
        public final androidx.media3.common.a c;

        public c(String str, int i, androidx.media3.common.a aVar, boolean z, @l1b Throwable th) {
            super(str, th);
            this.a = i;
            this.b = z;
            this.c = aVar;
        }

        public c(int i, int i2, int i3, int i4, int i5, androidx.media3.common.a aVar, boolean z, @l1b Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i);
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append("Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(", ");
            sb.append(i5);
            sb.append(wja.d);
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(aVar);
            sb.append(z ? " (recoverable)" : "");
            this(sb.toString(), i, aVar, z, exc);
        }
    }
}
