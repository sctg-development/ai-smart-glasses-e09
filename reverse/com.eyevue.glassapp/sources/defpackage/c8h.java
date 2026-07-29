package defpackage;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes5.dex */
public class c8h extends x7h {
    public static final ThreadLocal<a> b = ThreadLocal.withInitial(new Supplier() { // from class: z7h
        @Override // java.util.function.Supplier
        public final Object get() {
            return c8h.lambda$static$0();
        }
    });

    public static class a {
        public final CharsetEncoder a;
        public final CharsetDecoder b;
        public CharSequence c = null;
        public ByteBuffer d = null;

        public a() {
            Charset charset = StandardCharsets.UTF_8;
            this.a = charset.newEncoder();
            this.b = charset.newDecoder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a lambda$static$0() {
        return new a();
    }

    @Override // defpackage.x7h
    public String decodeUtf8(ByteBuffer byteBuffer, int i, int i2) {
        CharsetDecoder charsetDecoder = b.get().b;
        charsetDecoder.reset();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i);
        byteBufferDuplicate.limit(i + i2);
        try {
            return charsetDecoder.decode(byteBufferDuplicate).toString();
        } catch (CharacterCodingException e) {
            throw new IllegalArgumentException("Bad encoding", e);
        }
    }

    @Override // defpackage.x7h
    public void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        a aVar = b.get();
        if (aVar.c != charSequence) {
            encodedLength(charSequence);
        }
        byteBuffer.put(aVar.d);
    }

    @Override // defpackage.x7h
    public int encodedLength(CharSequence charSequence) {
        a aVar = b.get();
        int length = (int) (charSequence.length() * aVar.a.maxBytesPerChar());
        ByteBuffer byteBuffer = aVar.d;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            aVar.d = ByteBuffer.allocate(Math.max(128, length));
        }
        aVar.d.clear();
        aVar.c = charSequence;
        CoderResult coderResultEncode = aVar.a.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), aVar.d, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e) {
                throw new IllegalArgumentException("bad character encoding", e);
            }
        }
        aVar.d.flip();
        return aVar.d.remaining();
    }
}
