package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.h;
import androidx.media3.exoplayer.i;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import defpackage.a9a;
import defpackage.ada;
import defpackage.bn6;
import defpackage.ck3;
import defpackage.cp4;
import defpackage.cr0;
import defpackage.d93;
import defpackage.dc0;
import defpackage.dhg;
import defpackage.ehg;
import defpackage.eue;
import defpackage.gcg;
import defpackage.gf0;
import defpackage.gfh;
import defpackage.h1a;
import defpackage.h27;
import defpackage.hcg;
import defpackage.hi9;
import defpackage.hoh;
import defpackage.hsh;
import defpackage.i3h;
import defpackage.ifh;
import defpackage.ihc;
import defpackage.ihg;
import defpackage.ij1;
import defpackage.ijc;
import defpackage.jeh;
import defpackage.k45;
import defpackage.k93;
import defpackage.khc;
import defpackage.l1b;
import defpackage.l45;
import defpackage.mbe;
import defpackage.ml7;
import defpackage.mn3;
import defpackage.muc;
import defpackage.n14;
import defpackage.neh;
import defpackage.njd;
import defpackage.nrf;
import defpackage.o1a;
import defpackage.o9e;
import defpackage.on1;
import defpackage.p15;
import defpackage.peh;
import defpackage.pf0;
import defpackage.pf7;
import defpackage.pgg;
import defpackage.pjd;
import defpackage.pn;
import defpackage.q1a;
import defpackage.q49;
import defpackage.q8a;
import defpackage.qk7;
import defpackage.r80;
import defpackage.rm0;
import defpackage.smd;
import defpackage.sr5;
import defpackage.ugg;
import defpackage.uic;
import defpackage.use;
import defpackage.v22;
import defpackage.v5g;
import defpackage.w3f;
import defpackage.x3a;
import defpackage.x8h;
import defpackage.xda;
import defpackage.xn0;
import defpackage.yhc;
import defpackage.yj3;
import defpackage.yx8;
import defpackage.zgg;
import defpackage.zk0;
import defpackage.zn;
import defpackage.zp2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends cr0 implements ExoPlayer {
    public static final String G2 = "ExoPlayerImpl";
    public final v22 A1;
    public ifh A2;
    public final c B1;
    public q1a B2;
    public final d C1;
    public ihc C2;
    public final androidx.media3.exoplayer.a D1;
    public int D2;

    @l1b
    public final u E1;
    public int E2;
    public final hoh F1;
    public long F2;
    public final hsh G1;
    public final long H1;

    @l1b
    public final v I1;
    public final rm0<Integer> J1;
    public int K1;
    public boolean L1;
    public int M1;
    public int N1;
    public boolean O1;
    public boolean P1;
    public boolean Q1;

    @l1b
    public ml7<Integer> R1;
    public o9e S1;
    public mbe T1;
    public use U1;
    public ExoPlayer.c V1;
    public boolean W1;
    public yhc.c X1;
    public q1a Y1;
    public q1a Z1;

    @l1b
    public androidx.media3.common.a a2;

    @l1b
    public androidx.media3.common.a b2;

    @l1b
    public Object c2;
    public final ehg d1;

    @l1b
    public Surface d2;
    public final yhc.c e1;

    @l1b
    public SurfaceHolder e2;
    public final zp2 f1 = new zp2();

    @l1b
    public SphericalGLSurfaceView f2;
    public final Context g1;
    public boolean g2;
    public final yhc h1;

    @l1b
    public TextureView h2;
    public final q[] i1;
    public int i2;
    public final q[] j1;
    public int j2;
    public final dhg k1;
    public w3f k2;
    public final h27 l1;

    @l1b
    public yj3 l2;
    public final i.f m1;

    @l1b
    public yj3 m2;
    public final i n1;
    public dc0 n2;
    public final yx8<yhc.g> o1;
    public float o2;
    public final CopyOnWriteArraySet<ExoPlayer.a> p1;
    public boolean p2;
    public final gcg.b q1;
    public k93 q2;
    public final List<e> r1;

    @l1b
    public neh r2;
    public final boolean s1;

    @l1b
    public on1 s2;
    public final q8a.a t1;
    public boolean t2;
    public final pn u1;
    public boolean u2;
    public final Looper v1;
    public int v2;
    public final xn0 w1;

    @l1b
    public muc w2;
    public final long x1;
    public boolean x2;
    public final long y1;
    public boolean y2;
    public final long z1;
    public n14 z2;

    @smd(31)
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$registerMediaMetricsListener$0(Context context, boolean z, h hVar, uic uicVar) {
            x3a x3aVarCreate = x3a.create(context);
            if (x3aVarCreate == null) {
                q49.w(h.G2, "MediaMetricsService unavailable.");
                return;
            }
            if (z) {
                hVar.addAnalyticsListener(x3aVarCreate);
            }
            uicVar.setLogSessionId(x3aVarCreate.getLogSessionId());
        }

        public static void registerMediaMetricsListener(final Context context, final h hVar, final boolean z, final uic uicVar) {
            hVar.getClock().createHandler(hVar.getPlaybackLooper(), null).post(new Runnable() { // from class: v35
                @Override // java.lang.Runnable
                public final void run() {
                    h.b.lambda$registerMediaMetricsListener$0(context, z, hVar, uicVar);
                }
            });
        }
    }

    public final class c implements gfh, gf0, v5g, xda, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, androidx.media3.exoplayer.a.b, u.b, ExoPlayer.a {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Integer lambda$onAudioSessionIdChanged$2(int i, Integer num) {
            return Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Integer lambda$onAudioSessionIdChanged$3(int i, Integer num) {
            return Integer.valueOf(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMetadata$6(yhc.g gVar) {
            gVar.onMediaMetadataChanged(h.this.Y1);
        }

        @Override // androidx.media3.exoplayer.a.b
        public void onAudioBecomingNoisy() {
            h.this.updatePlayWhenReady(false, 3);
        }

        @Override // defpackage.gf0
        public void onAudioCodecError(Exception exc) {
            h.this.u1.onAudioCodecError(exc);
        }

        @Override // defpackage.gf0
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            h.this.u1.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // defpackage.gf0
        public void onAudioDecoderReleased(String str) {
            h.this.u1.onAudioDecoderReleased(str);
        }

        @Override // defpackage.gf0
        public void onAudioDisabled(yj3 yj3Var) {
            h.this.u1.onAudioDisabled(yj3Var);
            h.this.b2 = null;
            h.this.m2 = null;
        }

        @Override // defpackage.gf0
        public void onAudioEnabled(yj3 yj3Var) {
            h.this.m2 = yj3Var;
            h.this.u1.onAudioEnabled(yj3Var);
        }

        @Override // defpackage.gf0
        public void onAudioInputFormatChanged(androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
            h.this.b2 = aVar;
            h.this.u1.onAudioInputFormatChanged(aVar, ck3Var);
        }

        @Override // defpackage.gf0
        public void onAudioPositionAdvancing(long j) {
            h.this.u1.onAudioPositionAdvancing(j);
        }

        @Override // defpackage.gf0
        public void onAudioSessionIdChanged(final int i) {
            h.this.J1.updateStateAsync(new bn6() { // from class: x35
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return h.c.lambda$onAudioSessionIdChanged$2(i, (Integer) obj);
                }
            }, new bn6() { // from class: y35
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return h.c.lambda$onAudioSessionIdChanged$3(i, (Integer) obj);
                }
            });
        }

        @Override // defpackage.gf0
        public void onAudioSinkError(Exception exc) {
            h.this.u1.onAudioSinkError(exc);
        }

        @Override // defpackage.gf0
        public void onAudioTrackInitialized(pf0.a aVar) {
            h.this.u1.onAudioTrackInitialized(aVar);
        }

        @Override // defpackage.gf0
        public void onAudioTrackReleased(pf0.a aVar) {
            h.this.u1.onAudioTrackReleased(aVar);
        }

        @Override // defpackage.gf0
        public void onAudioUnderrun(int i, long j, long j2) {
            h.this.u1.onAudioUnderrun(i, j, j2);
        }

        @Override // defpackage.v5g
        public void onCues(final List<d93> list) {
            h.this.o1.sendEvent(27, new yx8.a() { // from class: c45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onCues((List<d93>) list);
                }
            });
        }

        @Override // defpackage.gfh
        public void onDroppedFrames(int i, long j) {
            h.this.u1.onDroppedFrames(i, j);
        }

        @Override // defpackage.xda
        public void onMetadata(final ada adaVar) {
            h hVar = h.this;
            hVar.B2 = hVar.B2.buildUpon().populateFromMetadata(adaVar).build();
            q1a q1aVarBuildUpdatedMediaMetadata = h.this.buildUpdatedMediaMetadata();
            if (!q1aVarBuildUpdatedMediaMetadata.equals(h.this.Y1)) {
                h.this.Y1 = q1aVarBuildUpdatedMediaMetadata;
                h.this.o1.queueEvent(14, new yx8.a() { // from class: z35
                    @Override // yx8.a
                    public final void invoke(Object obj) {
                        this.a.lambda$onMetadata$6((yhc.g) obj);
                    }
                });
            }
            h.this.o1.queueEvent(28, new yx8.a() { // from class: a45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onMetadata(adaVar);
                }
            });
            h.this.o1.flushEvents();
        }

        @Override // defpackage.gfh
        public void onRenderedFirstFrame(Object obj, long j) {
            h.this.u1.onRenderedFirstFrame(obj, j);
            if (h.this.c2 == obj) {
                h.this.o1.sendEvent(26, new eue());
            }
        }

        @Override // defpackage.gf0
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (h.this.p2 == z) {
                return;
            }
            h.this.p2 = z;
            h.this.o1.sendEvent(23, new yx8.a() { // from class: b45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void onSleepingForOffloadChanged(boolean z) {
            h.this.updateWakeAndWifiLock();
        }

        @Override // androidx.media3.exoplayer.u.b
        public void onStreamTypeChanged(int i) {
            final n14 n14VarCreateDeviceInfo = h.createDeviceInfo(h.this.E1);
            if (n14VarCreateDeviceInfo.equals(h.this.z2)) {
                return;
            }
            h.this.z2 = n14VarCreateDeviceInfo;
            h.this.o1.sendEvent(29, new yx8.a() { // from class: e45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onDeviceInfoChanged(n14VarCreateDeviceInfo);
                }
            });
        }

        @Override // androidx.media3.exoplayer.u.b
        public void onStreamVolumeChanged(final int i, final boolean z) {
            h.this.o1.sendEvent(30, new yx8.a() { // from class: f45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            h.this.setSurfaceTextureInternal(surfaceTexture);
            h.this.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            h.this.setVideoOutputInternal(null);
            h.this.maybeNotifySurfaceSizeChanged(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            h.this.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // defpackage.gfh
        public void onVideoCodecError(Exception exc) {
            h.this.u1.onVideoCodecError(exc);
        }

        @Override // defpackage.gfh
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            h.this.u1.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // defpackage.gfh
        public void onVideoDecoderReleased(String str) {
            h.this.u1.onVideoDecoderReleased(str);
        }

        @Override // defpackage.gfh
        public void onVideoDisabled(yj3 yj3Var) {
            h.this.u1.onVideoDisabled(yj3Var);
            h.this.a2 = null;
            h.this.l2 = null;
        }

        @Override // defpackage.gfh
        public void onVideoEnabled(yj3 yj3Var) {
            h.this.l2 = yj3Var;
            h.this.u1.onVideoEnabled(yj3Var);
        }

        @Override // defpackage.gfh
        public void onVideoFrameProcessingOffset(long j, int i) {
            h.this.u1.onVideoFrameProcessingOffset(j, i);
        }

        @Override // defpackage.gfh
        public void onVideoInputFormatChanged(androidx.media3.common.a aVar, @l1b ck3 ck3Var) {
            h.this.a2 = aVar;
            h.this.u1.onVideoInputFormatChanged(aVar, ck3Var);
        }

        @Override // defpackage.gfh
        public void onVideoSizeChanged(final ifh ifhVar) {
            h.this.A2 = ifhVar;
            h.this.o1.sendEvent(25, new yx8.a() { // from class: d45
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onVideoSizeChanged(ifhVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceCreated(Surface surface) {
            h.this.setVideoOutputInternal(surface);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceDestroyed(Surface surface) {
            h.this.setVideoOutputInternal(null);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            h.this.maybeNotifySurfaceSizeChanged(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (h.this.g2) {
                h.this.setVideoOutputInternal(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (h.this.g2) {
                h.this.setVideoOutputInternal(null);
            }
            h.this.maybeNotifySurfaceSizeChanged(0, 0);
        }

        @Override // defpackage.v5g
        public void onCues(final k93 k93Var) {
            h.this.q2 = k93Var;
            h.this.o1.sendEvent(27, new yx8.a() { // from class: w35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onCues(k93Var);
                }
            });
        }
    }

    public static final class d implements neh, on1, p.b {
        public static final int e = 7;
        public static final int f = 8;
        public static final int m = 10000;

        @l1b
        public neh a;

        @l1b
        public on1 b;

        @l1b
        public neh c;

        @l1b
        public on1 d;

        private d() {
        }

        @Override // androidx.media3.exoplayer.p.b
        public void handleMessage(int i, @l1b Object obj) {
            if (i == 7) {
                this.a = (neh) obj;
                return;
            }
            if (i == 8) {
                this.b = (on1) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.c = null;
                this.d = null;
            } else {
                this.c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // defpackage.on1
        public void onCameraMotion(long j, float[] fArr) {
            on1 on1Var = this.d;
            if (on1Var != null) {
                on1Var.onCameraMotion(j, fArr);
            }
            on1 on1Var2 = this.b;
            if (on1Var2 != null) {
                on1Var2.onCameraMotion(j, fArr);
            }
        }

        @Override // defpackage.on1
        public void onCameraMotionReset() {
            on1 on1Var = this.d;
            if (on1Var != null) {
                on1Var.onCameraMotionReset();
            }
            on1 on1Var2 = this.b;
            if (on1Var2 != null) {
                on1Var2.onCameraMotionReset();
            }
        }

        @Override // defpackage.neh
        public void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, @l1b MediaFormat mediaFormat) {
            neh nehVar = this.c;
            if (nehVar != null) {
                nehVar.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
            }
            neh nehVar2 = this.a;
            if (nehVar2 != null) {
                nehVar2.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
            }
        }
    }

    public static final class e implements a9a {
        public final Object a;
        public final q8a b;
        public gcg c;

        public e(Object obj, hi9 hi9Var) {
            this.a = obj;
            this.b = hi9Var;
            this.c = hi9Var.getTimeline();
        }

        @Override // defpackage.a9a
        public gcg getTimeline() {
            return this.c;
        }

        @Override // defpackage.a9a
        public Object getUid() {
            return this.a;
        }

        public void updateTimeline(gcg gcgVar) {
            this.c = gcgVar;
        }
    }

    static {
        o1a.registerModule("media3.exoplayer");
    }

    @nrf({"HandlerLeak"})
    public h(ExoPlayer.b bVar, @l1b yhc yhcVar) {
        try {
            q49.i(G2, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [" + o1a.c + "] [" + x8h.e + "]");
            this.g1 = bVar.a.getApplicationContext();
            this.u1 = bVar.i.apply(bVar.b);
            this.v2 = bVar.k;
            this.w2 = bVar.l;
            this.n2 = bVar.m;
            this.i2 = bVar.s;
            this.j2 = bVar.t;
            this.p2 = bVar.q;
            this.H1 = bVar.C;
            c cVar = new c();
            this.B1 = cVar;
            this.C1 = new d();
            Handler handler = new Handler(bVar.j);
            pjd pjdVar = bVar.d.get();
            q[] qVarArrCreateRenderers = pjdVar.createRenderers(handler, cVar, cVar, cVar, cVar);
            this.i1 = qVarArrCreateRenderers;
            r80.checkState(qVarArrCreateRenderers.length > 0);
            this.j1 = new q[qVarArrCreateRenderers.length];
            int i = 0;
            while (true) {
                q[] qVarArr = this.j1;
                if (i >= qVarArr.length) {
                    break;
                }
                q qVar = this.i1[i];
                c cVar2 = this.B1;
                qVarArr[i] = pjdVar.createSecondaryRenderer(qVar, handler, cVar2, cVar2, cVar2, cVar2);
                i++;
            }
            dhg dhgVar = bVar.f.get();
            this.k1 = dhgVar;
            this.t1 = bVar.e.get();
            xn0 xn0Var = bVar.h.get();
            this.w1 = xn0Var;
            this.s1 = bVar.u;
            this.T1 = bVar.v;
            this.x1 = bVar.x;
            this.y1 = bVar.y;
            this.z1 = bVar.z;
            this.S1 = bVar.w;
            this.W1 = bVar.D;
            Looper looper = bVar.j;
            this.v1 = looper;
            v22 v22Var = bVar.b;
            this.A1 = v22Var;
            yhc yhcVar2 = yhcVar == null ? this : yhcVar;
            this.h1 = yhcVar2;
            this.o1 = new yx8<>(looper, v22Var, new yx8.b() { // from class: e35
                @Override // yx8.b
                public final void invoke(Object obj, sr5 sr5Var) {
                    this.a.lambda$new$0((yhc.g) obj, sr5Var);
                }
            });
            this.p1 = new CopyOnWriteArraySet<>();
            this.r1 = new ArrayList();
            this.U1 = new use.a(0);
            this.V1 = ExoPlayer.c.b;
            q[] qVarArr2 = this.i1;
            ehg ehgVar = new ehg(new njd[qVarArr2.length], new l45[qVarArr2.length], ihg.b, null);
            this.d1 = ehgVar;
            this.q1 = new gcg.b();
            yhc.c cVarBuild = new yhc.c.a().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).addIf(29, dhgVar.isSetParametersSupported()).addIf(23, bVar.r).addIf(25, bVar.r).addIf(33, bVar.r).addIf(26, bVar.r).addIf(34, bVar.r).build();
            this.e1 = cVarBuild;
            this.X1 = new yhc.c.a().addAll(cVarBuild).add(4).add(10).build();
            this.l1 = v22Var.createHandler(looper, null);
            i.f fVar = new i.f() { // from class: f35
                @Override // androidx.media3.exoplayer.i.f
                public final void onPlaybackInfoUpdate(i.e eVar) {
                    this.a.lambda$new$2(eVar);
                }
            };
            this.m1 = fVar;
            this.C2 = ihc.createDummy(ehgVar);
            this.u1.setPlayer(yhcVar2, looper);
            uic uicVar = new uic(bVar.I);
            i iVar = new i(this.g1, this.i1, this.j1, dhgVar, ehgVar, bVar.g.get(), xn0Var, this.K1, this.L1, this.u1, this.T1, bVar.A, bVar.B, this.W1, bVar.J, looper, v22Var, fVar, uicVar, bVar.F, this.V1, this.C1);
            this.n1 = iVar;
            Looper playbackLooper = iVar.getPlaybackLooper();
            this.o2 = 1.0f;
            this.K1 = 0;
            q1a q1aVar = q1a.X0;
            this.Y1 = q1aVar;
            this.Z1 = q1aVar;
            this.B2 = q1aVar;
            this.D2 = -1;
            this.q2 = k93.d;
            this.t2 = true;
            addListener(this.u1);
            xn0Var.addEventListener(new Handler(looper), this.u1);
            addAudioOffloadListener(this.B1);
            long j = bVar.c;
            if (j > 0) {
                iVar.experimentalSetForegroundModeTimeoutMs(j);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.registerMediaMetricsListener(this.g1, this, bVar.E, uicVar);
            }
            rm0<Integer> rm0Var = new rm0<>(0, playbackLooper, looper, v22Var, new rm0.a() { // from class: g35
                @Override // rm0.a
                public final void onStateChanged(Object obj, Object obj2) {
                    this.a.onAudioSessionIdChanged(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.J1 = rm0Var;
            rm0Var.runInBackground(new Runnable() { // from class: h35
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$3();
                }
            });
            androidx.media3.exoplayer.a aVar = new androidx.media3.exoplayer.a(bVar.a, playbackLooper, bVar.j, this.B1, v22Var);
            this.D1 = aVar;
            aVar.setEnabled(bVar.p);
            if (bVar.H) {
                v vVar = bVar.K;
                this.I1 = vVar;
                vVar.enable(new v.a() { // from class: i35
                    @Override // androidx.media3.exoplayer.v.a
                    public final void onSelectedOutputSuitabilityChanged(boolean z) {
                        this.a.onSelectedOutputSuitabilityChanged(z);
                    }
                }, this.g1, looper, playbackLooper, v22Var);
            } else {
                this.I1 = null;
            }
            if (bVar.r) {
                this.E1 = new u(bVar.a, this.B1, this.n2.getStreamType(), playbackLooper, looper, v22Var);
            } else {
                this.E1 = null;
            }
            hoh hohVar = new hoh(bVar.a, playbackLooper, v22Var);
            this.F1 = hohVar;
            hohVar.setEnabled(bVar.o != 0);
            hsh hshVar = new hsh(bVar.a, playbackLooper, v22Var);
            this.G1 = hshVar;
            hshVar.setEnabled(bVar.o == 2);
            this.z2 = n14.g;
            this.A2 = ifh.h;
            this.k2 = w3f.c;
            iVar.setScrubbingModeParameters(this.S1);
            iVar.setAudioAttributes(this.n2, bVar.n);
            sendRendererMessage(1, 3, this.n2);
            sendRendererMessage(2, 4, Integer.valueOf(this.i2));
            sendRendererMessage(2, 5, Integer.valueOf(this.j2));
            sendRendererMessage(1, 9, Boolean.valueOf(this.p2));
            sendRendererMessage(6, 8, this.C1);
            sendRendererMessage(16, Integer.valueOf(this.v2));
        } finally {
            this.f1.open();
        }
    }

    private static zgg addDisabledTrackTypes(zgg zggVar, ml7<Integer> ml7Var) {
        zgg.c cVarBuildUpon = zggVar.buildUpon();
        i3h<Integer> it = ml7Var.iterator();
        while (it.hasNext()) {
            cVarBuildUpon.setTrackTypeDisabled(it.next().intValue(), true);
        }
        return cVarBuildUpon.build();
    }

    private List<n.c> addMediaSourceHolders(int i, List<q8a> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            n.c cVar = new n.c(list.get(i2), this.s1);
            arrayList.add(cVar);
            this.r1.add(i2 + i, new e(cVar.b, cVar.a));
        }
        this.U1 = this.U1.cloneAndInsert(i, arrayList.size());
        return arrayList;
    }

    private ihc addMediaSourcesInternal(ihc ihcVar, int i, List<q8a> list) {
        gcg gcgVar = ihcVar.a;
        this.M1++;
        List<n.c> listAddMediaSourceHolders = addMediaSourceHolders(i, list);
        gcg gcgVarCreateMaskingTimeline = createMaskingTimeline();
        ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(ihcVar, gcgVarCreateMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(gcgVar, gcgVarCreateMaskingTimeline, getCurrentWindowIndexInternal(ihcVar), getContentPositionInternal(ihcVar)));
        this.n1.addMediaSources(i, listAddMediaSourceHolders, this.U1);
        return ihcVarMaskTimelineAndPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q1a buildUpdatedMediaMetadata() {
        gcg currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.B2;
        }
        return this.B2.buildUpon().populate(currentTimeline.getWindow(getCurrentMediaItemIndex(), this.c1).c.e).build();
    }

    private boolean canUpdateMediaSourcesWithMediaItems(int i, int i2, List<h1a> list) {
        if (i2 - i != list.size()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            if (!this.r1.get(i3).b.canUpdateMediaItem(list.get(i3 - i))) {
                return false;
            }
        }
        return true;
    }

    private int computePlaybackSuppressionReason(boolean z) {
        if (this.Q1) {
            return 4;
        }
        v vVar = this.I1;
        if (vVar == null || vVar.isSelectedOutputSuitableForPlayback()) {
            return (this.C2.n != 1 || z) ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n14 createDeviceInfo(@l1b u uVar) {
        return new n14.b(0).setMinVolume(uVar != null ? uVar.getMinVolume() : 0).setMaxVolume(uVar != null ? uVar.getMaxVolume() : 0).build();
    }

    private gcg createMaskingTimeline() {
        return new ijc(this.r1, this.U1);
    }

    private List<q8a> createMediaSources(List<h1a> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.t1.createMediaSource(list.get(i)));
        }
        return arrayList;
    }

    private p createMessageInternal(p.b bVar) {
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.C2);
        i iVar = this.n1;
        gcg gcgVar = this.C2.a;
        if (currentWindowIndexInternal == -1) {
            currentWindowIndexInternal = 0;
        }
        return new p(iVar, bVar, gcgVar, currentWindowIndexInternal, this.A1, iVar.getPlaybackLooper());
    }

    private Pair<Boolean, Integer> evaluateMediaItemTransitionReason(ihc ihcVar, ihc ihcVar2, boolean z, int i, boolean z2, boolean z3) {
        gcg gcgVar = ihcVar2.a;
        gcg gcgVar2 = ihcVar.a;
        if (gcgVar2.isEmpty() && gcgVar.isEmpty()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (gcgVar2.isEmpty() != gcgVar.isEmpty()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (gcgVar.getWindow(gcgVar.getPeriodByUid(ihcVar2.b.a, this.q1).c, this.c1).a.equals(gcgVar2.getWindow(gcgVar2.getPeriodByUid(ihcVar.b.a, this.q1).c, this.c1).a)) {
            if (z && i == 0 && ihcVar2.b.d < ihcVar.b.d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return (z && i == 1 && z3) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
    }

    private long getContentPositionInternal(ihc ihcVar) {
        if (!ihcVar.b.isAd()) {
            return x8h.usToMs(getCurrentPositionUsInternal(ihcVar));
        }
        ihcVar.a.getPeriodByUid(ihcVar.b.a, this.q1);
        return ihcVar.c == ij1.b ? ihcVar.a.getWindow(getCurrentWindowIndexInternal(ihcVar), this.c1).getDefaultPositionMs() : this.q1.getPositionInWindowMs() + x8h.usToMs(ihcVar.c);
    }

    private long getCurrentPositionUsInternal(ihc ihcVar) {
        if (ihcVar.a.isEmpty()) {
            return x8h.msToUs(this.F2);
        }
        long estimatedPositionUs = ihcVar.p ? ihcVar.getEstimatedPositionUs() : ihcVar.s;
        return ihcVar.b.isAd() ? estimatedPositionUs : periodPositionUsToWindowPositionUs(ihcVar.a, ihcVar.b, estimatedPositionUs);
    }

    private int getCurrentWindowIndexInternal(ihc ihcVar) {
        return ihcVar.a.isEmpty() ? this.D2 : ihcVar.a.getPeriodByUid(ihcVar.b.a, this.q1).c;
    }

    @l1b
    private Pair<Object, Long> getPeriodPositionUsAfterTimelineChanged(gcg gcgVar, gcg gcgVar2, int i, long j) {
        boolean zIsEmpty = gcgVar.isEmpty();
        long j2 = ij1.b;
        if (zIsEmpty || gcgVar2.isEmpty()) {
            boolean z = !gcgVar.isEmpty() && gcgVar2.isEmpty();
            int i2 = z ? -1 : i;
            if (!z) {
                j2 = j;
            }
            return maskWindowPositionMsOrGetPeriodPositionUs(gcgVar2, i2, j2);
        }
        Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(this.c1, this.q1, i, x8h.msToUs(j));
        Object obj = ((Pair) x8h.castNonNull(periodPositionUs)).first;
        if (gcgVar2.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        int i3 = i.i(this.c1, this.q1, this.K1, this.L1, obj, gcgVar, gcgVar2);
        return i3 != -1 ? maskWindowPositionMsOrGetPeriodPositionUs(gcgVar2, i3, gcgVar2.getWindow(i3, this.c1).getDefaultPositionMs()) : maskWindowPositionMsOrGetPeriodPositionUs(gcgVar2, -1, ij1.b);
    }

    private yhc.k getPositionInfo(long j) {
        h1a h1aVar;
        Object obj;
        int indexOfPeriod;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.C2.a.isEmpty()) {
            h1aVar = null;
            obj = null;
            indexOfPeriod = -1;
            obj2 = null;
        } else {
            ihc ihcVar = this.C2;
            Object obj3 = ihcVar.b.a;
            ihcVar.a.getPeriodByUid(obj3, this.q1);
            indexOfPeriod = this.C2.a.getIndexOfPeriod(obj3);
            obj = obj3;
            obj2 = this.C2.a.getWindow(currentMediaItemIndex, this.c1).a;
            h1aVar = this.c1.c;
        }
        long jUsToMs = x8h.usToMs(j);
        long jUsToMs2 = this.C2.b.isAd() ? x8h.usToMs(getRequestedContentPositionUs(this.C2)) : jUsToMs;
        q8a.b bVar = this.C2.b;
        return new yhc.k(obj2, currentMediaItemIndex, h1aVar, obj, indexOfPeriod, jUsToMs, jUsToMs2, bVar.b, bVar.c);
    }

    private yhc.k getPreviousPositionInfo(int i, ihc ihcVar, int i2) {
        int i3;
        Object obj;
        h1a h1aVar;
        Object obj2;
        int i4;
        long requestedContentPositionUs;
        long requestedContentPositionUs2;
        gcg.b bVar = new gcg.b();
        if (ihcVar.a.isEmpty()) {
            i3 = i2;
            obj = null;
            h1aVar = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = ihcVar.b.a;
            ihcVar.a.getPeriodByUid(obj3, bVar);
            int i5 = bVar.c;
            int indexOfPeriod = ihcVar.a.getIndexOfPeriod(obj3);
            Object obj4 = ihcVar.a.getWindow(i5, this.c1).a;
            h1aVar = this.c1.c;
            obj2 = obj3;
            i4 = indexOfPeriod;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (ihcVar.b.isAd()) {
                q8a.b bVar2 = ihcVar.b;
                requestedContentPositionUs = bVar.getAdDurationUs(bVar2.b, bVar2.c);
                requestedContentPositionUs2 = getRequestedContentPositionUs(ihcVar);
            } else {
                requestedContentPositionUs = ihcVar.b.e != -1 ? getRequestedContentPositionUs(this.C2) : bVar.e + bVar.d;
                requestedContentPositionUs2 = requestedContentPositionUs;
            }
        } else if (ihcVar.b.isAd()) {
            requestedContentPositionUs = ihcVar.s;
            requestedContentPositionUs2 = getRequestedContentPositionUs(ihcVar);
        } else {
            requestedContentPositionUs = bVar.e + ihcVar.s;
            requestedContentPositionUs2 = requestedContentPositionUs;
        }
        long jUsToMs = x8h.usToMs(requestedContentPositionUs);
        long jUsToMs2 = x8h.usToMs(requestedContentPositionUs2);
        q8a.b bVar3 = ihcVar.b;
        return new yhc.k(obj, i3, h1aVar, obj2, i4, jUsToMs, jUsToMs2, bVar3.b, bVar3.c);
    }

    private static long getRequestedContentPositionUs(ihc ihcVar) {
        gcg.d dVar = new gcg.d();
        gcg.b bVar = new gcg.b();
        ihcVar.a.getPeriodByUid(ihcVar.b.a, bVar);
        return ihcVar.c == ij1.b ? ihcVar.a.getWindow(bVar.c, dVar).getDefaultPositionUs() : bVar.getPositionInWindowUs() + ihcVar.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handlePlaybackInfo, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(i.e eVar) {
        long jPeriodPositionUsToWindowPositionUs;
        int i = this.M1 - eVar.c;
        this.M1 = i;
        boolean z = true;
        if (eVar.d) {
            this.N1 = eVar.e;
            this.O1 = true;
        }
        if (i == 0) {
            gcg gcgVar = eVar.b.a;
            if (!this.C2.a.isEmpty() && gcgVar.isEmpty()) {
                this.D2 = -1;
                this.F2 = 0L;
                this.E2 = 0;
            }
            if (!gcgVar.isEmpty()) {
                List<gcg> listG = ((ijc) gcgVar).g();
                r80.checkState(listG.size() == this.r1.size());
                for (int i2 = 0; i2 < listG.size(); i2++) {
                    this.r1.get(i2).updateTimeline(listG.get(i2));
                }
            }
            boolean z2 = this.O1;
            long j = ij1.b;
            if (z2) {
                if (eVar.b.b.equals(this.C2.b) && eVar.b.d == this.C2.s) {
                    z = false;
                }
                if (z) {
                    if (gcgVar.isEmpty() || eVar.b.b.isAd()) {
                        jPeriodPositionUsToWindowPositionUs = eVar.b.d;
                    } else {
                        ihc ihcVar = eVar.b;
                        jPeriodPositionUsToWindowPositionUs = periodPositionUsToWindowPositionUs(gcgVar, ihcVar.b, ihcVar.d);
                    }
                    j = jPeriodPositionUsToWindowPositionUs;
                }
            } else {
                z = false;
            }
            this.O1 = false;
            updatePlaybackInfo(eVar.b, 1, z, this.N1, j, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(yhc.g gVar, sr5 sr5Var) {
        gVar.onEvents(this.h1, new yhc.f(sr5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(final i.e eVar) {
        this.l1.post(new Runnable() { // from class: a35
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$1(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3() {
        this.J1.setStateInBackground(Integer.valueOf(x8h.generateAudioSessionIdV21(this.g1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$release$6(yhc.g gVar) {
        gVar.onPlayerError(p15.createForUnexpected(new k45(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$setAudioSessionId$10(int i, Integer num) {
        if (i == 0) {
            i = num.intValue();
        }
        return Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$setAudioSessionId$11(int i, Integer num) {
        if (i == 0) {
            i = x8h.generateAudioSessionIdV21(this.g1);
        }
        return Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPlaylistMetadata$8(yhc.g gVar) {
        gVar.onPlaylistMetadataChanged(this.Z1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAvailableCommands$28(yhc.g gVar) {
        gVar.onAvailableCommandsChanged(this.X1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$14(ihc ihcVar, int i, yhc.g gVar) {
        gVar.onTimelineChanged(ihcVar.a, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$15(int i, yhc.k kVar, yhc.k kVar2, yhc.g gVar) {
        gVar.onPositionDiscontinuity(i);
        gVar.onPositionDiscontinuity(kVar, kVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$17(ihc ihcVar, yhc.g gVar) {
        gVar.onPlayerErrorChanged(ihcVar.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$18(ihc ihcVar, yhc.g gVar) {
        gVar.onPlayerError(ihcVar.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$19(ihc ihcVar, yhc.g gVar) {
        gVar.onTracksChanged(ihcVar.i.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$21(ihc ihcVar, yhc.g gVar) {
        gVar.onLoadingChanged(ihcVar.g);
        gVar.onIsLoadingChanged(ihcVar.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$22(ihc ihcVar, yhc.g gVar) {
        gVar.onPlayerStateChanged(ihcVar.l, ihcVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$23(ihc ihcVar, yhc.g gVar) {
        gVar.onPlaybackStateChanged(ihcVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$24(ihc ihcVar, yhc.g gVar) {
        gVar.onPlayWhenReadyChanged(ihcVar.l, ihcVar.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$25(ihc ihcVar, yhc.g gVar) {
        gVar.onPlaybackSuppressionReasonChanged(ihcVar.n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$26(ihc ihcVar, yhc.g gVar) {
        gVar.onIsPlayingChanged(ihcVar.isPlaying());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$27(ihc ihcVar, yhc.g gVar) {
        gVar.onPlaybackParametersChanged(ihcVar.o);
    }

    private static ihc maskPlaybackState(ihc ihcVar, int i) {
        ihc ihcVarCopyWithPlaybackState = ihcVar.copyWithPlaybackState(i);
        return (i == 1 || i == 4) ? ihcVarCopyWithPlaybackState.copyWithIsLoading(false) : ihcVarCopyWithPlaybackState;
    }

    private ihc maskTimelineAndPosition(ihc ihcVar, gcg gcgVar, @l1b Pair<Object, Long> pair) {
        r80.checkArgument(gcgVar.isEmpty() || pair != null);
        gcg gcgVar2 = ihcVar.a;
        long contentPositionInternal = getContentPositionInternal(ihcVar);
        ihc ihcVarCopyWithTimeline = ihcVar.copyWithTimeline(gcgVar);
        if (gcgVar.isEmpty()) {
            q8a.b dummyPeriodForEmptyTimeline = ihc.getDummyPeriodForEmptyTimeline();
            long jMsToUs = x8h.msToUs(this.F2);
            ihc ihcVarCopyWithLoadingMediaPeriodId = ihcVarCopyWithTimeline.copyWithNewPosition(dummyPeriodForEmptyTimeline, jMsToUs, jMsToUs, jMsToUs, 0L, pgg.e, this.d1, qk7.of()).copyWithLoadingMediaPeriodId(dummyPeriodForEmptyTimeline);
            ihcVarCopyWithLoadingMediaPeriodId.q = ihcVarCopyWithLoadingMediaPeriodId.s;
            return ihcVarCopyWithLoadingMediaPeriodId;
        }
        Object obj = ihcVarCopyWithTimeline.b.a;
        boolean zEquals = obj.equals(((Pair) x8h.castNonNull(pair)).first);
        q8a.b bVar = !zEquals ? new q8a.b(pair.first) : ihcVarCopyWithTimeline.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jMsToUs2 = x8h.msToUs(contentPositionInternal);
        if (!gcgVar2.isEmpty()) {
            jMsToUs2 -= gcgVar2.getPeriodByUid(obj, this.q1).getPositionInWindowUs();
        }
        if (!zEquals || jLongValue < jMsToUs2) {
            r80.checkState(!bVar.isAd());
            ihc ihcVarCopyWithLoadingMediaPeriodId2 = ihcVarCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? pgg.e : ihcVarCopyWithTimeline.h, !zEquals ? this.d1 : ihcVarCopyWithTimeline.i, !zEquals ? qk7.of() : ihcVarCopyWithTimeline.j).copyWithLoadingMediaPeriodId(bVar);
            ihcVarCopyWithLoadingMediaPeriodId2.q = jLongValue;
            return ihcVarCopyWithLoadingMediaPeriodId2;
        }
        if (jLongValue == jMsToUs2) {
            int indexOfPeriod = gcgVar.getIndexOfPeriod(ihcVarCopyWithTimeline.k.a);
            if (indexOfPeriod == -1 || gcgVar.getPeriod(indexOfPeriod, this.q1).c != gcgVar.getPeriodByUid(bVar.a, this.q1).c) {
                gcgVar.getPeriodByUid(bVar.a, this.q1);
                long adDurationUs = bVar.isAd() ? this.q1.getAdDurationUs(bVar.b, bVar.c) : this.q1.d;
                ihcVarCopyWithTimeline = ihcVarCopyWithTimeline.copyWithNewPosition(bVar, ihcVarCopyWithTimeline.s, ihcVarCopyWithTimeline.s, ihcVarCopyWithTimeline.d, adDurationUs - ihcVarCopyWithTimeline.s, ihcVarCopyWithTimeline.h, ihcVarCopyWithTimeline.i, ihcVarCopyWithTimeline.j).copyWithLoadingMediaPeriodId(bVar);
                ihcVarCopyWithTimeline.q = adDurationUs;
            }
        } else {
            r80.checkState(!bVar.isAd());
            long jMax = Math.max(0L, ihcVarCopyWithTimeline.r - (jLongValue - jMsToUs2));
            long j = ihcVarCopyWithTimeline.q;
            if (ihcVarCopyWithTimeline.k.equals(ihcVarCopyWithTimeline.b)) {
                j = jLongValue + jMax;
            }
            ihcVarCopyWithTimeline = ihcVarCopyWithTimeline.copyWithNewPosition(bVar, jLongValue, jLongValue, jLongValue, jMax, ihcVarCopyWithTimeline.h, ihcVarCopyWithTimeline.i, ihcVarCopyWithTimeline.j);
            ihcVarCopyWithTimeline.q = j;
        }
        return ihcVarCopyWithTimeline;
    }

    @l1b
    private Pair<Object, Long> maskWindowPositionMsOrGetPeriodPositionUs(gcg gcgVar, int i, long j) {
        if (gcgVar.isEmpty()) {
            this.D2 = i;
            if (j == ij1.b) {
                j = 0;
            }
            this.F2 = j;
            this.E2 = 0;
            return null;
        }
        if (i == -1 || i >= gcgVar.getWindowCount()) {
            i = gcgVar.getFirstWindowIndex(this.L1);
            j = gcgVar.getWindow(i, this.c1).getDefaultPositionMs();
        }
        return gcgVar.getPeriodPositionUs(this.c1, this.q1, i, x8h.msToUs(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeNotifySurfaceSizeChanged(final int i, final int i2) {
        if (i == this.k2.getWidth() && i2 == this.k2.getHeight()) {
            return;
        }
        this.k2 = new w3f(i, i2);
        this.o1.sendEvent(24, new yx8.a() { // from class: v25
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((yhc.g) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        sendRendererMessage(2, 14, new w3f(i, i2));
    }

    private void maybeUpdatePlaybackSuppressionReason() {
        ihc ihcVar = this.C2;
        updatePlayWhenReady(ihcVar.l, ihcVar.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAudioSessionIdChanged(int i, final int i2) {
        verifyApplicationThread();
        sendRendererMessage(1, 10, Integer.valueOf(i2));
        sendRendererMessage(2, 10, Integer.valueOf(i2));
        this.o1.sendEvent(21, new yx8.a() { // from class: j35
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((yhc.g) obj).onAudioSessionIdChanged(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSelectedOutputSuitabilityChanged(boolean z) {
        if (this.y2) {
            return;
        }
        if (!z) {
            maybeUpdatePlaybackSuppressionReason();
        } else if (this.C2.n == 3) {
            maybeUpdatePlaybackSuppressionReason();
        }
    }

    private long periodPositionUsToWindowPositionUs(gcg gcgVar, q8a.b bVar, long j) {
        gcgVar.getPeriodByUid(bVar.a, this.q1);
        return j + this.q1.getPositionInWindowUs();
    }

    private ihc removeMediaItemsInternal(ihc ihcVar, int i, int i2) {
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(ihcVar);
        long contentPositionInternal = getContentPositionInternal(ihcVar);
        gcg gcgVar = ihcVar.a;
        int size = this.r1.size();
        this.M1++;
        removeMediaSourceHolders(i, i2);
        gcg gcgVarCreateMaskingTimeline = createMaskingTimeline();
        ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(ihcVar, gcgVarCreateMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(gcgVar, gcgVarCreateMaskingTimeline, currentWindowIndexInternal, contentPositionInternal));
        int i3 = ihcVarMaskTimelineAndPosition.e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && currentWindowIndexInternal >= ihcVarMaskTimelineAndPosition.a.getWindowCount()) {
            ihcVarMaskTimelineAndPosition = maskPlaybackState(ihcVarMaskTimelineAndPosition, 4);
        }
        this.n1.removeMediaSources(i, i2, this.U1);
        return ihcVarMaskTimelineAndPosition;
    }

    private void removeMediaSourceHolders(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.r1.remove(i3);
        }
        this.U1 = this.U1.cloneAndRemove(i, i2);
    }

    private void removeSurfaceCallbacks() {
        if (this.f2 != null) {
            createMessageInternal(this.C1).setType(10000).setPayload(null).send();
            this.f2.removeVideoSurfaceListener(this.B1);
            this.f2 = null;
        }
        TextureView textureView = this.h2;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.B1) {
                q49.w(G2, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.h2.setSurfaceTextureListener(null);
            }
            this.h2 = null;
        }
        SurfaceHolder surfaceHolder = this.e2;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.B1);
            this.e2 = null;
        }
    }

    private void sendRendererMessage(int i, @l1b Object obj) {
        sendRendererMessage(-1, i, obj);
    }

    private void setMediaSourcesInternal(List<q8a> list, int i, long j, boolean z) {
        int i2;
        long j2;
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.C2);
        long currentPosition = getCurrentPosition();
        this.M1++;
        if (!this.r1.isEmpty()) {
            removeMediaSourceHolders(0, this.r1.size());
        }
        List<n.c> listAddMediaSourceHolders = addMediaSourceHolders(0, list);
        gcg gcgVarCreateMaskingTimeline = createMaskingTimeline();
        if (!gcgVarCreateMaskingTimeline.isEmpty() && i >= gcgVarCreateMaskingTimeline.getWindowCount()) {
            throw new pf7(gcgVarCreateMaskingTimeline, i, j);
        }
        if (z) {
            int firstWindowIndex = gcgVarCreateMaskingTimeline.getFirstWindowIndex(this.L1);
            j2 = ij1.b;
            i2 = firstWindowIndex;
        } else if (i == -1) {
            i2 = currentWindowIndexInternal;
            j2 = currentPosition;
        } else {
            i2 = i;
            j2 = j;
        }
        ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(this.C2, gcgVarCreateMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(gcgVarCreateMaskingTimeline, i2, j2));
        int i3 = ihcVarMaskTimelineAndPosition.e;
        if (i2 != -1 && i3 != 1) {
            i3 = (gcgVarCreateMaskingTimeline.isEmpty() || i2 >= gcgVarCreateMaskingTimeline.getWindowCount()) ? 4 : 2;
        }
        ihc ihcVarMaskPlaybackState = maskPlaybackState(ihcVarMaskTimelineAndPosition, i3);
        this.n1.setMediaSources(listAddMediaSourceHolders, i2, x8h.msToUs(j2), this.U1);
        updatePlaybackInfo(ihcVarMaskPlaybackState, 0, (this.C2.b.a.equals(ihcVarMaskPlaybackState.b.a) || this.C2.a.isEmpty()) ? false : true, 4, getCurrentPositionUsInternal(ihcVarMaskPlaybackState), -1, false);
    }

    private void setNonVideoOutputSurfaceHolderInternal(SurfaceHolder surfaceHolder) {
        this.g2 = false;
        this.e2 = surfaceHolder;
        surfaceHolder.addCallback(this.B1);
        Surface surface = this.e2.getSurface();
        if (surface == null || !surface.isValid()) {
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            Rect surfaceFrame = this.e2.getSurfaceFrame();
            maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSurfaceTextureInternal(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        setVideoOutputInternal(surface);
        this.d2 = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoOutputInternal(@l1b Object obj) {
        Object obj2 = this.c2;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        boolean videoOutput = this.n1.setVideoOutput(obj, z ? this.H1 : ij1.b);
        if (z) {
            Object obj3 = this.c2;
            Surface surface = this.d2;
            if (obj3 == surface) {
                surface.release();
                this.d2 = null;
            }
        }
        this.c2 = obj;
        if (videoOutput) {
            return;
        }
        stopInternal(p15.createForUnexpected(new k45(3), 1003));
    }

    private void stopInternal(@l1b p15 p15Var) {
        ihc ihcVar = this.C2;
        ihc ihcVarCopyWithLoadingMediaPeriodId = ihcVar.copyWithLoadingMediaPeriodId(ihcVar.b);
        ihcVarCopyWithLoadingMediaPeriodId.q = ihcVarCopyWithLoadingMediaPeriodId.s;
        ihcVarCopyWithLoadingMediaPeriodId.r = 0L;
        ihc ihcVarMaskPlaybackState = maskPlaybackState(ihcVarCopyWithLoadingMediaPeriodId, 1);
        if (p15Var != null) {
            ihcVarMaskPlaybackState = ihcVarMaskPlaybackState.copyWithPlaybackError(p15Var);
        }
        this.M1++;
        this.n1.stop();
        updatePlaybackInfo(ihcVarMaskPlaybackState, 0, false, 5, ij1.b, -1, false);
    }

    private void updateAvailableCommands() {
        yhc.c cVar = this.X1;
        yhc.c availableCommands = x8h.getAvailableCommands(this.h1, this.e1);
        this.X1 = availableCommands;
        if (availableCommands.equals(cVar)) {
            return;
        }
        this.o1.queueEvent(13, new yx8.a() { // from class: n35
            @Override // yx8.a
            public final void invoke(Object obj) {
                this.a.lambda$updateAvailableCommands$28((yhc.g) obj);
            }
        });
    }

    private void updateMediaSourcesWithMediaItems(int i, int i2, List<h1a> list) {
        this.M1++;
        this.n1.updateMediaSourcesWithMediaItems(i, i2, list);
        for (int i3 = i; i3 < i2; i3++) {
            e eVar = this.r1.get(i3);
            eVar.updateTimeline(new hcg(eVar.getTimeline(), list.get(i3 - i)));
        }
        updatePlaybackInfo(this.C2.copyWithTimeline(createMaskingTimeline()), 0, false, 4, ij1.b, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayWhenReady(boolean z, int i) {
        int iComputePlaybackSuppressionReason = computePlaybackSuppressionReason(z);
        ihc ihcVarCopyWithEstimatedPosition = this.C2;
        if (ihcVarCopyWithEstimatedPosition.l == z && ihcVarCopyWithEstimatedPosition.n == iComputePlaybackSuppressionReason && ihcVarCopyWithEstimatedPosition.m == i) {
            return;
        }
        this.M1++;
        if (ihcVarCopyWithEstimatedPosition.p) {
            ihcVarCopyWithEstimatedPosition = ihcVarCopyWithEstimatedPosition.copyWithEstimatedPosition();
        }
        ihc ihcVarCopyWithPlayWhenReady = ihcVarCopyWithEstimatedPosition.copyWithPlayWhenReady(z, i, iComputePlaybackSuppressionReason);
        this.n1.setPlayWhenReady(z, i, iComputePlaybackSuppressionReason);
        updatePlaybackInfo(ihcVarCopyWithPlayWhenReady, 0, false, 5, ij1.b, -1, false);
    }

    private void updatePlaybackInfo(final ihc ihcVar, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        ihc ihcVar2 = this.C2;
        this.C2 = ihcVar;
        boolean zEquals = ihcVar2.a.equals(ihcVar.a);
        Pair<Boolean, Integer> pairEvaluateMediaItemTransitionReason = evaluateMediaItemTransitionReason(ihcVar, ihcVar2, z, i2, !zEquals, z2);
        boolean zBooleanValue = ((Boolean) pairEvaluateMediaItemTransitionReason.first).booleanValue();
        final int iIntValue = ((Integer) pairEvaluateMediaItemTransitionReason.second).intValue();
        final h1a h1aVar = null;
        if (zBooleanValue) {
            if (!ihcVar.a.isEmpty()) {
                h1aVar = ihcVar.a.getWindow(ihcVar.a.getPeriodByUid(ihcVar.b.a, this.q1).c, this.c1).c;
            }
            this.B2 = q1a.X0;
        }
        if (zBooleanValue || !ihcVar2.j.equals(ihcVar.j)) {
            this.B2 = this.B2.buildUpon().populateFromMetadata(ihcVar.j).build();
        }
        q1a q1aVarBuildUpdatedMediaMetadata = buildUpdatedMediaMetadata();
        boolean zEquals2 = q1aVarBuildUpdatedMediaMetadata.equals(this.Y1);
        this.Y1 = q1aVarBuildUpdatedMediaMetadata;
        boolean z3 = ihcVar2.l != ihcVar.l;
        boolean z4 = ihcVar2.e != ihcVar.e;
        if (z4 || z3) {
            updateWakeAndWifiLock();
        }
        boolean z5 = ihcVar2.g;
        boolean z6 = ihcVar.g;
        boolean z7 = z5 != z6;
        if (z7) {
            updatePriorityTaskManagerForIsLoadingChange(z6);
        }
        if (!zEquals) {
            this.o1.queueEvent(0, new yx8.a() { // from class: o25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$14(ihcVar, i, (yhc.g) obj);
                }
            });
        }
        if (z) {
            final yhc.k previousPositionInfo = getPreviousPositionInfo(i2, ihcVar2, i3);
            final yhc.k positionInfo = getPositionInfo(j);
            this.o1.queueEvent(11, new yx8.a() { // from class: q35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$15(i2, previousPositionInfo, positionInfo, (yhc.g) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.o1.queueEvent(1, new yx8.a() { // from class: r35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onMediaItemTransition(h1aVar, iIntValue);
                }
            });
        }
        if (ihcVar2.f != ihcVar.f) {
            this.o1.queueEvent(10, new yx8.a() { // from class: s35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$17(ihcVar, (yhc.g) obj);
                }
            });
            if (ihcVar.f != null) {
                this.o1.queueEvent(10, new yx8.a() { // from class: t35
                    @Override // yx8.a
                    public final void invoke(Object obj) {
                        h.lambda$updatePlaybackInfo$18(ihcVar, (yhc.g) obj);
                    }
                });
            }
        }
        ehg ehgVar = ihcVar2.i;
        ehg ehgVar2 = ihcVar.i;
        if (ehgVar != ehgVar2) {
            this.k1.onSelectionActivated(ehgVar2.e);
            this.o1.queueEvent(2, new yx8.a() { // from class: u35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$19(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (!zEquals2) {
            final q1a q1aVar = this.Y1;
            this.o1.queueEvent(14, new yx8.a() { // from class: p25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onMediaMetadataChanged(q1aVar);
                }
            });
        }
        if (z7) {
            this.o1.queueEvent(3, new yx8.a() { // from class: q25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$21(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (z4 || z3) {
            this.o1.queueEvent(-1, new yx8.a() { // from class: r25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$22(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (z4) {
            this.o1.queueEvent(4, new yx8.a() { // from class: s25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$23(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (z3 || ihcVar2.m != ihcVar.m) {
            this.o1.queueEvent(5, new yx8.a() { // from class: z25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$24(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (ihcVar2.n != ihcVar.n) {
            this.o1.queueEvent(6, new yx8.a() { // from class: k35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$25(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (ihcVar2.isPlaying() != ihcVar.isPlaying()) {
            this.o1.queueEvent(7, new yx8.a() { // from class: o35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$26(ihcVar, (yhc.g) obj);
                }
            });
        }
        if (!ihcVar2.o.equals(ihcVar.o)) {
            this.o1.queueEvent(12, new yx8.a() { // from class: p35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$updatePlaybackInfo$27(ihcVar, (yhc.g) obj);
                }
            });
        }
        updateAvailableCommands();
        this.o1.flushEvents();
        if (ihcVar2.p != ihcVar.p) {
            Iterator<ExoPlayer.a> it = this.p1.iterator();
            while (it.hasNext()) {
                it.next().onSleepingForOffloadChanged(ihcVar.p);
            }
        }
    }

    private void updatePriorityTaskManagerForIsLoadingChange(boolean z) {
        muc mucVar = this.w2;
        if (mucVar != null) {
            if (z && !this.x2) {
                mucVar.add(this.v2);
                this.x2 = true;
            } else {
                if (z || !this.x2) {
                    return;
                }
                mucVar.remove(this.v2);
                this.x2 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWakeAndWifiLock() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.F1.setStayAwake(getPlayWhenReady() && !isSleepingForOffload());
                this.G1.setStayAwake(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.F1.setStayAwake(false);
        this.G1.setStayAwake(false);
    }

    private void verifyApplicationThread() {
        this.f1.blockUninterruptible();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String invariant = x8h.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.t2) {
                throw new IllegalStateException(invariant);
            }
            q49.w(G2, invariant, this.u2 ? null : new IllegalStateException());
            this.u2 = true;
        }
    }

    @Override // defpackage.cr0
    public void a(int i, long j, int i2, boolean z) {
        verifyApplicationThread();
        if (i == -1) {
            return;
        }
        r80.checkArgument(i >= 0);
        gcg gcgVar = this.C2.a;
        if (gcgVar.isEmpty() || i < gcgVar.getWindowCount()) {
            this.u1.notifySeekStarted();
            this.M1++;
            if (isPlayingAd()) {
                q49.w(G2, "seekTo ignored because an ad is playing");
                i.e eVar = new i.e(this.C2);
                eVar.incrementPendingOperationAcks(1);
                this.m1.onPlaybackInfoUpdate(eVar);
                return;
            }
            ihc ihcVarMaskPlaybackState = this.C2;
            int i3 = ihcVarMaskPlaybackState.e;
            if (i3 == 3 || (i3 == 4 && !gcgVar.isEmpty())) {
                ihcVarMaskPlaybackState = maskPlaybackState(this.C2, 2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(ihcVarMaskPlaybackState, gcgVar, maskWindowPositionMsOrGetPeriodPositionUs(gcgVar, i, j));
            this.n1.seekTo(gcgVar, i, x8h.msToUs(j));
            updatePlaybackInfo(ihcVarMaskTimelineAndPosition, 0, true, 1, getCurrentPositionUsInternal(ihcVarMaskTimelineAndPosition), currentMediaItemIndex, z);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAnalyticsListener(zn znVar) {
        this.u1.addListener((zn) r80.checkNotNull(znVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAudioOffloadListener(ExoPlayer.a aVar) {
        this.p1.add(aVar);
    }

    @Override // defpackage.yhc
    public void addListener(yhc.g gVar) {
        this.o1.add((yhc.g) r80.checkNotNull(gVar));
    }

    @Override // defpackage.yhc
    public void addMediaItems(int i, List<h1a> list) {
        verifyApplicationThread();
        addMediaSources(i, createMediaSources(list));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(q8a q8aVar) {
        verifyApplicationThread();
        addMediaSources(Collections.singletonList(q8aVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(List<q8a> list) {
        verifyApplicationThread();
        addMediaSources(this.r1.size(), list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearAuxEffectInfo() {
        verifyApplicationThread();
        setAuxEffectInfo(new zk0(0, 0.0f));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearCameraMotionListener(on1 on1Var) {
        verifyApplicationThread();
        if (this.s2 != on1Var) {
            return;
        }
        createMessageInternal(this.C1).setType(8).setPayload(null).send();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void clearVideoFrameMetadataListener(neh nehVar) {
        verifyApplicationThread();
        if (this.r2 != nehVar) {
            return;
        }
        createMessageInternal(this.C1).setType(7).setPayload(null).send();
    }

    @Override // defpackage.yhc
    public void clearVideoSurface() {
        verifyApplicationThread();
        removeSurfaceCallbacks();
        setVideoOutputInternal(null);
        maybeNotifySurfaceSizeChanged(0, 0);
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        verifyApplicationThread();
        if (surfaceHolder == null || surfaceHolder != this.e2) {
            return;
        }
        clearVideoSurface();
    }

    @Override // defpackage.yhc
    public void clearVideoSurfaceView(@l1b SurfaceView surfaceView) {
        verifyApplicationThread();
        clearVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // defpackage.yhc
    public void clearVideoTextureView(@l1b TextureView textureView) {
        verifyApplicationThread();
        if (textureView == null || textureView != this.h2) {
            return;
        }
        clearVideoSurface();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public p createMessage(p.b bVar) {
        verifyApplicationThread();
        return createMessageInternal(bVar);
    }

    @Override // defpackage.yhc
    @Deprecated
    public void decreaseDeviceVolume() {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.decreaseVolume(1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public pn getAnalyticsCollector() {
        verifyApplicationThread();
        return this.u1;
    }

    @Override // defpackage.yhc
    public Looper getApplicationLooper() {
        return this.v1;
    }

    @Override // defpackage.yhc
    public dc0 getAudioAttributes() {
        verifyApplicationThread();
        return this.n2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public yj3 getAudioDecoderCounters() {
        verifyApplicationThread();
        return this.m2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public androidx.media3.common.a getAudioFormat() {
        verifyApplicationThread();
        return this.b2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getAudioSessionId() {
        verifyApplicationThread();
        return this.J1.get().intValue();
    }

    @Override // defpackage.yhc
    public yhc.c getAvailableCommands() {
        verifyApplicationThread();
        return this.X1;
    }

    @Override // defpackage.yhc
    public long getBufferedPosition() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        ihc ihcVar = this.C2;
        return ihcVar.k.equals(ihcVar.b) ? x8h.usToMs(this.C2.q) : getDuration();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public v22 getClock() {
        return this.A1;
    }

    @Override // defpackage.yhc
    public long getContentBufferedPosition() {
        verifyApplicationThread();
        if (this.C2.a.isEmpty()) {
            return this.F2;
        }
        ihc ihcVar = this.C2;
        if (ihcVar.k.d != ihcVar.b.d) {
            return ihcVar.a.getWindow(getCurrentMediaItemIndex(), this.c1).getDurationMs();
        }
        long j = ihcVar.q;
        if (this.C2.k.isAd()) {
            ihc ihcVar2 = this.C2;
            gcg.b periodByUid = ihcVar2.a.getPeriodByUid(ihcVar2.k.a, this.q1);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.C2.k.b);
            j = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.d : adGroupTimeUs;
        }
        ihc ihcVar3 = this.C2;
        return x8h.usToMs(periodPositionUsToWindowPositionUs(ihcVar3.a, ihcVar3.k, j));
    }

    @Override // defpackage.yhc
    public long getContentPosition() {
        verifyApplicationThread();
        return getContentPositionInternal(this.C2);
    }

    @Override // defpackage.yhc
    public int getCurrentAdGroupIndex() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.C2.b.b;
        }
        return -1;
    }

    @Override // defpackage.yhc
    public int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.C2.b.c;
        }
        return -1;
    }

    @Override // defpackage.yhc
    public k93 getCurrentCues() {
        verifyApplicationThread();
        return this.q2;
    }

    @Override // defpackage.yhc
    public int getCurrentMediaItemIndex() {
        verifyApplicationThread();
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.C2);
        if (currentWindowIndexInternal == -1) {
            return 0;
        }
        return currentWindowIndexInternal;
    }

    @Override // defpackage.yhc
    public int getCurrentPeriodIndex() {
        verifyApplicationThread();
        if (this.C2.a.isEmpty()) {
            return this.E2;
        }
        ihc ihcVar = this.C2;
        return ihcVar.a.getIndexOfPeriod(ihcVar.b.a);
    }

    @Override // defpackage.yhc
    public long getCurrentPosition() {
        verifyApplicationThread();
        return x8h.usToMs(getCurrentPositionUsInternal(this.C2));
    }

    @Override // defpackage.yhc
    public gcg getCurrentTimeline() {
        verifyApplicationThread();
        return this.C2.a;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public pgg getCurrentTrackGroups() {
        verifyApplicationThread();
        return this.C2.h;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ugg getCurrentTrackSelections() {
        verifyApplicationThread();
        return new ugg(this.C2.i.c);
    }

    @Override // defpackage.yhc
    public ihg getCurrentTracks() {
        verifyApplicationThread();
        return this.C2.i.d;
    }

    @Override // defpackage.yhc
    public n14 getDeviceInfo() {
        verifyApplicationThread();
        return this.z2;
    }

    @Override // defpackage.yhc
    public int getDeviceVolume() {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            return uVar.getVolume();
        }
        return 0;
    }

    @Override // defpackage.yhc
    public long getDuration() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        ihc ihcVar = this.C2;
        q8a.b bVar = ihcVar.b;
        ihcVar.a.getPeriodByUid(bVar.a, this.q1);
        return x8h.usToMs(this.q1.getAdDurationUs(bVar.b, bVar.c));
    }

    @Override // defpackage.yhc
    public long getMaxSeekToPreviousPosition() {
        verifyApplicationThread();
        return this.z1;
    }

    @Override // defpackage.yhc
    public q1a getMediaMetadata() {
        verifyApplicationThread();
        return this.Y1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean getPauseAtEndOfMediaItems() {
        verifyApplicationThread();
        return this.W1;
    }

    @Override // defpackage.yhc
    public boolean getPlayWhenReady() {
        verifyApplicationThread();
        return this.C2.l;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
        return this.n1.getPlaybackLooper();
    }

    @Override // defpackage.yhc
    public khc getPlaybackParameters() {
        verifyApplicationThread();
        return this.C2.o;
    }

    @Override // defpackage.yhc
    public int getPlaybackState() {
        verifyApplicationThread();
        return this.C2.e;
    }

    @Override // defpackage.yhc
    public int getPlaybackSuppressionReason() {
        verifyApplicationThread();
        return this.C2.n;
    }

    @Override // defpackage.yhc
    public q1a getPlaylistMetadata() {
        verifyApplicationThread();
        return this.Z1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ExoPlayer.c getPreloadConfiguration() {
        return this.V1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public q getRenderer(int i) {
        verifyApplicationThread();
        return this.i1[i];
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererCount() {
        verifyApplicationThread();
        return this.i1.length;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererType(int i) {
        verifyApplicationThread();
        return this.i1[i].getTrackType();
    }

    @Override // defpackage.yhc
    public int getRepeatMode() {
        verifyApplicationThread();
        return this.K1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public o9e getScrubbingModeParameters() {
        verifyApplicationThread();
        return this.S1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public q getSecondaryRenderer(int i) {
        verifyApplicationThread();
        return this.j1[i];
    }

    @Override // defpackage.yhc
    public long getSeekBackIncrement() {
        verifyApplicationThread();
        return this.x1;
    }

    @Override // defpackage.yhc
    public long getSeekForwardIncrement() {
        verifyApplicationThread();
        return this.y1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public mbe getSeekParameters() {
        verifyApplicationThread();
        return this.T1;
    }

    @Override // defpackage.yhc
    public boolean getShuffleModeEnabled() {
        verifyApplicationThread();
        return this.L1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public use getShuffleOrder() {
        verifyApplicationThread();
        return this.U1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean getSkipSilenceEnabled() {
        verifyApplicationThread();
        return this.p2;
    }

    @Override // defpackage.yhc
    public w3f getSurfaceSize() {
        verifyApplicationThread();
        return this.k2;
    }

    @Override // defpackage.yhc
    public long getTotalBufferedDuration() {
        verifyApplicationThread();
        return x8h.usToMs(this.C2.r);
    }

    @Override // defpackage.yhc
    public zgg getTrackSelectionParameters() {
        verifyApplicationThread();
        zgg parameters = this.k1.getParameters();
        return this.Q1 ? parameters.buildUpon().setDisabledTrackTypes(this.R1).build() : parameters;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public dhg getTrackSelector() {
        verifyApplicationThread();
        return this.k1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getVideoChangeFrameRateStrategy() {
        verifyApplicationThread();
        return this.j2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public yj3 getVideoDecoderCounters() {
        verifyApplicationThread();
        return this.l2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @l1b
    public androidx.media3.common.a getVideoFormat() {
        verifyApplicationThread();
        return this.a2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getVideoScalingMode() {
        verifyApplicationThread();
        return this.i2;
    }

    @Override // defpackage.yhc
    public ifh getVideoSize() {
        verifyApplicationThread();
        return this.A2;
    }

    @Override // defpackage.yhc
    public float getVolume() {
        verifyApplicationThread();
        return this.o2;
    }

    @Override // defpackage.yhc
    @Deprecated
    public void increaseDeviceVolume() {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.increaseVolume(1);
        }
    }

    @Override // defpackage.yhc
    public boolean isDeviceMuted() {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            return uVar.isMuted();
        }
        return false;
    }

    @Override // defpackage.yhc
    public boolean isLoading() {
        verifyApplicationThread();
        return this.C2.g;
    }

    @Override // defpackage.yhc
    public boolean isPlayingAd() {
        verifyApplicationThread();
        return this.C2.b.isAd();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isReleased() {
        verifyApplicationThread();
        return this.y2;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        verifyApplicationThread();
        return this.Q1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isSleepingForOffload() {
        verifyApplicationThread();
        return this.C2.p;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isTunnelingEnabled() {
        verifyApplicationThread();
        for (njd njdVar : this.C2.i.b) {
            if (njdVar != null && njdVar.b) {
                return true;
            }
        }
        return false;
    }

    public void j0(boolean z) {
        this.t2 = z;
        this.o1.setThrowsWhenUsingWrongThread(z);
        pn pnVar = this.u1;
        if (pnVar instanceof mn3) {
            ((mn3) pnVar).setThrowsWhenUsingWrongThread(z);
        }
    }

    @Override // defpackage.yhc
    public void moveMediaItems(int i, int i2, int i3) {
        verifyApplicationThread();
        r80.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
        int size = this.r1.size();
        int iMin = Math.min(i2, size);
        int iMin2 = Math.min(i3, size - (iMin - i));
        if (i >= size || i == iMin || i == iMin2) {
            return;
        }
        gcg currentTimeline = getCurrentTimeline();
        this.M1++;
        x8h.moveItems(this.r1, i, iMin, iMin2);
        this.U1 = this.U1.cloneAndMove(i, iMin, iMin2);
        gcg gcgVarCreateMaskingTimeline = createMaskingTimeline();
        ihc ihcVar = this.C2;
        ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(ihcVar, gcgVarCreateMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(currentTimeline, gcgVarCreateMaskingTimeline, getCurrentWindowIndexInternal(ihcVar), getContentPositionInternal(this.C2)));
        this.n1.moveMediaSources(i, iMin, iMin2, this.U1);
        updatePlaybackInfo(ihcVarMaskTimelineAndPosition, 0, false, 5, ij1.b, -1, false);
    }

    @Override // defpackage.yhc
    public void prepare() {
        verifyApplicationThread();
        ihc ihcVar = this.C2;
        if (ihcVar.e != 1) {
            return;
        }
        ihc ihcVarCopyWithPlaybackError = ihcVar.copyWithPlaybackError(null);
        ihc ihcVarMaskPlaybackState = maskPlaybackState(ihcVarCopyWithPlaybackError, ihcVarCopyWithPlaybackError.a.isEmpty() ? 4 : 2);
        this.M1++;
        this.n1.prepare();
        updatePlaybackInfo(ihcVarMaskPlaybackState, 1, false, 5, ij1.b, -1, false);
    }

    @Override // defpackage.yhc
    public void release() {
        q49.i(G2, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [" + o1a.c + "] [" + x8h.e + "] [" + o1a.registeredModules() + "]");
        verifyApplicationThread();
        this.D1.setEnabled(false);
        u uVar = this.E1;
        if (uVar != null) {
            uVar.release();
        }
        this.F1.setStayAwake(false);
        this.G1.setStayAwake(false);
        v vVar = this.I1;
        if (vVar != null) {
            vVar.disable();
        }
        if (!this.n1.release()) {
            this.o1.sendEvent(10, new yx8.a() { // from class: y25
                @Override // yx8.a
                public final void invoke(Object obj) {
                    h.lambda$release$6((yhc.g) obj);
                }
            });
        }
        this.o1.release();
        this.l1.removeCallbacksAndMessages(null);
        this.w1.removeEventListener(this.u1);
        ihc ihcVar = this.C2;
        if (ihcVar.p) {
            this.C2 = ihcVar.copyWithEstimatedPosition();
        }
        ihc ihcVarMaskPlaybackState = maskPlaybackState(this.C2, 1);
        this.C2 = ihcVarMaskPlaybackState;
        ihc ihcVarCopyWithLoadingMediaPeriodId = ihcVarMaskPlaybackState.copyWithLoadingMediaPeriodId(ihcVarMaskPlaybackState.b);
        this.C2 = ihcVarCopyWithLoadingMediaPeriodId;
        ihcVarCopyWithLoadingMediaPeriodId.q = ihcVarCopyWithLoadingMediaPeriodId.s;
        this.C2.r = 0L;
        this.u1.release();
        removeSurfaceCallbacks();
        Surface surface = this.d2;
        if (surface != null) {
            surface.release();
            this.d2 = null;
        }
        if (this.x2) {
            ((muc) r80.checkNotNull(this.w2)).remove(this.v2);
            this.x2 = false;
        }
        this.q2 = k93.d;
        this.y2 = true;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAnalyticsListener(zn znVar) {
        verifyApplicationThread();
        this.u1.removeListener((zn) r80.checkNotNull(znVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAudioOffloadListener(ExoPlayer.a aVar) {
        verifyApplicationThread();
        this.p1.remove(aVar);
    }

    @Override // defpackage.yhc
    public void removeListener(yhc.g gVar) {
        verifyApplicationThread();
        this.o1.remove((yhc.g) r80.checkNotNull(gVar));
    }

    @Override // defpackage.yhc
    public void removeMediaItems(int i, int i2) {
        verifyApplicationThread();
        r80.checkArgument(i >= 0 && i2 >= i);
        int size = this.r1.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        ihc ihcVarRemoveMediaItemsInternal = removeMediaItemsInternal(this.C2, i, iMin);
        updatePlaybackInfo(ihcVarRemoveMediaItemsInternal, 0, !ihcVarRemoveMediaItemsInternal.b.a.equals(this.C2.b.a), 4, getCurrentPositionUsInternal(ihcVarRemoveMediaItemsInternal), -1, false);
    }

    @Override // defpackage.yhc
    public void replaceMediaItems(int i, int i2, List<h1a> list) {
        verifyApplicationThread();
        r80.checkArgument(i >= 0 && i2 >= i);
        int size = this.r1.size();
        if (i > size) {
            return;
        }
        int iMin = Math.min(i2, size);
        if (canUpdateMediaSourcesWithMediaItems(i, iMin, list)) {
            updateMediaSourcesWithMediaItems(i, iMin, list);
            return;
        }
        List<q8a> listCreateMediaSources = createMediaSources(list);
        if (this.r1.isEmpty()) {
            setMediaSources(listCreateMediaSources, this.D2 == -1);
        } else {
            ihc ihcVarRemoveMediaItemsInternal = removeMediaItemsInternal(addMediaSourcesInternal(this.C2, iMin, listCreateMediaSources), i, iMin);
            updatePlaybackInfo(ihcVarRemoveMediaItemsInternal, 0, !ihcVarRemoveMediaItemsInternal.b.a.equals(this.C2.b.a), 4, getCurrentPositionUsInternal(ihcVarRemoveMediaItemsInternal), -1, false);
        }
    }

    @Override // defpackage.yhc
    public void setAudioAttributes(final dc0 dc0Var, boolean z) {
        verifyApplicationThread();
        if (this.y2) {
            return;
        }
        if (!Objects.equals(this.n2, dc0Var)) {
            this.n2 = dc0Var;
            sendRendererMessage(1, 3, dc0Var);
            u uVar = this.E1;
            if (uVar != null) {
                uVar.setStreamType(dc0Var.getStreamType());
            }
            this.o1.queueEvent(20, new yx8.a() { // from class: l35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onAudioAttributesChanged(dc0Var);
                }
            });
        }
        this.n1.setAudioAttributes(this.n2, z);
        this.o1.flushEvents();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setAudioSessionId(final int i) {
        verifyApplicationThread();
        if (this.J1.get().intValue() == i) {
            return;
        }
        this.J1.updateStateAsync(new bn6() { // from class: w25
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return h.lambda$setAudioSessionId$10(i, (Integer) obj);
            }
        }, new bn6() { // from class: x25
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return this.a.lambda$setAudioSessionId$11(i, (Integer) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setAuxEffectInfo(zk0 zk0Var) {
        verifyApplicationThread();
        sendRendererMessage(1, 6, zk0Var);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setCameraMotionListener(on1 on1Var) {
        verifyApplicationThread();
        this.s2 = on1Var;
        createMessageInternal(this.C1).setType(8).setPayload(on1Var).send();
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceMuted(boolean z) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.setMuted(z, 1);
        }
    }

    @Override // defpackage.yhc
    @Deprecated
    public void setDeviceVolume(int i) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.setVolume(i, 1);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setForegroundMode(boolean z) {
        verifyApplicationThread();
        if (this.P1 != z) {
            this.P1 = z;
            if (this.n1.setForegroundMode(z)) {
                return;
            }
            stopInternal(p15.createForUnexpected(new k45(2), 1003));
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setHandleAudioBecomingNoisy(boolean z) {
        verifyApplicationThread();
        if (this.y2) {
            return;
        }
        this.D1.setEnabled(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(@l1b ImageOutput imageOutput) {
        verifyApplicationThread();
        sendRendererMessage(4, 15, imageOutput);
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, boolean z) {
        verifyApplicationThread();
        setMediaSources(createMediaSources(list), z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(q8aVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list) {
        verifyApplicationThread();
        setMediaSources(list, true);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPauseAtEndOfMediaItems(boolean z) {
        verifyApplicationThread();
        if (this.W1 == z) {
            return;
        }
        this.W1 = z;
        this.n1.setPauseAtEndOfWindow(z);
    }

    @Override // defpackage.yhc
    public void setPlayWhenReady(boolean z) {
        verifyApplicationThread();
        updatePlayWhenReady(z, 1);
    }

    @Override // defpackage.yhc
    public void setPlaybackParameters(khc khcVar) {
        verifyApplicationThread();
        if (khcVar == null) {
            khcVar = khc.d;
        }
        if (this.C2.o.equals(khcVar)) {
            return;
        }
        ihc ihcVarCopyWithPlaybackParameters = this.C2.copyWithPlaybackParameters(khcVar);
        this.M1++;
        this.n1.setPlaybackParameters(khcVar);
        updatePlaybackInfo(ihcVarCopyWithPlaybackParameters, 0, false, 5, ij1.b, -1, false);
    }

    @Override // defpackage.yhc
    public void setPlaylistMetadata(q1a q1aVar) {
        verifyApplicationThread();
        r80.checkNotNull(q1aVar);
        if (q1aVar.equals(this.Z1)) {
            return;
        }
        this.Z1 = q1aVar;
        this.o1.sendEvent(15, new yx8.a() { // from class: c35
            @Override // yx8.a
            public final void invoke(Object obj) {
                this.a.lambda$setPlaylistMetadata$8((yhc.g) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @smd(23)
    public void setPreferredAudioDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
        verifyApplicationThread();
        sendRendererMessage(1, 12, audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPreloadConfiguration(ExoPlayer.c cVar) {
        verifyApplicationThread();
        if (this.V1.equals(cVar)) {
            return;
        }
        this.V1 = cVar;
        this.n1.setPreloadConfiguration(cVar);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriority(int i) {
        verifyApplicationThread();
        if (this.v2 == i) {
            return;
        }
        if (this.x2) {
            muc mucVar = (muc) r80.checkNotNull(this.w2);
            mucVar.add(i);
            mucVar.remove(this.v2);
        }
        this.v2 = i;
        sendRendererMessage(16, Integer.valueOf(i));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriorityTaskManager(@l1b muc mucVar) {
        verifyApplicationThread();
        if (Objects.equals(this.w2, mucVar)) {
            return;
        }
        if (this.x2) {
            ((muc) r80.checkNotNull(this.w2)).remove(this.v2);
        }
        if (mucVar == null || !isLoading()) {
            this.x2 = false;
        } else {
            mucVar.add(this.v2);
            this.x2 = true;
        }
        this.w2 = mucVar;
    }

    @Override // defpackage.yhc
    public void setRepeatMode(final int i) {
        verifyApplicationThread();
        if (this.K1 != i) {
            this.K1 = i;
            this.n1.setRepeatMode(i);
            this.o1.queueEvent(8, new yx8.a() { // from class: b35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onRepeatModeChanged(i);
                }
            });
            updateAvailableCommands();
            this.o1.flushEvents();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z) {
        zgg zggVarBuild;
        verifyApplicationThread();
        if (z == this.Q1) {
            return;
        }
        this.Q1 = z;
        if (!this.S1.a.isEmpty() && this.k1.isSetParametersSupported()) {
            zgg parameters = this.k1.getParameters();
            if (z) {
                this.R1 = parameters.E;
                zggVarBuild = addDisabledTrackTypes(parameters, this.S1.a);
            } else {
                zggVarBuild = parameters.buildUpon().setDisabledTrackTypes(this.R1).build();
                this.R1 = null;
            }
            if (!zggVarBuild.equals(parameters)) {
                this.k1.setParameters(zggVarBuild);
            }
        }
        this.n1.setScrubbingModeEnabled(z);
        maybeUpdatePlaybackSuppressionReason();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeParameters(o9e o9eVar) {
        verifyApplicationThread();
        if (this.S1.equals(o9eVar)) {
            return;
        }
        o9e o9eVar2 = this.S1;
        this.S1 = o9eVar;
        this.n1.setScrubbingModeParameters(o9eVar);
        if (this.Q1 && this.k1.isSetParametersSupported() && !o9eVar2.a.equals(o9eVar.a)) {
            zgg zggVarAddDisabledTrackTypes = addDisabledTrackTypes(getTrackSelectionParameters(), o9eVar.a);
            if (zggVarAddDisabledTrackTypes.equals(this.k1.getParameters())) {
                return;
            }
            this.k1.setParameters(zggVarAddDisabledTrackTypes);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setSeekParameters(@l1b mbe mbeVar) {
        verifyApplicationThread();
        if (mbeVar == null) {
            mbeVar = mbe.g;
        }
        if (this.T1.equals(mbeVar)) {
            return;
        }
        this.T1 = mbeVar;
        this.n1.setSeekParameters(mbeVar);
    }

    @Override // defpackage.yhc
    public void setShuffleModeEnabled(final boolean z) {
        verifyApplicationThread();
        if (this.L1 != z) {
            this.L1 = z;
            this.n1.setShuffleModeEnabled(z);
            this.o1.queueEvent(9, new yx8.a() { // from class: d35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onShuffleModeEnabledChanged(z);
                }
            });
            updateAvailableCommands();
            this.o1.flushEvents();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setShuffleOrder(use useVar) {
        verifyApplicationThread();
        r80.checkArgument(useVar.getLength() == this.r1.size());
        this.U1 = useVar;
        gcg gcgVarCreateMaskingTimeline = createMaskingTimeline();
        ihc ihcVarMaskTimelineAndPosition = maskTimelineAndPosition(this.C2, gcgVarCreateMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(gcgVarCreateMaskingTimeline, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.M1++;
        this.n1.setShuffleOrder(useVar);
        updatePlaybackInfo(ihcVarMaskTimelineAndPosition, 0, false, 5, ij1.b, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setSkipSilenceEnabled(final boolean z) {
        verifyApplicationThread();
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        sendRendererMessage(1, 9, Boolean.valueOf(z));
        this.o1.sendEvent(23, new yx8.a() { // from class: t25
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((yhc.g) obj).onSkipSilenceEnabledChanged(z);
            }
        });
    }

    @Override // defpackage.yhc
    public void setTrackSelectionParameters(final zgg zggVar) {
        zgg zggVarAddDisabledTrackTypes;
        verifyApplicationThread();
        if (this.k1.isSetParametersSupported()) {
            zgg trackSelectionParameters = getTrackSelectionParameters();
            if (this.Q1) {
                this.R1 = zggVar.E;
                zggVarAddDisabledTrackTypes = addDisabledTrackTypes(zggVar, this.S1.a);
            } else {
                zggVarAddDisabledTrackTypes = zggVar;
            }
            if (!zggVarAddDisabledTrackTypes.equals(this.k1.getParameters())) {
                this.k1.setParameters(zggVarAddDisabledTrackTypes);
            }
            if (trackSelectionParameters.equals(zggVar)) {
                return;
            }
            this.o1.sendEvent(19, new yx8.a() { // from class: m35
                @Override // yx8.a
                public final void invoke(Object obj) {
                    ((yhc.g) obj).onTrackSelectionParametersChanged(zggVar);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoChangeFrameRateStrategy(int i) {
        verifyApplicationThread();
        if (this.j2 == i) {
            return;
        }
        this.j2 = i;
        sendRendererMessage(2, 5, Integer.valueOf(i));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoEffects(List<cp4> list) {
        verifyApplicationThread();
        try {
            Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(peh.b.class);
            sendRendererMessage(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            throw new IllegalStateException("Could not find required lib-effect dependencies.", e2);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoFrameMetadataListener(neh nehVar) {
        verifyApplicationThread();
        this.r2 = nehVar;
        createMessageInternal(this.C1).setType(7).setPayload(nehVar).send();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoScalingMode(int i) {
        verifyApplicationThread();
        this.i2 = i;
        sendRendererMessage(2, 4, Integer.valueOf(i));
    }

    @Override // defpackage.yhc
    public void setVideoSurface(@l1b Surface surface) {
        verifyApplicationThread();
        removeSurfaceCallbacks();
        setVideoOutputInternal(surface);
        int i = surface == null ? 0 : -1;
        maybeNotifySurfaceSizeChanged(i, i);
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceHolder(@l1b SurfaceHolder surfaceHolder) {
        verifyApplicationThread();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        removeSurfaceCallbacks();
        this.g2 = true;
        this.e2 = surfaceHolder;
        surfaceHolder.addCallback(this.B1);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            setVideoOutputInternal(null);
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            setVideoOutputInternal(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // defpackage.yhc
    public void setVideoSurfaceView(@l1b SurfaceView surfaceView) {
        verifyApplicationThread();
        if (surfaceView instanceof jeh) {
            removeSurfaceCallbacks();
            setVideoOutputInternal(surfaceView);
            setNonVideoOutputSurfaceHolderInternal(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            removeSurfaceCallbacks();
            this.f2 = (SphericalGLSurfaceView) surfaceView;
            createMessageInternal(this.C1).setType(10000).setPayload(this.f2).send();
            this.f2.addVideoSurfaceListener(this.B1);
            setVideoOutputInternal(this.f2.getVideoSurface());
            setNonVideoOutputSurfaceHolderInternal(surfaceView.getHolder());
        }
    }

    @Override // defpackage.yhc
    public void setVideoTextureView(@l1b TextureView textureView) {
        verifyApplicationThread();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        removeSurfaceCallbacks();
        this.h2 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            q49.w(G2, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.B1);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            setVideoOutputInternal(null);
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            setSurfaceTextureInternal(surfaceTexture);
            maybeNotifySurfaceSizeChanged(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // defpackage.yhc
    public void setVolume(float f) {
        verifyApplicationThread();
        final float fConstrainValue = x8h.constrainValue(f, 0.0f, 1.0f);
        if (this.o2 == fConstrainValue) {
            return;
        }
        this.o2 = fConstrainValue;
        this.n1.setVolume(fConstrainValue);
        this.o1.sendEvent(22, new yx8.a() { // from class: u25
            @Override // yx8.a
            public final void invoke(Object obj) {
                ((yhc.g) obj).onVolumeChanged(fConstrainValue);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setWakeMode(int i) {
        verifyApplicationThread();
        if (i == 0) {
            this.F1.setEnabled(false);
            this.G1.setEnabled(false);
        } else if (i == 1) {
            this.F1.setEnabled(true);
            this.G1.setEnabled(false);
        } else {
            if (i != 2) {
                return;
            }
            this.F1.setEnabled(true);
            this.G1.setEnabled(true);
        }
    }

    @Override // defpackage.yhc
    public void stop() {
        verifyApplicationThread();
        stopInternal(null);
        this.q2 = new k93(qk7.of(), this.C2.s);
    }

    private void sendRendererMessage(int i, int i2, @l1b Object obj) {
        for (q qVar : this.i1) {
            if (i == -1 || qVar.getTrackType() == i) {
                createMessageInternal(qVar).setType(i2).setPayload(obj).send();
            }
        }
        for (q qVar2 : this.j1) {
            if (qVar2 != null && (i == -1 || qVar2.getTrackType() == i)) {
                createMessageInternal(qVar2).setType(i2).setPayload(obj).send();
            }
        }
    }

    @Override // defpackage.yhc
    @l1b
    public p15 getPlayerError() {
        verifyApplicationThread();
        return this.C2.f;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(int i, q8a q8aVar) {
        verifyApplicationThread();
        addMediaSources(i, Collections.singletonList(q8aVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(int i, List<q8a> list) {
        verifyApplicationThread();
        r80.checkArgument(i >= 0);
        int iMin = Math.min(i, this.r1.size());
        if (this.r1.isEmpty()) {
            setMediaSources(list, this.D2 == -1);
        } else {
            updatePlaybackInfo(addMediaSourcesInternal(this.C2, iMin, list), 0, false, 5, ij1.b, -1, false);
        }
    }

    @Override // defpackage.yhc
    public void setMediaItems(List<h1a> list, int i, long j) {
        verifyApplicationThread();
        setMediaSources(createMediaSources(list), i, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar, long j) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(q8aVar), 0, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list, boolean z) {
        verifyApplicationThread();
        setMediaSourcesInternal(list, -1, ij1.b, z);
    }

    @Override // defpackage.yhc
    public void decreaseDeviceVolume(int i) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.decreaseVolume(i);
        }
    }

    @Override // defpackage.yhc
    public void increaseDeviceVolume(int i) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.increaseVolume(i);
        }
    }

    @Override // defpackage.yhc
    public void setDeviceMuted(boolean z, int i) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.setMuted(z, i);
        }
    }

    @Override // defpackage.yhc
    public void setDeviceVolume(int i, int i2) {
        verifyApplicationThread();
        u uVar = this.E1;
        if (uVar != null) {
            uVar.setVolume(i, i2);
        }
    }

    @Override // defpackage.yhc
    public void clearVideoSurface(@l1b Surface surface) {
        verifyApplicationThread();
        if (surface == null || surface != this.c2) {
            return;
        }
        clearVideoSurface();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<q8a> list, int i, long j) {
        verifyApplicationThread();
        setMediaSourcesInternal(list, i, j, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(q8a q8aVar, boolean z) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(q8aVar), z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(q8a q8aVar) {
        verifyApplicationThread();
        setMediaSource(q8aVar);
        prepare();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(q8a q8aVar, boolean z, boolean z2) {
        verifyApplicationThread();
        setMediaSource(q8aVar, z);
        prepare();
    }
}
