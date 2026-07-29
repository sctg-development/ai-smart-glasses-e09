package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fhb {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 5;
    public static final int e = 6;
    public static final int f = 15;

    public static final class b {
        public static final int b = 4;
        public static final int c = 0;
        public static final int d = 2;
        public static final int e = 3;
        public final boolean a;

        private b(e eVar, d dVar) throws c {
            int i = dVar.a;
            r80.checkArgument(i == 6 || i == 3);
            byte[] bArr = new byte[Math.min(4, dVar.b.remaining())];
            dVar.b.asReadOnlyBuffer().get(bArr);
            n0c n0cVar = new n0c(bArr);
            fhb.throwWhenFeatureRequired(eVar.a);
            if (n0cVar.readBit()) {
                this.a = false;
                return;
            }
            int bits = n0cVar.readBits(2);
            boolean bit = n0cVar.readBit();
            fhb.throwWhenFeatureRequired(eVar.b);
            if (!bit) {
                this.a = true;
                return;
            }
            boolean bit2 = (bits == 3 || bits == 0) ? true : n0cVar.readBit();
            n0cVar.skipBit();
            fhb.throwWhenFeatureRequired(!eVar.d);
            if (n0cVar.readBit()) {
                fhb.throwWhenFeatureRequired(!eVar.e);
                n0cVar.skipBit();
            }
            fhb.throwWhenFeatureRequired(eVar.c);
            if (bits != 3) {
                n0cVar.skipBit();
            }
            n0cVar.skipBits(eVar.f);
            if (bits != 2 && bits != 0 && !bit2) {
                n0cVar.skipBits(3);
            }
            this.a = ((bits == 3 || bits == 0) ? 255 : n0cVar.readBits(8)) != 0;
        }

        @l1b
        public static b parse(e eVar, d dVar) {
            try {
                return new b(eVar, dVar);
            } catch (c unused) {
                return null;
            }
        }

        public boolean isDependedOn() {
            return this.a;
        }
    }

    public static class c extends Exception {
        private c() {
        }
    }

    public static final class d {
        public final int a;
        public final ByteBuffer b;

        private d(int i, ByteBuffer byteBuffer) {
            this.a = i;
            this.b = byteBuffer;
        }
    }

    public static final class e {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;
        public final boolean o;
        public final boolean p;
        public final int q;
        public final byte r;
        public final byte s;
        public final byte t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private e(d dVar) throws c {
            int bits;
            int bits2;
            boolean bit;
            ?? r8;
            r80.checkArgument(dVar.a == 1);
            byte[] bArr = new byte[dVar.b.remaining()];
            dVar.b.asReadOnlyBuffer().get(bArr);
            n0c n0cVar = new n0c(bArr);
            this.g = n0cVar.readBits(3);
            n0cVar.skipBit();
            boolean bit2 = n0cVar.readBit();
            this.a = bit2;
            if (bit2) {
                bits2 = n0cVar.readBits(5);
                this.b = false;
                this.j = false;
                r8 = 0;
                bits = 0;
            } else {
                if (n0cVar.readBit()) {
                    skipTimingInfo(n0cVar);
                    boolean bit3 = n0cVar.readBit();
                    this.b = bit3;
                    if (bit3) {
                        n0cVar.skipBits(47);
                    }
                } else {
                    this.b = false;
                }
                this.j = n0cVar.readBit();
                int bits3 = n0cVar.readBits(5);
                int bits4 = 0;
                int i = 0;
                boolean z = false;
                bits = 0;
                while (i <= bits3) {
                    n0cVar.skipBits(12);
                    if (i == 0) {
                        bits4 = n0cVar.readBits(5);
                        if (bits4 > 7) {
                            bit = z;
                            bit = n0cVar.readBit();
                        }
                    } else if (n0cVar.readBits(5) > 7) {
                        bit = z;
                        n0cVar.skipBit();
                        bit = z;
                    }
                    bit = z;
                    bit = z;
                    if (this.b) {
                        n0cVar.skipBit();
                    }
                    if (this.j && n0cVar.readBit()) {
                        if (i == 0) {
                            bits = n0cVar.readBits(4);
                        } else {
                            n0cVar.skipBits(4);
                        }
                    }
                    i++;
                    z = bit;
                }
                bits2 = bits4;
                r8 = z;
            }
            int bits5 = n0cVar.readBits(4);
            int bits6 = n0cVar.readBits(4);
            n0cVar.skipBits(bits5 + 1);
            n0cVar.skipBits(bits6 + 1);
            if (this.a) {
                this.c = false;
            } else {
                this.c = n0cVar.readBit();
            }
            if (this.c) {
                n0cVar.skipBits(4);
                n0cVar.skipBits(3);
            }
            n0cVar.skipBits(3);
            if (this.a) {
                this.e = true;
                this.d = true;
                this.f = 0;
            } else {
                n0cVar.skipBits(4);
                boolean bit4 = n0cVar.readBit();
                if (bit4) {
                    n0cVar.skipBits(2);
                }
                if (n0cVar.readBit()) {
                    this.d = true;
                } else {
                    this.d = n0cVar.readBit();
                }
                if (!this.d || n0cVar.readBit()) {
                    this.e = true;
                } else {
                    this.e = n0cVar.readBit();
                }
                if (bit4) {
                    this.f = n0cVar.readBits(3) + 1;
                } else {
                    this.f = 0;
                }
            }
            this.h = bits2;
            this.i = r8;
            this.k = bits;
            n0cVar.skipBits(3);
            boolean bit5 = n0cVar.readBit();
            this.l = bit5;
            if (this.g == 2 && bit5) {
                this.m = n0cVar.readBit();
            } else {
                this.m = false;
            }
            if (this.g != 1) {
                this.n = n0cVar.readBit();
            } else {
                this.n = false;
            }
            if (n0cVar.readBit()) {
                this.r = (byte) n0cVar.readBits(8);
                this.s = (byte) n0cVar.readBits(8);
                this.t = (byte) n0cVar.readBits(8);
            } else {
                this.r = (byte) 0;
                this.s = (byte) 0;
                this.t = (byte) 0;
            }
            if (this.n) {
                n0cVar.skipBit();
                this.o = false;
                this.p = false;
                this.q = 0;
            } else if (this.r == 1 && this.s == 13 && this.t == 0) {
                this.o = false;
                this.p = false;
                this.q = 0;
            } else {
                n0cVar.skipBit();
                int i2 = this.g;
                if (i2 == 0) {
                    this.o = true;
                    this.p = true;
                } else if (i2 == 1) {
                    this.o = false;
                    this.p = false;
                } else if (this.m) {
                    boolean bit6 = n0cVar.readBit();
                    this.o = bit6;
                    if (bit6) {
                        this.p = n0cVar.readBit();
                    } else {
                        this.p = false;
                    }
                } else {
                    this.o = true;
                    this.p = false;
                }
                if (this.o && this.p) {
                    this.q = n0cVar.readBits(2);
                } else {
                    this.q = 0;
                }
            }
            n0cVar.skipBit();
        }

        @l1b
        public static e parse(d dVar) {
            try {
                return new e(dVar);
            } catch (c unused) {
                return null;
            }
        }

        private static void skipTimingInfo(n0c n0cVar) {
            n0cVar.skipBits(64);
            if (n0cVar.readBit()) {
                fhb.skipUvlc(n0cVar);
            }
        }
    }

    private fhb() {
    }

    private static int leb128(ByteBuffer byteBuffer) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            byte b2 = byteBuffer.get();
            i |= (b2 & 127) << (i2 * 7);
            if ((b2 & 128) == 0) {
                break;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void skipUvlc(n0c n0cVar) {
        int i = 0;
        while (!n0cVar.readBit()) {
            i++;
        }
        if (i < 32) {
            n0cVar.skipBits(i);
        }
    }

    public static List<d> split(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            byte b2 = byteBufferAsReadOnlyBuffer.get();
            int i = (b2 >> 3) & 15;
            if (((b2 >> 2) & 1) != 0) {
                byteBufferAsReadOnlyBuffer.get();
            }
            int iLeb128 = ((b2 >> 1) & 1) != 0 ? leb128(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iLeb128);
            arrayList.add(new d(i, byteBufferDuplicate));
            byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iLeb128);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void throwWhenFeatureRequired(boolean z) throws c {
        if (z) {
            throw new c();
        }
    }
}
