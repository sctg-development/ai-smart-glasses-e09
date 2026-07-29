package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yj3 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    private void addVideoFrameProcessingOffsets(long j, int i) {
        this.k += j;
        this.l += i;
    }

    public void addVideoFrameProcessingOffset(long j) {
        addVideoFrameProcessingOffsets(j, 1);
    }

    public synchronized void ensureUpdated() {
    }

    public void merge(yj3 yj3Var) {
        this.a += yj3Var.a;
        this.b += yj3Var.b;
        this.c += yj3Var.c;
        this.d += yj3Var.d;
        this.e += yj3Var.e;
        this.f += yj3Var.f;
        this.g += yj3Var.g;
        this.h += yj3Var.h;
        this.i = Math.max(this.i, yj3Var.i);
        this.j += yj3Var.j;
        addVideoFrameProcessingOffsets(yj3Var.k, yj3Var.l);
    }

    public String toString() {
        return x8h.formatInvariant("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j), Long.valueOf(this.k), Integer.valueOf(this.l));
    }
}
