package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ah1 extends vw5<byte[]> {

    @kya
    public final ByteBuffer b;
    public final int c;

    public class a implements tu2<jq4<byte[]>> {
        public a() {
        }

        @Override // defpackage.tu2
        public void accept(jq4<byte[]> jq4Var) {
            int iMin = Math.min(ah1.this.b.remaining(), ah1.this.c);
            if (iMin == 0) {
                jq4Var.onComplete();
                return;
            }
            byte[] bArr = new byte[iMin];
            ah1.this.b.get(bArr);
            jq4Var.onNext(bArr);
        }
    }

    public ah1(@kya byte[] bArr, int i) {
        if (i > 0) {
            this.b = ByteBuffer.wrap(bArr);
            this.c = i;
        } else {
            throw new IllegalArgumentException("maxBatchSize must be > 0 but found: " + i);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super byte[]> oofVar) {
        vw5.generate(new a()).subscribe(oofVar);
    }
}
