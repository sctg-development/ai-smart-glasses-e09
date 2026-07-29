package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class a21 implements Runnable {

    @mkh
    public static final String F = "PreFillRunner";
    public static final long L = 32;
    public static final long M = 40;
    public static final int N = 4;
    public boolean C;
    public final y11 a;
    public final eaa b;
    public final uoc c;
    public final a d;
    public final Set<voc> e;
    public final Handler f;
    public long m;
    public static final a H = new a();
    public static final long Q = TimeUnit.SECONDS.toMillis(1);

    @mkh
    public static class a {
        public long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    public static final class b implements md8 {
        @Override // defpackage.md8
        public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a21(y11 y11Var, eaa eaaVar, uoc uocVar) {
        this(y11Var, eaaVar, uocVar, H, new Handler(Looper.getMainLooper()));
    }

    private long getFreeMemoryCacheBytes() {
        return this.b.getMaxSize() - this.b.getCurrentSize();
    }

    private long getNextDelay() {
        long j = this.m;
        this.m = Math.min(4 * j, Q);
        return j;
    }

    private boolean isGcDetected(long j) {
        return this.d.a() - j >= 32;
    }

    @mkh
    public boolean a() {
        Bitmap bitmapCreateBitmap;
        long jA = this.d.a();
        while (!this.c.isEmpty() && !isGcDetected(jA)) {
            voc vocVarRemove = this.c.remove();
            if (this.e.contains(vocVarRemove)) {
                bitmapCreateBitmap = Bitmap.createBitmap(vocVarRemove.d(), vocVarRemove.b(), vocVarRemove.a());
            } else {
                this.e.add(vocVarRemove);
                bitmapCreateBitmap = this.a.getDirty(vocVarRemove.d(), vocVarRemove.b(), vocVarRemove.a());
            }
            int bitmapByteSize = z8h.getBitmapByteSize(bitmapCreateBitmap);
            if (getFreeMemoryCacheBytes() >= bitmapByteSize) {
                this.b.put(new b(), c21.obtain(bitmapCreateBitmap, this.a));
            } else {
                this.a.put(bitmapCreateBitmap);
            }
            if (Log.isLoggable(F, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("allocated [");
                sb.append(vocVarRemove.d());
                sb.append("x");
                sb.append(vocVarRemove.b());
                sb.append("] ");
                sb.append(vocVarRemove.a());
                sb.append(" size: ");
                sb.append(bitmapByteSize);
            }
        }
        return (this.C || this.c.isEmpty()) ? false : true;
    }

    public void cancel() {
        this.C = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f.postDelayed(this, getNextDelay());
        }
    }

    @mkh
    public a21(y11 y11Var, eaa eaaVar, uoc uocVar, a aVar, Handler handler) {
        this.e = new HashSet();
        this.m = 40L;
        this.a = y11Var;
        this.b = eaaVar;
        this.c = uocVar;
        this.d = aVar;
        this.f = handler;
    }
}
