package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sbf extends wwe {
    public static final int d = 0;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 255;
    public final o0c a = new o0c();
    public final n0c b = new n0c();
    public tcg c;

    @Override // defpackage.wwe
    public ada a(tda tdaVar, ByteBuffer byteBuffer) {
        ada.a ubfVar;
        tcg tcgVar = this.c;
        if (tcgVar == null || tdaVar.N != tcgVar.getTimestampOffsetUs()) {
            tcg tcgVar2 = new tcg(tdaVar.f);
            this.c = tcgVar2;
            tcgVar2.adjustSampleTimestamp(tdaVar.f - tdaVar.N);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.reset(bArrArray, iLimit);
        this.b.reset(bArrArray, iLimit);
        this.b.skipBits(39);
        long bits = (((long) this.b.readBits(1)) << 32) | ((long) this.b.readBits(32));
        this.b.skipBits(20);
        int bits2 = this.b.readBits(12);
        int bits3 = this.b.readBits(8);
        this.a.skipBytes(14);
        if (bits3 == 0) {
            ubfVar = new ubf();
        } else if (bits3 == 255) {
            ubfVar = quc.a(this.a, bits2, bits);
        } else if (bits3 == 4) {
            ubfVar = vbf.a(this.a);
        } else if (bits3 != 5) {
            ubfVar = bits3 != 6 ? null : mbg.a(this.a, bits, this.c);
        } else {
            ubfVar = tbf.a(this.a, bits, this.c);
        }
        return ubfVar == null ? new ada(new ada.a[0]) : new ada(ubfVar);
    }
}
