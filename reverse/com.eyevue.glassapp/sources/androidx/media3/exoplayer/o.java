package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import defpackage.br3;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.gn;
import defpackage.h1a;
import defpackage.h27;
import defpackage.ij1;
import defpackage.k07;
import defpackage.l1b;
import defpackage.lx8;
import defpackage.mkh;
import defpackage.np6;
import defpackage.o4a;
import defpackage.pgg;
import defpackage.q8a;
import defpackage.qp3;
import defpackage.r80;
import defpackage.rk3;
import defpackage.sia;
import defpackage.to6;
import defpackage.uic;
import defpackage.v22;
import defpackage.vn1;
import defpackage.xne;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class o implements AutoCloseable {
    public static final int F = 5;

    @k07("lock")
    public boolean C;
    public final h1a a;
    public final q8a.a b;
    public final v22 c;
    public final Object d;

    @k07("lock")
    public final List<lx8<?>> e;

    @k07("lock")
    public xne<e> f;

    @k07("lock")
    public f m;

    public class a implements to6<e> {
        public final /* synthetic */ xne a;

        public a(xne xneVar) {
            this.a = xneVar;
        }

        @Override // defpackage.to6
        public void onFailure(Throwable th) {
            this.a.setException(th);
        }

        @Override // defpackage.to6
        public void onSuccess(e eVar) {
            this.a.set(eVar.a);
        }
    }

    public class b implements to6<e> {
        public final /* synthetic */ xne a;

        public b(xne xneVar) {
            this.a = xneVar;
        }

        @Override // defpackage.to6
        public void onFailure(Throwable th) {
            this.a.setException(th);
        }

        @Override // defpackage.to6
        public void onSuccess(e eVar) {
            this.a.set(eVar.b);
        }
    }

    public class c implements to6<gcg> {
        public final /* synthetic */ xne a;

        public c(xne xneVar) {
            this.a = xneVar;
        }

        @Override // defpackage.to6
        public void onFailure(Throwable th) {
            this.a.setException(th);
        }

        @Override // defpackage.to6
        public void onSuccess(gcg gcgVar) {
            if (gcgVar.isEmpty()) {
                this.a.set(Long.valueOf(ij1.b));
            } else {
                this.a.set(Long.valueOf(gcgVar.getWindow(0, new gcg.d()).getDurationUs()));
            }
        }
    }

    public static final class d {

        @l1b
        public final Context a;
        public final h1a b;

        @l1b
        public q8a.a c;
        public v22 d;

        public d(@l1b Context context, h1a h1aVar) {
            this.a = context != null ? context.getApplicationContext() : null;
            this.b = (h1a) r80.checkNotNull(h1aVar);
            this.d = v22.a;
        }

        public o build() {
            if (this.c == null) {
                r80.checkStateNotNull(this.a, "Context must be provided if MediaSource.Factory is not set.");
                this.c = new br3(this.a, new qp3().setMp4ExtractorFlags(6));
            }
            return new o(this.b, (q8a.a) r80.checkNotNull(this.c), this.d, null);
        }

        @vn1
        public d setClock(v22 v22Var) {
            this.d = (v22) r80.checkNotNull(v22Var);
            return this;
        }

        @vn1
        public d setMediaSourceFactory(q8a.a aVar) {
            this.c = (q8a.a) r80.checkNotNull(aVar);
            return this;
        }
    }

    public static final class e {
        public final pgg a;
        public final gcg b;

        public e(pgg pggVar, gcg gcgVar) {
            this.a = pggVar;
            this.b = gcgVar;
        }
    }

    public static final class f {
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;
        public static final int i = 4;
        public static final g j = new g();
        public final q8a.a a;
        public final h1a b;
        public final h27 c;
        public final c d;
        public final b e;

        public final class a implements Handler.Callback {
            public static final int m = 100;
            public final C0149a a = new C0149a();
            public q8a b;
            public o4a c;
            public gcg d;
            public boolean e;

            /* JADX INFO: renamed from: androidx.media3.exoplayer.o$f$a$a, reason: collision with other inner class name */
            public final class C0149a implements q8a.c {
                public final C0150a a = new C0150a(this, null);
                public final gn b = new rk3(true, 65536);
                public boolean c;

                /* JADX INFO: renamed from: androidx.media3.exoplayer.o$f$a$a$a, reason: collision with other inner class name */
                public final class C0150a implements o4a.a {
                    private C0150a() {
                    }

                    @Override // o4a.a
                    public void onPrepared(o4a o4aVar) {
                        f.this.d.onPrepared(o4aVar.getTrackGroups(), (gcg) r80.checkNotNull(a.this.d));
                        f.this.c.obtainMessage(4).sendToTarget();
                    }

                    public /* synthetic */ C0150a(C0149a c0149a, a aVar) {
                        this();
                    }

                    @Override // bge.a
                    public void onContinueLoadingRequested(o4a o4aVar) {
                        f.this.c.obtainMessage(3).sendToTarget();
                    }
                }

                public C0149a() {
                }

                @Override // q8a.c
                public void onSourceInfoRefreshed(q8a q8aVar, gcg gcgVar) {
                    a.this.d = gcgVar;
                    if (this.c) {
                        return;
                    }
                    this.c = true;
                    a.this.c = q8aVar.createPeriod(new q8a.b(gcgVar.getUidOfPeriod(0)), this.b, 0L);
                    a.this.c.prepare(this.a, 0L);
                }
            }

            public a() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (this.e) {
                    return true;
                }
                int i = message.what;
                if (i == 1) {
                    q8a q8aVarCreateMediaSource = f.this.a.createMediaSource((h1a) message.obj);
                    this.b = q8aVarCreateMediaSource;
                    q8aVarCreateMediaSource.prepareSource(this.a, null, uic.d);
                    f.this.c.sendEmptyMessage(2);
                    return true;
                }
                if (i == 2) {
                    try {
                        o4a o4aVar = this.c;
                        if (o4aVar == null) {
                            ((q8a) r80.checkNotNull(this.b)).maybeThrowSourceInfoRefreshError();
                        } else {
                            o4aVar.maybeThrowPrepareError();
                        }
                        f.this.c.sendEmptyMessageDelayed(2, 100);
                    } catch (IOException e) {
                        f.this.e.onFailure(e);
                        f.this.c.obtainMessage(4).sendToTarget();
                    }
                    return true;
                }
                if (i == 3) {
                    ((o4a) r80.checkNotNull(this.c)).continueLoading(new k.b().setPlaybackPositionUs(0L).build());
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                if (this.c != null) {
                    ((q8a) r80.checkNotNull(this.b)).releasePeriod(this.c);
                }
                q8a q8aVar = this.b;
                if (q8aVar != null) {
                    q8aVar.releaseSource(this.a);
                }
                f.this.c.removeCallbacksAndMessages(null);
                f.j.removeWorker();
                this.e = true;
                return true;
            }
        }

        public interface b {
            void onFailure(Exception exc);
        }

        public interface c {
            void onPrepared(pgg pggVar, gcg gcgVar);
        }

        public f(q8a.a aVar, h1a h1aVar, v22 v22Var, c cVar, b bVar) {
            this.a = aVar;
            this.b = h1aVar;
            this.d = cVar;
            this.e = bVar;
            this.c = v22Var.createHandler(j.addWorker(), new a());
        }

        public void queueRetrieval() {
            j.startRetrieval(this);
        }

        public void release() {
            this.c.obtainMessage(4).sendToTarget();
        }

        public void start() {
            this.c.obtainMessage(1, this.b).sendToTarget();
        }
    }

    public static final class g {
        public static final AtomicInteger d = new AtomicInteger(5);
        public final Deque<f> a = new ArrayDeque();

        @l1b
        public HandlerThread b;
        public int c;

        @k07("this")
        private void maybeStartNewRetrieval() {
            if (!this.a.isEmpty() && this.c - this.a.size() < d.get()) {
                this.a.removeFirst().start();
            }
        }

        public synchronized Looper addWorker() {
            try {
                if (this.b == null) {
                    r80.checkState(this.c == 0);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:MetadataRetriever");
                    this.b = handlerThread;
                    handlerThread.start();
                }
                this.c++;
            } catch (Throwable th) {
                throw th;
            }
            return ((HandlerThread) r80.checkNotNull(this.b)).getLooper();
        }

        public synchronized void removeWorker() {
            try {
                int i = this.c - 1;
                this.c = i;
                if (i == 0) {
                    ((HandlerThread) r80.checkNotNull(this.b)).quit();
                    this.b = null;
                    this.a.clear();
                } else {
                    maybeStartNewRetrieval();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void startRetrieval(f fVar) {
            this.a.addLast(fVar);
            maybeStartNewRetrieval();
        }
    }

    public /* synthetic */ o(h1a h1aVar, q8a.a aVar, v22 v22Var, a aVar2) {
        this(h1aVar, aVar, v22Var);
    }

    @Deprecated
    @mkh
    public static lx8<pgg> d(Context context, h1a h1aVar, v22 v22Var) {
        o oVarBuild = new d(context, h1aVar).setClock(v22Var).build();
        try {
            lx8<pgg> lx8VarRetrieveTrackGroups = oVarBuild.retrieveTrackGroups();
            oVarBuild.close();
            return lx8VarRetrieveTrackGroups;
        } catch (Throwable th) {
            if (oVarBuild != null) {
                try {
                    oVarBuild.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$2() {
        synchronized (this.d) {
            try {
                f fVar = this.m;
                if (fVar != null) {
                    fVar.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPreparation$0(pgg pggVar, gcg gcgVar) {
        synchronized (this.d) {
            ((xne) r80.checkNotNull(this.f)).set(new e(pggVar, gcgVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPreparation$1(Exception exc) {
        synchronized (this.d) {
            ((xne) r80.checkNotNull(this.f)).setException(exc);
        }
    }

    @Deprecated
    public static lx8<pgg> retrieveMetadata(Context context, h1a h1aVar) {
        return d(context, h1aVar, v22.a);
    }

    public static void setMaximumParallelRetrievals(int i) {
        r80.checkArgument(i >= 1);
        g.d.set(i);
    }

    @k07("lock")
    private void startPreparation() {
        if (this.f == null) {
            this.f = xne.create();
            f fVar = new f(this.b, this.a, this.c, new f.c() { // from class: zda
                @Override // androidx.media3.exoplayer.o.f.c
                public final void onPrepared(pgg pggVar, gcg gcgVar) {
                    this.a.lambda$startPreparation$0(pggVar, gcgVar);
                }
            }, new f.b() { // from class: aea
                @Override // androidx.media3.exoplayer.o.f.b
                public final void onFailure(Exception exc) {
                    this.a.lambda$startPreparation$1(exc);
                }
            });
            this.m = fVar;
            fVar.queueRetrieval();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            try {
                if (this.C) {
                    return;
                }
                this.C = true;
                np6.whenAllComplete(this.e).run(new Runnable() { // from class: bea
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$close$2();
                    }
                }, sia.directExecutor());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public lx8<Long> retrieveDurationUs() {
        synchronized (this.d) {
            try {
                if (this.C) {
                    return np6.immediateFailedFuture(new IllegalStateException("Retriever is released."));
                }
                lx8<gcg> lx8VarRetrieveTimeline = retrieveTimeline();
                xne xneVarCreate = xne.create();
                this.e.add(xneVarCreate);
                np6.addCallback(lx8VarRetrieveTimeline, new c(xneVarCreate), sia.directExecutor());
                return xneVarCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public lx8<gcg> retrieveTimeline() {
        synchronized (this.d) {
            try {
                if (this.C) {
                    return np6.immediateFailedFuture(new IllegalStateException("Retriever is released."));
                }
                startPreparation();
                xne xneVarCreate = xne.create();
                this.e.add(xneVarCreate);
                np6.addCallback((lx8) r80.checkNotNull(this.f), new b(xneVarCreate), sia.directExecutor());
                return xneVarCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public lx8<pgg> retrieveTrackGroups() {
        synchronized (this.d) {
            try {
                if (this.C) {
                    return np6.immediateFailedFuture(new IllegalStateException("Retriever is released."));
                }
                startPreparation();
                xne xneVarCreate = xne.create();
                this.e.add(xneVarCreate);
                np6.addCallback((lx8) r80.checkNotNull(this.f), new a(xneVarCreate), sia.directExecutor());
                return xneVarCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private o(h1a h1aVar, q8a.a aVar, v22 v22Var) {
        this.a = h1aVar;
        this.b = aVar;
        this.c = v22Var;
        this.d = new Object();
        this.e = new ArrayList();
    }

    @Deprecated
    public static lx8<pgg> retrieveMetadata(q8a.a aVar, h1a h1aVar) {
        return retrieveMetadata(aVar, h1aVar, v22.a);
    }

    @Deprecated
    private static lx8<pgg> retrieveMetadata(q8a.a aVar, h1a h1aVar, v22 v22Var) {
        o oVarBuild = new d(null, h1aVar).setMediaSourceFactory(aVar).setClock(v22Var).build();
        try {
            lx8<pgg> lx8VarRetrieveTrackGroups = oVarBuild.retrieveTrackGroups();
            oVarBuild.close();
            return lx8VarRetrieveTrackGroups;
        } catch (Throwable th) {
            if (oVarBuild != null) {
                try {
                    oVarBuild.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
