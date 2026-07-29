package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.j;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yr3 extends jr0<Integer, c> {
    public final mjd j;
    public final dhg k;
    public final jhc l;
    public final jsc.b m;
    public final Handler n;
    public final boolean o;
    public boolean p;

    public static final class b extends jr0.a<Integer, c> {
        public final Context d;
        public jhc e;
        public dhg.a f;
        public qqf<xn0> g;
        public qqf<pjd> h;
        public qqf<j> i;
        public boolean j;
        public boolean k;

        public b(final Context context, iyf<Integer, c> iyfVar) {
            super(new d(), iyfVar, uqf.memoize(new qqf() { // from class: cs3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$new$0(context);
                }
            }));
            this.d = context;
            this.e = new jhc();
            this.f = new dhg.a() { // from class: ds3
                @Override // dhg.a
                public final dhg createTrackSelector(Context context2) {
                    return new xu3(context2);
                }
            };
            this.g = new qqf() { // from class: es3
                @Override // defpackage.qqf
                public final Object get() {
                    return jo3.getSingletonInstance(context);
                }
            };
            this.h = uqf.memoize(new qqf() { // from class: fs3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$new$2(context);
                }
            });
            this.i = uqf.memoize(new h25());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$new$0(Context context) {
            return new br3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$new$2(Context context) {
            return new ts3(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ xn0 lambda$setBandwidthMeter$6(xn0 xn0Var) {
            return xn0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j lambda$setLoadControl$5(j jVar) {
            return jVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q8a.a lambda$setMediaSourceFactory$3(q8a.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ pjd lambda$setRenderersFactory$4(pjd pjdVar) {
            return pjdVar;
        }

        public ExoPlayer buildExoPlayer() {
            return buildExoPlayer(new ExoPlayer.b(this.d));
        }

        @vn1
        public b setBandwidthMeter(final xn0 xn0Var) {
            r80.checkState((this.j || this.k) ? false : true);
            this.g = new qqf() { // from class: bs3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$setBandwidthMeter$6(xn0Var);
                }
            };
            return this;
        }

        @vn1
        public b setLoadControl(final j jVar) {
            r80.checkState((this.j || this.k) ? false : true);
            this.i = new qqf() { // from class: zr3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$setLoadControl$5(jVar);
                }
            };
            return this;
        }

        @vn1
        public b setMediaSourceFactory(final q8a.a aVar) {
            r80.checkState((this.j || this.k) ? false : true);
            this.c = new qqf() { // from class: gs3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$setMediaSourceFactory$3(aVar);
                }
            };
            return this;
        }

        @vn1
        public b setPreloadLooper(Looper looper) {
            r80.checkState((this.j || this.k || looper == Looper.getMainLooper()) ? false : true);
            this.e = new jhc(looper);
            return this;
        }

        @vn1
        public b setRenderersFactory(final pjd pjdVar) {
            r80.checkState((this.j || this.k) ? false : true);
            this.h = new qqf() { // from class: as3
                @Override // defpackage.qqf
                public final Object get() {
                    return yr3.b.lambda$setRenderersFactory$4(pjdVar);
                }
            };
            return this;
        }

        @vn1
        public b setTrackSelectorFactory(dhg.a aVar) {
            r80.checkState((this.j || this.k) ? false : true);
            this.f = aVar;
            return this;
        }

        @Override // jr0.a
        public jr0<Integer, c> build() {
            r80.checkState(!this.j);
            this.j = true;
            return new yr3(this);
        }

        public ExoPlayer buildExoPlayer(ExoPlayer.b bVar) {
            this.k = true;
            return bVar.setMediaSourceFactory(this.c.get()).setBandwidthMeter(this.g.get()).setRenderersFactory(this.h.get()).setLoadControl(this.i.get()).setPlaybackLooperProvider(this.e).setTrackSelector(this.f.createTrackSelector(this.d)).build();
        }
    }

    public static final class c {
        public static final int d = 0;
        public static final int e = 1;
        public static final int f = 2;
        public static final c g = new c(0, ij1.b, 0);
        public static final c h = new c(1, ij1.b, 0);
        public final int a;
        public final long b;
        public final long c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private c(int i, long j, long j2) {
            boolean z = true;
            r80.checkArgument(j == ij1.b || j >= 0);
            if (j2 != ij1.b && j2 < 0) {
                z = false;
            }
            r80.checkArgument(z);
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static c specifiedRangeLoaded(long j) {
            return new c(2, ij1.b, j);
        }

        public static c specifiedRangeLoaded(long j, long j2) {
            return new c(2, j, j2);
        }
    }

    public static final class d implements Comparator<Integer> {
        public int a = -1;

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return Integer.compare(Math.abs(num.intValue() - this.a), Math.abs(num2.intValue() - this.a));
        }
    }

    public final class e implements jsc.d {
        private e() {
        }

        private boolean continueOrCompletePreloading(jsc jscVar, rqc<c> rqcVar, boolean z) {
            c cVarH = yr3.this.h(jscVar);
            if (cVarH == null) {
                yr3.this.k(jscVar);
                return false;
            }
            if (rqcVar.apply((c) r80.checkNotNull(cVarH))) {
                return true;
            }
            if (z) {
                yr3.this.g(jscVar);
            }
            yr3.this.i(jscVar);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onContinueLoadingRequested$2(long j, c cVar) {
            if (cVar.a == 2) {
                long j2 = cVar.c;
                if (j2 != ij1.b && j2 > x8h.usToMs(j)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onSourcePrepared$0(c cVar) {
            return cVar.a > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onTracksSelected$1(c cVar) {
            return cVar.a > 1;
        }

        @Override // jsc.d
        public boolean onContinueLoadingRequested(jsc jscVar, final long j) {
            return continueOrCompletePreloading(jscVar, new rqc() { // from class: js3
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return yr3.e.lambda$onContinueLoadingRequested$2(j, (yr3.c) obj);
                }
            }, false);
        }

        @Override // jsc.d
        public void onLoadedToTheEndOfSource(jsc jscVar) {
            yr3.this.i(jscVar);
        }

        @Override // jsc.d
        public void onPreloadError(bsc bscVar, jsc jscVar) {
            yr3.this.j(bscVar, jscVar);
        }

        @Override // jsc.d
        public boolean onSourcePrepared(jsc jscVar) {
            return continueOrCompletePreloading(jscVar, new rqc() { // from class: is3
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return yr3.e.lambda$onSourcePrepared$0((yr3.c) obj);
                }
            }, true);
        }

        @Override // jsc.d
        public boolean onTracksSelected(jsc jscVar) {
            return continueOrCompletePreloading(jscVar, new rqc() { // from class: hs3
                @Override // defpackage.rqc
                public final boolean apply(Object obj) {
                    return yr3.e.lambda$onTracksSelected$1((yr3.c) obj);
                }
            }, false);
        }

        @Override // jsc.d
        public void onUsedByPlayer(jsc jscVar) {
            yr3.this.k(jscVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseInternal$1() {
        this.j.release();
        if (!this.o) {
            this.k.release();
        }
        this.l.releaseLooper();
    }

    @Override // defpackage.jr0
    public q8a createMediaSourceForPreloading(q8a q8aVar) {
        return this.m.createMediaSource(q8aVar);
    }

    @Override // defpackage.jr0
    public void g(q8a q8aVar) {
        if (this.p) {
            return;
        }
        r80.checkArgument(q8aVar instanceof jsc);
        ((jsc) q8aVar).clear();
    }

    @Override // defpackage.jr0
    public void m() {
        this.p = true;
        this.n.post(new Runnable() { // from class: wr3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releaseInternal$1();
            }
        });
    }

    @Override // defpackage.jr0
    public void n(q8a q8aVar) {
        if (this.p) {
            return;
        }
        r80.checkArgument(q8aVar instanceof jsc);
        ((jsc) q8aVar).releasePreloadMediaSource();
    }

    @Override // defpackage.jr0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(q8a q8aVar, @l1b c cVar) {
        if (this.p) {
            return;
        }
        r80.checkArgument(q8aVar instanceof jsc);
        jsc jscVar = (jsc) q8aVar;
        if (cVar != null) {
            jscVar.preload(x8h.msToUs(cVar.b));
        } else {
            jscVar.clear();
            k(jscVar);
        }
    }

    public void setCurrentPlayingIndex(int i) {
        ((d) this.b).a = i;
    }

    private yr3(b bVar) {
        super(new d(), bVar.b, bVar.c.get());
        qs3 qs3VarCreateRendererCapabilitiesList = new qs3.b((pjd) bVar.h.get()).createRendererCapabilitiesList();
        this.j = qs3VarCreateRendererCapabilitiesList;
        jhc jhcVar = bVar.e;
        this.l = jhcVar;
        dhg dhgVarCreateTrackSelector = bVar.f.createTrackSelector(bVar.d);
        this.k = dhgVarCreateTrackSelector;
        xn0 xn0Var = (xn0) bVar.g.get();
        dhgVarCreateTrackSelector.init(new dhg.b() { // from class: xr3
            @Override // dhg.b
            public final void onTrackSelectionsInvalidated() {
                yr3.lambda$new$0();
            }
        }, xn0Var);
        Looper looperObtainLooper = jhcVar.obtainLooper();
        this.m = new jsc.b(bVar.c.get(), new e(), dhgVarCreateTrackSelector, xn0Var, qs3VarCreateRendererCapabilitiesList.getRendererCapabilities(), ((j) bVar.i.get()).getAllocator(), looperObtainLooper);
        this.n = x8h.createHandler(looperObtainLooper, null);
        this.o = false;
    }

    @Deprecated
    public yr3(iyf<Integer, c> iyfVar, q8a.a aVar, dhg dhgVar, xn0 xn0Var, mjd.a aVar2, gn gnVar, Looper looper) {
        super(new d(), iyfVar, aVar);
        mjd mjdVarCreateRendererCapabilitiesList = aVar2.createRendererCapabilitiesList();
        this.j = mjdVarCreateRendererCapabilitiesList;
        jhc jhcVar = new jhc(looper);
        this.l = jhcVar;
        this.k = dhgVar;
        Looper looperObtainLooper = jhcVar.obtainLooper();
        this.m = new jsc.b(aVar, new e(), dhgVar, xn0Var, mjdVarCreateRendererCapabilitiesList.getRendererCapabilities(), gnVar, looperObtainLooper);
        this.n = x8h.createHandler(looperObtainLooper, null);
        this.o = true;
    }
}
