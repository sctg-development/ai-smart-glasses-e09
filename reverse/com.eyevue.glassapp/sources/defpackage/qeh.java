package defpackage;

import android.content.Context;
import android.view.Surface;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qeh {
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 3;
    public static final int t = 4;
    public static final int u = 5;
    public static final long v = 50000;
    public final c a;
    public final teh b;
    public final long c;
    public boolean d;
    public long g;
    public boolean j;
    public boolean m;
    public boolean n;
    public boolean o;
    public int e = 0;
    public long f = ij1.b;
    public long h = ij1.b;
    public long i = ij1.b;
    public float k = 1.0f;
    public v22 l = v22.a;

    @Target({ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static class b {
        public long a = ij1.b;
        public long b = ij1.b;

        /* JADX INFO: Access modifiers changed from: private */
        public void reset() {
            this.a = ij1.b;
            this.b = ij1.b;
        }

        public long getEarlyUs() {
            return this.a;
        }

        public long getReleaseTimeNs() {
            return this.b;
        }
    }

    public interface c {
        boolean shouldDropFrame(long j, long j2, boolean z);

        boolean shouldForceReleaseFrame(long j, long j2);

        boolean shouldIgnoreFrame(long j, long j2, long j3, boolean z, boolean z2) throws p15;
    }

    public qeh(Context context, c cVar, long j) {
        this.a = cVar;
        this.c = j;
        this.b = new teh(context);
    }

    private long calculateEarlyTimeUs(long j, long j2, long j3) {
        long j4 = (long) ((j3 - j) / ((double) this.k));
        return this.d ? j4 - (x8h.msToUs(this.l.elapsedRealtime()) - j2) : j4;
    }

    private void lowerFirstFrameState(int i) {
        this.e = Math.min(this.e, i);
    }

    private boolean shouldForceRelease(long j, long j2, long j3) {
        if (this.i != ij1.b && !this.j) {
            return false;
        }
        int i = this.e;
        if (i == 0) {
            return this.d;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return j >= j3;
        }
        if (i != 3) {
            throw new IllegalStateException();
        }
        long jMsToUs = x8h.msToUs(this.l.elapsedRealtime()) - this.g;
        if (!this.d) {
            return false;
        }
        if (!this.o) {
            long j4 = this.f;
            if (j4 == ij1.b || j4 == j) {
                return false;
            }
        }
        return this.a.shouldForceReleaseFrame(j2, jMsToUs);
    }

    public void a() {
        this.o = true;
    }

    public void allowReleaseFirstFrameBeforeStarted() {
        if (this.e == 0) {
            this.e = 1;
        }
    }

    public int getFrameReleaseAction(long j, long j2, long j3, long j4, boolean z, boolean z2, b bVar) throws p15 {
        bVar.reset();
        if (this.d && this.f == ij1.b) {
            this.f = j2;
        }
        if (this.h != j) {
            this.b.onNextFrame(j);
            this.h = j;
        }
        bVar.a = calculateEarlyTimeUs(j2, j3, j);
        if (z && !z2) {
            return 3;
        }
        if (!this.m) {
            this.n = true;
            if (this.a.shouldIgnoreFrame(bVar.a, j2, j3, z2, true)) {
                return 4;
            }
            return (!this.d || bVar.a >= 30000) ? 5 : 3;
        }
        if (shouldForceRelease(j2, bVar.a, j4)) {
            return 0;
        }
        if (!this.d || j2 == this.f) {
            return 5;
        }
        long jNanoTime = this.l.nanoTime();
        bVar.b = this.b.adjustReleaseTime((bVar.a * 1000) + jNanoTime);
        bVar.a = (bVar.b - jNanoTime) / 1000;
        boolean z3 = (this.i == ij1.b || this.j) ? false : true;
        if (this.a.shouldIgnoreFrame(bVar.a, j2, j3, z2, z3)) {
            return 4;
        }
        if (this.a.shouldDropFrame(bVar.a, j3, z2)) {
            return z3 ? 3 : 2;
        }
        return bVar.a > v ? 5 : 1;
    }

    public boolean isReady(boolean z) {
        if (z && (this.e == 3 || (!this.m && this.n))) {
            this.i = ij1.b;
            return true;
        }
        if (this.i == ij1.b) {
            return false;
        }
        if (this.l.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = ij1.b;
        return false;
    }

    public void join(boolean z) {
        this.j = z;
        this.i = this.c > 0 ? this.l.elapsedRealtime() + this.c : ij1.b;
    }

    public boolean onFrameReleasedIsFirstFrame() {
        boolean z = this.e != 3;
        this.e = 3;
        this.g = x8h.msToUs(this.l.elapsedRealtime());
        return z;
    }

    public void onStarted() {
        this.d = true;
        this.g = x8h.msToUs(this.l.elapsedRealtime());
        this.b.onStarted();
    }

    public void onStopped() {
        this.d = false;
        this.i = ij1.b;
        this.b.onStopped();
    }

    public void onStreamChanged(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                throw new IllegalStateException();
            }
            lowerFirstFrameState(2);
        }
    }

    public void reset() {
        this.b.onPositionReset();
        this.h = ij1.b;
        this.f = ij1.b;
        lowerFirstFrameState(1);
        this.i = ij1.b;
    }

    public void setChangeFrameRateStrategy(int i) {
        this.b.setChangeFrameRateStrategy(i);
    }

    public void setClock(v22 v22Var) {
        this.l = v22Var;
    }

    public void setFrameRate(float f) {
        this.b.onFormatChanged(f);
    }

    public void setOutputSurface(@l1b Surface surface) {
        this.m = surface != null;
        this.n = false;
        this.b.onSurfaceChanged(surface);
        lowerFirstFrameState(1);
    }

    public void setPlaybackSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        r80.checkArgument(f > 0.0f);
        if (f == this.k) {
            return;
        }
        this.k = f;
        this.b.onPlaybackSpeed(f);
    }
}
