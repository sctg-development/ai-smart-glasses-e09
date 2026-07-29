package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ote extends mo0 {
    public static final long A = 2000000;

    @Deprecated
    public static final long B = 20000;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 3;
    public static final int I = 1000;
    public static final float w = 0.2f;
    public static final int x = 10;
    public static final short y = 1024;
    public static final long z = 100000;
    public final float i;
    public final short j;
    public final int k;
    public final long l;
    public final long m;
    public int n;
    public boolean o;
    public int p;
    public long q;
    public int r;
    public byte[] s;
    public int t;
    public int u;
    public byte[] v;

    public ote() {
        this(100000L, 0.2f, A, 10, y);
    }

    private int alignToBytePerFrameBoundary(int i) {
        int i2 = this.n;
        return (i / i2) * i2;
    }

    private int calculateFadeInPercentage(int i, int i2) {
        int i3 = this.k;
        return i3 + ((((100 - i3) * (i * 1000)) / i2) / 1000);
    }

    private int calculateFadeOutPercentage(int i, int i2) {
        return (((this.k - 100) * ((i * 1000) / i2)) / 1000) + 100;
    }

    private int calculateShortenedSilenceLength(int i) {
        int iDurationUsToFrames = ((durationUsToFrames(this.m) - this.r) * this.n) - (this.s.length / 2);
        r80.checkState(iDurationUsToFrames >= 0);
        return alignToBytePerFrameBoundary(Math.min((i * this.i) + 0.5f, iDurationUsToFrames));
    }

    private int durationUsToFrames(long j) {
        return (int) ((j * ((long) this.b.a)) / 1000000);
    }

    private int findNoiseLimit(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (isNoise(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i = this.n;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    private int findNoisePosition(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (isNoise(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i = this.n;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    private boolean isNoise(byte b, byte b2) {
        return Math.abs(twoByteSampleToInt(b, b2)) > this.j;
    }

    private void modifyVolume(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            return;
        }
        for (int i3 = 0; i3 < i; i3 += 2) {
            sampleIntToTwoBigEndianBytes(bArr, i3, (twoByteSampleToInt(bArr[i3 + 1], bArr[i3]) * (i2 == 0 ? calculateFadeOutPercentage(i3, i - 1) : i2 == 2 ? calculateFadeInPercentage(i3, i - 1) : this.k)) / 100);
        }
    }

    private void output(ByteBuffer byteBuffer) {
        b(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void outputRange(byte[] bArr, int i, int i2) {
        r80.checkArgument(i % this.n == 0, "byteOutput size is not aligned to frame size " + i);
        modifyVolume(bArr, i, i2);
        b(i).put(bArr, 0, i).flip();
    }

    private void outputShortenedSilenceBuffer(boolean z2) {
        int length;
        int iCalculateShortenedSilenceLength;
        int i = this.u;
        byte[] bArr = this.s;
        if (i == bArr.length || z2) {
            if (this.r == 0) {
                if (z2) {
                    outputSilence(i, 3);
                    length = i;
                } else {
                    r80.checkState(i >= bArr.length / 2);
                    length = this.s.length / 2;
                    outputSilence(length, 0);
                }
                iCalculateShortenedSilenceLength = length;
            } else if (z2) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iCalculateShortenedSilenceLength2 = calculateShortenedSilenceLength(length2) + (this.s.length / 2);
                outputSilence(iCalculateShortenedSilenceLength2, 2);
                iCalculateShortenedSilenceLength = iCalculateShortenedSilenceLength2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iCalculateShortenedSilenceLength = calculateShortenedSilenceLength(length);
                outputSilence(iCalculateShortenedSilenceLength, 1);
            }
            r80.checkState(length % this.n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            r80.checkState(i >= iCalculateShortenedSilenceLength);
            this.u -= length;
            int i2 = this.t + length;
            this.t = i2;
            this.t = i2 % this.s.length;
            int i3 = this.r;
            int i4 = this.n;
            this.r = i3 + (iCalculateShortenedSilenceLength / i4);
            this.q += (long) ((length - iCalculateShortenedSilenceLength) / i4);
        }
    }

    private void outputSilence(int i, int i2) {
        if (i == 0) {
            return;
        }
        r80.checkArgument(this.u >= i);
        if (i2 == 2) {
            int i3 = this.t;
            int i4 = this.u;
            int i5 = i3 + i4;
            byte[] bArr = this.s;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, (i3 + i4) - i, this.v, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.v, 0, i);
                } else {
                    int i6 = i - length;
                    System.arraycopy(bArr, bArr.length - i6, this.v, 0, i6);
                    System.arraycopy(this.s, 0, this.v, i6, length);
                }
            }
        } else {
            int i7 = this.t;
            int i8 = i7 + i;
            byte[] bArr2 = this.s;
            if (i8 <= bArr2.length) {
                System.arraycopy(bArr2, i7, this.v, 0, i);
            } else {
                int length2 = bArr2.length - i7;
                System.arraycopy(bArr2, i7, this.v, 0, length2);
                System.arraycopy(this.s, 0, this.v, length2, i - length2);
            }
        }
        r80.checkArgument(i % this.n == 0, "sizeToOutput is not aligned to frame size: " + i);
        r80.checkState(this.t < this.s.length);
        outputRange(this.v, i, i2);
    }

    private void processNoisy(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.s.length));
        int iFindNoiseLimit = findNoiseLimit(byteBuffer);
        if (iFindNoiseLimit == byteBuffer.position()) {
            this.p = 1;
        } else {
            byteBuffer.limit(Math.min(iFindNoiseLimit, byteBuffer.capacity()));
            output(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void sampleIntToTwoBigEndianBytes(byte[] bArr, int i, int i2) {
        if (i2 >= 32767) {
            bArr[i] = -1;
            bArr[i + 1] = 127;
        } else if (i2 <= -32768) {
            bArr[i] = 0;
            bArr[i + 1] = -128;
        } else {
            bArr[i] = (byte) (i2 & 255);
            bArr[i + 1] = (byte) (i2 >> 8);
        }
    }

    private void shortenSilenceSilenceUntilNoise(ByteBuffer byteBuffer) {
        int length;
        int i;
        r80.checkState(this.t < this.s.length);
        int iLimit = byteBuffer.limit();
        int iFindNoisePosition = findNoisePosition(byteBuffer);
        int iPosition = iFindNoisePosition - byteBuffer.position();
        int i2 = this.t;
        int i3 = this.u;
        int i4 = i2 + i3;
        byte[] bArr = this.s;
        if (i4 < bArr.length) {
            length = bArr.length - (i3 + i2);
            i = i2 + i3;
        } else {
            int length2 = i3 - (bArr.length - i2);
            length = i2 - length2;
            i = length2;
        }
        boolean z2 = iFindNoisePosition < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.s, i, iMin);
        int i5 = this.u + iMin;
        this.u = i5;
        r80.checkState(i5 <= this.s.length);
        boolean z3 = z2 && iPosition < length;
        outputShortenedSilenceBuffer(z3);
        if (z3) {
            this.p = 0;
            this.r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int twoByteSampleToInt(byte b, byte b2) {
        return (b << 8) | (b2 & 255);
    }

    public long getSkippedFrames() {
        return this.q;
    }

    @Override // defpackage.mo0, defpackage.ie0
    public boolean isActive() {
        return super.isActive() && this.o;
    }

    @Override // defpackage.mo0
    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        if (aVar.c == 2) {
            return aVar.a == -1 ? ie0.a.e : aVar;
        }
        throw new ie0.b(aVar);
    }

    @Override // defpackage.mo0
    public void onFlush() {
        if (isActive()) {
            this.n = this.b.b * 2;
            int iAlignToBytePerFrameBoundary = alignToBytePerFrameBoundary(durationUsToFrames(this.l) / 2) * 2;
            if (this.s.length != iAlignToBytePerFrameBoundary) {
                this.s = new byte[iAlignToBytePerFrameBoundary];
                this.v = new byte[iAlignToBytePerFrameBoundary];
            }
        }
        this.p = 0;
        this.q = 0L;
        this.r = 0;
        this.t = 0;
        this.u = 0;
    }

    @Override // defpackage.mo0
    public void onQueueEndOfStream() {
        if (this.u > 0) {
            outputShortenedSilenceBuffer(true);
            this.r = 0;
        }
    }

    @Override // defpackage.mo0
    public void onReset() {
        this.o = false;
        byte[] bArr = x8h.f;
        this.s = bArr;
        this.v = bArr;
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i = this.p;
            if (i == 0) {
                processNoisy(byteBuffer);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                shortenSilenceSilenceUntilNoise(byteBuffer);
            }
        }
    }

    public void setEnabled(boolean z2) {
        this.o = z2;
    }

    @Deprecated
    public ote(long j, long j2, short s) {
        this(j, j2 / j, j, 0, s);
    }

    private int alignToBytePerFrameBoundary(float f) {
        return alignToBytePerFrameBoundary((int) f);
    }

    public ote(long j, float f, long j2, int i, short s) {
        boolean z2 = false;
        this.r = 0;
        this.t = 0;
        this.u = 0;
        if (f >= 0.0f && f <= 1.0f) {
            z2 = true;
        }
        r80.checkArgument(z2);
        this.l = j;
        this.i = f;
        this.m = j2;
        this.k = i;
        this.j = s;
        byte[] bArr = x8h.f;
        this.s = bArr;
        this.v = bArr;
    }
}
