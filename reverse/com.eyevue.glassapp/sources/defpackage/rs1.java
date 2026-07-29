package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rs1 extends mo0 {
    public final SparseArray<ss1> i = new SparseArray<>();

    @Override // defpackage.mo0
    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        if (aVar.c != 2) {
            throw new ie0.b(aVar);
        }
        ss1 ss1Var = this.i.get(aVar.b);
        if (ss1Var != null) {
            return ss1Var.isIdentity() ? ie0.a.e : new ie0.a(aVar.a, ss1Var.getOutputChannelCount(), 2);
        }
        throw new ie0.b("No mixing matrix for input channel count", aVar);
    }

    public void putChannelMixingMatrix(ss1 ss1Var) {
        this.i.put(ss1Var.getInputChannelCount(), ss1Var);
    }

    @Override // defpackage.ie0
    public void queueInput(ByteBuffer byteBuffer) {
        ss1 ss1Var = (ss1) r80.checkStateNotNull(this.i.get(this.b.b));
        int iRemaining = byteBuffer.remaining() / this.b.d;
        ByteBuffer byteBufferB = b(this.c.d * iRemaining);
        md0.mix(byteBuffer, this.b, byteBufferB, this.c, ss1Var, iRemaining, false, true);
        byteBufferB.flip();
    }
}
