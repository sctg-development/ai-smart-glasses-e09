package defpackage;

import com.iflytek.aikit.core.AiHelper;
import java.nio.BufferOverflowException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nUuidJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n1#1,257:1\n257#1:258\n257#1:259\n257#1:260\n257#1:261\n257#1:262\n257#1:263\n257#1:264\n257#1:265\n*S KotlinDebug\n*F\n+ 1 UuidJVM.kt\nkotlin/uuid/UuidKt__UuidJVMKt\n*L\n119#1:258\n120#1:259\n164#1:260\n165#1:261\n204#1:262\n205#1:263\n251#1:264\n252#1:265\n*E\n"})
public class t9h {
    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final p9h getUuid(@dza ByteBuffer byteBuffer) {
        t08.checkNotNullParameter(byteBuffer, "<this>");
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferUnderflowException();
        }
        long jReverseBytes = byteBuffer.getLong();
        long jReverseBytes2 = byteBuffer.getLong();
        if (t08.areEqual(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
            jReverseBytes = Long.reverseBytes(jReverseBytes);
            jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
        }
        return p9h.c.fromLongs(jReverseBytes, jReverseBytes2);
    }

    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final ByteBuffer putUuid(@dza ByteBuffer byteBuffer, @dza p9h p9hVar) {
        ByteBuffer byteBufferPutLong;
        t08.checkNotNullParameter(byteBuffer, "<this>");
        t08.checkNotNullParameter(p9hVar, "uuid");
        long mostSignificantBits = p9hVar.getMostSignificantBits();
        long leastSignificantBits = p9hVar.getLeastSignificantBits();
        if (byteBuffer.position() + 15 >= byteBuffer.limit()) {
            throw new BufferOverflowException();
        }
        if (t08.areEqual(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
            byteBuffer.putLong(mostSignificantBits);
            byteBufferPutLong = byteBuffer.putLong(leastSignificantBits);
        } else {
            byteBuffer.putLong(Long.reverseBytes(mostSignificantBits));
            byteBufferPutLong = byteBuffer.putLong(Long.reverseBytes(leastSignificantBits));
        }
        t08.checkNotNullExpressionValue(byteBufferPutLong, "toLongs(...)");
        return byteBufferPutLong;
    }

    public static final long reverseBytes(long j) {
        return Long.reverseBytes(j);
    }

    @t65
    @dza
    public static final p9h secureRandomUuid() {
        byte[] bArr = new byte[16];
        fbe.a.getInstance().nextBytes(bArr);
        return u9h.uuidFromRandomBytes(bArr);
    }

    @t65
    @dza
    public static final Object serializedUuid(@dza p9h p9hVar) {
        t08.checkNotNullParameter(p9hVar, "uuid");
        return new v9h(p9hVar.getMostSignificantBits(), p9hVar.getLeastSignificantBits());
    }

    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final UUID toJavaUuid(@dza p9h p9hVar) {
        t08.checkNotNullParameter(p9hVar, "<this>");
        return new UUID(p9hVar.getMostSignificantBits(), p9hVar.getLeastSignificantBits());
    }

    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final p9h toKotlinUuid(@dza UUID uuid) {
        t08.checkNotNullParameter(uuid, "<this>");
        return p9h.c.fromLongs(uuid.getMostSignificantBits(), uuid.getLeastSignificantBits());
    }

    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final p9h getUuid(@dza ByteBuffer byteBuffer, int i) {
        t08.checkNotNullParameter(byteBuffer, "<this>");
        if (i >= 0) {
            if (i + 15 < byteBuffer.limit()) {
                long jReverseBytes = byteBuffer.getLong(i);
                long jReverseBytes2 = byteBuffer.getLong(i + 8);
                if (t08.areEqual(byteBuffer.order(), ByteOrder.LITTLE_ENDIAN)) {
                    jReverseBytes = Long.reverseBytes(jReverseBytes);
                    jReverseBytes2 = Long.reverseBytes(jReverseBytes2);
                }
                return p9h.c.fromLongs(jReverseBytes, jReverseBytes2);
            }
            throw new IndexOutOfBoundsException("Not enough bytes to read a uuid at index: " + i + ", with limit: " + byteBuffer.limit() + ' ');
        }
        throw new IndexOutOfBoundsException("Negative index: " + i);
    }

    @t65
    @dza
    @nxe(version = AiHelper.i)
    public static final ByteBuffer putUuid(@dza ByteBuffer byteBuffer, int i, @dza p9h p9hVar) {
        ByteBuffer byteBufferPutLong;
        t08.checkNotNullParameter(byteBuffer, "<this>");
        t08.checkNotNullParameter(p9hVar, "uuid");
        long mostSignificantBits = p9hVar.getMostSignificantBits();
        long leastSignificantBits = p9hVar.getLeastSignificantBits();
        if (i >= 0) {
            if (i + 15 < byteBuffer.limit()) {
                if (t08.areEqual(byteBuffer.order(), ByteOrder.BIG_ENDIAN)) {
                    byteBuffer.putLong(i, mostSignificantBits);
                    byteBufferPutLong = byteBuffer.putLong(i + 8, leastSignificantBits);
                } else {
                    byteBuffer.putLong(i, Long.reverseBytes(mostSignificantBits));
                    byteBufferPutLong = byteBuffer.putLong(i + 8, Long.reverseBytes(leastSignificantBits));
                }
                t08.checkNotNullExpressionValue(byteBufferPutLong, "toLongs(...)");
                return byteBufferPutLong;
            }
            throw new IndexOutOfBoundsException("Not enough capacity to write a uuid at index: " + i + ", with limit: " + byteBuffer.limit() + ' ');
        }
        throw new IndexOutOfBoundsException("Negative index: " + i);
    }
}
