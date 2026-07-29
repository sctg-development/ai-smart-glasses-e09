package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.offline.DownloadRequest;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class koc {

    @mkh
    public static final int i = 5;
    public final h1a a;

    @l1b
    public final q8a.a b;
    public final androidx.media3.exoplayer.offline.c.d c;
    public final uf4 d;

    @l1b
    public final d e;
    public final Handler f;
    public final Handler g = x8h.createHandlerForCurrentOrMainLooper();

    @l1b
    public b h;

    public final class b implements androidx.media3.exoplayer.offline.c.b {
        public final Object a;
        public final long b;
        public final long c;

        @l1b
        public final e d;
        public final androidx.media3.exoplayer.offline.c e;
        public boolean f;

        @l1b
        public DownloadRequest g;

        @l1b
        public androidx.media3.exoplayer.offline.e h;

        @l1b
        public g i;

        @k07("lock")
        public boolean j;

        public b(long j, long j2) {
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            this.a = new Object();
            this.b = j;
            this.c = j2;
            if (koc.this.b != null) {
                this.d = null;
                this.e = koc.this.c.create(koc.this.b.createMediaSource(koc.this.a));
            } else {
                e eVar = new e(koc.this.f);
                this.d = eVar;
                koc.this.c.setLoadExecutor(eVar);
                this.e = koc.this.c.create(koc.this.a);
                eVar.setDownloadCallback(this);
            }
            this.f = true;
            this.e.prepare(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$notifyListeners$6(qu2 qu2Var) {
            synchronized (this.a) {
                try {
                    if (this.j) {
                        return;
                    }
                    if (koc.this.e != null) {
                        qu2Var.accept(koc.this.e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownloadProgress$4(g gVar, d dVar) {
            dVar.onPreCacheProgress(koc.this.a, gVar.m, gVar.C, gVar.F);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownloadProgress$5(final g gVar) {
            if (gVar != this.i) {
                return;
            }
            notifyListeners(new qu2() { // from class: qoc
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$onDownloadProgress$4(gVar, (koc.d) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownloadStopped$2(IOException iOException, d dVar) {
            dVar.onDownloadError(koc.this.a, iOException);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDownloadStopped$3(g gVar) {
            if (gVar != this.i) {
                return;
            }
            this.i = null;
            final IOException iOException = gVar.f;
            if (gVar.b || iOException == null) {
                return;
            }
            notifyListeners(new qu2() { // from class: loc
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$onDownloadStopped$2(iOException, (koc.d) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepareError$1(IOException iOException, d dVar) {
            dVar.onPrepareError(koc.this.a, iOException);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPrepared$0(h1a h1aVar, d dVar) {
            dVar.onPrepared(koc.this.a, h1aVar);
        }

        private void notifyListeners(final qu2<d> qu2Var) {
            koc.this.g.post(new Runnable() { // from class: noc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyListeners$6(qu2Var);
                }
            });
        }

        public void cancel(boolean z) {
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            synchronized (this.a) {
                this.j = true;
            }
            this.g = null;
            this.e.release();
            g gVar = this.i;
            if (gVar == null || !gVar.b) {
                g gVar2 = this.i;
                if (gVar2 != null) {
                    gVar2.cancel();
                }
                if (!z || this.h == null) {
                    return;
                }
                g gVar3 = new g(this.h, true, 5, this);
                this.i = gVar3;
                gVar3.start();
            }
        }

        public boolean isReusable(long j, long j2) {
            g gVar;
            boolean z = false;
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            synchronized (this.a) {
                try {
                    if (!this.j && j == this.b && j2 == this.c && (this.f || ((gVar = this.i) != null && !gVar.b))) {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public void maybeSubmitPendingDownloadRequest() {
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            if (this.g != null) {
                this.h = koc.this.d.createDownloader(this.g);
                g gVar = new g(this.h, false, 5, this);
                this.i = gVar;
                gVar.start();
                this.g = null;
            }
        }

        public void onDownloadProgress(final g gVar) {
            koc.this.f.post(new Runnable() { // from class: ooc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDownloadProgress$5(gVar);
                }
            });
        }

        public void onDownloadStopped(final g gVar) {
            koc.this.f.post(new Runnable() { // from class: roc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onDownloadStopped$3(gVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.offline.c.b
        public void onPrepareError(androidx.media3.exoplayer.offline.c cVar, final IOException iOException) {
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            r80.checkState(cVar == this.e);
            this.f = false;
            this.e.release();
            notifyListeners(new qu2() { // from class: poc
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$onPrepareError$1(iOException, (koc.d) obj);
                }
            });
        }

        @Override // androidx.media3.exoplayer.offline.c.b
        public void onPrepared(androidx.media3.exoplayer.offline.c cVar, boolean z) {
            r80.checkState(Looper.myLooper() == koc.this.f.getLooper());
            r80.checkState(cVar == this.e);
            this.f = false;
            DownloadRequest downloadRequest = cVar.getDownloadRequest(null, this.b, this.c);
            this.e.release();
            final h1a mediaItem = downloadRequest.toMediaItem(koc.this.a.buildUpon());
            notifyListeners(new qu2() { // from class: moc
                @Override // defpackage.qu2
                public final void accept(Object obj) {
                    this.a.lambda$onPrepared$0(mediaItem, (koc.d) obj);
                }
            });
            this.g = downloadRequest;
            e eVar = this.d;
            if (eVar == null || eVar.wereExecutorsReleased()) {
                maybeSubmitPendingDownloadRequest();
            }
        }
    }

    public interface d {
        default void onDownloadError(h1a h1aVar, IOException iOException) {
        }

        default void onPreCacheProgress(h1a h1aVar, long j, long j2, float f) {
        }

        default void onPrepareError(h1a h1aVar, IOException iOException) {
        }

        default void onPrepared(h1a h1aVar, h1a h1aVar2) {
        }
    }

    public static final class e implements qqf<wfd> {
        public final Handler a;
        public b b;

        @k07("this")
        public int c;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onExecutorReleased$0() {
            r80.checkState(wereExecutorsReleased());
            b bVar = this.b;
            if (bVar != null) {
                bVar.maybeSubmitPendingDownloadRequest();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onExecutorReleased() {
            synchronized (this) {
                try {
                    r80.checkState(this.c > 0);
                    this.c--;
                    if (wereExecutorsReleased()) {
                        this.a.post(new Runnable() { // from class: soc
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.lambda$onExecutorReleased$0();
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void setDownloadCallback(b bVar) {
            this.b = bVar;
        }

        public boolean wereExecutorsReleased() {
            boolean z;
            synchronized (this) {
                z = this.c == 0;
            }
            return z;
        }

        private e(Handler handler) {
            this.a = handler;
        }

        @Override // defpackage.qqf
        public wfd get() {
            synchronized (this) {
                this.c++;
            }
            return new f(new Runnable() { // from class: toc
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onExecutorReleased();
                }
            });
        }
    }

    public static final class f implements wfd {
        public final ExecutorService a;
        public final Runnable b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // defpackage.wfd
        public void release() {
            execute(this.b);
            this.a.shutdown();
        }

        private f(Runnable runnable) {
            this.a = x8h.newSingleThreadExecutor("PreCacheHelper:Loader");
            this.b = runnable;
        }
    }

    public static class g extends Thread implements androidx.media3.exoplayer.offline.e.a {
        public volatile long C;
        public volatile float F;
        public final androidx.media3.exoplayer.offline.e a;
        public final boolean b;
        public final int c;

        @l1b
        public b d;
        public volatile boolean e;

        @l1b
        public volatile IOException f;
        public volatile long m;

        private static int getRetryDelayMillis(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        public void cancel() {
            this.d = null;
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.cancel();
            interrupt();
        }

        @Override // androidx.media3.exoplayer.offline.e.a
        public void onProgress(long j, long j2, float f) {
            this.m = j;
            this.C = j2;
            this.F = f;
            b bVar = this.d;
            if (bVar != null) {
                bVar.onDownloadProgress(this);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    if (this.b) {
                        this.a.remove();
                    } else {
                        long j = -1;
                        int i = 0;
                        while (!this.e) {
                            try {
                                this.a.download(this);
                                break;
                            } catch (IOException e) {
                                if (!this.e) {
                                    if (this.C != j) {
                                        j = this.C;
                                        i = 0;
                                    }
                                    i++;
                                    if (i > this.c) {
                                        throw e;
                                    }
                                    Thread.sleep(getRetryDelayMillis(i));
                                }
                            }
                        }
                    }
                } catch (IOException e2) {
                    this.f = e2;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException unused2) {
            }
            b bVar = this.d;
            if (bVar != null) {
                bVar.onDownloadStopped(this);
            }
        }

        private g(androidx.media3.exoplayer.offline.e eVar, boolean z, int i, b bVar) {
            this.a = eVar;
            this.b = z;
            this.c = i;
            this.d = bVar;
            this.m = -1L;
        }
    }

    public koc(h1a h1aVar, @l1b q8a.a aVar, androidx.media3.exoplayer.offline.c.d dVar, uf4 uf4Var, Looper looper, @l1b d dVar2) {
        this.a = h1aVar;
        this.b = aVar;
        this.c = dVar;
        this.d = uf4Var;
        this.e = dVar2;
        this.f = x8h.createHandler(looper, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preCache$0(long j, long j2) {
        b bVar = this.h;
        if (bVar == null || !bVar.isReusable(j, j2)) {
            b bVar2 = this.h;
            if (bVar2 != null) {
                bVar2.cancel(false);
            }
            this.h = new b(j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(boolean z) {
        b bVar = this.h;
        if (bVar != null) {
            bVar.cancel(z);
            this.h = null;
        }
        this.f.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$1() {
        b bVar = this.h;
        if (bVar != null) {
            bVar.cancel(false);
        }
    }

    public void preCache(final long j, final long j2) {
        this.f.post(new Runnable() { // from class: ioc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$preCache$0(j, j2);
            }
        });
    }

    public void release(final boolean z) {
        this.f.post(new Runnable() { // from class: joc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$release$2(z);
            }
        });
    }

    public void stop() {
        this.f.post(new Runnable() { // from class: hoc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stop$1();
            }
        });
    }

    public static final class c {
        public final zj1 a;
        public final Looper b;
        public final hg3.a c;
        public final pjd d;
        public zgg e = zgg.F;
        public Executor f = new j63();

        @l1b
        public d g;

        public c(Context context, zj1 zj1Var, Looper looper) {
            this.a = zj1Var;
            this.b = looper;
            this.c = new ro3.a(context);
            this.d = new ts3(context);
        }

        public koc create(h1a h1aVar) {
            gk1.d cache = new gk1.d().setUpstreamDataSourceFactory(this.c).setCache(this.a);
            return new koc(h1aVar, null, new androidx.media3.exoplayer.offline.c.d().setDataSourceFactory(cache).setRenderersFactory(this.d).setTrackSelectionParameters(this.e), new androidx.media3.exoplayer.offline.b(cache, this.f), this.b, this.g);
        }

        @vn1
        public c setDownloadExecutor(Executor executor) {
            this.f = executor;
            return this;
        }

        @vn1
        public c setListener(@l1b d dVar) {
            this.g = dVar;
            return this;
        }

        @vn1
        public c setTrackSelectionParameters(zgg zggVar) {
            this.e = zggVar;
            return this;
        }

        public c(Context context, zj1 zj1Var, pjd pjdVar, Looper looper) {
            this.a = zj1Var;
            this.b = looper;
            this.c = new ro3.a(context);
            this.d = pjdVar;
        }

        public c(Context context, zj1 zj1Var, hg3.a aVar, Looper looper) {
            this.a = zj1Var;
            this.b = looper;
            this.c = aVar;
            this.d = new ts3(context);
        }

        public c(zj1 zj1Var, hg3.a aVar, pjd pjdVar, Looper looper) {
            this.a = zj1Var;
            this.b = looper;
            this.c = aVar;
            this.d = pjdVar;
        }
    }
}
