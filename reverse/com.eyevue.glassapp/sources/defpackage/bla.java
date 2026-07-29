package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class bla {
    public static final int a = 12583333;

    public static class b {
        public static final int d = 0;
        public static final int e = 1;
        public static final int f = 2;
        public static final int g = 3;
        public static final int h = 6;
        public static final int i = 7;
        public static final int j = 8;
        public static final int k = 9;
        public static final int l = 10;
        public static final int m = 11;
        public static final int n = 12;
        public static final int o = 13;
        public static final int p = 14;
        public static final int q = 15;
        public static final int r = 16;
        public static final int s = 17;
        public static final int t = 18;
        public static final int u = 19;
        public static final int v = 20;
        public static final int w = 21;
        public static final int x = 22;
        public int a;
        public long b;
        public int c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }
    }

    public static class c {
        public final int a;
        public final int b;
        public final int c;

        @l1b
        public final byte[] d;

        private c(int i, int i2, int i3, @l1b byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = bArr;
        }
    }

    private bla() {
    }

    private static int getOutputFrameLength(int i) throws b1c {
        if (i == 0) {
            return 768;
        }
        if (i == 1) {
            return 1024;
        }
        if (i == 2 || i == 3) {
            return 2048;
        }
        if (i == 4) {
            return 4096;
        }
        throw b1c.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i);
    }

    private static double getResamplingRatio(int i) throws b1c {
        switch (i) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case oxc.h /* 32000 */:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw b1c.createForUnsupportedContainerFeature("Unsupported sampling rate " + i);
        }
    }

    private static int getSamplingFrequency(int i) throws b1c {
        switch (i) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return oxc.h;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return sw4.k3;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw b1c.createForUnsupportedContainerFeature("Unsupported sampling rate index " + i);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int getSbrRatioIndex(int i) throws b1c {
        if (i == 0 || i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 1;
                }
                throw b1c.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + i);
            }
        }
        return i2;
    }

    public static boolean isSyncWord(int i) {
        return (i & 16777215) == 12583333;
    }

    public static int parseAudioTruncationInfo(n0c n0cVar) {
        if (!n0cVar.readBit()) {
            return 0;
        }
        n0cVar.skipBits(2);
        return n0cVar.readBits(13);
    }

    public static boolean parseMhasPacketHeader(n0c n0cVar, b bVar) throws b1c {
        n0cVar.getBytePosition();
        int escapedIntValue = readEscapedIntValue(n0cVar, 3, 8, 8);
        bVar.a = escapedIntValue;
        if (escapedIntValue == -1) {
            return false;
        }
        long escapedLongValue = readEscapedLongValue(n0cVar, 2, 8, 32);
        bVar.b = escapedLongValue;
        if (escapedLongValue == -1) {
            return false;
        }
        if (escapedLongValue > 16) {
            throw b1c.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + bVar.b);
        }
        if (escapedLongValue == 0) {
            int i = bVar.a;
            if (i == 1) {
                throw b1c.createForMalformedContainer("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i == 2) {
                throw b1c.createForMalformedContainer("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i == 17) {
                throw b1c.createForMalformedContainer("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int escapedIntValue2 = readEscapedIntValue(n0cVar, 11, 24, 24);
        bVar.c = escapedIntValue2;
        return escapedIntValue2 != -1;
    }

    public static c parseMpegh3daConfig(n0c n0cVar) throws b1c {
        int bits = n0cVar.readBits(8);
        int bits2 = n0cVar.readBits(5);
        int bits3 = bits2 == 31 ? n0cVar.readBits(24) : getSamplingFrequency(bits2);
        int bits4 = n0cVar.readBits(3);
        int outputFrameLength = getOutputFrameLength(bits4);
        int sbrRatioIndex = getSbrRatioIndex(bits4);
        n0cVar.skipBits(2);
        skipSpeakerConfig3d(n0cVar);
        skipMpegh3daDecoderConfig(n0cVar, parseSignals3d(n0cVar), sbrRatioIndex);
        byte[] bArr = null;
        if (n0cVar.readBit()) {
            int escapedIntValue = readEscapedIntValue(n0cVar, 2, 4, 8) + 1;
            for (int i = 0; i < escapedIntValue; i++) {
                int escapedIntValue2 = readEscapedIntValue(n0cVar, 4, 8, 16);
                int escapedIntValue3 = readEscapedIntValue(n0cVar, 4, 8, 16);
                if (escapedIntValue2 == 7) {
                    int bits5 = n0cVar.readBits(4) + 1;
                    n0cVar.skipBits(4);
                    byte[] bArr2 = new byte[bits5];
                    for (int i2 = 0; i2 < bits5; i2++) {
                        bArr2[i2] = (byte) n0cVar.readBits(8);
                    }
                    bArr = bArr2;
                } else {
                    n0cVar.skipBits(escapedIntValue3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double resamplingRatio = getResamplingRatio(bits3);
        return new c(bits, (int) (((double) bits3) * resamplingRatio), (int) (((double) outputFrameLength) * resamplingRatio), bArr3);
    }

    private static boolean parseMpegh3daCoreConfig(n0c n0cVar) {
        n0cVar.skipBits(3);
        boolean bit = n0cVar.readBit();
        if (bit) {
            n0cVar.skipBits(13);
        }
        return bit;
    }

    private static int parseSignals3d(n0c n0cVar) {
        int bits = n0cVar.readBits(5);
        int escapedIntValue = 0;
        for (int i = 0; i < bits + 1; i++) {
            int bits2 = n0cVar.readBits(3);
            escapedIntValue += readEscapedIntValue(n0cVar, 5, 8, 16) + 1;
            if ((bits2 == 0 || bits2 == 2) && n0cVar.readBit()) {
                skipSpeakerConfig3d(n0cVar);
            }
        }
        return escapedIntValue;
    }

    private static int readEscapedIntValue(n0c n0cVar, int i, int i2, int i3) {
        r80.checkArgument(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        cu7.checkedAdd(cu7.checkedAdd(i4, i5), 1 << i3);
        if (n0cVar.bitsLeft() < i) {
            return -1;
        }
        int bits = n0cVar.readBits(i);
        if (bits != i4) {
            return bits;
        }
        if (n0cVar.bitsLeft() < i2) {
            return -1;
        }
        int bits2 = n0cVar.readBits(i2);
        int i6 = bits + bits2;
        if (bits2 != i5) {
            return i6;
        }
        if (n0cVar.bitsLeft() < i3) {
            return -1;
        }
        return i6 + n0cVar.readBits(i3);
    }

    private static long readEscapedLongValue(n0c n0cVar, int i, int i2, int i3) {
        r80.checkArgument(Math.max(Math.max(i, i2), i3) <= 63);
        long j = (1 << i) - 1;
        long j2 = (1 << i2) - 1;
        e89.checkedAdd(e89.checkedAdd(j, j2), 1 << i3);
        if (n0cVar.bitsLeft() < i) {
            return -1L;
        }
        long bitsToLong = n0cVar.readBitsToLong(i);
        if (bitsToLong != j) {
            return bitsToLong;
        }
        if (n0cVar.bitsLeft() < i2) {
            return -1L;
        }
        long bitsToLong2 = n0cVar.readBitsToLong(i2);
        long j3 = bitsToLong + bitsToLong2;
        if (bitsToLong2 != j2) {
            return j3;
        }
        if (n0cVar.bitsLeft() < i3) {
            return -1L;
        }
        return j3 + n0cVar.readBitsToLong(i3);
    }

    private static void skipMpegh3daDecoderConfig(n0c n0cVar, int i, int i2) {
        int bits;
        int escapedIntValue = readEscapedIntValue(n0cVar, 4, 8, 16) + 1;
        n0cVar.skipBit();
        for (int i3 = 0; i3 < escapedIntValue; i3++) {
            int bits2 = n0cVar.readBits(2);
            if (bits2 == 0) {
                parseMpegh3daCoreConfig(n0cVar);
                if (i2 > 0) {
                    skipSbrConfig(n0cVar);
                }
            } else if (bits2 == 1) {
                if (parseMpegh3daCoreConfig(n0cVar)) {
                    n0cVar.skipBit();
                }
                if (i2 > 0) {
                    skipSbrConfig(n0cVar);
                    bits = n0cVar.readBits(2);
                } else {
                    bits = 0;
                }
                if (bits > 0) {
                    n0cVar.skipBits(6);
                    int bits3 = n0cVar.readBits(2);
                    n0cVar.skipBits(4);
                    if (n0cVar.readBit()) {
                        n0cVar.skipBits(5);
                    }
                    if (bits == 2 || bits == 3) {
                        n0cVar.skipBits(6);
                    }
                    if (bits3 == 2) {
                        n0cVar.skipBit();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i - 1) / Math.log(2.0d))) + 1;
                int bits4 = n0cVar.readBits(2);
                if (bits4 > 0 && n0cVar.readBit()) {
                    n0cVar.skipBits(iFloor);
                }
                if (n0cVar.readBit()) {
                    n0cVar.skipBits(iFloor);
                }
                if (i2 == 0 && bits4 == 0) {
                    n0cVar.skipBit();
                }
            } else if (bits2 == 3) {
                readEscapedIntValue(n0cVar, 4, 8, 16);
                int escapedIntValue2 = readEscapedIntValue(n0cVar, 4, 8, 16);
                if (n0cVar.readBit()) {
                    readEscapedIntValue(n0cVar, 8, 16, 0);
                }
                n0cVar.skipBit();
                if (escapedIntValue2 > 0) {
                    n0cVar.skipBits(escapedIntValue2 * 8);
                }
            }
        }
    }

    private static void skipMpegh3daFlexibleSpeakerConfig(n0c n0cVar, int i) {
        int bits;
        boolean bit = n0cVar.readBit();
        int i2 = bit ? 1 : 5;
        int i3 = bit ? 7 : 5;
        int i4 = bit ? 8 : 6;
        int i5 = 0;
        while (i5 < i) {
            if (n0cVar.readBit()) {
                n0cVar.skipBits(7);
                bits = 0;
            } else {
                if (n0cVar.readBits(2) == 3 && n0cVar.readBits(i3) * i2 != 0) {
                    n0cVar.skipBit();
                }
                bits = n0cVar.readBits(i4) * i2;
                if (bits != 0 && bits != 180) {
                    n0cVar.skipBit();
                }
                n0cVar.skipBit();
            }
            if (bits != 0 && bits != 180 && n0cVar.readBit()) {
                i5++;
            }
            i5++;
        }
    }

    private static void skipSbrConfig(n0c n0cVar) {
        n0cVar.skipBits(3);
        n0cVar.skipBits(8);
        boolean bit = n0cVar.readBit();
        boolean bit2 = n0cVar.readBit();
        if (bit) {
            n0cVar.skipBits(5);
        }
        if (bit2) {
            n0cVar.skipBits(6);
        }
    }

    private static void skipSpeakerConfig3d(n0c n0cVar) {
        int bits = n0cVar.readBits(2);
        if (bits == 0) {
            n0cVar.skipBits(6);
            return;
        }
        int escapedIntValue = readEscapedIntValue(n0cVar, 5, 8, 16) + 1;
        if (bits == 1) {
            n0cVar.skipBits(escapedIntValue * 7);
        } else if (bits == 2) {
            skipMpegh3daFlexibleSpeakerConfig(n0cVar, escapedIntValue);
        }
    }
}
