package androidx.media3.exoplayer.offline;

import defpackage.dvd;
import defpackage.el1;
import defpackage.f4h;
import defpackage.gk1;
import defpackage.h1a;
import defpackage.j63;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.muc;
import defpackage.qg3;
import defpackage.r80;
import defpackage.x8h;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class f implements e {
    public final Executor a;

    @mkh(otherwise = 2)
    public final qg3 b;
    public final gk1 c;
    public final el1 d;

    @l1b
    public final muc e;

    @l1b
    public e.a f;
    public volatile dvd<Void, IOException> g;
    public volatile boolean h;

    public class a extends dvd<Void, IOException> {
        public a() {
        }

        @Override // defpackage.dvd
        public void a() {
            f.this.d.cancel();
        }

        @Override // defpackage.dvd
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void b() throws IOException {
            f.this.d.cache();
            return null;
        }
    }

    public f(h1a h1aVar, gk1.d dVar) {
        this(h1aVar, dVar, new j63());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(long j, long j2, long j3) {
        if (this.f == null) {
            return;
        }
        ((e.a) r80.checkNotNull(this.f)).onProgress(j, j2, (j == -1 || j == 0) ? -1.0f : x8h.percentFloat(j2, j));
    }

    @Override // androidx.media3.exoplayer.offline.e
    public void cancel() {
        this.h = true;
        dvd<Void, IOException> dvdVar = this.g;
        if (dvdVar != null) {
            dvdVar.cancel(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.e
    public void download(@l1b e.a aVar) throws InterruptedException, IOException {
        this.f = aVar;
        muc mucVar = this.e;
        if (mucVar != null) {
            mucVar.add(-4000);
        }
        boolean z = false;
        while (!z) {
            try {
                if (this.h) {
                    break;
                }
                this.g = new a();
                muc mucVar2 = this.e;
                if (mucVar2 != null) {
                    mucVar2.proceed(-4000);
                }
                this.a.execute(this.g);
                try {
                    this.g.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable th = (Throwable) r80.checkNotNull(e.getCause());
                    if (!(th instanceof muc.a)) {
                        if (th instanceof IOException) {
                            throw ((IOException) th);
                        }
                        x8h.sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                ((dvd) r80.checkNotNull(this.g)).blockUntilFinished();
                muc mucVar3 = this.e;
                if (mucVar3 != null) {
                    mucVar3.remove(-4000);
                }
                throw th2;
            }
        }
        ((dvd) r80.checkNotNull(this.g)).blockUntilFinished();
        muc mucVar4 = this.e;
        if (mucVar4 != null) {
            mucVar4.remove(-4000);
        }
    }

    @Override // androidx.media3.exoplayer.offline.e
    public void remove() {
        this.c.getCache().removeResource(this.c.getCacheKeyFactory().buildCacheKey(this.b));
    }

    public f(h1a h1aVar, gk1.d dVar, long j, long j2) {
        this(h1aVar, dVar, new j63(), j, j2);
    }

    public f(h1a h1aVar, gk1.d dVar, Executor executor) {
        this(h1aVar, dVar, executor, 0L, -1L);
    }

    public f(h1a h1aVar, gk1.d dVar, Executor executor, long j, long j2) {
        this.a = (Executor) r80.checkNotNull(executor);
        r80.checkNotNull(h1aVar.b);
        qg3 qg3VarBuild = new qg3.b().setUri(h1aVar.b.a).setKey(h1aVar.b.f).setFlags(4).setPosition(j).setLength(j2).build();
        this.b = qg3VarBuild;
        gk1 gk1VarCreateDataSourceForDownloading = dVar.createDataSourceForDownloading();
        this.c = gk1VarCreateDataSourceForDownloading;
        this.d = new el1(gk1VarCreateDataSourceForDownloading, qg3VarBuild, null, new el1.a() { // from class: wwc
            @Override // el1.a
            public final void onProgress(long j3, long j4, long j5) {
                this.a.onProgress(j3, j4, j5);
            }
        });
        this.e = dVar.getUpstreamPriorityTaskManager();
    }
}
