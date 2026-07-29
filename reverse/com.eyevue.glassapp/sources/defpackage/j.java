package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class j {
    public static final String a = "AacUtil";
    public static final int b = 1024;
    public static final int c = 1024;
    public static final int d = 2048;
    public static final int e = 512;
    public static final int f = 100000;
    public static final int g = 16000;
    public static final int h = 7000;
    public static final int i = 256000;
    public static final int j = 8000;
    public static final int k = 15;
    public static final int m = -1;
    public static final String o = "mp4a.40.";
    public static final int p = 2;
    public static final int q = 5;
    public static final int r = 22;
    public static final int s = 23;
    public static final int t = 29;
    public static final int u = 31;
    public static final int v = 42;
    public static final int[] l = {96000, 88200, 64000, 48000, 44100, oxc.h, 24000, 22050, 16000, sw4.k3, 11025, 8000, 7350};
    public static final int[] n = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static final class c {
        public final int a;
        public final int b;
        public final String c;

        private c(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }
    }

    private j() {
    }

    public static byte[] buildAacLcAudioSpecificConfig(int i2, int i3) {
        int i4 = 0;
        int i5 = -1;
        int i6 = 0;
        while (true) {
            int[] iArr = l;
            if (i6 >= iArr.length) {
                break;
            }
            if (i2 == iArr[i6]) {
                i5 = i6;
            }
            i6++;
        }
        int i7 = -1;
        while (true) {
            int[] iArr2 = n;
            if (i4 >= iArr2.length) {
                break;
            }
            if (i3 == iArr2[i4]) {
                i7 = i4;
            }
            i4++;
        }
        if (i2 != -1 && i7 != -1) {
            return buildAudioSpecificConfig(2, i5, i7);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i2 + ", " + i3);
    }

    public static byte[] buildAudioSpecificConfig(int i2, int i3, int i4) {
        return new byte[]{(byte) (((i2 << 3) & 248) | ((i3 >> 1) & 7)), (byte) (((i3 << 7) & 128) | ((i4 << 3) & 120))};
    }

    private static int getAudioObjectType(n0c n0cVar) {
        int bits = n0cVar.readBits(5);
        return bits == 31 ? n0cVar.readBits(6) + 32 : bits;
    }

    private static int getSamplingFrequency(n0c n0cVar) throws b1c {
        int bits = n0cVar.readBits(4);
        if (bits == 15) {
            if (n0cVar.bitsLeft() >= 24) {
                return n0cVar.readBits(24);
            }
            throw b1c.createForMalformedContainer("AAC header insufficient data", null);
        }
        if (bits < 13) {
            return l[bits];
        }
        throw b1c.createForMalformedContainer("AAC header wrong Sampling Frequency Index", null);
    }

    public static c parseAudioSpecificConfig(byte[] bArr) throws b1c {
        return parseAudioSpecificConfig(new n0c(bArr), false);
    }

    private static void parseGaSpecificConfig(n0c n0cVar, int i2, int i3) {
        if (n0cVar.readBit()) {
            q49.w(a, "Unexpected frameLengthFlag = 1");
        }
        if (n0cVar.readBit()) {
            n0cVar.skipBits(14);
        }
        boolean bit = n0cVar.readBit();
        if (i3 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i2 == 6 || i2 == 20) {
            n0cVar.skipBits(3);
        }
        if (bit) {
            if (i2 == 22) {
                n0cVar.skipBits(16);
            }
            if (i2 == 17 || i2 == 19 || i2 == 20 || i2 == 23) {
                n0cVar.skipBits(3);
            }
            n0cVar.skipBits(1);
        }
    }

    public static c parseAudioSpecificConfig(n0c n0cVar, boolean z) throws b1c {
        int audioObjectType = getAudioObjectType(n0cVar);
        int samplingFrequency = getSamplingFrequency(n0cVar);
        int bits = n0cVar.readBits(4);
        String str = o + audioObjectType;
        if (audioObjectType == 5 || audioObjectType == 29) {
            samplingFrequency = getSamplingFrequency(n0cVar);
            audioObjectType = getAudioObjectType(n0cVar);
            if (audioObjectType == 22) {
                bits = n0cVar.readBits(4);
            }
        }
        if (z) {
            if (audioObjectType != 1 && audioObjectType != 2 && audioObjectType != 3 && audioObjectType != 4 && audioObjectType != 6 && audioObjectType != 7 && audioObjectType != 17) {
                switch (audioObjectType) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw b1c.createForUnsupportedContainerFeature("Unsupported audio object type: " + audioObjectType);
                }
            }
            parseGaSpecificConfig(n0cVar, audioObjectType, bits);
            switch (audioObjectType) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int bits2 = n0cVar.readBits(2);
                    if (bits2 == 2 || bits2 == 3) {
                        throw b1c.createForUnsupportedContainerFeature("Unsupported epConfig: " + bits2);
                    }
                    break;
            }
        }
        int i2 = n[bits];
        if (i2 != -1) {
            return new c(samplingFrequency, i2, str);
        }
        throw b1c.createForMalformedContainer(null, null);
    }
}
