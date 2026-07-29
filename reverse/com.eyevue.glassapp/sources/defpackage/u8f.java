package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class u8f implements ie0 {
    public static final int r = -1;
    public static final float s = 1.0E-4f;
    public static final int t = 1024;
    public final boolean b;
    public int c;
    public float d;
    public float e;
    public ie0.a f;
    public ie0.a g;
    public ie0.a h;
    public ie0.a i;
    public boolean j;

    @l1b
    public t8f k;
    public ByteBuffer l;
    public ShortBuffer m;
    public ByteBuffer n;
    public long o;
    public long p;
    public boolean q;

    public u8f() {
        this(false);
    }

    private boolean areParametersSetToDefaultValues() {
        return Math.abs(this.d - 1.0f) < 1.0E-4f && Math.abs(this.e - 1.0f) < 1.0E-4f && this.g.a == this.f.a;
    }

    @Override // defpackage.ie0
    public ie0.a configure(ie0.a aVar) throws ie0.b {
        if (aVar.c != 2) {
            throw new ie0.b(aVar);
        }
        int i = this.c;
        if (i == -1) {
            i = aVar.a;
        }
        this.f = aVar;
        ie0.a aVar2 = new ie0.a(i, aVar.b, 2);
        this.g = aVar2;
        this.j = true;
        return aVar2;
    }

    @Override // defpackage.ie0
    public void flush() {
        if (isActive()) {
            ie0.a aVar = this.f;
            this.h = aVar;
            ie0.a aVar2 = this.g;
            this.i = aVar2;
            if (this.j) {
                this.k = new t8f(aVar.a, aVar.b, this.d, this.e, aVar2.a);
            } else {
                t8f t8fVar = this.k;
                if (t8fVar != null) {
                    t8fVar.flush();
                }
            }
        }
        this.n = ie0.a;
        this.o = 0L;
        this.p = 0L;
        this.q = false;
    }

    @Override // defpackage.ie0
    public long getDurationAfterProcessorApplied(long j) {
        return getPlayoutDuration(j);
    }

    public long getMediaDuration(long j) {
        if (this.p < 1024) {
            return (long) (((double) this.d) * j);
        }
        long pendingInputBytes = this.o - ((long) ((t8f) r80.checkNotNull(this.k)).getPendingInputBytes());
        int i = this.i.a;
        int i2 = this.h.a;
        return i == i2 ? x8h.scaleLargeTimestamp(j, pendingInputBytes, this.p) : x8h.scaleLargeTimestamp(j, pendingInputBytes * ((long) i), this.p * ((long) i2));
    }

    @Override // defpackage.ie0
    public ByteBuffer getOutput() {
        int outputSize;
        t8f t8fVar = this.k;
        if (t8fVar != null && (outputSize = t8fVar.getOutputSize()) > 0) {
            if (this.l.capacity() < outputSize) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(outputSize).order(ByteOrder.nativeOrder());
                this.l = byteBufferOrder;
                this.m = byteBufferOrder.asShortBuffer();
            } else {
                this.l.clear();
                this.m.clear();
            }
            t8fVar.getOutput(this.m);
            this.p += (long) outputSize;
            this.l.limit(outputSize);
            this.n = this.l;
        }
        ByteBuffer byteBuffer = this.n;
        this.n = ie0.a;
        return byteBuffer;
    }

    public long getPlayoutDuration(long j) {
        if (this.p < 1024) {
            return (long) (j / ((double) this.d));
        }
        long pendingInputBytes = this.o - ((long) ((t8f) r80.checkNotNull(this.k)).getPendingInputBytes());
        int i = this.i.a;
        int i2 = this.h.a;
        return i == i2 ? x8h.scaleLargeTimestamp(j, this.p, pendingInputBytes) : x8h.scaleLargeTimestamp(j, this.p * ((long) i2), pendingInputBytes * ((long) i));
    }

    public long getProcessedInputBytes() {
        return this.o - ((long) ((t8f) r80.checkNotNull(this.k)).getPendingInputBytes());
    }

    @Override // defpackage.ie0
    public boolean isActive() {
        return this.g.a != -1 && (this.b || !areParametersSetToDefaultValues());
    }

    @Override // defpackage.ie0
    public boolean isEnded() {
        t8f t8fVar;
        return this.q && ((t8fVar = this.k) == null || t8fVar.getOutputSize() == 0);
    }

    @Override // defpackage.ie0
    public void queueEndOfStream() {
        t8f t8fVar = this.k;
        if (t8fVar != null) {
            t8fVar.queueEndOfStream();
        }
        this.q = true;
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            t8f t8fVar = (t8f) r80.checkNotNull(this.k);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.o += (long) iRemaining;
            t8fVar.queueInput(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.ie0
    public void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        ie0.a aVar = ie0.a.e;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        this.i = aVar;
        ByteBuffer byteBuffer = ie0.a;
        this.l = byteBuffer;
        this.m = byteBuffer.asShortBuffer();
        this.n = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.o = 0L;
        this.p = 0L;
        this.q = false;
    }

    public void setOutputSampleRateHz(int i) {
        r80.checkArgument(i == -1 || i > 0);
        this.c = i;
    }

    public void setPitch(@it5(from = 0.0d, fromInclusive = false) float f) {
        r80.checkArgument(f > 0.0f);
        if (this.e != f) {
            this.e = f;
            this.j = true;
        }
    }

    public void setSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        r80.checkArgument(f > 0.0f);
        if (this.d != f) {
            this.d = f;
            this.j = true;
        }
    }

    public u8f(boolean z) {
        this.d = 1.0f;
        this.e = 1.0f;
        ie0.a aVar = ie0.a.e;
        this.f = aVar;
        this.g = aVar;
        this.h = aVar;
        this.i = aVar;
        ByteBuffer byteBuffer = ie0.a;
        this.l = byteBuffer;
        this.m = byteBuffer.asShortBuffer();
        this.n = byteBuffer;
        this.c = -1;
        this.b = z;
    }
}
