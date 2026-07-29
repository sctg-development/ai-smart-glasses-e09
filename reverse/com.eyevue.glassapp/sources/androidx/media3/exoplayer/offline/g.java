package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import defpackage.bk5;
import defpackage.dvd;
import defpackage.el1;
import defpackage.f1c;
import defpackage.f4h;
import defpackage.gk1;
import defpackage.h1a;
import defpackage.hg3;
import defpackage.ij1;
import defpackage.j63;
import defpackage.l1b;
import defpackage.lw2;
import defpackage.muc;
import defpackage.qg3;
import defpackage.r80;
import defpackage.vn1;
import defpackage.wk1;
import defpackage.x8h;
import defpackage.xbe;
import defpackage.zj1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class g<M extends bk5<M>> implements androidx.media3.exoplayer.offline.e {
    public static final long n = 20000;
    public static final int o = 131072;
    public final long a;
    public final long b;
    public final qg3 c;
    public final f1c.a<M> d;
    public final ArrayList<StreamKey> e;
    public final gk1.d f;
    public final zj1 g;
    public final wk1 h;

    @l1b
    public final muc i;
    public final Executor j;
    public final long k;
    public final ArrayList<dvd<?, ?>> l;
    public volatile boolean m;

    public class a extends dvd<M, IOException> {
        public final /* synthetic */ hg3 C;
        public final /* synthetic */ qg3 F;

        public a(hg3 hg3Var, qg3 qg3Var) {
            this.C = hg3Var;
            this.F = qg3Var;
        }

        @Override // defpackage.dvd
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public M b() throws IOException {
            return (M) f1c.load(this.C, g.this.d, this.F, 4);
        }
    }

    public static abstract class b<M extends bk5<M>> implements xbe {
        public final gk1.d a;
        public f1c.a<M> b;
        public long e;
        public Executor c = new j63();
        public long d = 20000;
        public long f = ij1.b;

        public b(gk1.d dVar, f1c.a<M> aVar) {
            this.a = dVar;
            this.b = aVar;
        }

        @Override // defpackage.xbe
        @vn1
        public b<M> setDurationUs(long j) {
            this.f = j;
            return this;
        }

        @Override // defpackage.xbe
        @vn1
        public b<M> setExecutor(Executor executor) {
            this.c = executor;
            return this;
        }

        @Override // defpackage.xbe
        @vn1
        public b<M> setMaxMergedSegmentStartTimeDiffMs(long j) {
            this.d = j;
            return this;
        }

        @Override // defpackage.xbe
        @vn1
        public b<M> setStartPositionUs(long j) {
            this.e = j;
            return this;
        }
    }

    public static final class c implements el1.a {
        public final androidx.media3.exoplayer.offline.e.a a;
        public final long b;
        public final int c;
        public long d;
        public int e;

        public c(androidx.media3.exoplayer.offline.e.a aVar, long j, int i, long j2, int i2) {
            this.a = aVar;
            this.b = j;
            this.c = i;
            this.d = j2;
            this.e = i2;
        }

        private float getPercentDownloaded() {
            long j = this.b;
            if (j != -1 && j != 0) {
                return x8h.percentFloat(this.d, j);
            }
            int i = this.c;
            if (i != 0) {
                return x8h.percentFloat(this.e, i);
            }
            return -1.0f;
        }

        @Override // el1.a
        public void onProgress(long j, long j2, long j3) {
            long j4 = this.d + j3;
            this.d = j4;
            this.a.onProgress(this.b, j4, getPercentDownloaded());
        }

        public void onSegmentDownloaded() {
            this.e++;
            this.a.onProgress(this.b, this.d, getPercentDownloaded());
        }
    }

    public static class d implements Comparable<d> {
        public final long a;
        public final qg3 b;

        public d(long j, qg3 qg3Var) {
            this.a = j;
            this.b = qg3Var;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            return Long.compare(this.a, dVar.a);
        }
    }

    public static final class e extends dvd<Void, IOException> {
        public final d C;
        public final gk1 F;

        @l1b
        public final c H;
        public final byte[] L;
        public final el1 M;

        public e(d dVar, gk1 gk1Var, @l1b c cVar, byte[] bArr) {
            this.C = dVar;
            this.F = gk1Var;
            this.H = cVar;
            this.L = bArr;
            this.M = new el1(gk1Var, dVar.b, bArr, cVar);
        }

        @Override // defpackage.dvd
        public void a() {
            this.M.cancel();
        }

        @Override // defpackage.dvd
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void b() throws IOException {
            this.M.cache();
            c cVar = this.H;
            if (cVar == null) {
                return null;
            }
            cVar.onSegmentDownloaded();
            return null;
        }
    }

    public g(h1a h1aVar, f1c.a<M> aVar, gk1.d dVar, Executor executor, long j) {
        this(h1aVar, aVar, dVar, executor, j, 0L, ij1.b);
    }

    private <T> void addActiveRunnable(dvd<T, ?> dvdVar) throws InterruptedException {
        synchronized (this.l) {
            try {
                if (this.m) {
                    throw new InterruptedException();
                }
                this.l.add(dvdVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static qg3 c(Uri uri) {
        return new qg3.b().setUri(uri).setFlags(1).build();
    }

    private static boolean canMergeSegments(qg3 qg3Var, qg3 qg3Var2) {
        if (qg3Var.a.equals(qg3Var2.a)) {
            long j = qg3Var.h;
            if (j != -1 && qg3Var.g + j == qg3Var2.g && Objects.equals(qg3Var.i, qg3Var2.i) && qg3Var.j == qg3Var2.j && qg3Var.c == qg3Var2.c && qg3Var.e.equals(qg3Var2.e)) {
                return true;
            }
        }
        return false;
    }

    private static void mergeSegments(List<d> list, wk1 wk1Var, long j) {
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            String strBuildCacheKey = wk1Var.buildCacheKey(dVar.b);
            Integer num = (Integer) map.get(strBuildCacheKey);
            d dVar2 = num == null ? null : list.get(num.intValue());
            if (dVar2 == null || dVar.a > dVar2.a + j || !canMergeSegments(dVar2.b, dVar.b)) {
                map.put(strBuildCacheKey, Integer.valueOf(i));
                list.set(i, dVar);
                i++;
            } else {
                long j2 = dVar.b.h;
                list.set(((Integer) r80.checkNotNull(num)).intValue(), new d(dVar2.a, dVar2.b.subrange(0L, j2 != -1 ? dVar2.b.h + j2 : -1L)));
            }
        }
        x8h.removeRange(list, i, list.size());
    }

    private void removeActiveRunnable(dvd<?, ?> dvdVar) {
        synchronized (this.l) {
            this.l.remove(dvdVar);
        }
    }

    public final <T> T b(dvd<T, ?> dvdVar, boolean z) throws Throwable {
        if (z) {
            dvdVar.run();
            try {
                return dvdVar.get();
            } catch (ExecutionException e2) {
                Throwable th = (Throwable) r80.checkNotNull(e2.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                x8h.sneakyThrow(e2);
            }
        }
        while (!this.m) {
            muc mucVar = this.i;
            if (mucVar != null) {
                mucVar.proceed(-4000);
            }
            addActiveRunnable(dvdVar);
            this.j.execute(dvdVar);
            try {
                T t = dvdVar.get();
                dvdVar.blockUntilFinished();
                removeActiveRunnable((dvd<?, ?>) dvdVar);
                return t;
            } catch (ExecutionException e3) {
                try {
                    Throwable th2 = (Throwable) r80.checkNotNull(e3.getCause());
                    if (!(th2 instanceof muc.a)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        x8h.sneakyThrow(e3);
                    }
                    dvdVar.blockUntilFinished();
                    removeActiveRunnable((dvd<?, ?>) dvdVar);
                } catch (Throwable th3) {
                    dvdVar.blockUntilFinished();
                    removeActiveRunnable((dvd<?, ?>) dvdVar);
                    throw th3;
                }
            }
        }
        throw new InterruptedException();
    }

    @Override // androidx.media3.exoplayer.offline.e
    public void cancel() {
        synchronized (this.l) {
            try {
                this.m = true;
                for (int i = 0; i < this.l.size(); i++) {
                    this.l.get(i).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final M d(hg3 hg3Var, qg3 qg3Var, boolean z) throws InterruptedException, IOException {
        return (M) b(new a(hg3Var, qg3Var), z);
    }

    @Override // androidx.media3.exoplayer.offline.e
    public final void download(@l1b androidx.media3.exoplayer.offline.e.a aVar) throws InterruptedException, IOException {
        gk1 gk1VarCreateDataSourceForDownloading;
        byte[] bArr;
        int i;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        muc mucVar = this.i;
        if (mucVar != null) {
            mucVar.add(-4000);
        }
        try {
            gk1 gk1VarCreateDataSourceForDownloading2 = this.f.createDataSourceForDownloading();
            bk5 bk5VarD = d(gk1VarCreateDataSourceForDownloading2, this.c, false);
            if (!this.e.isEmpty()) {
                bk5VarD = (bk5) bk5VarD.copy(this.e);
            }
            List<d> listE = e(gk1VarCreateDataSourceForDownloading2, bk5VarD, false);
            Collections.sort(listE);
            mergeSegments(listE, this.h, this.k);
            int size = listE.size();
            int i2 = 0;
            long j = 0;
            long j2 = 0;
            for (int size2 = listE.size() - 1; size2 >= 0; size2 = i - 1) {
                qg3 qg3Var = listE.get(size2).b;
                String strBuildCacheKey = this.h.buildCacheKey(qg3Var);
                long j3 = qg3Var.h;
                if (j3 == -1) {
                    long contentLength = lw2.getContentLength(this.g.getContentMetadata(strBuildCacheKey));
                    if (contentLength != -1) {
                        j3 = contentLength - qg3Var.g;
                    }
                }
                int i3 = size2;
                long cachedBytes = this.g.getCachedBytes(strBuildCacheKey, qg3Var.g, j3);
                j2 += cachedBytes;
                if (j3 != -1) {
                    if (j3 == cachedBytes) {
                        i2++;
                        i = i3;
                        listE.remove(i);
                    } else {
                        i = i3;
                    }
                    if (j != -1) {
                        j += j3;
                    }
                } else {
                    i = i3;
                    j = -1;
                }
            }
            c cVar = aVar != null ? new c(aVar, j, size, j2, i2) : null;
            arrayDeque.addAll(listE);
            while (!this.m && !arrayDeque.isEmpty()) {
                muc mucVar2 = this.i;
                if (mucVar2 != null) {
                    mucVar2.proceed(-4000);
                }
                if (arrayDeque2.isEmpty()) {
                    gk1VarCreateDataSourceForDownloading = this.f.createDataSourceForDownloading();
                    bArr = new byte[131072];
                } else {
                    e eVar = (e) arrayDeque2.removeFirst();
                    gk1VarCreateDataSourceForDownloading = eVar.F;
                    bArr = eVar.L;
                }
                e eVar2 = new e((d) arrayDeque.removeFirst(), gk1VarCreateDataSourceForDownloading, cVar, bArr);
                addActiveRunnable(eVar2);
                this.j.execute(eVar2);
                for (int size3 = this.l.size() - 1; size3 >= 0; size3--) {
                    e eVar3 = (e) this.l.get(size3);
                    if (arrayDeque.isEmpty() || eVar3.isDone()) {
                        try {
                            eVar3.get();
                            removeActiveRunnable(size3);
                            arrayDeque2.addLast(eVar3);
                        } catch (ExecutionException e2) {
                            Throwable th = (Throwable) r80.checkNotNull(e2.getCause());
                            if (th instanceof muc.a) {
                                arrayDeque.addFirst(eVar3.C);
                                removeActiveRunnable(size3);
                                arrayDeque2.addLast(eVar3);
                            } else {
                                if (th instanceof IOException) {
                                    throw ((IOException) th);
                                }
                                x8h.sneakyThrow(th);
                            }
                        }
                    }
                }
                eVar2.blockUntilStarted();
            }
            for (int i4 = 0; i4 < this.l.size(); i4++) {
                this.l.get(i4).cancel(true);
            }
            for (int size4 = this.l.size() - 1; size4 >= 0; size4--) {
                this.l.get(size4).blockUntilFinished();
                removeActiveRunnable(size4);
            }
            muc mucVar3 = this.i;
            if (mucVar3 != null) {
                mucVar3.remove(-4000);
            }
        } catch (Throwable th2) {
            for (int i5 = 0; i5 < this.l.size(); i5++) {
                this.l.get(i5).cancel(true);
            }
            for (int size5 = this.l.size() - 1; size5 >= 0; size5--) {
                this.l.get(size5).blockUntilFinished();
                removeActiveRunnable(size5);
            }
            muc mucVar4 = this.i;
            if (mucVar4 != null) {
                mucVar4.remove(-4000);
            }
            throw th2;
        }
    }

    public abstract List<d> e(hg3 hg3Var, M m, boolean z) throws InterruptedException, IOException;

    @Override // androidx.media3.exoplayer.offline.e
    public final void remove() {
        gk1 gk1VarCreateDataSourceForRemovingDownload = this.f.createDataSourceForRemovingDownload();
        try {
            List<d> listE = e(gk1VarCreateDataSourceForRemovingDownload, d(gk1VarCreateDataSourceForRemovingDownload, this.c, true), true);
            for (int i = 0; i < listE.size(); i++) {
                this.g.removeResource(this.h.buildCacheKey(listE.get(i).b));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.g.removeResource(this.h.buildCacheKey(this.c));
        }
    }

    public g(h1a h1aVar, f1c.a<M> aVar, gk1.d dVar, Executor executor, long j, long j2, long j3) {
        r80.checkNotNull(h1aVar.b);
        this.c = c(h1aVar.b.a);
        this.d = aVar;
        this.e = new ArrayList<>(h1aVar.b.e);
        this.f = dVar;
        this.j = executor;
        this.a = j2;
        this.b = j3;
        this.g = (zj1) r80.checkNotNull(dVar.getCache());
        this.h = dVar.getCacheKeyFactory();
        this.i = dVar.getUpstreamPriorityTaskManager();
        this.l = new ArrayList<>();
        this.k = x8h.msToUs(j);
    }

    private void removeActiveRunnable(int i) {
        synchronized (this.l) {
            this.l.remove(i);
        }
    }
}
