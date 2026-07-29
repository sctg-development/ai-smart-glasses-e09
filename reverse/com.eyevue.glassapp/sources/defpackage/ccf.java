package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ccf implements vn0 {
    public final yn0 b;
    public final int c;
    public final long d;
    public final v22 e;
    public final xn0.a.C0776a f;
    public int g;
    public long h;
    public long i;
    public long j;
    public long k;
    public int l;
    public long m;

    public static class b {
        public int b;
        public long c;
        public yn0 a = new a5f();
        public v22 d = v22.a;

        public ccf build() {
            return new ccf(this);
        }

        @vn1
        @mkh
        public b e(v22 v22Var) {
            this.d = v22Var;
            return this;
        }

        @vn1
        public b setBandwidthStatistic(yn0 yn0Var) {
            r80.checkNotNull(yn0Var);
            this.a = yn0Var;
            return this;
        }

        @vn1
        public b setMinBytesTransferred(long j) {
            r80.checkArgument(j >= 0);
            this.c = j;
            return this;
        }

        @vn1
        public b setMinSamples(int i) {
            r80.checkArgument(i >= 0);
            this.b = i;
            return this;
        }
    }

    private void maybeNotifyBandwidthSample(int i, long j, long j2) {
        if (j2 != Long.MIN_VALUE) {
            if (i == 0 && j == 0 && j2 == this.k) {
                return;
            }
            this.k = j2;
            this.f.bandwidthSample(i, j, j2);
        }
    }

    @Override // defpackage.vn0
    public void addEventListener(Handler handler, xn0.a aVar) {
        this.f.addListener(handler, aVar);
    }

    @Override // defpackage.vn0
    public long getBandwidthEstimate() {
        return this.j;
    }

    @Override // defpackage.vn0
    public void onBytesTransferred(hg3 hg3Var, int i) {
        long j = i;
        this.i += j;
        this.m += j;
    }

    @Override // defpackage.vn0
    public void onNetworkTypeChange(long j) {
        long jElapsedRealtime = this.e.elapsedRealtime();
        maybeNotifyBandwidthSample(this.g > 0 ? (int) (jElapsedRealtime - this.h) : 0, this.i, j);
        this.b.reset();
        this.j = Long.MIN_VALUE;
        this.h = jElapsedRealtime;
        this.i = 0L;
        this.l = 0;
        this.m = 0L;
    }

    @Override // defpackage.vn0
    public void onTransferEnd(hg3 hg3Var) {
        r80.checkState(this.g > 0);
        long jElapsedRealtime = this.e.elapsedRealtime();
        long j = (int) (jElapsedRealtime - this.h);
        if (j > 0) {
            this.b.addSample(this.i, 1000 * j);
            int i = this.l + 1;
            this.l = i;
            if (i > this.c && this.m > this.d) {
                this.j = this.b.getBandwidthEstimate();
            }
            maybeNotifyBandwidthSample((int) j, this.i, this.j);
            this.h = jElapsedRealtime;
            this.i = 0L;
        }
        this.g--;
    }

    @Override // defpackage.vn0
    public void onTransferInitializing(hg3 hg3Var) {
    }

    @Override // defpackage.vn0
    public void onTransferStart(hg3 hg3Var) {
        if (this.g == 0) {
            this.h = this.e.elapsedRealtime();
        }
        this.g++;
    }

    @Override // defpackage.vn0
    public void removeEventListener(xn0.a aVar) {
        this.f.removeListener(aVar);
    }

    private ccf(b bVar) {
        this.b = bVar.a;
        this.c = bVar.b;
        this.d = bVar.c;
        this.e = bVar.d;
        this.f = new xn0.a.C0776a();
        this.j = Long.MIN_VALUE;
        this.k = Long.MIN_VALUE;
    }
}
