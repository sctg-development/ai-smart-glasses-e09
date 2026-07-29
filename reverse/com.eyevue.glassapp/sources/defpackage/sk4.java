package defpackage;

import androidx.media3.common.DrmInitData;
import androidx.mediarouter.media.j;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sk4 {
    public static final byte A = 113;
    public static final byte B = -24;
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int g = 2250000;
    public static final int h = 768000;
    public static final int i = 2147385345;
    public static final int j = 536864768;
    public static final int k = -25230976;
    public static final int l = -14745368;
    public static final int m = 1683496997;
    public static final int n = 622876772;
    public static final int o = 1078008818;
    public static final int p = -233094848;
    public static final int q = 1908687592;
    public static final int r = -398277519;
    public static final byte s = 127;
    public static final byte t = 31;
    public static final byte u = -2;
    public static final byte v = -1;
    public static final byte w = 100;
    public static final byte x = 37;
    public static final byte y = 64;
    public static final byte z = -14;
    public static final int[] C = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] D = {-1, 8000, 16000, oxc.h, -1, -1, 11025, 22050, 44100, -1, -1, sw4.k3, 24000, 48000, -1, -1};
    public static final int[] E = {64, 112, 128, u0d.x, 224, 256, 384, 448, 512, 640, 768, j.b, 1024, 1152, 1280, x5.g, 1920, 2048, 2304, 2560, 2688, qbe.i, 2823, 2944, gu1.l, 3840, 4096, 6144, 7680};
    public static final int f = 192000;
    public static final int[] F = {8000, 16000, oxc.h, 64000, oxc.i, 22050, 44100, 88200, 176400, 352800, sw4.k3, 24000, 48000, 96000, f, 384000};
    public static final int[] G = {5, 8, 10, 12};
    public static final int[] H = {6, 9, 12, 15};
    public static final int[] I = {2, 4, 6, 8};
    public static final int[] J = {9, 11, 13, 16};
    public static final int[] K = {5, 8, 10, 12};

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c {
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final long e;
        public final int f;

        private c(String str, int i, int i2, int i3, long j, int i4) {
            this.a = str;
            this.c = i;
            this.b = i2;
            this.d = i3;
            this.e = j;
            this.f = i4;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private sk4() {
    }

    private static void checkCrc(byte[] bArr, int i2) throws b1c {
        int i3 = i2 - 2;
        if (((bArr[i2 - 1] & 255) | ((bArr[i3] << 8) & 65535)) != x8h.crc16(bArr, 0, i3, 65535)) {
            throw b1c.createForMalformedContainer("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int getDtsFrameSize(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        int i4;
        byte b3;
        boolean z2 = false;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b3 = bArr[9];
            } else if (b4 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[7];
            } else {
                i4 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b3 = bArr[8];
            }
            i3 = (((b3 & BuiltinOptions.LogicalOrOptions) >> 2) | i4) + 1;
            z2 = true;
            if (z2) {
                return (i3 * 16) / 14;
            }
            return i3;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b2 = bArr[6];
        i3 = (((b2 & 240) >> 4) | i2) + 1;
        if (z2) {
            return (i3 * 16) / 14;
        }
        return i3;
    }

    public static int getFrameType(int i2) {
        if (i2 == 2147385345 || i2 == -25230976 || i2 == 536864768 || i2 == -14745368) {
            return 1;
        }
        if (i2 == 1683496997 || i2 == 622876772) {
            return 2;
        }
        if (i2 == 1078008818 || i2 == -233094848) {
            return 3;
        }
        return (i2 == 1908687592 || i2 == -398277519) ? 4 : 0;
    }

    private static n0c getNormalizedFrame(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == 127 || b2 == 100 || b2 == 64 || b2 == 113) {
            return new n0c(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (isLittleEndianFrameHeader(bArrCopyOf)) {
            for (int i2 = 0; i2 < bArrCopyOf.length - 1; i2 += 2) {
                byte b3 = bArrCopyOf[i2];
                int i3 = i2 + 1;
                bArrCopyOf[i2] = bArrCopyOf[i3];
                bArrCopyOf[i3] = b3;
            }
        }
        n0c n0cVar = new n0c(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            n0c n0cVar2 = new n0c(bArrCopyOf);
            while (n0cVar2.bitsLeft() >= 16) {
                n0cVar2.skipBits(2);
                n0cVar.putInt(n0cVar2.readBits(14), 14);
            }
        }
        n0cVar.reset(bArrCopyOf);
        return n0cVar;
    }

    private static boolean isLittleEndianFrameHeader(byte[] bArr) {
        byte b2 = bArr[0];
        return b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24;
    }

    public static int parseDtsAudioSampleCount(byte[] bArr) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte b4 = bArr[0];
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (bArr[4] & 7) << 4;
                b3 = bArr[7];
            } else if (b4 != 31) {
                i2 = (bArr[4] & 1) << 6;
                b2 = bArr[5];
            } else {
                i2 = (bArr[5] & 7) << 4;
                b3 = bArr[6];
            }
            i3 = b3 & BuiltinOptions.LogicalOrOptions;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }

    public static androidx.media3.common.a parseDtsFormat(byte[] bArr, @l1b String str, @l1b String str2, int i2, String str3, @l1b DrmInitData drmInitData) {
        n0c normalizedFrame = getNormalizedFrame(bArr);
        normalizedFrame.skipBits(60);
        int i3 = C[normalizedFrame.readBits(6)];
        int i4 = D[normalizedFrame.readBits(4)];
        int bits = normalizedFrame.readBits(5);
        int[] iArr = E;
        int i5 = bits >= iArr.length ? -1 : (iArr[bits] * 1000) / 2;
        normalizedFrame.skipBits(10);
        return new androidx.media3.common.a.b().setId(str).setContainerMimeType(str3).setSampleMimeType(hfa.X).setAverageBitrate(i5).setChannelCount(i3 + (normalizedFrame.readBits(2) > 0 ? 1 : 0)).setSampleRate(i4).setDrmInitData(drmInitData).setLanguage(str2).setRoleFlags(i2).build();
    }

    public static c parseDtsHdHeader(byte[] bArr) throws b1c {
        int i2;
        int i3;
        int bits;
        int i4;
        int bits2;
        long jScaleLargeTimestamp;
        int i5;
        n0c normalizedFrame = getNormalizedFrame(bArr);
        normalizedFrame.skipBits(40);
        int bits3 = normalizedFrame.readBits(2);
        if (normalizedFrame.readBit()) {
            i2 = 20;
            i3 = 12;
        } else {
            i2 = 16;
            i3 = 8;
        }
        normalizedFrame.skipBits(i3);
        int bits4 = normalizedFrame.readBits(i2) + 1;
        boolean bit = normalizedFrame.readBit();
        int i6 = 0;
        if (bit) {
            bits = normalizedFrame.readBits(2);
            int bits5 = (normalizedFrame.readBits(3) + 1) * 512;
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBits(36);
            }
            int bits6 = normalizedFrame.readBits(3) + 1;
            int bits7 = normalizedFrame.readBits(3) + 1;
            if (bits6 != 1 || bits7 != 1) {
                throw b1c.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
            }
            int i7 = bits3 + 1;
            int bits8 = normalizedFrame.readBits(i7);
            for (int i8 = 0; i8 < i7; i8++) {
                if (((bits8 >> i8) & 1) == 1) {
                    normalizedFrame.skipBits(8);
                }
            }
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBits(2);
                int bits9 = (normalizedFrame.readBits(2) + 1) << 2;
                int bits10 = normalizedFrame.readBits(2) + 1;
                while (i6 < bits10) {
                    normalizedFrame.skipBits(bits9);
                    i6++;
                }
            }
            i6 = bits5;
        } else {
            bits = -1;
        }
        normalizedFrame.skipBits(i2);
        normalizedFrame.skipBits(12);
        if (bit) {
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBits(4);
            }
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBits(24);
            }
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBytes(normalizedFrame.readBits(10) + 1);
            }
            normalizedFrame.skipBits(5);
            int i9 = F[normalizedFrame.readBits(4)];
            bits2 = normalizedFrame.readBits(8) + 1;
            i4 = i9;
        } else {
            i4 = -2147483647;
            bits2 = -1;
        }
        if (bit) {
            if (bits == 0) {
                i5 = oxc.h;
            } else if (bits == 1) {
                i5 = 44100;
            } else {
                if (bits != 2) {
                    throw b1c.createForMalformedContainer("Unsupported reference clock code in DTS HD header: " + bits, null);
                }
                i5 = 48000;
            }
            jScaleLargeTimestamp = x8h.scaleLargeTimestamp(i6, 1000000L, i5);
        } else {
            jScaleLargeTimestamp = ij1.b;
        }
        return new c(hfa.Z, bits2, i4, bits4, jScaleLargeTimestamp, 0);
    }

    public static int parseDtsHdHeaderSize(byte[] bArr) {
        n0c normalizedFrame = getNormalizedFrame(bArr);
        normalizedFrame.skipBits(42);
        return normalizedFrame.readBits(normalizedFrame.readBit() ? 12 : 8) + 1;
    }

    public static c parseDtsUhdHeader(byte[] bArr, AtomicInteger atomicInteger) throws b1c {
        int bits;
        long jScaleLargeTimestamp;
        int i2;
        int i3;
        n0c normalizedFrame = getNormalizedFrame(bArr);
        int i4 = normalizedFrame.readBits(32) == 1078008818 ? 1 : 0;
        int unsignedVarInt = parseUnsignedVarInt(normalizedFrame, G, true) + 1;
        if (i4 == 0) {
            bits = ij1.f;
            jScaleLargeTimestamp = ij1.b;
        } else {
            if (!normalizedFrame.readBit()) {
                throw b1c.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
            }
            checkCrc(bArr, unsignedVarInt);
            int bits2 = normalizedFrame.readBits(2);
            if (bits2 == 0) {
                i2 = 512;
            } else if (bits2 == 1) {
                i2 = 480;
            } else {
                if (bits2 != 2) {
                    throw b1c.createForMalformedContainer("Unsupported base duration index in DTS UHD header: " + bits2, null);
                }
                i2 = 384;
            }
            int bits3 = i2 * (normalizedFrame.readBits(3) + 1);
            int bits4 = normalizedFrame.readBits(2);
            if (bits4 == 0) {
                i3 = oxc.h;
            } else if (bits4 == 1) {
                i3 = 44100;
            } else {
                if (bits4 != 2) {
                    throw b1c.createForMalformedContainer("Unsupported clock rate index in DTS UHD header: " + bits4, null);
                }
                i3 = 48000;
            }
            if (normalizedFrame.readBit()) {
                normalizedFrame.skipBits(36);
            }
            bits = (1 << normalizedFrame.readBits(2)) * i3;
            jScaleLargeTimestamp = x8h.scaleLargeTimestamp(bits3, 1000000L, i3);
        }
        int i5 = bits;
        long j2 = jScaleLargeTimestamp;
        int unsignedVarInt2 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            unsignedVarInt2 += parseUnsignedVarInt(normalizedFrame, H, true);
        }
        if (i4 != 0) {
            atomicInteger.set(parseUnsignedVarInt(normalizedFrame, I, true));
        }
        return new c(hfa.a0, 2, i5, unsignedVarInt + unsignedVarInt2 + (atomicInteger.get() != 0 ? parseUnsignedVarInt(normalizedFrame, J, true) : 0), j2, 0);
    }

    public static int parseDtsUhdHeaderSize(byte[] bArr) {
        n0c normalizedFrame = getNormalizedFrame(bArr);
        normalizedFrame.skipBits(32);
        return parseUnsignedVarInt(normalizedFrame, K, true) + 1;
    }

    private static int parseUnsignedVarInt(n0c n0cVar, int[] iArr, boolean z2) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 3 && n0cVar.readBit(); i4++) {
            i3++;
        }
        if (z2) {
            int i5 = 0;
            while (i2 < i3) {
                i5 += 1 << iArr[i2];
                i2++;
            }
            i2 = i5;
        }
        return i2 + n0cVar.readBits(iArr[i3]);
    }

    public static int parseDtsAudioSampleCount(ByteBuffer byteBuffer) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b4 = byteBuffer.get(iPosition);
        if (b4 != -2) {
            if (b4 == -1) {
                i2 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 7);
            } else if (b4 != 31) {
                i2 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b2 = byteBuffer.get(iPosition + 5);
            } else {
                i2 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b3 = byteBuffer.get(iPosition + 6);
            }
            i3 = b3 & BuiltinOptions.LogicalOrOptions;
            return (((i3 >> 2) | i2) + 1) * 32;
        }
        i2 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b2 = byteBuffer.get(iPosition + 4);
        i3 = b2 & 252;
        return (((i3 >> 2) | i2) + 1) * 32;
    }
}
