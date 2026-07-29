package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qs1 extends mo0 {

    @l1b
    public int[] i;

    @l1b
    public int[] j;

    @Override // defpackage.mo0
    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        int[] iArr = this.i;
        if (iArr == null) {
            return ie0.a.e;
        }
        if (!x8h.isEncodingLinearPcm(aVar.c)) {
            throw new ie0.b(aVar);
        }
        boolean z = aVar.b != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= aVar.b) {
                throw new ie0.b("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new ie0.a(aVar.a, iArr.length, aVar.c) : ie0.a.e;
    }

    @Override // defpackage.mo0
    public void onFlush() {
        this.j = this.i;
    }

    @Override // defpackage.mo0
    public void onReset() {
        this.j = null;
        this.i = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) r80.checkNotNull(this.j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferB = b(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                int byteDepth = (x8h.getByteDepth(this.b.c) * i) + iPosition;
                int i2 = this.b.c;
                if (i2 == 2) {
                    byteBufferB.putShort(byteBuffer.getShort(byteDepth));
                } else if (i2 == 3) {
                    byteBufferB.put(byteBuffer.get(byteDepth));
                } else if (i2 == 4) {
                    byteBufferB.putFloat(byteBuffer.getFloat(byteDepth));
                } else if (i2 == 21) {
                    x8h.putInt24(byteBufferB, x8h.getInt24(byteBuffer, byteDepth));
                } else {
                    if (i2 != 22) {
                        if (i2 == 268435456) {
                            byteBufferB.putShort(byteBuffer.getShort(byteDepth));
                        } else if (i2 == 1342177280) {
                            x8h.putInt24(byteBufferB, x8h.getInt24(byteBuffer, byteDepth));
                        } else if (i2 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + this.b.c);
                        }
                    }
                    byteBufferB.putInt(byteBuffer.getInt(byteDepth));
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferB.flip();
    }

    public void setChannelMap(@l1b int[] iArr) {
        this.i = iArr;
    }
}
