package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class en {

    public class a extends en {
        public final /* synthetic */ ByteBuffer a;

        public a(final ByteBuffer val$buffer) {
            this.a = val$buffer;
        }

        @Override // defpackage.en
        public byte[] array() {
            return this.a.array();
        }

        @Override // defpackage.en
        public int arrayOffset() {
            return this.a.arrayOffset();
        }

        @Override // defpackage.en
        public boolean hasArray() {
            return this.a.hasArray();
        }

        @Override // defpackage.en
        public boolean hasNioBuffer() {
            return true;
        }

        @Override // defpackage.en
        public int limit() {
            return this.a.limit();
        }

        @Override // defpackage.en
        public ByteBuffer nioBuffer() {
            return this.a;
        }

        @Override // defpackage.en
        public int position() {
            return this.a.position();
        }

        @Override // defpackage.en
        public int remaining() {
            return this.a.remaining();
        }

        @Override // defpackage.en
        public en position(int position) {
            w58.e(this.a, position);
            return this;
        }
    }

    public class b extends en {
        public int a;
        public final /* synthetic */ byte[] b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public b(final byte[] val$bytes, final int val$offset, final int val$length) {
            this.b = val$bytes;
            this.c = val$offset;
            this.d = val$length;
        }

        @Override // defpackage.en
        public byte[] array() {
            return this.b;
        }

        @Override // defpackage.en
        public int arrayOffset() {
            return this.c;
        }

        @Override // defpackage.en
        public boolean hasArray() {
            return true;
        }

        @Override // defpackage.en
        public boolean hasNioBuffer() {
            return false;
        }

        @Override // defpackage.en
        public int limit() {
            return this.d;
        }

        @Override // defpackage.en
        public ByteBuffer nioBuffer() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.en
        public int position() {
            return this.a;
        }

        @Override // defpackage.en
        public int remaining() {
            return this.d - this.a;
        }

        @Override // defpackage.en
        public en position(int position) {
            if (position >= 0 && position <= this.d) {
                this.a = position;
                return this;
            }
            throw new IllegalArgumentException("Invalid position: " + position);
        }
    }

    public static en wrap(byte[] bytes) {
        return wrapNoCheck(bytes, 0, bytes.length);
    }

    private static en wrapNoCheck(final byte[] bytes, final int offset, final int length) {
        return new b(bytes, offset, length);
    }

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasArray();

    public abstract boolean hasNioBuffer();

    public abstract int limit();

    public abstract ByteBuffer nioBuffer();

    public abstract int position();

    @xn1
    public abstract en position(int position);

    public abstract int remaining();

    public static en wrap(final byte[] bytes, final int offset, final int length) {
        if (offset < 0 || length < 0 || offset + length > bytes.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bytes.length), Integer.valueOf(offset), Integer.valueOf(length)));
        }
        return wrapNoCheck(bytes, offset, length);
    }

    public static en wrap(final ByteBuffer buffer) {
        bx7.b(buffer, "buffer");
        return new a(buffer);
    }
}
