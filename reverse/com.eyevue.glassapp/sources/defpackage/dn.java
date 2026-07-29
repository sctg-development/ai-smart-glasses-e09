package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class dn {

    public class a extends dn {
        public final /* synthetic */ ByteBuffer a;

        public a(final ByteBuffer val$buffer) {
            this.a = val$buffer;
        }

        @Override // defpackage.dn
        public byte[] array() {
            return this.a.array();
        }

        @Override // defpackage.dn
        public int arrayOffset() {
            return this.a.arrayOffset();
        }

        @Override // defpackage.dn
        public boolean hasArray() {
            return this.a.hasArray();
        }

        @Override // defpackage.dn
        public boolean hasNioBuffer() {
            return true;
        }

        @Override // defpackage.dn
        public int limit() {
            return this.a.limit();
        }

        @Override // defpackage.dn
        public ByteBuffer nioBuffer() {
            return this.a;
        }

        @Override // defpackage.dn
        public int position() {
            return this.a.position();
        }

        @Override // defpackage.dn
        public int remaining() {
            return this.a.remaining();
        }

        @Override // defpackage.dn
        public dn position(int position) {
            v58.e(this.a, position);
            return this;
        }
    }

    public class b extends dn {
        public int a;
        public final /* synthetic */ byte[] b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        public b(final byte[] val$bytes, final int val$offset, final int val$length) {
            this.b = val$bytes;
            this.c = val$offset;
            this.d = val$length;
        }

        @Override // defpackage.dn
        public byte[] array() {
            return this.b;
        }

        @Override // defpackage.dn
        public int arrayOffset() {
            return this.c;
        }

        @Override // defpackage.dn
        public boolean hasArray() {
            return true;
        }

        @Override // defpackage.dn
        public boolean hasNioBuffer() {
            return false;
        }

        @Override // defpackage.dn
        public int limit() {
            return this.d;
        }

        @Override // defpackage.dn
        public ByteBuffer nioBuffer() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.dn
        public int position() {
            return this.a;
        }

        @Override // defpackage.dn
        public int remaining() {
            return this.d - this.a;
        }

        @Override // defpackage.dn
        public dn position(int position) {
            if (position >= 0 && position <= this.d) {
                this.a = position;
                return this;
            }
            throw new IllegalArgumentException("Invalid position: " + position);
        }
    }

    public static dn wrap(byte[] bytes) {
        return wrapNoCheck(bytes, 0, bytes.length);
    }

    private static dn wrapNoCheck(final byte[] bytes, final int offset, final int length) {
        return new b(bytes, offset, length);
    }

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasArray();

    public abstract boolean hasNioBuffer();

    public abstract int limit();

    public abstract ByteBuffer nioBuffer();

    public abstract int position();

    @wn1
    public abstract dn position(int position);

    public abstract int remaining();

    public static dn wrap(final byte[] bytes, final int offset, final int length) {
        if (offset < 0 || length < 0 || offset + length > bytes.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bytes.length), Integer.valueOf(offset), Integer.valueOf(length)));
        }
        return wrapNoCheck(bytes, offset, length);
    }

    public static dn wrap(final ByteBuffer buffer) {
        cx7.b(buffer, "buffer");
        return new a(buffer);
    }
}
