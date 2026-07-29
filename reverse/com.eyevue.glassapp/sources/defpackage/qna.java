package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class qna extends u1 implements Serializable {
    public static final int C = 461845907;
    public static final d57 c = new qna(0, false);
    public static final d57 d = new qna(0, true);
    public static final d57 e = new qna(p57.a, true);
    public static final int f = 4;
    public static final int m = -862048943;
    private static final long serialVersionUID = 0;
    public final int a;
    public final boolean b;

    public static final class a extends v1 {
        public int a;
        public long b;
        public int c;
        public int d = 0;
        public boolean e = false;

        public a(int seed) {
            this.a = seed;
        }

        private void update(int nBytes, long update) {
            long j = this.b;
            int i = this.c;
            long j2 = ((update & 4294967295L) << i) | j;
            this.b = j2;
            int i2 = i + (nBytes * 8);
            this.c = i2;
            this.d += nBytes;
            if (i2 >= 32) {
                this.a = qna.mixH1(this.a, qna.mixK1((int) j2));
                this.b >>>= 32;
                this.c -= 32;
            }
        }

        @Override // defpackage.o57
        public b57 hash() {
            bqc.checkState(!this.e);
            this.e = true;
            int iMixK1 = this.a ^ qna.mixK1((int) this.b);
            this.a = iMixK1;
            return qna.fmix(iMixK1, this.d);
        }

        @Override // defpackage.o57, defpackage.utc
        @vn1
        public o57 putByte(byte b) {
            update(1, b & 255);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putChar(char c) {
            update(2, c);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putInt(int i) {
            update(4, i);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putLong(long l) {
            update(4, (int) l);
            update(4, l >>> 32);
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putString(CharSequence input, Charset charset) {
            if (!StandardCharsets.UTF_8.equals(charset)) {
                return super.putString(input, charset);
            }
            int length = input.length();
            int i = 0;
            while (true) {
                int i2 = i + 4;
                if (i2 > length) {
                    break;
                }
                char cCharAt = input.charAt(i);
                char cCharAt2 = input.charAt(i + 1);
                char cCharAt3 = input.charAt(i + 2);
                char cCharAt4 = input.charAt(i + 3);
                if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                    break;
                }
                update(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << bt4.c) | (cCharAt4 << 24));
                i = i2;
            }
            while (i < length) {
                char cCharAt5 = input.charAt(i);
                if (cCharAt5 < 128) {
                    update(1, cCharAt5);
                } else if (cCharAt5 < 2048) {
                    update(2, qna.charToTwoUtf8Bytes(cCharAt5));
                } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                    update(3, qna.charToThreeUtf8Bytes(cCharAt5));
                } else {
                    int iCodePointAt = Character.codePointAt(input, i);
                    if (iCodePointAt == cCharAt5) {
                        putBytes(input.subSequence(i, length).toString().getBytes(charset));
                        return this;
                    }
                    i++;
                    update(4, qna.codePointToFourUtf8Bytes(iCodePointAt));
                }
                i++;
            }
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putBytes(byte[] bytes, int off, int len) {
            bqc.checkPositionIndexes(off, off + len, bytes.length);
            int i = 0;
            while (true) {
                int i2 = i + 4;
                if (i2 > len) {
                    break;
                }
                update(4, qna.getIntLittleEndian(bytes, i + off));
                i = i2;
            }
            while (i < len) {
                putByte(bytes[off + i]);
                i++;
            }
            return this;
        }

        @Override // defpackage.v1, defpackage.o57, defpackage.utc
        @vn1
        public o57 putBytes(ByteBuffer buffer) {
            ByteOrder byteOrderOrder = buffer.order();
            buffer.order(ByteOrder.LITTLE_ENDIAN);
            while (buffer.remaining() >= 4) {
                putInt(buffer.getInt());
            }
            while (buffer.hasRemaining()) {
                putByte(buffer.get());
            }
            buffer.order(byteOrderOrder);
            return this;
        }
    }

    public qna(int seed, boolean supplementaryPlaneFix) {
        this.a = seed;
        this.b = supplementaryPlaneFix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c2) {
        return ((long) (c2 >>> '\f')) | 224 | ((long) ((((c2 >>> 6) & 63) | 128) << 8)) | ((long) (((c2 & '?') | 128) << 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c2) {
        return ((long) (c2 >>> 6)) | 192 | ((long) (((c2 & '?') | 128) << 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int codePoint) {
        return ((long) (codePoint >>> 18)) | 240 | ((((long) ((codePoint >>> 12) & 63)) | 128) << 8) | ((((long) ((codePoint >>> 6) & 63)) | 128) << 16) | ((((long) (codePoint & 63)) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b57 fmix(int h1, int length) {
        int i = h1 ^ length;
        int i2 = (i ^ (i >>> 16)) * (-2048144789);
        int i3 = (i2 ^ (i2 >>> 13)) * (-1028477387);
        return b57.fromInt(i3 ^ (i3 >>> 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getIntLittleEndian(byte[] input, int offset) {
        return y08.fromBytes(input[offset + 3], input[offset + 2], input[offset + 1], input[offset]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixH1(int h1, int k1) {
        return (Integer.rotateLeft(h1 ^ k1, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixK1(int k1) {
        return Integer.rotateLeft(k1 * (-862048943), 15) * 461845907;
    }

    @Override // defpackage.d57
    public int bits() {
        return 32;
    }

    public boolean equals(@tv1 Object object) {
        if (!(object instanceof qna)) {
            return false;
        }
        qna qnaVar = (qna) object;
        return this.a == qnaVar.a && this.b == qnaVar.b;
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashBytes(byte[] input, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, input.length);
        int iMixH1 = this.a;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2 + 4;
            if (i3 > len) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1(getIntLittleEndian(input, i2 + off)));
            i2 = i3;
        }
        int i4 = i2;
        int i5 = 0;
        while (i4 < len) {
            i ^= y3h.toInt(input[off + i4]) << i5;
            i4++;
            i5 += 8;
        }
        return fmix(mixK1(i) ^ iMixH1, len);
    }

    public int hashCode() {
        return qna.class.hashCode() ^ this.a;
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashInt(int input) {
        return fmix(mixH1(this.a, mixK1(input)), 4);
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashLong(long input) {
        return fmix(mixH1(mixH1(this.a, mixK1((int) input)), mixK1((int) (input >>> 32))), 8);
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashString(CharSequence input, Charset charset) {
        if (!StandardCharsets.UTF_8.equals(charset)) {
            return hashBytes(input.toString().getBytes(charset));
        }
        int length = input.length();
        int iMixH1 = this.a;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 4;
            if (i4 > length) {
                break;
            }
            char cCharAt = input.charAt(i2);
            char cCharAt2 = input.charAt(i2 + 1);
            char cCharAt3 = input.charAt(i2 + 2);
            char cCharAt4 = input.charAt(i2 + 3);
            if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                break;
            }
            iMixH1 = mixH1(iMixH1, mixK1((cCharAt2 << '\b') | cCharAt | (cCharAt3 << bt4.c) | (cCharAt4 << 24)));
            i3 += 4;
            i2 = i4;
        }
        long jCharToThreeUtf8Bytes = 0;
        while (i2 < length) {
            char cCharAt5 = input.charAt(i2);
            if (cCharAt5 < 128) {
                jCharToThreeUtf8Bytes |= ((long) cCharAt5) << i;
                i += 8;
                i3++;
            } else if (cCharAt5 < 2048) {
                jCharToThreeUtf8Bytes |= charToTwoUtf8Bytes(cCharAt5) << i;
                i += 16;
                i3 += 2;
            } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                jCharToThreeUtf8Bytes |= charToThreeUtf8Bytes(cCharAt5) << i;
                i += 24;
                i3 += 3;
            } else {
                int iCodePointAt = Character.codePointAt(input, i2);
                if (iCodePointAt == cCharAt5) {
                    return hashBytes(input.toString().getBytes(charset));
                }
                i2++;
                jCharToThreeUtf8Bytes |= codePointToFourUtf8Bytes(iCodePointAt) << i;
                if (this.b) {
                    i += 32;
                }
                i3 += 4;
            }
            if (i >= 32) {
                iMixH1 = mixH1(iMixH1, mixK1((int) jCharToThreeUtf8Bytes));
                jCharToThreeUtf8Bytes >>>= 32;
                i -= 32;
            }
            i2++;
        }
        return fmix(mixK1((int) jCharToThreeUtf8Bytes) ^ iMixH1, i3);
    }

    @Override // defpackage.u1, defpackage.d57
    public b57 hashUnencodedChars(CharSequence input) {
        int iMixK1 = this.a;
        for (int i = 1; i < input.length(); i += 2) {
            iMixK1 = mixH1(iMixK1, mixK1(input.charAt(i - 1) | (input.charAt(i) << bt4.c)));
        }
        if ((input.length() & 1) == 1) {
            iMixK1 ^= mixK1(input.charAt(input.length() - 1));
        }
        return fmix(iMixK1, input.length() * 2);
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        return new a(this.a);
    }

    public String toString() {
        return "Hashing.murmur3_32(" + this.a + wja.d;
    }
}
