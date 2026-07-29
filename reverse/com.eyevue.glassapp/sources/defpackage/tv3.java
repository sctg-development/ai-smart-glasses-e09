package defpackage;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.a;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class tv3 implements hfh {
    public final qeh f;
    public final ueh g;
    public final Queue<hfh.d> h;

    @l1b
    public Surface i;
    public androidx.media3.common.a j;
    public long k;
    public hfh.c l;
    public Executor m;
    public neh n;

    public final class b implements ueh.a {
        public androidx.media3.common.a a;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$dropFrame$2() {
            tv3.this.l.onFrameDropped();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVideoSizeChanged$0(ifh ifhVar) {
            tv3.this.l.onVideoSizeChanged(ifhVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$renderFrame$1() {
            tv3.this.l.onFirstFrameRendered();
        }

        @Override // ueh.a
        public void dropFrame() {
            tv3.this.m.execute(new Runnable() { // from class: vv3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$dropFrame$2();
                }
            });
            ((hfh.d) tv3.this.h.remove()).skip();
        }

        @Override // ueh.a
        public void onVideoSizeChanged(final ifh ifhVar) {
            this.a = new androidx.media3.common.a.b().setWidth(ifhVar.a).setHeight(ifhVar.b).setSampleMimeType(hfa.E).build();
            tv3.this.m.execute(new Runnable() { // from class: wv3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onVideoSizeChanged$0(ifhVar);
                }
            });
        }

        @Override // ueh.a
        public void renderFrame(long j, long j2, boolean z) {
            if (z && tv3.this.i != null) {
                tv3.this.m.execute(new Runnable() { // from class: uv3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$renderFrame$1();
                    }
                });
            }
            androidx.media3.common.a aVarBuild = this.a;
            if (aVarBuild == null) {
                aVarBuild = new androidx.media3.common.a.b().build();
            }
            tv3.this.n.onVideoFrameAboutToBeRendered(j2, j, aVarBuild, null);
            ((hfh.d) tv3.this.h.remove()).render(j);
        }
    }

    public tv3(qeh qehVar, v22 v22Var) {
        this.f = qehVar;
        qehVar.setClock(v22Var);
        this.g = new ueh(new b(), qehVar);
        this.h = new ArrayDeque();
        this.j = new androidx.media3.common.a.b().build();
        this.k = ij1.b;
        this.l = hfh.c.a;
        this.m = new Executor() { // from class: qv3
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                tv3.lambda$new$0(runnable);
            }
        };
        this.n = new neh() { // from class: rv3
            @Override // defpackage.neh
            public final void onVideoFrameAboutToBeRendered(long j, long j2, a aVar, MediaFormat mediaFormat) {
                tv3.lambda$new$1(j, j2, aVar, mediaFormat);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleInputFrame$2() {
        this.l.onFrameAvailableForRendering();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(Runnable runnable) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$1(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
    }

    @Override // defpackage.hfh
    public void allowReleaseFirstFrameBeforeStarted() {
        this.f.allowReleaseFirstFrameBeforeStarted();
    }

    @Override // defpackage.hfh
    public void clearOutputSurfaceInfo() {
        this.i = null;
        this.f.setOutputSurface(null);
    }

    @Override // defpackage.hfh
    public void flush(boolean z) {
        if (z) {
            this.f.reset();
        }
        this.g.flush();
        this.h.clear();
    }

    @Override // defpackage.hfh
    public Surface getInputSurface() {
        return (Surface) r80.checkStateNotNull(this.i);
    }

    @Override // defpackage.hfh
    public boolean handleInputBitmap(Bitmap bitmap, vcg vcgVar) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hfh
    public boolean handleInputFrame(long j, hfh.d dVar) {
        this.h.add(dVar);
        this.g.onFrameAvailableForRendering(j);
        this.m.execute(new Runnable() { // from class: sv3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$handleInputFrame$2();
            }
        });
        return true;
    }

    @Override // defpackage.hfh
    public boolean initialize(androidx.media3.common.a aVar) {
        return true;
    }

    @Override // defpackage.hfh
    public boolean isEnded() {
        return this.g.isEnded();
    }

    @Override // defpackage.hfh
    public boolean isInitialized() {
        return true;
    }

    @Override // defpackage.hfh
    public boolean isReady(boolean z) {
        return this.f.isReady(z);
    }

    @Override // defpackage.hfh
    public void join(boolean z) {
        this.f.join(z);
    }

    @Override // defpackage.hfh
    public void onInputStreamChanged(int i, androidx.media3.common.a aVar, long j, int i2, List<cp4> list) {
        r80.checkState(list.isEmpty());
        int i3 = aVar.v;
        androidx.media3.common.a aVar2 = this.j;
        if (i3 != aVar2.v || aVar.w != aVar2.w) {
            this.g.onVideoSizeChanged(i3, aVar.w);
        }
        float f = aVar.z;
        if (f != this.j.z) {
            this.f.setFrameRate(f);
        }
        this.j = aVar;
        if (j != this.k) {
            this.g.onStreamChanged(i2, j);
            this.k = j;
        }
    }

    @Override // defpackage.hfh
    public void redraw() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hfh
    public void release() {
    }

    @Override // defpackage.hfh
    public void render(long j, long j2) throws hfh.e {
        try {
            this.g.render(j, j2);
        } catch (p15 e) {
            throw new hfh.e(e, this.j);
        }
    }

    @Override // defpackage.hfh
    public void setBufferTimestampAdjustmentUs(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hfh
    public void setChangeFrameRateStrategy(int i) {
        this.f.setChangeFrameRateStrategy(i);
    }

    @Override // defpackage.hfh
    public void setListener(hfh.c cVar, Executor executor) {
        this.l = cVar;
        this.m = executor;
    }

    @Override // defpackage.hfh
    public void setOutputSurfaceInfo(Surface surface, w3f w3fVar) {
        this.i = surface;
        this.f.setOutputSurface(surface);
    }

    @Override // defpackage.hfh
    public void setPlaybackSpeed(float f) {
        this.f.setPlaybackSpeed(f);
    }

    @Override // defpackage.hfh
    public void setVideoEffects(List<cp4> list) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hfh
    public void setVideoFrameMetadataListener(neh nehVar) {
        this.n = nehVar;
    }

    @Override // defpackage.hfh
    public void signalEndOfCurrentInputStream() {
        this.g.signalEndOfInput();
    }

    @Override // defpackage.hfh
    public void signalEndOfInput() {
    }

    @Override // defpackage.hfh
    public void startRendering() {
        this.f.onStarted();
    }

    @Override // defpackage.hfh
    public void stopRendering() {
        this.f.onStopped();
    }
}
