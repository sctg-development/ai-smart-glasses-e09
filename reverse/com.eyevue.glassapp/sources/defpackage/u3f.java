package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class u3f extends u1 implements Serializable {
    public static final d57 e = new u3f(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public static final class a extends h5 {
        public static final int l = 8;
        public final int d;
        public final int e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;

        public a(int c, int d, long k0, long k1) {
            super(8);
            this.j = 0L;
            this.k = 0L;
            this.d = c;
            this.e = d;
            this.f = 8317987319222330741L ^ k0;
            this.g = 7237128888997146477L ^ k1;
            this.h = 7816392313619706465L ^ k0;
            this.i = 8387220255154660723L ^ k1;
        }

        private void processM(long m) {
            this.i ^= m;
            sipRound(this.d);
            this.f = m ^ this.f;
        }

        private void sipRound(int iterations) {
            for (int i = 0; i < iterations; i++) {
                long j = this.f;
                long j2 = this.g;
                this.f = j + j2;
                this.h += this.i;
                this.g = Long.rotateLeft(j2, 13);
                long jRotateLeft = Long.rotateLeft(this.i, 16);
                long j3 = this.g;
                long j4 = this.f;
                this.g = j3 ^ j4;
                this.i = jRotateLeft ^ this.h;
                long jRotateLeft2 = Long.rotateLeft(j4, 32);
                long j5 = this.h;
                long j6 = this.g;
                this.h = j5 + j6;
                this.f = jRotateLeft2 + this.i;
                this.g = Long.rotateLeft(j6, 17);
                long jRotateLeft3 = Long.rotateLeft(this.i, 21);
                long j7 = this.g;
                long j8 = this.h;
                this.g = j7 ^ j8;
                this.i = jRotateLeft3 ^ this.f;
                this.h = Long.rotateLeft(j8, 32);
            }
        }

        @Override // defpackage.h5
        public b57 a() {
            long j = this.k ^ (this.j << 56);
            this.k = j;
            processM(j);
            this.h ^= 255;
            sipRound(this.e);
            return b57.fromLong(((this.f ^ this.g) ^ this.h) ^ this.i);
        }

        @Override // defpackage.h5
        public void b(ByteBuffer buffer) {
            this.j += 8;
            processM(buffer.getLong());
        }

        @Override // defpackage.h5
        public void c(ByteBuffer buffer) {
            this.j += (long) buffer.remaining();
            int i = 0;
            while (buffer.hasRemaining()) {
                this.k ^= (((long) buffer.get()) & 255) << i;
                i += 8;
            }
        }
    }

    public u3f(int c, int d, long k0, long k1) {
        bqc.checkArgument(c > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", c);
        bqc.checkArgument(d > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", d);
        this.a = c;
        this.b = d;
        this.c = k0;
        this.d = k1;
    }

    @Override // defpackage.d57
    public int bits() {
        return 64;
    }

    public boolean equals(@tv1 Object object) {
        if (!(object instanceof u3f)) {
            return false;
        }
        u3f u3fVar = (u3f) object;
        return this.a == u3fVar.a && this.b == u3fVar.b && this.c == u3fVar.c && this.d == u3fVar.d;
    }

    public int hashCode() {
        return (int) ((((long) ((u3f.class.hashCode() ^ this.a) ^ this.b)) ^ this.c) ^ this.d);
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        return new a(this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "Hashing.sipHash" + this.a + "" + this.b + wja.c + this.c + ", " + this.d + wja.d;
    }
}
