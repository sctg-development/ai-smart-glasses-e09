package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ueh {
    public final a a;
    public final qeh b;
    public long k;
    public final qeh.b c = new qeh.b();
    public final dcg<ifh> d = new dcg<>();
    public final dcg<Long> e = new dcg<>();
    public final k79 f = new k79();
    public long g = ij1.b;
    public ifh j = ifh.h;
    public long h = ij1.b;
    public long i = ij1.b;

    public interface a {
        void dropFrame();

        void onVideoSizeChanged(ifh ifhVar);

        void renderFrame(long j, long j2, boolean z);
    }

    public ueh(a aVar, qeh qehVar) {
        this.a = aVar;
        this.b = qehVar;
    }

    private void dropFrame() {
        this.f.remove();
        this.a.dropFrame();
    }

    private static <T> T getLastAndClear(dcg<T> dcgVar) {
        r80.checkArgument(dcgVar.size() > 0);
        while (dcgVar.size() > 1) {
            dcgVar.pollFirst();
        }
        return (T) r80.checkNotNull(dcgVar.pollFirst());
    }

    private boolean maybeUpdateOutputStream(long j) {
        Long lPollFloor = this.e.pollFloor(j);
        if (lPollFloor == null || lPollFloor.longValue() == this.k) {
            return false;
        }
        this.k = lPollFloor.longValue();
        return true;
    }

    private boolean maybeUpdateOutputVideoSize(long j) {
        ifh ifhVarPollFloor = this.d.pollFloor(j);
        if (ifhVarPollFloor == null || ifhVarPollFloor.equals(ifh.h) || ifhVarPollFloor.equals(this.j)) {
            return false;
        }
        this.j = ifhVarPollFloor;
        return true;
    }

    private void renderFrame(boolean z) {
        long jRemove = this.f.remove();
        if (maybeUpdateOutputVideoSize(jRemove)) {
            this.a.onVideoSizeChanged(this.j);
        }
        this.a.renderFrame(z ? v22.a.nanoTime() : this.c.getReleaseTimeNs(), jRemove, this.b.onFrameReleasedIsFirstFrame());
    }

    public void flush() {
        this.f.clear();
        this.g = ij1.b;
        this.h = ij1.b;
        this.i = ij1.b;
        if (this.e.size() > 0) {
            this.k = ((Long) getLastAndClear(this.e)).longValue();
        }
        if (this.d.size() > 0) {
            this.d.add(0L, (ifh) getLastAndClear(this.d));
        }
    }

    public boolean isEnded() {
        long j = this.i;
        return j != ij1.b && this.h == j;
    }

    public void onFrameAvailableForRendering(long j) {
        this.f.add(j);
        this.g = j;
        this.i = ij1.b;
    }

    public void onStreamChanged(int i, long j) {
        if (this.f.isEmpty()) {
            this.b.onStreamChanged(i);
            this.k = j;
        } else {
            dcg<Long> dcgVar = this.e;
            long j2 = this.g;
            dcgVar.add(j2 == ij1.b ? -4611686018427387904L : j2 + 1, Long.valueOf(j));
        }
    }

    public void onVideoSizeChanged(int i, int i2) {
        dcg<ifh> dcgVar = this.d;
        long j = this.g;
        dcgVar.add(j == ij1.b ? 0L : j + 1, new ifh(i, i2));
    }

    public void render(long j, long j2) throws p15 {
        ueh uehVar = this;
        while (!uehVar.f.isEmpty()) {
            long jElement = uehVar.f.element();
            if (uehVar.maybeUpdateOutputStream(jElement)) {
                uehVar.b.onStreamChanged(2);
            }
            int frameReleaseAction = uehVar.b.getFrameReleaseAction(jElement, j, j2, uehVar.k, false, false, uehVar.c);
            if (frameReleaseAction == 0 || frameReleaseAction == 1) {
                uehVar = this;
                uehVar.h = jElement;
                uehVar.renderFrame(frameReleaseAction == 0);
            } else if (frameReleaseAction == 2 || frameReleaseAction == 3) {
                uehVar = this;
                uehVar.h = jElement;
                dropFrame();
            } else if (frameReleaseAction != 4) {
                if (frameReleaseAction != 5) {
                    throw new IllegalStateException(String.valueOf(frameReleaseAction));
                }
                return;
            } else {
                uehVar = this;
                uehVar.h = jElement;
            }
        }
    }

    public void signalEndOfInput() {
        if (this.g == ij1.b) {
            this.g = Long.MIN_VALUE;
            this.h = Long.MIN_VALUE;
        }
        this.i = this.g;
    }
}
