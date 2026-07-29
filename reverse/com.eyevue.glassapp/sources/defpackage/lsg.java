package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lsg extends mo0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m = x8h.f;
    public int n;
    public long o;

    @Override // defpackage.ie0
    public long getDurationAfterProcessorApplied(long j) {
        return j - x8h.sampleCountToDurationUs(this.j + this.i, this.b.a);
    }

    @Override // defpackage.mo0, defpackage.ie0
    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.n) > 0) {
            b(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.getOutput();
    }

    public long getTrimmedFrameCount() {
        return this.o;
    }

    @Override // defpackage.mo0, defpackage.ie0
    public boolean isEnded() {
        return super.isEnded() && this.n == 0;
    }

    @Override // defpackage.mo0
    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        if (!x8h.isEncodingLinearPcm(aVar.c)) {
            throw new ie0.b(aVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? ie0.a.e : aVar;
    }

    @Override // defpackage.mo0
    public void onFlush() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.mo0
    public void onQueueEndOfStream() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.mo0
    public void onReset() {
        this.m = x8h.f;
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferB = b(length);
        int iConstrainValue = x8h.constrainValue(length, 0, this.n);
        byteBufferB.put(this.m, 0, iConstrainValue);
        int iConstrainValue2 = x8h.constrainValue(length - iConstrainValue, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iConstrainValue2);
        byteBufferB.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iConstrainValue2;
        int i4 = this.n - iConstrainValue;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iConstrainValue, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferB.flip();
    }

    public void resetTrimmedFrameCount() {
        this.o = 0L;
    }

    public void setTrimFrameCount(int i, int i2) {
        this.i = i;
        this.j = i2;
    }
}
