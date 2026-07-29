package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import defpackage.bn6;
import defpackage.br3;
import defpackage.cp4;
import defpackage.dc0;
import defpackage.dhg;
import defpackage.f4h;
import defpackage.fpd;
import defpackage.h1a;
import defpackage.h25;
import defpackage.ij1;
import defpackage.jhc;
import defpackage.l1b;
import defpackage.mbe;
import defpackage.mkh;
import defpackage.muc;
import defpackage.neh;
import defpackage.nu7;
import defpackage.o9e;
import defpackage.on1;
import defpackage.p15;
import defpackage.pgg;
import defpackage.pjd;
import defpackage.pn;
import defpackage.q8a;
import defpackage.qp3;
import defpackage.qqf;
import defpackage.r80;
import defpackage.smd;
import defpackage.ts3;
import defpackage.ugg;
import defpackage.use;
import defpackage.uy8;
import defpackage.v22;
import defpackage.vn1;
import defpackage.x8h;
import defpackage.xn0;
import defpackage.xu3;
import defpackage.yhc;
import defpackage.yj3;
import defpackage.zk0;
import defpackage.zn;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ExoPlayer extends yhc {

    @f4h
    public static final long a1 = 500;

    @f4h
    public static final long b1 = 2000;

    @f4h
    public interface a {
        default void onOffloadedPlayback(boolean z) {
        }

        default void onSleepingForOffloadChanged(boolean z) {
        }
    }

    public static final class b {
        public uy8 A;
        public long B;
        public long C;
        public boolean D;
        public boolean E;

        @l1b
        public jhc F;
        public boolean G;
        public boolean H;
        public String I;
        public boolean J;
        public v K;
        public final Context a;
        public v22 b;
        public long c;
        public qqf<pjd> d;
        public qqf<q8a.a> e;
        public qqf<dhg> f;
        public qqf<j> g;
        public qqf<xn0> h;
        public bn6<v22, pn> i;
        public Looper j;
        public int k;

        @l1b
        public muc l;
        public dc0 m;
        public boolean n;
        public int o;
        public boolean p;
        public boolean q;
        public boolean r;
        public int s;
        public int t;
        public boolean u;
        public mbe v;
        public o9e w;
        public long x;
        public long y;
        public long z;

        public b(final Context context) {
            this(context, (qqf<pjd>) new qqf() { // from class: s15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$0(context);
                }
            }, (qqf<q8a.a>) new qqf() { // from class: t15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$1(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$0(Context context) {
            return new ts3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$1(Context context) {
            return new br3(context, new qp3());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ dhg lambda$new$10(dhg dhgVar) {
            return dhgVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j lambda$new$11(j jVar) {
            return jVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ xn0 lambda$new$12(xn0 xn0Var) {
            return xn0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pn lambda$new$13(pn pnVar, v22 v22Var) {
            return pnVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ dhg lambda$new$14(Context context) {
            return new xu3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$2(pjd pjdVar) {
            return pjdVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$3(Context context) {
            return new br3(context, new qp3());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$4(Context context) {
            return new ts3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$5(q8a.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$6(pjd pjdVar) {
            return pjdVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$7(q8a.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$8(pjd pjdVar) {
            return pjdVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$9(q8a.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pn lambda$setAnalyticsCollector$21(pn pnVar, v22 v22Var) {
            return pnVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ xn0 lambda$setBandwidthMeter$20(xn0 xn0Var) {
            return xn0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j lambda$setLoadControl$19(j jVar) {
            return jVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$setMediaSourceFactory$17(q8a.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$setRenderersFactory$16(pjd pjdVar) {
            return pjdVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ dhg lambda$setTrackSelector$18(dhg dhgVar) {
            return dhgVar;
        }

        public ExoPlayer build() {
            r80.checkState(!this.G);
            this.G = true;
            return new h(this, null);
        }

        @vn1
        @f4h
        public b experimentalSetDynamicSchedulingEnabled(boolean z) {
            r80.checkState(!this.G);
            this.J = z;
            return this;
        }

        @vn1
        @f4h
        public b experimentalSetForegroundModeTimeoutMs(long j) {
            r80.checkState(!this.G);
            this.c = j;
            return this;
        }

        @vn1
        @f4h
        public b setAnalyticsCollector(final pn pnVar) {
            r80.checkState(!this.G);
            r80.checkNotNull(pnVar);
            this.i = new bn6() { // from class: r15
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return ExoPlayer.b.lambda$setAnalyticsCollector$21(pnVar, (v22) obj);
                }
            };
            return this;
        }

        @vn1
        public b setAudioAttributes(dc0 dc0Var, boolean z) {
            r80.checkState(!this.G);
            this.m = (dc0) r80.checkNotNull(dc0Var);
            this.n = z;
            return this;
        }

        @vn1
        @f4h
        public b setBandwidthMeter(final xn0 xn0Var) {
            r80.checkState(!this.G);
            r80.checkNotNull(xn0Var);
            this.h = new qqf() { // from class: b25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$setBandwidthMeter$20(xn0Var);
                }
            };
            return this;
        }

        @vn1
        @f4h
        @mkh
        public b setClock(v22 v22Var) {
            r80.checkState(!this.G);
            this.b = v22Var;
            return this;
        }

        @vn1
        @f4h
        public b setDetachSurfaceTimeoutMs(long j) {
            r80.checkState(!this.G);
            this.C = j;
            return this;
        }

        @vn1
        @f4h
        public b setDeviceVolumeControlEnabled(boolean z) {
            r80.checkState(!this.G);
            this.r = z;
            return this;
        }

        @vn1
        public b setHandleAudioBecomingNoisy(boolean z) {
            r80.checkState(!this.G);
            this.p = z;
            return this;
        }

        @vn1
        @f4h
        public b setLivePlaybackSpeedControl(uy8 uy8Var) {
            r80.checkState(!this.G);
            this.A = (uy8) r80.checkNotNull(uy8Var);
            return this;
        }

        @vn1
        @f4h
        public b setLoadControl(final j jVar) {
            r80.checkState(!this.G);
            r80.checkNotNull(jVar);
            this.g = new qqf() { // from class: q15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$setLoadControl$19(jVar);
                }
            };
            return this;
        }

        @vn1
        @f4h
        public b setLooper(Looper looper) {
            r80.checkState(!this.G);
            r80.checkNotNull(looper);
            this.j = looper;
            return this;
        }

        @vn1
        @f4h
        public b setMaxSeekToPreviousPositionMs(@nu7(from = 0) long j) {
            r80.checkArgument(j >= 0);
            r80.checkState(!this.G);
            this.z = j;
            return this;
        }

        @vn1
        public b setMediaSourceFactory(final q8a.a aVar) {
            r80.checkState(!this.G);
            r80.checkNotNull(aVar);
            this.e = new qqf() { // from class: n25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$setMediaSourceFactory$17(aVar);
                }
            };
            return this;
        }

        @vn1
        @f4h
        public b setName(String str) {
            r80.checkState(!this.G);
            this.I = str;
            return this;
        }

        @vn1
        @f4h
        public b setPauseAtEndOfMediaItems(boolean z) {
            r80.checkState(!this.G);
            this.D = z;
            return this;
        }

        @vn1
        @f4h
        public b setPlaybackLooper(Looper looper) {
            r80.checkState((this.G || looper == Looper.getMainLooper()) ? false : true);
            this.F = new jhc(looper);
            return this;
        }

        @vn1
        @fpd({fpd.a.LIBRARY_GROUP})
        @f4h
        public b setPlaybackLooperProvider(jhc jhcVar) {
            r80.checkState(!this.G);
            this.F = jhcVar;
            return this;
        }

        @vn1
        @f4h
        public b setPriority(int i) {
            r80.checkState(!this.G);
            this.k = i;
            return this;
        }

        @vn1
        @f4h
        public b setPriorityTaskManager(@l1b muc mucVar) {
            r80.checkState(!this.G);
            this.l = mucVar;
            return this;
        }

        @vn1
        @f4h
        public b setReleaseTimeoutMs(long j) {
            r80.checkState(!this.G);
            this.B = j;
            return this;
        }

        @vn1
        @f4h
        public b setRenderersFactory(final pjd pjdVar) {
            r80.checkState(!this.G);
            r80.checkNotNull(pjdVar);
            this.d = new qqf() { // from class: u15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$setRenderersFactory$16(pjdVar);
                }
            };
            return this;
        }

        @vn1
        @f4h
        public b setScrubbingModeParameters(o9e o9eVar) {
            r80.checkState(!this.G);
            this.w = (o9e) r80.checkNotNull(o9eVar);
            return this;
        }

        @vn1
        public b setSeekBackIncrementMs(@nu7(from = 1) long j) {
            r80.checkArgument(j > 0);
            r80.checkState(!this.G);
            this.x = j;
            return this;
        }

        @vn1
        public b setSeekForwardIncrementMs(@nu7(from = 1) long j) {
            r80.checkArgument(j > 0);
            r80.checkState(!this.G);
            this.y = j;
            return this;
        }

        @vn1
        @f4h
        public b setSeekParameters(mbe mbeVar) {
            r80.checkState(!this.G);
            this.v = (mbe) r80.checkNotNull(mbeVar);
            return this;
        }

        @vn1
        @f4h
        public b setSkipSilenceEnabled(boolean z) {
            r80.checkState(!this.G);
            this.q = z;
            return this;
        }

        @vn1
        @fpd({fpd.a.LIBRARY_GROUP})
        @f4h
        @mkh
        public b setSuitableOutputChecker(v vVar) {
            r80.checkState(!this.G);
            this.K = vVar;
            return this;
        }

        @vn1
        @f4h
        public b setSuppressPlaybackOnUnsuitableOutput(boolean z) {
            r80.checkState(!this.G);
            this.H = z;
            return this;
        }

        @vn1
        @f4h
        public b setTrackSelector(final dhg dhgVar) {
            r80.checkState(!this.G);
            r80.checkNotNull(dhgVar);
            this.f = new qqf() { // from class: m25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$setTrackSelector$18(dhgVar);
                }
            };
            return this;
        }

        @vn1
        @f4h
        public b setUseLazyPreparation(boolean z) {
            r80.checkState(!this.G);
            this.u = z;
            return this;
        }

        @vn1
        @f4h
        public b setUsePlatformDiagnostics(boolean z) {
            r80.checkState(!this.G);
            this.E = z;
            return this;
        }

        @vn1
        @f4h
        public b setVideoChangeFrameRateStrategy(int i) {
            r80.checkState(!this.G);
            this.t = i;
            return this;
        }

        @vn1
        @f4h
        public b setVideoScalingMode(int i) {
            r80.checkState(!this.G);
            this.s = i;
            return this;
        }

        @vn1
        public b setWakeMode(int i) {
            r80.checkState(!this.G);
            this.o = i;
            return this;
        }

        public t w() {
            r80.checkState(!this.G);
            this.G = true;
            return new t(this);
        }

        @f4h
        public b(final Context context, final pjd pjdVar) {
            this(context, (qqf<pjd>) new qqf() { // from class: x15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$2(pjdVar);
                }
            }, (qqf<q8a.a>) new qqf() { // from class: y15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$3(context);
                }
            });
            r80.checkNotNull(pjdVar);
        }

        @f4h
        public b(final Context context, final q8a.a aVar) {
            this(context, (qqf<pjd>) new qqf() { // from class: k25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$4(context);
                }
            }, (qqf<q8a.a>) new qqf() { // from class: l25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$5(aVar);
                }
            });
            r80.checkNotNull(aVar);
        }

        @f4h
        public b(Context context, final pjd pjdVar, final q8a.a aVar) {
            this(context, (qqf<pjd>) new qqf() { // from class: v15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$6(pjdVar);
                }
            }, (qqf<q8a.a>) new qqf() { // from class: w15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$7(aVar);
                }
            });
            r80.checkNotNull(pjdVar);
            r80.checkNotNull(aVar);
        }

        @f4h
        public b(Context context, final pjd pjdVar, final q8a.a aVar, final dhg dhgVar, final j jVar, final xn0 xn0Var, final pn pnVar) {
            this(context, (qqf<pjd>) new qqf() { // from class: z15
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$8(pjdVar);
                }
            }, (qqf<q8a.a>) new qqf() { // from class: a25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$9(aVar);
                }
            }, (qqf<dhg>) new qqf() { // from class: c25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$10(dhgVar);
                }
            }, (qqf<j>) new qqf() { // from class: d25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$11(jVar);
                }
            }, (qqf<xn0>) new qqf() { // from class: e25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$12(xn0Var);
                }
            }, (bn6<v22, pn>) new bn6() { // from class: f25
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return ExoPlayer.b.lambda$new$13(pnVar, (v22) obj);
                }
            });
            r80.checkNotNull(pjdVar);
            r80.checkNotNull(aVar);
            r80.checkNotNull(dhgVar);
            r80.checkNotNull(xn0Var);
            r80.checkNotNull(pnVar);
        }

        private b(final Context context, qqf<pjd> qqfVar, qqf<q8a.a> qqfVar2) {
            this(context, qqfVar, qqfVar2, (qqf<dhg>) new qqf() { // from class: g25
                @Override // defpackage.qqf
                public final Object get() {
                    return ExoPlayer.b.lambda$new$14(context);
                }
            }, new h25(), (qqf<xn0>) new qqf() { // from class: i25
                @Override // defpackage.qqf
                public final Object get() {
                    return jo3.getSingletonInstance(context);
                }
            }, (bn6<v22, pn>) new bn6() { // from class: j25
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return new mn3((v22) obj);
                }
            });
        }

        private b(Context context, qqf<pjd> qqfVar, qqf<q8a.a> qqfVar2, qqf<dhg> qqfVar3, qqf<j> qqfVar4, qqf<xn0> qqfVar5, bn6<v22, pn> bn6Var) {
            this.a = (Context) r80.checkNotNull(context);
            this.d = qqfVar;
            this.e = qqfVar2;
            this.f = qqfVar3;
            this.g = qqfVar4;
            this.h = qqfVar5;
            this.i = bn6Var;
            this.j = x8h.getCurrentOrMainLooper();
            this.m = dc0.h;
            this.o = 0;
            this.s = 1;
            this.t = 0;
            this.u = true;
            this.v = mbe.g;
            this.x = 5000L;
            this.y = 15000L;
            this.z = 3000L;
            this.w = o9e.i;
            this.A = new d.b().build();
            this.b = v22.a;
            this.B = 500L;
            this.C = 2000L;
            this.E = true;
            this.I = "";
            this.k = -1000;
            this.K = new g();
        }
    }

    @f4h
    public static class c {
        public static final c b = new c(ij1.b);
        public final long a;

        public c(long j) {
            this.a = j;
        }
    }

    void addAnalyticsListener(zn znVar);

    @f4h
    void addAudioOffloadListener(a aVar);

    @f4h
    void addMediaSource(int i, q8a q8aVar);

    @f4h
    void addMediaSource(q8a q8aVar);

    @f4h
    void addMediaSources(int i, List<q8a> list);

    @f4h
    void addMediaSources(List<q8a> list);

    @f4h
    void clearAuxEffectInfo();

    @f4h
    void clearCameraMotionListener(on1 on1Var);

    @f4h
    void clearVideoFrameMetadataListener(neh nehVar);

    @f4h
    p createMessage(p.b bVar);

    @f4h
    pn getAnalyticsCollector();

    @l1b
    @f4h
    yj3 getAudioDecoderCounters();

    @l1b
    @f4h
    androidx.media3.common.a getAudioFormat();

    @f4h
    int getAudioSessionId();

    @f4h
    v22 getClock();

    @f4h
    @Deprecated
    pgg getCurrentTrackGroups();

    @f4h
    @Deprecated
    ugg getCurrentTrackSelections();

    @f4h
    boolean getPauseAtEndOfMediaItems();

    @f4h
    Looper getPlaybackLooper();

    @Override // defpackage.yhc
    @l1b
    p15 getPlayerError();

    @f4h
    c getPreloadConfiguration();

    @f4h
    q getRenderer(int i);

    @f4h
    int getRendererCount();

    @f4h
    int getRendererType(int i);

    @f4h
    o9e getScrubbingModeParameters();

    @l1b
    @f4h
    default q getSecondaryRenderer(int i) {
        return null;
    }

    @f4h
    mbe getSeekParameters();

    @f4h
    use getShuffleOrder();

    @f4h
    boolean getSkipSilenceEnabled();

    @l1b
    @f4h
    dhg getTrackSelector();

    @f4h
    int getVideoChangeFrameRateStrategy();

    @l1b
    @f4h
    yj3 getVideoDecoderCounters();

    @l1b
    @f4h
    androidx.media3.common.a getVideoFormat();

    @f4h
    int getVideoScalingMode();

    @f4h
    boolean isReleased();

    @f4h
    boolean isScrubbingModeEnabled();

    @f4h
    boolean isSleepingForOffload();

    @f4h
    boolean isTunnelingEnabled();

    @f4h
    @Deprecated
    void prepare(q8a q8aVar);

    @f4h
    @Deprecated
    void prepare(q8a q8aVar, boolean z, boolean z2);

    @Override // defpackage.yhc
    void release();

    void removeAnalyticsListener(zn znVar);

    @f4h
    void removeAudioOffloadListener(a aVar);

    @Override // defpackage.yhc
    void replaceMediaItem(int i, h1a h1aVar);

    @Override // defpackage.yhc
    void replaceMediaItems(int i, int i2, List<h1a> list);

    @f4h
    void setAudioSessionId(int i);

    @f4h
    void setAuxEffectInfo(zk0 zk0Var);

    @f4h
    void setCameraMotionListener(on1 on1Var);

    @f4h
    void setForegroundMode(boolean z);

    void setHandleAudioBecomingNoisy(boolean z);

    @f4h
    void setImageOutput(@l1b ImageOutput imageOutput);

    @f4h
    void setMediaSource(q8a q8aVar);

    @f4h
    void setMediaSource(q8a q8aVar, long j);

    @f4h
    void setMediaSource(q8a q8aVar, boolean z);

    @f4h
    void setMediaSources(List<q8a> list);

    @f4h
    void setMediaSources(List<q8a> list, int i, long j);

    @f4h
    void setMediaSources(List<q8a> list, boolean z);

    @f4h
    void setPauseAtEndOfMediaItems(boolean z);

    @smd(23)
    @f4h
    void setPreferredAudioDevice(@l1b AudioDeviceInfo audioDeviceInfo);

    @f4h
    void setPreloadConfiguration(c cVar);

    @f4h
    void setPriority(int i);

    @f4h
    void setPriorityTaskManager(@l1b muc mucVar);

    @f4h
    void setScrubbingModeEnabled(boolean z);

    @f4h
    void setScrubbingModeParameters(o9e o9eVar);

    @f4h
    void setSeekParameters(@l1b mbe mbeVar);

    @f4h
    void setShuffleOrder(use useVar);

    @f4h
    void setSkipSilenceEnabled(boolean z);

    @f4h
    void setVideoChangeFrameRateStrategy(int i);

    @f4h
    void setVideoEffects(List<cp4> list);

    @f4h
    void setVideoFrameMetadataListener(neh nehVar);

    @f4h
    void setVideoScalingMode(int i);

    void setWakeMode(int i);
}
