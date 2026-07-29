package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
@f4h
public final class rhc implements veh.b {
    public static final String B = "PlaybackVidGraphWrapper";
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 0;
    public static final Executor G = new Executor() { // from class: phc
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            rhc.lambda$static$0(runnable);
        }
    };
    public int A;
    public final Context a;
    public final veh.a b;
    public final SparseArray<d> c;
    public final boolean d;
    public final hfh e;
    public final hfh.d f;
    public final v22 g;
    public final CopyOnWriteArraySet<e> h;
    public dcg<i> i;
    public androidx.media3.common.a j;
    public feh k;
    public qk7<cp4> l;
    public h27 m;
    public veh n;
    public neh o;
    public boolean p;
    public boolean q;
    public long r;
    public int s;

    @l1b
    public Pair<Surface, w3f> t;
    public int u;
    public int v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public class a implements hfh.d {
        public a() {
        }

        @Override // hfh.d
        public void render(long j) {
            ((veh) r80.checkStateNotNull(rhc.this.n)).renderOutputFrame(j);
        }

        @Override // hfh.d
        public void skip() {
            ((veh) r80.checkStateNotNull(rhc.this.n)).renderOutputFrame(-2L);
        }
    }

    public static final class b {
        public final Context a;
        public final qeh b;
        public veh.a c;
        public boolean d;
        public v22 e = v22.a;
        public boolean f;
        public boolean g;

        public b(Context context, qeh qehVar) {
            this.a = context.getApplicationContext();
            this.b = qehVar;
        }

        public rhc build() {
            r80.checkState(!this.f);
            if (this.c == null) {
                this.c = new g(this.g);
            }
            rhc rhcVar = new rhc(this, null);
            this.f = true;
            return rhcVar;
        }

        @vn1
        public b setClock(v22 v22Var) {
            this.e = v22Var;
            return this;
        }

        @vn1
        public b setEnablePlaylistMode(boolean z) {
            this.d = z;
            return this;
        }

        @vn1
        public b setEnableReplayableCache(boolean z) {
            this.g = z;
            return this;
        }

        @vn1
        public b setVideoGraphFactory(veh.a aVar) {
            this.c = aVar;
            return this;
        }
    }

    public final class c implements hfh.c {
        private c() {
        }

        @Override // hfh.c
        public void onError(hfh.e eVar) {
            Iterator it = rhc.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onError(oeh.from(eVar));
            }
        }

        @Override // hfh.c
        public void onFirstFrameRendered() {
            Iterator it = rhc.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onFirstFrameRendered();
            }
        }

        @Override // hfh.c
        public void onFrameDropped() {
            Iterator it = rhc.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onFrameDropped();
            }
        }

        @Override // hfh.c
        public void onVideoSizeChanged(ifh ifhVar) {
            Iterator it = rhc.this.h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).onVideoSizeChanged(ifhVar);
            }
        }

        public /* synthetic */ c(rhc rhcVar, a aVar) {
            this();
        }
    }

    public final class d implements hfh, e {
        public final int f;
        public final int g;

        @l1b
        public androidx.media3.common.a i;
        public int j;
        public long k;
        public boolean o;
        public boolean p;
        public qk7<cp4> h = qk7.of();
        public long l = ij1.b;
        public hfh.c m = hfh.c.a;
        public Executor n = rhc.G;

        public d(Context context, int i) {
            this.g = i;
            this.f = x8h.getMaxPendingFramesCountForMediaCodecDecoders(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$1(hfh.c cVar, oeh oehVar) {
            cVar.onError(new hfh.e(oehVar, (androidx.media3.common.a) r80.checkStateNotNull(this.i)));
        }

        private void registerInputStream(androidx.media3.common.a aVar) {
            ((veh) r80.checkNotNull(rhc.this.n)).registerInputStream(this.g, this.j == 1 ? 1 : 2, aVar.buildUpon().setColorInfo(rhc.this.getAdjustedInputColorInfo(aVar.E)).build(), this.h, 0L);
        }

        @Override // defpackage.hfh
        public void allowReleaseFirstFrameBeforeStarted() {
            if (rhc.this.i.size() == 0) {
                rhc.this.allowReleaseFirstFrameBeforeStarted();
                return;
            }
            dcg dcgVar = new dcg();
            boolean z = true;
            while (rhc.this.i.size() > 0) {
                i iVar = (i) r80.checkNotNull((i) rhc.this.i.pollFirst());
                if (z) {
                    int i = iVar.b;
                    if (i == 0 || i == 1) {
                        iVar = new i(iVar.a, 0, iVar.c);
                    } else {
                        rhc.this.allowReleaseFirstFrameBeforeStarted();
                    }
                    z = false;
                }
                dcgVar.add(iVar.c, iVar);
            }
            rhc.this.i = dcgVar;
        }

        @Override // defpackage.hfh
        public void clearOutputSurfaceInfo() {
            rhc.this.clearOutputSurfaceInfo();
        }

        @Override // defpackage.hfh
        public void flush(boolean z) {
            if (isInitialized()) {
                ((veh) r80.checkNotNull(rhc.this.n)).flush();
            }
            this.l = ij1.b;
            rhc.this.flush(z);
            this.o = false;
        }

        @Override // defpackage.hfh
        public Surface getInputSurface() {
            r80.checkState(isInitialized());
            return ((veh) r80.checkNotNull(rhc.this.n)).getInputSurface(this.g);
        }

        @Override // defpackage.hfh
        public boolean handleInputBitmap(Bitmap bitmap, vcg vcgVar) {
            r80.checkState(isInitialized());
            if (!rhc.this.shouldRenderToInputVideoSink()) {
                return false;
            }
            h hVar = new h(vcgVar, this.k);
            if (!((veh) r80.checkNotNull(rhc.this.n)).queueInputBitmap(this.g, bitmap, hVar)) {
                return false;
            }
            long lastTimestampUs = hVar.getLastTimestampUs();
            r80.checkState(lastTimestampUs != ij1.b);
            this.l = lastTimestampUs;
            return true;
        }

        @Override // defpackage.hfh
        public boolean handleInputFrame(long j, hfh.d dVar) {
            r80.checkState(isInitialized());
            if (!rhc.this.shouldRenderToInputVideoSink() || ((veh) r80.checkNotNull(rhc.this.n)).getPendingInputFrameCount(this.g) >= this.f || !((veh) r80.checkNotNull(rhc.this.n)).registerInputFrame(this.g)) {
                return false;
            }
            long j2 = j + this.k;
            this.l = j2;
            dVar.render(j2 * 1000);
            return true;
        }

        @Override // defpackage.hfh
        public boolean initialize(androidx.media3.common.a aVar) throws hfh.e {
            r80.checkState(!isInitialized());
            boolean zRegisterInput = rhc.this.registerInput(aVar, this.g);
            this.p = zRegisterInput;
            return zRegisterInput;
        }

        @Override // defpackage.hfh
        public boolean isEnded() {
            return isInitialized() && rhc.this.isEnded();
        }

        @Override // defpackage.hfh
        public boolean isInitialized() {
            return this.p;
        }

        @Override // defpackage.hfh
        public boolean isReady(boolean z) {
            return rhc.this.isReady(z && isInitialized());
        }

        @Override // defpackage.hfh
        public void join(boolean z) {
            if (rhc.this.d) {
                rhc.this.joinPlayback(z);
            }
        }

        @Override // rhc.e
        public void onError(final oeh oehVar) {
            final hfh.c cVar = this.m;
            this.n.execute(new Runnable() { // from class: shc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onError$1(cVar, oehVar);
                }
            });
        }

        @Override // rhc.e
        public void onFirstFrameRendered() {
            final hfh.c cVar = this.m;
            Executor executor = this.n;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: uhc
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onFirstFrameRendered();
                }
            });
        }

        @Override // rhc.e
        public void onFrameAvailableForRendering() {
            final hfh.c cVar = this.m;
            Executor executor = this.n;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: whc
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onFrameAvailableForRendering();
                }
            });
        }

        @Override // rhc.e
        public void onFrameDropped() {
            final hfh.c cVar = this.m;
            Executor executor = this.n;
            Objects.requireNonNull(cVar);
            executor.execute(new Runnable() { // from class: thc
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onFrameDropped();
                }
            });
        }

        @Override // defpackage.hfh
        public void onInputStreamChanged(int i, androidx.media3.common.a aVar, long j, int i2, List<cp4> list) {
            r80.checkState(isInitialized());
            this.h = qk7.copyOf((Collection) list);
            this.j = i;
            this.i = aVar;
            rhc.this.x = ij1.b;
            rhc.this.y = false;
            registerInputStream(aVar);
            boolean z = this.l == ij1.b;
            if (rhc.this.d || (this.g == 0 && z)) {
                long j2 = z ? -4611686018427387904L : this.l + 1;
                rhc.this.i.add(j2, new i(j + this.k, i2, j2));
            }
        }

        @Override // rhc.e
        public void onVideoSizeChanged(final ifh ifhVar) {
            final hfh.c cVar = this.m;
            this.n.execute(new Runnable() { // from class: vhc
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.onVideoSizeChanged(ifhVar);
                }
            });
        }

        @Override // defpackage.hfh
        public void redraw() {
            if (isInitialized()) {
                boolean z = this.o;
                long j = rhc.this.w;
                rhc.this.flush(false);
                ((veh) r80.checkNotNull(rhc.this.n)).redraw();
                rhc.this.w = j;
                if (z) {
                    signalEndOfCurrentInputStream();
                }
            }
        }

        @Override // defpackage.hfh
        public void release() {
            rhc.this.release();
        }

        @Override // defpackage.hfh
        public void render(long j, long j2) throws hfh.e {
            rhc.this.render(j + this.k, j2);
        }

        @Override // defpackage.hfh
        public void setBufferTimestampAdjustmentUs(long j) {
            this.k = j;
        }

        @Override // defpackage.hfh
        public void setChangeFrameRateStrategy(int i) {
            if (this.g == 0) {
                rhc.this.setChangeFrameRateStrategy(i);
            }
        }

        @Override // defpackage.hfh
        public void setListener(hfh.c cVar, Executor executor) {
            this.m = cVar;
            this.n = executor;
        }

        @Override // defpackage.hfh
        public void setOutputSurfaceInfo(Surface surface, w3f w3fVar) {
            rhc.this.setOutputSurfaceInfo(surface, w3fVar);
        }

        @Override // defpackage.hfh
        public void setPlaybackSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
            if (this.g == 0) {
                rhc.this.setPlaybackSpeed(f);
            }
        }

        @Override // defpackage.hfh
        public void setVideoEffects(List<cp4> list) {
            if (this.h.equals(list)) {
                return;
            }
            this.h = qk7.copyOf((Collection) list);
            androidx.media3.common.a aVar = this.i;
            if (aVar != null) {
                registerInputStream(aVar);
            }
        }

        @Override // defpackage.hfh
        public void setVideoFrameMetadataListener(neh nehVar) {
            if (this.g == 0) {
                rhc.this.setVideoFrameMetadataListener(nehVar);
            }
        }

        @Override // defpackage.hfh
        public void signalEndOfCurrentInputStream() {
            rhc.this.x = this.l;
            if (rhc.this.w >= rhc.this.x) {
                rhc.this.signalEndOfVideoGraphOutputStream();
            }
        }

        @Override // defpackage.hfh
        public void signalEndOfInput() {
            if (!this.o && isInitialized()) {
                ((veh) r80.checkNotNull(rhc.this.n)).signalEndOfInput(this.g);
                this.o = true;
            }
        }

        @Override // defpackage.hfh
        public void startRendering() {
            if (rhc.this.d) {
                rhc.this.startRendering();
            }
        }

        @Override // defpackage.hfh
        public void stopRendering() {
            if (rhc.this.d) {
                rhc.this.stopRendering();
            }
        }
    }

    public interface e {
        default void onError(oeh oehVar) {
        }

        default void onFirstFrameRendered() {
        }

        default void onFrameAvailableForRendering() {
        }

        default void onFrameDropped() {
        }

        default void onVideoSizeChanged(ifh ifhVar) {
        }
    }

    public static final class f implements peh.b {
        public static final qqf<Class<?>> b = uqf.memoize(new qqf() { // from class: xhc
            @Override // defpackage.qqf
            public final Object get() {
                return rhc.f.lambda$static$0();
            }
        });
        public final boolean a;

        public f(boolean z) {
            this.a = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Class lambda$static$0() {
            try {
                return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }

        @Override // peh.b
        public peh create(Context context, fj3 fj3Var, l92 l92Var, boolean z, Executor executor, peh.d dVar) throws oeh {
            try {
                Class<?> cls = b.get();
                Object objNewInstance = cls.getConstructor(null).newInstance(null);
                cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(objNewInstance, Boolean.valueOf(this.a));
                return ((peh.b) r80.checkNotNull(cls.getMethod(ruc.g, null).invoke(objNewInstance, null))).create(context, fj3Var, l92Var, z, executor, dVar);
            } catch (Exception e) {
                throw new oeh(e);
            }
        }
    }

    public static final class g implements veh.a {
        public final peh.b a;

        public g(boolean z) {
            this.a = new f(z);
        }

        @Override // veh.a
        public veh create(Context context, l92 l92Var, fj3 fj3Var, veh.b bVar, Executor executor, long j, boolean z) {
            try {
                try {
                    return ((veh.a) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(peh.b.class).newInstance(this.a)).create(context, l92Var, fj3Var, bVar, executor, j, z);
                } catch (Exception e) {
                    e = e;
                    throw new IllegalStateException(e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        @Override // veh.a
        public boolean supportsMultipleInputs() {
            return false;
        }
    }

    public static final class h implements vcg {
        public final vcg a;
        public final long b;

        public h(vcg vcgVar, long j) {
            this.a = vcgVar;
            this.b = j;
        }

        @Override // defpackage.vcg
        public vcg copyOf() {
            return new h(this.a.copyOf(), this.b);
        }

        @Override // defpackage.vcg
        public long getLastTimestampUs() {
            long lastTimestampUs = this.a.getLastTimestampUs();
            return lastTimestampUs == ij1.b ? ij1.b : this.b + lastTimestampUs;
        }

        @Override // defpackage.vcg
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // defpackage.vcg
        public long next() {
            return this.a.next() + this.b;
        }
    }

    public static final class i {
        public final long a;
        public final int b;
        public final long c;

        public i(long j, int i, long j2) {
            this.a = j;
            this.b = i;
            this.c = j2;
        }
    }

    public /* synthetic */ rhc(b bVar, a aVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void allowReleaseFirstFrameBeforeStarted() {
        this.e.allowReleaseFirstFrameBeforeStarted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flush(boolean z) {
        if (isInitialized()) {
            this.u++;
            this.e.flush(z);
            while (this.i.size() > 1) {
                this.i.pollFirst();
            }
            if (this.i.size() == 1) {
                i iVar = (i) r80.checkNotNull(this.i.pollFirst());
                this.r = iVar.a;
                this.s = iVar.b;
                onOutputStreamChanged();
            }
            this.w = ij1.b;
            this.x = ij1.b;
            this.y = false;
            ((h27) r80.checkStateNotNull(this.m)).post(new Runnable() { // from class: ohc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$flush$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l92 getAdjustedInputColorInfo(@l1b l92 l92Var) {
        return (l92Var == null || !l92Var.isDataSpaceValid() || this.q) ? l92.h : l92Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEnded() {
        return this.u == 0 && this.y && this.e.isEnded();
    }

    private boolean isInitialized() {
        return this.v == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReady(boolean z) {
        return this.e.isReady(z && this.u == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void joinPlayback(boolean z) {
        this.e.join(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flush$1() {
        this.u--;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Runnable runnable) {
    }

    private void maybeSetOutputSurfaceInfo(@l1b Surface surface, int i2, int i3) {
        veh vehVar = this.n;
        if (vehVar == null) {
            return;
        }
        if (surface != null) {
            vehVar.setOutputSurfaceInfo(new rrf(surface, i2, i3));
            this.e.setOutputSurfaceInfo(surface, new w3f(i2, i3));
        } else {
            vehVar.setOutputSurfaceInfo(null);
            this.e.clearOutputSurfaceInfo();
        }
    }

    private void onOutputStreamChanged() {
        this.e.onInputStreamChanged(1, this.j, this.r, this.s, qk7.of());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean registerInput(androidx.media3.common.a aVar, int i2) throws hfh.e {
        if (i2 == 0) {
            r80.checkState(this.v == 0);
            l92 adjustedInputColorInfo = getAdjustedInputColorInfo(aVar.E);
            try {
                if (this.p) {
                    adjustedInputColorInfo = l92.h;
                } else if (adjustedInputColorInfo.c == 7 && Build.VERSION.SDK_INT < 34 && mu6.isBt2020PqExtensionSupported()) {
                    adjustedInputColorInfo = adjustedInputColorInfo.buildUpon().setColorTransfer(6).build();
                } else if (!mu6.isColorTransferSupported(adjustedInputColorInfo.c) && Build.VERSION.SDK_INT >= 29) {
                    q49.w(B, x8h.formatInvariant("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(adjustedInputColorInfo.c)));
                    adjustedInputColorInfo = l92.h;
                }
                l92 l92Var = adjustedInputColorInfo;
                a aVar2 = null;
                final h27 h27VarCreateHandler = this.g.createHandler((Looper) r80.checkStateNotNull(Looper.myLooper()), null);
                this.m = h27VarCreateHandler;
                try {
                    veh.a aVar3 = this.b;
                    Context context = this.a;
                    fj3 fj3Var = fj3.a;
                    Objects.requireNonNull(h27VarCreateHandler);
                    veh vehVarCreate = aVar3.create(context, l92Var, fj3Var, this, new Executor() { // from class: qhc
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            h27VarCreateHandler.post(runnable);
                        }
                    }, 0L, false);
                    this.n = vehVarCreate;
                    vehVarCreate.setCompositionEffects(this.l);
                    this.n.setCompositorSettings(this.k);
                    this.n.initialize();
                    Pair<Surface, w3f> pair = this.t;
                    if (pair != null) {
                        Surface surface = (Surface) pair.first;
                        w3f w3fVar = (w3f) pair.second;
                        maybeSetOutputSurfaceInfo(surface, w3fVar.getWidth(), w3fVar.getHeight());
                    }
                    this.e.initialize(aVar);
                    hfh hfhVar = this.e;
                    c cVar = new c(this, aVar2);
                    final h27 h27Var = this.m;
                    Objects.requireNonNull(h27Var);
                    hfhVar.setListener(cVar, new Executor() { // from class: qhc
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            h27Var.post(runnable);
                        }
                    });
                    this.v = 1;
                } catch (oeh e2) {
                    throw new hfh.e(e2, aVar);
                }
            } catch (mu6.a e3) {
                throw new hfh.e(e3, aVar);
            }
        } else if (!isInitialized()) {
            return false;
        }
        try {
            ((veh) r80.checkNotNull(this.n)).registerInput(i2);
            this.A++;
            return true;
        } catch (oeh e4) {
            throw new hfh.e(e4, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void render(long j, long j2) throws hfh.e {
        this.e.render(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeFrameRateStrategy(int i2) {
        this.e.setChangeFrameRateStrategy(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f2) {
        this.e.setPlaybackSpeed(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoFrameMetadataListener(neh nehVar) {
        this.o = nehVar;
        this.e.setVideoFrameMetadataListener(nehVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldRenderToInputVideoSink() {
        int i2 = this.z;
        return i2 != -1 && i2 == this.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void signalEndOfVideoGraphOutputStream() {
        this.e.signalEndOfCurrentInputStream();
        this.y = true;
    }

    public void addListener(e eVar) {
        this.h.add(eVar);
    }

    public void clearOutputSurfaceInfo() {
        w3f w3fVar = w3f.c;
        maybeSetOutputSurfaceInfo(null, w3fVar.getWidth(), w3fVar.getHeight());
        this.t = null;
    }

    public hfh getSink(int i2) {
        if (x8h.contains(this.c, i2)) {
            return this.c.get(i2);
        }
        d dVar = new d(this.a, i2);
        if (i2 == 0) {
            addListener(dVar);
        }
        this.c.put(i2, dVar);
        return dVar;
    }

    @Override // veh.b
    public void onEnded(long j) {
    }

    @Override // veh.b
    public void onError(oeh oehVar) {
        Iterator<e> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onError(oehVar);
        }
    }

    @Override // veh.b
    public void onOutputFrameAvailableForRendering(long j, boolean z) {
        if (this.u > 0) {
            return;
        }
        Iterator<e> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onFrameAvailableForRendering();
        }
        if (z) {
            neh nehVar = this.o;
            if (nehVar != null) {
                nehVar.onVideoFrameAboutToBeRendered(j, ij1.b, this.j, null);
                return;
            }
            return;
        }
        this.w = j;
        i iVarPollFloor = this.i.pollFloor(j);
        if (iVarPollFloor != null) {
            this.r = iVarPollFloor.a;
            this.s = iVarPollFloor.b;
            onOutputStreamChanged();
        }
        this.e.handleInputFrame(j, this.f);
        long j2 = this.x;
        if (j2 == ij1.b || j < j2) {
            return;
        }
        signalEndOfVideoGraphOutputStream();
    }

    @Override // veh.b
    public void onOutputFrameRateChanged(float f2) {
        this.j = this.j.buildUpon().setFrameRate(f2).build();
        onOutputStreamChanged();
    }

    @Override // veh.b
    public void onOutputSizeChanged(int i2, int i3) {
        this.j = this.j.buildUpon().setWidth(i2).setHeight(i3).build();
        onOutputStreamChanged();
    }

    public void release() {
        if (this.v == 2) {
            return;
        }
        h27 h27Var = this.m;
        if (h27Var != null) {
            h27Var.removeCallbacksAndMessages(null);
        }
        veh vehVar = this.n;
        if (vehVar != null) {
            vehVar.release();
        }
        this.t = null;
        this.v = 2;
    }

    public void removeListener(e eVar) {
        this.h.remove(eVar);
    }

    public void setCompositionEffects(List<cp4> list) {
        this.l = qk7.copyOf((Collection) list);
        veh vehVar = this.n;
        if (vehVar != null) {
            vehVar.setCompositionEffects(list);
        }
    }

    public void setCompositorSettings(feh fehVar) {
        this.k = fehVar;
        veh vehVar = this.n;
        if (vehVar != null) {
            vehVar.setCompositorSettings(fehVar);
        }
    }

    public void setIsInputSdrToneMapped(boolean z) {
        this.q = z;
    }

    public void setOutputSurfaceInfo(Surface surface, w3f w3fVar) {
        Pair<Surface, w3f> pair = this.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((w3f) this.t.second).equals(w3fVar)) {
            return;
        }
        this.t = Pair.create(surface, w3fVar);
        maybeSetOutputSurfaceInfo(surface, w3fVar.getWidth(), w3fVar.getHeight());
    }

    public void setRequestOpenGlToneMapping(boolean z) {
        this.p = z;
    }

    public void setTotalVideoInputCount(int i2) {
        this.z = i2;
    }

    public void startRendering() {
        this.e.startRendering();
    }

    public void stopRendering() {
        this.e.stopRendering();
    }

    private rhc(b bVar) {
        this.a = bVar.a;
        this.i = new dcg<>();
        this.b = (veh.a) r80.checkStateNotNull(bVar.c);
        this.c = new SparseArray<>();
        this.l = qk7.of();
        this.k = feh.a;
        this.d = bVar.d;
        v22 v22Var = bVar.e;
        this.g = v22Var;
        this.e = new tv3(bVar.b, v22Var);
        this.f = new a();
        this.h = new CopyOnWriteArraySet<>();
        this.j = new androidx.media3.common.a.b().build();
        this.r = ij1.b;
        this.w = ij1.b;
        this.x = ij1.b;
        this.z = -1;
        this.v = 0;
    }
}
