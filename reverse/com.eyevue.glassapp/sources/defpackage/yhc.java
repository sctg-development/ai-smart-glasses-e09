package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public interface yhc {
    public static final int A = 1;
    public static final int A0 = 13;
    public static final int B = 0;
    public static final int B0 = 14;
    public static final int C = 1;
    public static final int C0 = 15;
    public static final int D = 2;
    public static final int D0 = 16;
    public static final int E = 3;
    public static final int E0 = 17;
    public static final int F = 0;

    @Deprecated
    public static final int F0 = 18;
    public static final int G = 1;
    public static final int G0 = 18;
    public static final int H = 2;

    @Deprecated
    public static final int H0 = 19;
    public static final int I = 3;
    public static final int I0 = 19;
    public static final int J = 4;
    public static final int J0 = 31;
    public static final int K = 5;
    public static final int K0 = 20;
    public static final int L = 6;
    public static final int L0 = 21;
    public static final int M = 7;
    public static final int M0 = 22;
    public static final int N = 8;
    public static final int N0 = 23;
    public static final int O = 9;
    public static final int O0 = 24;
    public static final int P = 10;

    @Deprecated
    public static final int P0 = 25;
    public static final int Q = 11;
    public static final int Q0 = 33;
    public static final int R = 12;

    @Deprecated
    public static final int R0 = 26;
    public static final int S = 13;
    public static final int S0 = 34;
    public static final int T = 14;
    public static final int T0 = 35;
    public static final int U = 15;
    public static final int U0 = 27;
    public static final int V = 16;
    public static final int V0 = 28;
    public static final int W = 17;
    public static final int W0 = 29;
    public static final int X = 18;
    public static final int X0 = 30;
    public static final int Y = 19;
    public static final int Y0 = 32;
    public static final int Z = 20;
    public static final int Z0 = -1;
    public static final int a = 1;
    public static final int a0 = 21;
    public static final int b = 2;
    public static final int b0 = 22;
    public static final int c = 3;
    public static final int c0 = 23;
    public static final int d = 4;
    public static final int d0 = 24;
    public static final int e = 1;
    public static final int e0 = 25;
    public static final int f = 2;
    public static final int f0 = 26;
    public static final int g = 3;
    public static final int g0 = 27;
    public static final int h = 4;
    public static final int h0 = 28;
    public static final int i = 5;
    public static final int i0 = 29;
    public static final int j = 6;
    public static final int j0 = 30;
    public static final int k = 0;
    public static final int k0 = 1;
    public static final int l = 1;
    public static final int l0 = 2;

    @Deprecated
    public static final int m = 2;
    public static final int m0 = 3;
    public static final int n = 3;
    public static final int n0 = 4;
    public static final int o = 4;
    public static final int o0 = 5;
    public static final int p = 0;

    @f4h
    @Deprecated
    public static final int p0 = 5;
    public static final int q = 1;
    public static final int q0 = 6;
    public static final int r = 2;

    @f4h
    @Deprecated
    public static final int r0 = 6;
    public static final int s = 0;
    public static final int s0 = 7;
    public static final int t = 1;
    public static final int t0 = 8;
    public static final int u = 2;

    @f4h
    @Deprecated
    public static final int u0 = 8;
    public static final int v = 3;
    public static final int v0 = 9;
    public static final int w = 4;
    public static final int w0 = 10;
    public static final int x = 5;

    @f4h
    @Deprecated
    public static final int x0 = 10;
    public static final int y = 6;
    public static final int y0 = 11;
    public static final int z = 0;
    public static final int z0 = 12;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c {
        public static final c b = new a().build();
        public static final String c = x8h.intToStringMaxRadix(0);
        public final sr5 a;

        @f4h
        public static final class a {
            public static final int[] b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
            public final sr5.b a;

            @vn1
            public a add(int i) {
                this.a.add(i);
                return this;
            }

            @vn1
            public a addAll(int... iArr) {
                this.a.addAll(iArr);
                return this;
            }

            @vn1
            public a addAllCommands() {
                this.a.addAll(b);
                return this;
            }

            @vn1
            public a addIf(int i, boolean z) {
                this.a.addIf(i, z);
                return this;
            }

            public c build() {
                return new c(this.a.build());
            }

            @vn1
            public a remove(int i) {
                this.a.remove(i);
                return this;
            }

            @vn1
            public a removeAll(int... iArr) {
                this.a.removeAll(iArr);
                return this;
            }

            @vn1
            public a removeIf(int i, boolean z) {
                this.a.removeIf(i, z);
                return this;
            }

            public a() {
                this.a = new sr5.b();
            }

            @vn1
            public a addAll(c cVar) {
                this.a.addAll(cVar.a);
                return this;
            }

            private a(c cVar) {
                sr5.b bVar = new sr5.b();
                this.a = bVar;
                bVar.addAll(cVar.a);
            }
        }

        @f4h
        public static c fromBundle(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(c);
            if (integerArrayList == null) {
                return b;
            }
            a aVar = new a();
            for (int i = 0; i < integerArrayList.size(); i++) {
                aVar.add(integerArrayList.get(i).intValue());
            }
            return aVar.build();
        }

        @f4h
        public a buildUpon() {
            return new a();
        }

        public boolean contains(int i) {
            return this.a.contains(i);
        }

        public boolean containsAny(int... iArr) {
            return this.a.containsAny(iArr);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.a.equals(((c) obj).a);
            }
            return false;
        }

        public int get(int i) {
            return this.a.get(i);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public int size() {
            return this.a.size();
        }

        @f4h
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i = 0; i < this.a.size(); i++) {
                arrayList.add(Integer.valueOf(this.a.get(i)));
            }
            bundle.putIntegerArrayList(c, arrayList);
            return bundle;
        }

        private c(sr5 sr5Var) {
            this.a = sr5Var;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public static final class f {
        public final sr5 a;

        @f4h
        public f(sr5 sr5Var) {
            this.a = sr5Var;
        }

        public boolean contains(int i) {
            return this.a.contains(i);
        }

        public boolean containsAny(int... iArr) {
            return this.a.containsAny(iArr);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof f) {
                return this.a.equals(((f) obj).a);
            }
            return false;
        }

        public int get(int i) {
            return this.a.get(i);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public int size() {
            return this.a.size();
        }
    }

    public interface g {
        default void onAudioAttributesChanged(dc0 dc0Var) {
        }

        @f4h
        default void onAudioSessionIdChanged(int i) {
        }

        default void onAvailableCommandsChanged(c cVar) {
        }

        @f4h
        @Deprecated
        default void onCues(List<d93> list) {
        }

        default void onDeviceInfoChanged(n14 n14Var) {
        }

        default void onDeviceVolumeChanged(int i, boolean z) {
        }

        default void onEvents(yhc yhcVar, f fVar) {
        }

        default void onIsLoadingChanged(boolean z) {
        }

        default void onIsPlayingChanged(boolean z) {
        }

        @f4h
        @Deprecated
        default void onLoadingChanged(boolean z) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j) {
        }

        default void onMediaItemTransition(@l1b h1a h1aVar, int i) {
        }

        default void onMediaMetadataChanged(q1a q1aVar) {
        }

        @f4h
        default void onMetadata(ada adaVar) {
        }

        default void onPlayWhenReadyChanged(boolean z, int i) {
        }

        default void onPlaybackParametersChanged(khc khcVar) {
        }

        default void onPlaybackStateChanged(int i) {
        }

        default void onPlaybackSuppressionReasonChanged(int i) {
        }

        default void onPlayerError(hhc hhcVar) {
        }

        default void onPlayerErrorChanged(@l1b hhc hhcVar) {
        }

        @f4h
        @Deprecated
        default void onPlayerStateChanged(boolean z, int i) {
        }

        default void onPlaylistMetadataChanged(q1a q1aVar) {
        }

        @f4h
        @Deprecated
        default void onPositionDiscontinuity(int i) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onRepeatModeChanged(int i) {
        }

        default void onSeekBackIncrementChanged(long j) {
        }

        default void onSeekForwardIncrementChanged(long j) {
        }

        default void onShuffleModeEnabledChanged(boolean z) {
        }

        default void onSkipSilenceEnabledChanged(boolean z) {
        }

        default void onSurfaceSizeChanged(int i, int i2) {
        }

        default void onTimelineChanged(gcg gcgVar, int i) {
        }

        default void onTrackSelectionParametersChanged(zgg zggVar) {
        }

        default void onTracksChanged(ihg ihgVar) {
        }

        default void onVideoSizeChanged(ifh ifhVar) {
        }

        default void onVolumeChanged(float f) {
        }

        default void onCues(k93 k93Var) {
        }

        default void onPositionDiscontinuity(k kVar, k kVar2, int i) {
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    public static final class k {

        @mkh
        public static final String k = x8h.intToStringMaxRadix(0);
        public static final String l = x8h.intToStringMaxRadix(1);

        @mkh
        public static final String m = x8h.intToStringMaxRadix(2);

        @mkh
        public static final String n = x8h.intToStringMaxRadix(3);

        @mkh
        public static final String o = x8h.intToStringMaxRadix(4);
        public static final String p = x8h.intToStringMaxRadix(5);
        public static final String q = x8h.intToStringMaxRadix(6);

        @l1b
        public final Object a;

        @f4h
        @Deprecated
        public final int b;
        public final int c;

        @l1b
        @f4h
        public final h1a d;

        @l1b
        public final Object e;
        public final int f;
        public final long g;
        public final long h;
        public final int i;
        public final int j;

        @f4h
        @Deprecated
        public k(@l1b Object obj, int i, @l1b Object obj2, int i2, long j, long j2, int i3, int i4) {
            this(obj, i, h1a.j, obj2, i2, j, j2, i3, i4);
        }

        @f4h
        public static k fromBundle(Bundle bundle) {
            int i = bundle.getInt(k, 0);
            Bundle bundle2 = bundle.getBundle(l);
            return new k(null, i, bundle2 == null ? null : h1a.fromBundle(bundle2), null, bundle.getInt(m, 0), bundle.getLong(n, 0L), bundle.getLong(o, 0L), bundle.getInt(p, -1), bundle.getInt(q, -1));
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || k.class != obj.getClass()) {
                return false;
            }
            k kVar = (k) obj;
            return equalsForBundling(kVar) && Objects.equals(this.a, kVar.a) && Objects.equals(this.e, kVar.e);
        }

        @f4h
        public boolean equalsForBundling(k kVar) {
            return this.c == kVar.c && this.f == kVar.f && this.g == kVar.g && this.h == kVar.h && this.i == kVar.i && this.j == kVar.j && Objects.equals(this.d, kVar.d);
        }

        @f4h
        public k filterByAvailableCommands(boolean z, boolean z2) {
            if (z && z2) {
                return this;
            }
            return new k(this.a, z2 ? this.c : 0, z ? this.d : null, this.e, z2 ? this.f : 0, z ? this.g : 0L, z ? this.h : 0L, z ? this.i : -1, z ? this.j : -1);
        }

        public int hashCode() {
            return Objects.hash(this.a, Integer.valueOf(this.c), this.d, this.e, Integer.valueOf(this.f), Long.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j));
        }

        @f4h
        public Bundle toBundle(int i) {
            Bundle bundle = new Bundle();
            if (i < 3 || this.c != 0) {
                bundle.putInt(k, this.c);
            }
            h1a h1aVar = this.d;
            if (h1aVar != null) {
                bundle.putBundle(l, h1aVar.toBundle());
            }
            if (i < 3 || this.f != 0) {
                bundle.putInt(m, this.f);
            }
            if (i < 3 || this.g != 0) {
                bundle.putLong(n, this.g);
            }
            if (i < 3 || this.h != 0) {
                bundle.putLong(o, this.h);
            }
            int i2 = this.i;
            if (i2 != -1) {
                bundle.putInt(p, i2);
            }
            int i3 = this.j;
            if (i3 != -1) {
                bundle.putInt(q, i3);
            }
            return bundle;
        }

        public String toString() {
            String str = "mediaItem=" + this.c + ", period=" + this.f + ", pos=" + this.g;
            if (this.i == -1) {
                return str;
            }
            return str + ", contentPos=" + this.h + ", adGroup=" + this.i + ", ad=" + this.j;
        }

        @f4h
        public k(@l1b Object obj, int i, @l1b h1a h1aVar, @l1b Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.a = obj;
            this.b = i;
            this.c = i;
            this.d = h1aVar;
            this.e = obj2;
            this.f = i2;
            this.g = j;
            this.h = j2;
            this.i = i3;
            this.j = i4;
        }

        @f4h
        @Deprecated
        public Bundle toBundle() {
            return toBundle(Integer.MAX_VALUE);
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    void addListener(g gVar);

    void addMediaItem(int i2, h1a h1aVar);

    void addMediaItem(h1a h1aVar);

    void addMediaItems(int i2, List<h1a> list);

    void addMediaItems(List<h1a> list);

    boolean canAdvertiseSession();

    void clearMediaItems();

    void clearVideoSurface();

    void clearVideoSurface(@l1b Surface surface);

    void clearVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder);

    void clearVideoSurfaceView(@l1b SurfaceView surfaceView);

    void clearVideoTextureView(@l1b TextureView textureView);

    @Deprecated
    void decreaseDeviceVolume();

    void decreaseDeviceVolume(int i2);

    Looper getApplicationLooper();

    dc0 getAudioAttributes();

    c getAvailableCommands();

    @nu7(from = 0, to = 100)
    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    k93 getCurrentCues();

    long getCurrentLiveOffset();

    @l1b
    @f4h
    Object getCurrentManifest();

    @l1b
    h1a getCurrentMediaItem();

    int getCurrentMediaItemIndex();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    gcg getCurrentTimeline();

    ihg getCurrentTracks();

    @f4h
    @Deprecated
    int getCurrentWindowIndex();

    n14 getDeviceInfo();

    @nu7(from = 0)
    int getDeviceVolume();

    long getDuration();

    long getMaxSeekToPreviousPosition();

    h1a getMediaItemAt(int i2);

    int getMediaItemCount();

    q1a getMediaMetadata();

    int getNextMediaItemIndex();

    @f4h
    @Deprecated
    int getNextWindowIndex();

    boolean getPlayWhenReady();

    khc getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    @l1b
    hhc getPlayerError();

    q1a getPlaylistMetadata();

    int getPreviousMediaItemIndex();

    @f4h
    @Deprecated
    int getPreviousWindowIndex();

    int getRepeatMode();

    long getSeekBackIncrement();

    long getSeekForwardIncrement();

    boolean getShuffleModeEnabled();

    @f4h
    w3f getSurfaceSize();

    long getTotalBufferedDuration();

    zgg getTrackSelectionParameters();

    ifh getVideoSize();

    @it5(from = 0.0d, to = 1.0d)
    float getVolume();

    boolean hasNextMediaItem();

    boolean hasPreviousMediaItem();

    @Deprecated
    void increaseDeviceVolume();

    void increaseDeviceVolume(int i2);

    boolean isCommandAvailable(int i2);

    boolean isCurrentMediaItemDynamic();

    boolean isCurrentMediaItemLive();

    boolean isCurrentMediaItemSeekable();

    @f4h
    @Deprecated
    boolean isCurrentWindowDynamic();

    @f4h
    @Deprecated
    boolean isCurrentWindowLive();

    @f4h
    @Deprecated
    boolean isCurrentWindowSeekable();

    boolean isDeviceMuted();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void moveMediaItem(int i2, int i3);

    void moveMediaItems(int i2, int i3, int i4);

    void pause();

    void play();

    void prepare();

    void release();

    void removeListener(g gVar);

    void removeMediaItem(int i2);

    void removeMediaItems(int i2, int i3);

    void replaceMediaItem(int i2, h1a h1aVar);

    void replaceMediaItems(int i2, int i3, List<h1a> list);

    void seekBack();

    void seekForward();

    void seekTo(int i2, long j2);

    void seekTo(long j2);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int i2);

    void seekToNext();

    void seekToNextMediaItem();

    void seekToPrevious();

    void seekToPreviousMediaItem();

    void setAudioAttributes(dc0 dc0Var, boolean z2);

    @Deprecated
    void setDeviceMuted(boolean z2);

    void setDeviceMuted(boolean z2, int i2);

    @Deprecated
    void setDeviceVolume(@nu7(from = 0) int i2);

    void setDeviceVolume(@nu7(from = 0) int i2, int i3);

    void setMediaItem(h1a h1aVar);

    void setMediaItem(h1a h1aVar, long j2);

    void setMediaItem(h1a h1aVar, boolean z2);

    void setMediaItems(List<h1a> list);

    void setMediaItems(List<h1a> list, int i2, long j2);

    void setMediaItems(List<h1a> list, boolean z2);

    void setPlayWhenReady(boolean z2);

    void setPlaybackParameters(khc khcVar);

    void setPlaybackSpeed(@it5(from = 0.0d, fromInclusive = false) float f2);

    void setPlaylistMetadata(q1a q1aVar);

    void setRepeatMode(int i2);

    void setShuffleModeEnabled(boolean z2);

    void setTrackSelectionParameters(zgg zggVar);

    void setVideoSurface(@l1b Surface surface);

    void setVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder);

    void setVideoSurfaceView(@l1b SurfaceView surfaceView);

    void setVideoTextureView(@l1b TextureView textureView);

    void setVolume(@it5(from = 0.0d, to = 1.0d) float f2);

    void stop();
}
