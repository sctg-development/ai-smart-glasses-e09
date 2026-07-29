package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class ku0 extends ak3 {
    public static final int Y = 32;

    @mkh
    public static final int Z = 3072000;
    public long N;
    public int Q;
    public int X;

    public ku0() {
        super(2);
        this.X = 32;
    }

    private boolean canAppendSampleBuffer(ak3 ak3Var) {
        ByteBuffer byteBuffer;
        if (!hasSamples()) {
            return true;
        }
        if (this.Q >= this.X) {
            return false;
        }
        ByteBuffer byteBuffer2 = ak3Var.d;
        return byteBuffer2 == null || (byteBuffer = this.d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean append(ak3 ak3Var) {
        r80.checkArgument(!ak3Var.isEncrypted());
        r80.checkArgument(!ak3Var.hasSupplementalData());
        r80.checkArgument(!ak3Var.isEndOfStream());
        if (!canAppendSampleBuffer(ak3Var)) {
            return false;
        }
        int i = this.Q;
        this.Q = i + 1;
        if (i == 0) {
            this.f = ak3Var.f;
            if (ak3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer = ak3Var.d;
        if (byteBuffer != null) {
            ensureSpaceForWrite(byteBuffer.remaining());
            this.d.put(byteBuffer);
        }
        this.N = ak3Var.f;
        return true;
    }

    @Override // defpackage.ak3, defpackage.le1
    public void clear() {
        super.clear();
        this.Q = 0;
    }

    public long getFirstSampleTimeUs() {
        return this.f;
    }

    public long getLastSampleTimeUs() {
        return this.N;
    }

    public int getSampleCount() {
        return this.Q;
    }

    public boolean hasSamples() {
        return this.Q > 0;
    }

    public void setMaxSampleCount(@nu7(from = 1) int i) {
        r80.checkArgument(i > 0);
        this.X = i;
    }
}
