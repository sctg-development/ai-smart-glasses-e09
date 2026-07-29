package defpackage;

import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "UUIDUtil")
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class lzg {
    @dza
    public static final UUID convertByteToUUID(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "bytes");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    @dza
    public static final byte[] convertUUIDToByte(@dza UUID uuid) {
        t08.checkNotNullParameter(uuid, "uuid");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        t08.checkNotNullExpressionValue(bArrArray, "buffer.array()");
        return bArrArray;
    }
}
