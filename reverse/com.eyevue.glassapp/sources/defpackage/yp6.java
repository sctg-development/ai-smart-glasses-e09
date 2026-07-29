package defpackage;

import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yp6 extends mo0 {
    public final a i;
    public long j;

    public interface a {
        float getGainFactorAtSamplePosition(@nu7(from = 0) long j, @nu7(from = 1) int i);

        long isUnityUntil(@nu7(from = 0) long j, @nu7(from = 1) int i);
    }

    public yp6(a aVar) {
        this.i = (a) r80.checkNotNull(aVar);
    }

    @Override // defpackage.mo0, defpackage.ie0
    public boolean isActive() {
        return (!super.isActive() || Objects.equals(this.b, ie0.a.e) || this.i.isUnityUntil(0L, this.b.a) == Long.MIN_VALUE) ? false : true;
    }

    @Override // defpackage.mo0
    @vn1
    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        int i = aVar.c;
        if (i == 2 || i == 4) {
            return aVar;
        }
        throw new ie0.b("Invalid PCM encoding. Expected 16 bit PCM or float PCM.", aVar);
    }

    @Override // defpackage.mo0
    public void onFlush() {
        this.j = 0L;
    }

    @Override // defpackage.mo0
    public void onReset() {
        this.j = 0L;
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        r80.checkState(!Objects.equals(this.b, ie0.a.e), "Audio processor must be configured and flushed before calling queueInput().");
        if (byteBuffer.hasRemaining()) {
            r80.checkArgument(byteBuffer.remaining() % this.b.d == 0, "Queued an incomplete frame.");
            ByteBuffer byteBufferB = b(byteBuffer.remaining());
            while (byteBuffer.hasRemaining()) {
                float gainFactorAtSamplePosition = this.i.getGainFactorAtSamplePosition(this.j, this.b.a);
                if (gainFactorAtSamplePosition != 1.0f) {
                    int i = 0;
                    while (true) {
                        ie0.a aVar = this.b;
                        if (i >= aVar.b) {
                            this.j++;
                            break;
                        }
                        int i2 = aVar.c;
                        if (i2 == 2) {
                            byteBufferB.putShort((short) (byteBuffer.getShort() * gainFactorAtSamplePosition));
                        } else {
                            if (i2 != 4) {
                                throw new IllegalStateException("Unexpected PCM encoding: " + this.b.c);
                            }
                            byteBufferB.putFloat(byteBuffer.getFloat() * gainFactorAtSamplePosition);
                        }
                        i++;
                    }
                } else {
                    int iLimit = byteBuffer.limit();
                    long jIsUnityUntil = this.i.isUnityUntil(this.j, this.b.a);
                    r80.checkState(jIsUnityUntil != ij1.b, "Expected a valid end boundary for unity region.");
                    if (jIsUnityUntil != Long.MIN_VALUE) {
                        byteBuffer.limit(Math.min(iLimit, ((int) ((jIsUnityUntil - this.j) * ((long) this.b.d))) + byteBuffer.position()));
                    }
                    this.j += (long) (byteBuffer.remaining() / this.b.d);
                    byteBufferB.put(byteBuffer);
                    byteBuffer.limit(iLimit);
                }
            }
            byteBufferB.flip();
        }
    }
}
