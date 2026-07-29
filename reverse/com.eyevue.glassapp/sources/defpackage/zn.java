package defpackage;

import android.util.SparseArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public interface zn {

    @f4h
    public static final int A = 26;

    @f4h
    public static final int B = 28;

    @f4h
    public static final int C = 27;

    @f4h
    public static final int D = 29;

    @f4h
    public static final int E = 30;

    @f4h
    public static final int F = 1000;

    @f4h
    public static final int G = 1001;

    @f4h
    public static final int H = 1002;

    @f4h
    public static final int I = 1003;

    @f4h
    public static final int J = 1004;

    @f4h
    public static final int K = 1005;

    @f4h
    public static final int L = 1006;

    @f4h
    public static final int M = 1007;

    @f4h
    public static final int N = 1008;

    @f4h
    public static final int O = 1009;

    @f4h
    public static final int P = 1010;

    @f4h
    public static final int Q = 1011;

    @f4h
    public static final int R = 1012;

    @f4h
    public static final int S = 1013;

    @f4h
    public static final int T = 1014;

    @f4h
    public static final int U = 1015;

    @f4h
    public static final int V = 1016;

    @f4h
    public static final int W = 1017;

    @f4h
    public static final int X = 1018;

    @f4h
    public static final int Y = 1019;

    @f4h
    public static final int Z = 1020;

    @f4h
    public static final int a = 0;

    @f4h
    public static final int a0 = 1021;

    @f4h
    public static final int b = 1;

    @f4h
    public static final int b0 = 1022;

    @f4h
    public static final int c = 2;

    @f4h
    public static final int c0 = 1023;

    @f4h
    public static final int d = 3;

    @f4h
    public static final int d0 = 1024;

    @f4h
    public static final int e = 4;

    @f4h
    public static final int e0 = 1025;

    @f4h
    public static final int f = 5;

    @f4h
    public static final int f0 = 1026;

    @f4h
    public static final int g = 6;

    @f4h
    public static final int g0 = 1027;

    @f4h
    public static final int h = 7;

    @f4h
    public static final int h0 = 1028;

    @f4h
    public static final int i = 8;

    @f4h
    public static final int i0 = 1029;

    @f4h
    public static final int j = 9;

    @f4h
    public static final int j0 = 1030;

    @f4h
    public static final int k = 10;

    @f4h
    public static final int k0 = 1031;

    @f4h
    public static final int l = 11;

    @f4h
    public static final int l0 = 1032;

    @f4h
    public static final int m = 12;

    @f4h
    public static final int m0 = 1033;

    @f4h
    public static final int n = 13;

    @f4h
    public static final int o = 14;

    @f4h
    public static final int p = 15;

    @f4h
    public static final int q = 16;

    @f4h
    public static final int r = 17;

    @f4h
    public static final int s = 18;

    @f4h
    public static final int t = 19;

    @f4h
    public static final int u = 20;

    @f4h
    public static final int v = 21;

    @f4h
    public static final int w = 22;

    @f4h
    public static final int x = 23;

    @f4h
    public static final int y = 24;

    @f4h
    public static final int z = 25;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @f4h
    public static final class b {
        public final long a;
        public final gcg b;
        public final int c;

        @l1b
        public final q8a.b d;
        public final long e;
        public final gcg f;
        public final int g;

        @l1b
        public final q8a.b h;
        public final long i;
        public final long j;

        public b(long j, gcg gcgVar, int i, @l1b q8a.b bVar, long j2, gcg gcgVar2, int i2, @l1b q8a.b bVar2, long j3, long j4) {
            this.a = j;
            this.b = gcgVar;
            this.c = i;
            this.d = bVar;
            this.e = j2;
            this.f = gcgVar2;
            this.g = i2;
            this.h = bVar2;
            this.i = j3;
            this.j = j4;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.c == bVar.c && this.e == bVar.e && this.g == bVar.g && this.i == bVar.i && this.j == bVar.j && Objects.equals(this.b, bVar.b) && Objects.equals(this.d, bVar.d) && Objects.equals(this.f, bVar.f) && Objects.equals(this.h, bVar.h);
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
        }
    }

    @f4h
    public static final class c {
        public final sr5 a;
        public final SparseArray<b> b;

        public c(sr5 sr5Var, SparseArray<b> sparseArray) {
            this.a = sr5Var;
            SparseArray<b> sparseArray2 = new SparseArray<>(sr5Var.size());
            for (int i = 0; i < sr5Var.size(); i++) {
                int i2 = sr5Var.get(i);
                sparseArray2.append(i2, (b) r80.checkNotNull(sparseArray.get(i2)));
            }
            this.b = sparseArray2;
        }

        public boolean contains(int i) {
            return this.a.contains(i);
        }

        public boolean containsAny(int... iArr) {
            return this.a.containsAny(iArr);
        }

        public int get(int i) {
            return this.a.get(i);
        }

        public b getEventTime(int i) {
            return (b) r80.checkNotNull(this.b.get(i));
        }

        public int size() {
            return this.a.size();
        }
    }

    @f4h
    default void onAudioAttributesChanged(b bVar, dc0 dc0Var) {
    }

    @f4h
    default void onAudioCodecError(b bVar, Exception exc) {
    }

    @f4h
    default void onAudioDecoderInitialized(b bVar, String str, long j2, long j3) {
    }

    @f4h
    default void onAudioDecoderReleased(b bVar, String str) {
    }

    @f4h
    default void onAudioDisabled(b bVar, yj3 yj3Var) {
    }

    @f4h
    default void onAudioEnabled(b bVar, yj3 yj3Var) {
    }

    @f4h
    default void onAudioInputFormatChanged(b bVar, androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
    }

    @f4h
    default void onAudioPositionAdvancing(b bVar, long j2) {
    }

    @f4h
    default void onAudioSessionIdChanged(b bVar, int i2) {
    }

    @f4h
    default void onAudioSinkError(b bVar, Exception exc) {
    }

    @f4h
    default void onAudioTrackInitialized(b bVar, pf0.a aVar) {
    }

    @f4h
    default void onAudioTrackReleased(b bVar, pf0.a aVar) {
    }

    @f4h
    default void onAudioUnderrun(b bVar, int i2, long j2, long j3) {
    }

    @f4h
    default void onAvailableCommandsChanged(b bVar, yhc.c cVar) {
    }

    @f4h
    default void onBandwidthEstimate(b bVar, int i2, long j2, long j3) {
    }

    @f4h
    @Deprecated
    default void onCues(b bVar, List<d93> list) {
    }

    @f4h
    default void onDeviceInfoChanged(b bVar, n14 n14Var) {
    }

    @f4h
    default void onDeviceVolumeChanged(b bVar, int i2, boolean z2) {
    }

    @f4h
    default void onDownstreamFormatChanged(b bVar, p1a p1aVar) {
    }

    @f4h
    default void onDrmKeysLoaded(b bVar) {
    }

    @f4h
    default void onDrmKeysRemoved(b bVar) {
    }

    @f4h
    default void onDrmKeysRestored(b bVar) {
    }

    @f4h
    @Deprecated
    default void onDrmSessionAcquired(b bVar) {
    }

    @f4h
    default void onDrmSessionManagerError(b bVar, Exception exc) {
    }

    @f4h
    default void onDrmSessionReleased(b bVar) {
    }

    @f4h
    default void onDroppedVideoFrames(b bVar, int i2, long j2) {
    }

    @f4h
    default void onEvents(yhc yhcVar, c cVar) {
    }

    @f4h
    default void onIsLoadingChanged(b bVar, boolean z2) {
    }

    @f4h
    default void onIsPlayingChanged(b bVar, boolean z2) {
    }

    @f4h
    default void onLoadCanceled(b bVar, fz8 fz8Var, p1a p1aVar) {
    }

    @f4h
    default void onLoadCompleted(b bVar, fz8 fz8Var, p1a p1aVar) {
    }

    @f4h
    default void onLoadError(b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z2) {
    }

    @f4h
    @Deprecated
    default void onLoadStarted(b bVar, fz8 fz8Var, p1a p1aVar) {
    }

    @f4h
    @Deprecated
    default void onLoadingChanged(b bVar, boolean z2) {
    }

    @f4h
    default void onMaxSeekToPreviousPositionChanged(b bVar, long j2) {
    }

    @f4h
    default void onMediaItemTransition(b bVar, @l1b h1a h1aVar, int i2) {
    }

    @f4h
    default void onMediaMetadataChanged(b bVar, q1a q1aVar) {
    }

    @f4h
    default void onMetadata(b bVar, ada adaVar) {
    }

    @f4h
    default void onPlayWhenReadyChanged(b bVar, boolean z2, int i2) {
    }

    @f4h
    default void onPlaybackParametersChanged(b bVar, khc khcVar) {
    }

    @f4h
    default void onPlaybackStateChanged(b bVar, int i2) {
    }

    @f4h
    default void onPlaybackSuppressionReasonChanged(b bVar, int i2) {
    }

    @f4h
    default void onPlayerError(b bVar, hhc hhcVar) {
    }

    @f4h
    default void onPlayerErrorChanged(b bVar, @l1b hhc hhcVar) {
    }

    @f4h
    default void onPlayerReleased(b bVar) {
    }

    @f4h
    @Deprecated
    default void onPlayerStateChanged(b bVar, boolean z2, int i2) {
    }

    @f4h
    default void onPlaylistMetadataChanged(b bVar, q1a q1aVar) {
    }

    @f4h
    @Deprecated
    default void onPositionDiscontinuity(b bVar, int i2) {
    }

    @f4h
    default void onRenderedFirstFrame(b bVar, Object obj, long j2) {
    }

    @f4h
    default void onRendererReadyChanged(b bVar, int i2, int i3, boolean z2) {
    }

    @f4h
    default void onRepeatModeChanged(b bVar, int i2) {
    }

    @f4h
    default void onSeekBackIncrementChanged(b bVar, long j2) {
    }

    @f4h
    default void onSeekForwardIncrementChanged(b bVar, long j2) {
    }

    @f4h
    @Deprecated
    default void onSeekStarted(b bVar) {
    }

    @f4h
    default void onShuffleModeChanged(b bVar, boolean z2) {
    }

    @f4h
    default void onSkipSilenceEnabledChanged(b bVar, boolean z2) {
    }

    @f4h
    default void onSurfaceSizeChanged(b bVar, int i2, int i3) {
    }

    @f4h
    default void onTimelineChanged(b bVar, int i2) {
    }

    @f4h
    default void onTrackSelectionParametersChanged(b bVar, zgg zggVar) {
    }

    @f4h
    default void onTracksChanged(b bVar, ihg ihgVar) {
    }

    @f4h
    default void onUpstreamDiscarded(b bVar, p1a p1aVar) {
    }

    @f4h
    default void onVideoCodecError(b bVar, Exception exc) {
    }

    @f4h
    default void onVideoDecoderInitialized(b bVar, String str, long j2, long j3) {
    }

    @f4h
    default void onVideoDecoderReleased(b bVar, String str) {
    }

    @f4h
    default void onVideoDisabled(b bVar, yj3 yj3Var) {
    }

    @f4h
    default void onVideoEnabled(b bVar, yj3 yj3Var) {
    }

    @f4h
    default void onVideoFrameProcessingOffset(b bVar, long j2, int i2) {
    }

    @f4h
    default void onVideoInputFormatChanged(b bVar, androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
    }

    @f4h
    default void onVideoSizeChanged(b bVar, ifh ifhVar) {
    }

    @f4h
    default void onVolumeChanged(b bVar, float f2) {
    }

    @f4h
    @Deprecated
    default void onAudioDecoderInitialized(b bVar, String str, long j2) {
    }

    @f4h
    default void onCues(b bVar, k93 k93Var) {
    }

    @f4h
    default void onDrmSessionAcquired(b bVar, int i2) {
    }

    @f4h
    default void onLoadStarted(b bVar, fz8 fz8Var, p1a p1aVar, int i2) {
    }

    @f4h
    default void onPositionDiscontinuity(b bVar, yhc.k kVar, yhc.k kVar2, int i2) {
    }

    @f4h
    @Deprecated
    default void onVideoDecoderInitialized(b bVar, String str, long j2) {
    }

    @f4h
    @Deprecated
    default void onVideoSizeChanged(b bVar, int i2, int i3, int i4, float f2) {
    }
}
