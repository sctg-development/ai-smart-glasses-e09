package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class wwe implements rda {
    @l1b
    public abstract ada a(tda tdaVar, ByteBuffer byteBuffer);

    @Override // defpackage.rda
    @l1b
    public final ada decode(tda tdaVar) {
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(tdaVar.d);
        r80.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return a(tdaVar, byteBuffer);
    }
}
