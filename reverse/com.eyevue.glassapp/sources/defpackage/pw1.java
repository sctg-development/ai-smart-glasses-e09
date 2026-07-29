package defpackage;

import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class pw1 extends u1 implements Serializable {
    private static final long serialVersionUID = 0;
    public final dm7<? extends Checksum> a;
    public final int b;
    public final String c;

    public final class b extends m0 {
        public final Checksum b;

        @Override // defpackage.m0
        public void a(byte b) {
            this.b.update(b);
        }

        @Override // defpackage.m0
        public void d(byte[] bytes, int off, int len) {
            this.b.update(bytes, off, len);
        }

        @Override // defpackage.o57
        public b57 hash() {
            long value = this.b.getValue();
            return pw1.this.b == 32 ? b57.fromInt((int) value) : b57.fromLong(value);
        }

        private b(Checksum checksum) {
            this.b = (Checksum) bqc.checkNotNull(checksum);
        }
    }

    public pw1(dm7<? extends Checksum> checksumSupplier, int bits, String toString) {
        this.a = (dm7) bqc.checkNotNull(checksumSupplier);
        bqc.checkArgument(bits == 32 || bits == 64, "bits (%s) must be either 32 or 64", bits);
        this.b = bits;
        this.c = (String) bqc.checkNotNull(toString);
    }

    @Override // defpackage.d57
    public int bits() {
        return this.b;
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        return new b(this.a.get());
    }

    public String toString() {
        return this.c;
    }
}
