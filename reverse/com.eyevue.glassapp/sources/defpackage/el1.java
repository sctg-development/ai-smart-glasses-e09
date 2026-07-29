package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class el1 {
    public static final int k = 131072;
    public final gk1 a;
    public final zj1 b;
    public final qg3 c;
    public final String d;
    public final byte[] e;

    @l1b
    public final a f;
    public long g;
    public long h;
    public long i;
    public volatile boolean j;

    public interface a {
        void onProgress(long j, long j2, long j3);
    }

    public el1(gk1 gk1Var, qg3 qg3Var, @l1b byte[] bArr, @l1b a aVar) {
        this.a = gk1Var;
        this.b = gk1Var.getCache();
        this.c = qg3Var;
        this.e = bArr == null ? new byte[131072] : bArr;
        this.f = aVar;
        this.d = gk1Var.getCacheKeyFactory().buildCacheKey(qg3Var);
        this.g = qg3Var.g;
    }

    private long getLength() {
        long j = this.h;
        if (j == -1) {
            return -1L;
        }
        return j - this.c.g;
    }

    private void onNewBytesCached(long j) {
        this.i += j;
        a aVar = this.f;
        if (aVar != null) {
            aVar.onProgress(getLength(), this.i, j);
        }
    }

    private void onRequestEndPosition(long j) {
        if (this.h == j) {
            return;
        }
        this.h = j;
        a aVar = this.f;
        if (aVar != null) {
            aVar.onProgress(getLength(), this.i, 0L);
        }
    }

    private long readBlockToCache(long j, long j2) throws Exception {
        long jOpen;
        boolean z = true;
        boolean z2 = j + j2 == this.h || j2 == -1;
        if (j2 != -1) {
            try {
                jOpen = this.a.open(this.c.buildUpon().setPosition(j).setLength(j2).build());
            } catch (Exception unused) {
                pg3.closeQuietly(this.a);
                z = false;
                jOpen = -1;
            }
        } else {
            z = false;
            jOpen = -1;
        }
        if (!z) {
            throwIfCanceled();
            try {
                jOpen = this.a.open(this.c.buildUpon().setPosition(j).setLength(-1L).build());
            } catch (Exception e) {
                pg3.closeQuietly(this.a);
                throw e;
            }
        }
        if (z2 && jOpen != -1) {
            try {
                onRequestEndPosition(jOpen + j);
            } catch (Exception e2) {
                pg3.closeQuietly(this.a);
                throw e2;
            }
        }
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            throwIfCanceled();
            gk1 gk1Var = this.a;
            byte[] bArr = this.e;
            i = gk1Var.read(bArr, 0, bArr.length);
            if (i != -1) {
                onNewBytesCached(i);
                i2 += i;
            }
        }
        if (z2) {
            onRequestEndPosition(j + ((long) i2));
        }
        this.a.close();
        return i2;
    }

    private void throwIfCanceled() throws InterruptedIOException {
        if (this.j) {
            throw new InterruptedIOException();
        }
    }

    @ayh
    public void cache() throws IOException {
        throwIfCanceled();
        zj1 zj1Var = this.b;
        String str = this.d;
        qg3 qg3Var = this.c;
        this.i = zj1Var.getCachedBytes(str, qg3Var.g, qg3Var.h);
        qg3 qg3Var2 = this.c;
        long j = qg3Var2.h;
        if (j != -1) {
            this.h = qg3Var2.g + j;
        } else {
            long contentLength = lw2.getContentLength(this.b.getContentMetadata(this.d));
            if (contentLength == -1) {
                contentLength = -1;
            }
            this.h = contentLength;
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.onProgress(getLength(), this.i, 0L);
        }
        while (true) {
            long j2 = this.h;
            if (j2 != -1 && this.g >= j2) {
                return;
            }
            throwIfCanceled();
            long j3 = this.h;
            long cachedLength = this.b.getCachedLength(this.d, this.g, j3 == -1 ? Long.MAX_VALUE : j3 - this.g);
            if (cachedLength > 0) {
                this.g += cachedLength;
            } else {
                long j4 = -cachedLength;
                if (j4 == Long.MAX_VALUE) {
                    j4 = -1;
                }
                long j5 = this.g;
                this.g = j5 + readBlockToCache(j5, j4);
            }
        }
    }

    public void cancel() {
        this.j = true;
    }
}
