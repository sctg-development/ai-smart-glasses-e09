package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gk1 implements hg3 {
    public static final int A = 0;
    public static final int B = 1;
    public static final long C = 102400;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 4;
    public static final int z = -1;
    public final zj1 b;
    public final hg3 c;

    @l1b
    public final hg3 d;
    public final hg3 e;
    public final wk1 f;

    @l1b
    public final c g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    @l1b
    public Uri k;

    @l1b
    public qg3 l;

    @l1b
    public qg3 m;

    @l1b
    public hg3 n;
    public long o;
    public long p;
    public long q;

    @l1b
    public bl1 r;
    public boolean s;
    public boolean t;
    public long u;
    public long v;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void onCacheIgnored(int i);

        void onCachedBytesRead(long j, long j2);
    }

    public static final class d implements hg3.a {
        public zj1 a;

        @l1b
        public gg3.a c;
        public boolean e;

        @l1b
        public hg3.a f;

        @l1b
        public muc g;
        public int h;
        public int i;

        @l1b
        public c j;
        public hg3.a b = new qh5.a();
        public wk1 d = wk1.a;

        private gk1 createDataSourceInternal(@l1b hg3 hg3Var, int i, int i2) {
            gg3 gg3VarCreateDataSink;
            zj1 zj1Var = (zj1) r80.checkNotNull(this.a);
            if (this.e || hg3Var == null) {
                gg3VarCreateDataSink = null;
            } else {
                gg3.a aVar = this.c;
                gg3VarCreateDataSink = aVar != null ? aVar.createDataSink() : new fk1.b().setCache(zj1Var).createDataSink();
            }
            return new gk1(zj1Var, hg3Var, this.b.createDataSource(), gg3VarCreateDataSink, this.d, i, this.g, i2, this.j);
        }

        public gk1 createDataSourceForDownloading() {
            hg3.a aVar = this.f;
            return createDataSourceInternal(aVar != null ? aVar.createDataSource() : null, this.i | 1, -4000);
        }

        public gk1 createDataSourceForRemovingDownload() {
            return createDataSourceInternal(null, this.i | 1, -4000);
        }

        @l1b
        public zj1 getCache() {
            return this.a;
        }

        public wk1 getCacheKeyFactory() {
            return this.d;
        }

        @l1b
        public muc getUpstreamPriorityTaskManager() {
            return this.g;
        }

        @vn1
        public d setCache(zj1 zj1Var) {
            this.a = zj1Var;
            return this;
        }

        @vn1
        public d setCacheKeyFactory(wk1 wk1Var) {
            this.d = wk1Var;
            return this;
        }

        @vn1
        public d setCacheReadDataSourceFactory(hg3.a aVar) {
            this.b = aVar;
            return this;
        }

        @vn1
        public d setCacheWriteDataSinkFactory(@l1b gg3.a aVar) {
            this.c = aVar;
            this.e = aVar == null;
            return this;
        }

        @vn1
        public d setEventListener(@l1b c cVar) {
            this.j = cVar;
            return this;
        }

        @vn1
        public d setFlags(int i) {
            this.i = i;
            return this;
        }

        @vn1
        public d setUpstreamDataSourceFactory(@l1b hg3.a aVar) {
            this.f = aVar;
            return this;
        }

        @vn1
        public d setUpstreamPriority(int i) {
            this.h = i;
            return this;
        }

        @vn1
        public d setUpstreamPriorityTaskManager(@l1b muc mucVar) {
            this.g = mucVar;
            return this;
        }

        @Override // hg3.a
        public gk1 createDataSource() {
            hg3.a aVar = this.f;
            return createDataSourceInternal(aVar != null ? aVar.createDataSource() : null, this.i, this.h);
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void closeCurrentSource() throws IOException {
        hg3 hg3Var = this.n;
        if (hg3Var == null) {
            return;
        }
        try {
            hg3Var.close();
        } finally {
            this.m = null;
            this.n = null;
            bl1 bl1Var = this.r;
            if (bl1Var != null) {
                this.b.releaseHoleSpan(bl1Var);
                this.r = null;
            }
        }
    }

    private static Uri getRedirectedUriOrDefault(zj1 zj1Var, String str, Uri uri) {
        Uri redirectedUri = lw2.getRedirectedUri(zj1Var.getContentMetadata(str));
        return redirectedUri != null ? redirectedUri : uri;
    }

    private void handleBeforeThrow(Throwable th) {
        if (isReadingFromCache() || (th instanceof zj1.a)) {
            this.s = true;
        }
    }

    private boolean isBypassingCache() {
        return this.n == this.e;
    }

    private boolean isReadingFromCache() {
        return this.n == this.c;
    }

    private boolean isReadingFromUpstream() {
        return !isReadingFromCache();
    }

    private boolean isWritingToCache() {
        return this.n == this.d;
    }

    private void notifyBytesRead() {
        c cVar = this.g;
        if (cVar == null || this.u <= 0) {
            return;
        }
        cVar.onCachedBytesRead(this.b.getCacheSpace(), this.u);
        this.u = 0L;
    }

    private void notifyCacheIgnored(int i) {
        c cVar = this.g;
        if (cVar != null) {
            cVar.onCacheIgnored(i);
        }
    }

    private void openNextSource(qg3 qg3Var, boolean z2) throws IOException {
        bl1 bl1VarStartReadWrite;
        long jMin;
        qg3 qg3VarBuild;
        hg3 hg3Var;
        String str = (String) x8h.castNonNull(qg3Var.i);
        if (this.t) {
            bl1VarStartReadWrite = null;
        } else if (this.h) {
            try {
                bl1VarStartReadWrite = this.b.startReadWrite(str, this.p, this.q);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            bl1VarStartReadWrite = this.b.startReadWriteNonBlocking(str, this.p, this.q);
        }
        if (bl1VarStartReadWrite == null) {
            hg3Var = this.e;
            qg3VarBuild = qg3Var.buildUpon().setPosition(this.p).setLength(this.q).build();
        } else if (bl1VarStartReadWrite.d) {
            Uri uriFromFile = Uri.fromFile((File) x8h.castNonNull(bl1VarStartReadWrite.e));
            long j = bl1VarStartReadWrite.b;
            long j2 = this.p - j;
            long jMin2 = bl1VarStartReadWrite.c - j2;
            long j3 = this.q;
            if (j3 != -1) {
                jMin2 = Math.min(jMin2, j3);
            }
            qg3VarBuild = qg3Var.buildUpon().setUri(uriFromFile).setUriPositionOffset(j).setPosition(j2).setLength(jMin2).build();
            hg3Var = this.c;
        } else {
            if (bl1VarStartReadWrite.isOpenEnded()) {
                jMin = this.q;
            } else {
                jMin = bl1VarStartReadWrite.c;
                long j4 = this.q;
                if (j4 != -1) {
                    jMin = Math.min(jMin, j4);
                }
            }
            qg3VarBuild = qg3Var.buildUpon().setPosition(this.p).setLength(jMin).build();
            hg3Var = this.d;
            if (hg3Var == null) {
                hg3Var = this.e;
                this.b.releaseHoleSpan(bl1VarStartReadWrite);
                bl1VarStartReadWrite = null;
            }
        }
        this.v = (this.t || hg3Var != this.e) ? Long.MAX_VALUE : this.p + C;
        if (z2) {
            r80.checkState(isBypassingCache());
            if (hg3Var == this.e) {
                return;
            }
            try {
                closeCurrentSource();
            } catch (Throwable th) {
                if (!((bl1) x8h.castNonNull(bl1VarStartReadWrite)).isHoleSpan()) {
                    throw th;
                }
                this.b.releaseHoleSpan(bl1VarStartReadWrite);
                throw th;
            }
        }
        if (bl1VarStartReadWrite != null && bl1VarStartReadWrite.isHoleSpan()) {
            this.r = bl1VarStartReadWrite;
        }
        this.n = hg3Var;
        this.m = qg3VarBuild;
        this.o = 0L;
        long jOpen = hg3Var.open(qg3VarBuild);
        mw2 mw2Var = new mw2();
        if (qg3VarBuild.h == -1 && jOpen != -1) {
            this.q = jOpen;
            mw2.setContentLength(mw2Var, this.p + jOpen);
        }
        if (isReadingFromUpstream()) {
            Uri uri = hg3Var.getUri();
            this.k = uri;
            mw2.setRedirectedUri(mw2Var, qg3Var.a.equals(uri) ? null : this.k);
        }
        if (isWritingToCache()) {
            this.b.applyContentMetadataMutations(str, mw2Var);
        }
    }

    private void setNoBytesRemainingAndMaybeStoreLength(String str) throws IOException {
        this.q = 0L;
        if (isWritingToCache()) {
            mw2 mw2Var = new mw2();
            mw2.setContentLength(mw2Var, this.p);
            this.b.applyContentMetadataMutations(str, mw2Var);
        }
    }

    private int shouldIgnoreCacheForRequest(qg3 qg3Var) {
        if (this.i && this.s) {
            return 0;
        }
        return (this.j && qg3Var.h == -1) ? 1 : -1;
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.c.addTransferListener(zmgVar);
        this.e.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        this.l = null;
        this.k = null;
        this.p = 0L;
        notifyBytesRead();
        try {
            closeCurrentSource();
        } catch (Throwable th) {
            handleBeforeThrow(th);
            throw th;
        }
    }

    public zj1 getCache() {
        return this.b;
    }

    public wk1 getCacheKeyFactory() {
        return this.f;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public Map<String, List<String>> getResponseHeaders() {
        return isReadingFromUpstream() ? this.e.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.k;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        try {
            String strBuildCacheKey = this.f.buildCacheKey(qg3Var);
            qg3 qg3VarBuild = qg3Var.buildUpon().setKey(strBuildCacheKey).build();
            this.l = qg3VarBuild;
            this.k = getRedirectedUriOrDefault(this.b, strBuildCacheKey, qg3VarBuild.a);
            this.p = qg3Var.g;
            int iShouldIgnoreCacheForRequest = shouldIgnoreCacheForRequest(qg3Var);
            boolean z2 = iShouldIgnoreCacheForRequest != -1;
            this.t = z2;
            if (z2) {
                notifyCacheIgnored(iShouldIgnoreCacheForRequest);
            }
            if (this.t) {
                this.q = -1L;
            } else {
                long contentLength = lw2.getContentLength(this.b.getContentMetadata(strBuildCacheKey));
                this.q = contentLength;
                if (contentLength != -1) {
                    long j = contentLength - qg3Var.g;
                    this.q = j;
                    if (j < 0) {
                        throw new ng3(2008);
                    }
                }
            }
            long jMin = qg3Var.h;
            if (jMin != -1) {
                long j2 = this.q;
                if (j2 != -1) {
                    jMin = Math.min(j2, jMin);
                }
                this.q = jMin;
            }
            long j3 = this.q;
            if (j3 > 0 || j3 == -1) {
                openNextSource(qg3VarBuild, false);
            }
            long j4 = qg3Var.h;
            return j4 != -1 ? j4 : this.q;
        } catch (Throwable th) {
            handleBeforeThrow(th);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:9:0x0021, B:11:0x0029, B:14:0x0030, B:16:0x0044, B:18:0x004a, B:19:0x0050, B:21:0x0061, B:22:0x0065, B:24:0x006b, B:26:0x0071, B:28:0x0077, B:29:0x0083, B:35:0x0091), top: B:39:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j;
        if (i2 == 0) {
            return 0;
        }
        if (this.q == 0) {
            return -1;
        }
        qg3 qg3Var = (qg3) r80.checkNotNull(this.l);
        qg3 qg3Var2 = (qg3) r80.checkNotNull(this.m);
        try {
            if (this.p >= this.v) {
                openNextSource(qg3Var, true);
            }
            int i3 = ((hg3) r80.checkNotNull(this.n)).read(bArr, i, i2);
            if (i3 != -1) {
                if (isReadingFromCache()) {
                    this.u += (long) i3;
                }
                long j2 = i3;
                this.p += j2;
                this.o += j2;
                long j3 = this.q;
                if (j3 != -1) {
                    this.q = j3 - j2;
                }
            } else {
                if (!isReadingFromUpstream()) {
                    j = this.q;
                    if (j <= 0) {
                        if (j == -1) {
                        }
                    }
                    closeCurrentSource();
                    openNextSource(qg3Var, false);
                    return read(bArr, i, i2);
                }
                long j4 = qg3Var2.h;
                if (j4 != -1 && this.o >= j4) {
                    j = this.q;
                    if (j <= 0) {
                        if (j == -1) {
                        }
                    }
                    closeCurrentSource();
                    openNextSource(qg3Var, false);
                    return read(bArr, i, i2);
                }
                setNoBytesRemainingAndMaybeStoreLength((String) x8h.castNonNull(qg3Var.i));
            }
            return i3;
        } catch (Throwable th) {
            handleBeforeThrow(th);
            throw th;
        }
    }

    public gk1(zj1 zj1Var, @l1b hg3 hg3Var) {
        this(zj1Var, hg3Var, 0);
    }

    public gk1(zj1 zj1Var, @l1b hg3 hg3Var, int i) {
        this(zj1Var, hg3Var, new qh5(), new fk1(zj1Var, 5242880L), i, null);
    }

    public gk1(zj1 zj1Var, @l1b hg3 hg3Var, hg3 hg3Var2, @l1b gg3 gg3Var, int i, @l1b c cVar) {
        this(zj1Var, hg3Var, hg3Var2, gg3Var, i, cVar, null);
    }

    public gk1(zj1 zj1Var, @l1b hg3 hg3Var, hg3 hg3Var2, @l1b gg3 gg3Var, int i, @l1b c cVar, @l1b wk1 wk1Var) {
        this(zj1Var, hg3Var, hg3Var2, gg3Var, wk1Var, i, null, -1000, cVar);
    }

    private gk1(zj1 zj1Var, @l1b hg3 hg3Var, hg3 hg3Var2, @l1b gg3 gg3Var, @l1b wk1 wk1Var, int i, @l1b muc mucVar, int i2, @l1b c cVar) {
        this.b = zj1Var;
        this.c = hg3Var2;
        this.f = wk1Var == null ? wk1.a : wk1Var;
        this.h = (i & 1) != 0;
        this.i = (i & 2) != 0;
        this.j = (i & 4) != 0;
        if (hg3Var != null) {
            hg3Var = mucVar != null ? new huc(hg3Var, mucVar, i2) : hg3Var;
            this.e = hg3Var;
            this.d = gg3Var != null ? new yyf(hg3Var, gg3Var) : null;
        } else {
            this.e = gfc.b;
            this.d = null;
        }
        this.g = cVar;
    }
}
