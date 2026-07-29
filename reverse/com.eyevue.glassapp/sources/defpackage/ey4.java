package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ey4 extends wwe {
    @Override // defpackage.wwe
    public ada a(tda tdaVar, ByteBuffer byteBuffer) {
        return new ada(decode(new o0c(byteBuffer.array(), byteBuffer.limit())));
    }

    public dy4 decode(o0c o0cVar) {
        return new dy4((String) r80.checkNotNull(o0cVar.readNullTerminatedString()), (String) r80.checkNotNull(o0cVar.readNullTerminatedString()), o0cVar.readLong(), o0cVar.readLong(), Arrays.copyOfRange(o0cVar.getData(), o0cVar.getPosition(), o0cVar.limit()));
    }
}
