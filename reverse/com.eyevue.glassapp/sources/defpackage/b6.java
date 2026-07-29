package defpackage;

import androidx.media3.common.DrmInitData;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class b6 {
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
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
    public static final int r = 44096;
    public static final int s = 44097;
    public static final int t = 336000;
    public static final String u = "Ac4Util";
    public static final int v = 2;
    public static final int w = 7;
    public static final int x = 16;
    public static final int[] y = {hhc.n1, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static final class b {
        public boolean a;
        public int b;
        public int c;
        public boolean d;
        public int e;
        public int f;
        public int g;

        private b() {
            this.a = true;
            this.b = -1;
            this.c = -1;
            this.d = true;
            this.e = 2;
            this.f = 1;
            this.g = 0;
        }
    }

    public static final class c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private c(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.c = i2;
            this.b = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    private b6() {
    }

    private static String createCodecsString(int i2, int i3, int i4) {
        return x8h.formatInvariant("ac-4.%02d.%02d.%02d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static void getAc4SampleHeader(int i2, o0c o0cVar) {
        o0cVar.reset(7);
        byte[] data = o0cVar.getData();
        data[0] = -84;
        data[1] = 64;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((i2 >> 16) & 255);
        data[5] = (byte) ((i2 >> 8) & 255);
        data[6] = (byte) (i2 & 255);
    }

    private static int getAdjustedChannelCount(int i2, boolean z, int i3) {
        int channelCountFromChannelMode = getChannelCountFromChannelMode(i2);
        if (i2 != 11 && i2 != 12 && i2 != 13 && i2 != 14) {
            return channelCountFromChannelMode;
        }
        if (!z) {
            channelCountFromChannelMode -= 2;
        }
        if (i3 != 0) {
            return i3 != 1 ? channelCountFromChannelMode : channelCountFromChannelMode - 2;
        }
        return channelCountFromChannelMode - 4;
    }

    private static int getChannelCountFromChannelMode(int i2) {
        switch (i2) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0112  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    public static androidx.media3.common.a parseAc4AnnexEFormat(o0c o0cVar, String str, @l1b String str2, @l1b DrmInitData drmInitData) throws b1c {
        int i2;
        int i3;
        int adjustedChannelCount;
        boolean bit;
        int bits;
        int bits2;
        int iBitsLeft;
        int bits3;
        boolean z;
        boolean bit2;
        int i4;
        int bits4;
        n0c n0cVar = new n0c();
        n0cVar.reset(o0cVar);
        int iBitsLeft2 = n0cVar.bitsLeft();
        int bits5 = n0cVar.readBits(3);
        if (bits5 > 1) {
            throw b1c.createForUnsupportedContainerFeature("Unsupported AC-4 DSI version: " + bits5);
        }
        int bits6 = n0cVar.readBits(7);
        int i5 = n0cVar.readBit() ? 48000 : 44100;
        n0cVar.skipBits(4);
        int bits7 = n0cVar.readBits(9);
        if (bits6 > 1) {
            if (bits5 == 0) {
                throw b1c.createForUnsupportedContainerFeature("Invalid AC-4 DSI version: " + bits5);
            }
            if (n0cVar.readBit()) {
                n0cVar.skipBits(16);
                if (n0cVar.readBit()) {
                    n0cVar.skipBits(128);
                }
            }
        }
        if (bits5 == 1) {
            if (!skipDsiBitrate(n0cVar)) {
                throw b1c.createForUnsupportedContainerFeature("Invalid AC-4 DSI bitrate.");
            }
            n0cVar.byteAlign();
        }
        b bVar = new b();
        int i6 = 0;
        while (true) {
            if (i6 < bits7) {
                if (bits5 == 0) {
                    bit = n0cVar.readBit();
                    bits = n0cVar.readBits(5);
                    bits2 = n0cVar.readBits(5);
                    iBitsLeft = 0;
                    bits3 = 0;
                    z = false;
                } else {
                    int bits8 = n0cVar.readBits(8);
                    bits3 = n0cVar.readBits(8);
                    if (bits3 == 255) {
                        bits3 += n0cVar.readBits(16);
                    }
                    if (bits8 > 2) {
                        n0cVar.skipBits(bits3 * 8);
                        i6++;
                    } else {
                        iBitsLeft = (iBitsLeft2 - n0cVar.bitsLeft()) / 8;
                        int bits9 = n0cVar.readBits(5);
                        z = bits9 == 31;
                        bits2 = bits8;
                        bits = bits9;
                        bit = false;
                    }
                }
                bVar.f = bits2;
                if (bit || z || bits != 6) {
                    bVar.g = n0cVar.readBits(3);
                    if (n0cVar.readBit()) {
                        n0cVar.skipBits(5);
                    }
                    n0cVar.skipBits(2);
                    int i7 = 1;
                    if (bits5 == 1 && (bits2 == 1 || bits2 == 2)) {
                        n0cVar.skipBits(2);
                    }
                    n0cVar.skipBits(5);
                    n0cVar.skipBits(10);
                    if (bits5 == 1) {
                        if (bits2 > 0) {
                            bVar.a = n0cVar.readBit();
                        }
                        if (bVar.a) {
                            if (bits2 != 1) {
                                i4 = 2;
                                if (bits2 == 2) {
                                    bits4 = n0cVar.readBits(5);
                                    if (bits4 >= 0 && bits4 <= 15) {
                                        bVar.b = bits4;
                                    }
                                    if (bits4 >= 11 || bits4 > 14) {
                                        i4 = 2;
                                    } else {
                                        bVar.d = n0cVar.readBit();
                                        i4 = 2;
                                        bVar.e = n0cVar.readBits(2);
                                    }
                                }
                            } else {
                                bits4 = n0cVar.readBits(5);
                                if (bits4 >= 0) {
                                    bVar.b = bits4;
                                }
                                if (bits4 >= 11) {
                                    i4 = 2;
                                } else {
                                    i4 = 2;
                                }
                            }
                            n0cVar.skipBits(24);
                            i7 = 1;
                        } else {
                            i4 = 2;
                        }
                        if (bits2 == i7 || bits2 == i4) {
                            if (n0cVar.readBit() && n0cVar.readBit()) {
                                n0cVar.skipBits(i4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBit();
                                int i8 = 8;
                                int bits10 = n0cVar.readBits(8);
                                int i9 = 0;
                                while (i9 < bits10) {
                                    n0cVar.skipBits(i8);
                                    i9++;
                                    i8 = 8;
                                }
                            }
                        }
                    }
                    if (!bit && !z) {
                        n0cVar.skipBit();
                        if (bits == 0 || bits == 1 || bits == 2) {
                            if (bits2 == 0) {
                                for (int i10 = 0; i10 < 2; i10++) {
                                    parseDsiSubstream(n0cVar, bVar);
                                }
                            } else {
                                int i11 = 0;
                                for (int i12 = 2; i11 < i12; i12 = 2) {
                                    parseDsiSubstreamGroup(n0cVar, bVar);
                                    i11++;
                                }
                            }
                        } else if (bits == 3 || bits == 4) {
                            if (bits2 == 0) {
                                for (int i13 = 0; i13 < 3; i13++) {
                                    parseDsiSubstream(n0cVar, bVar);
                                }
                            } else {
                                int i14 = 0;
                                for (int i15 = 3; i14 < i15; i15 = 3) {
                                    parseDsiSubstreamGroup(n0cVar, bVar);
                                    i14++;
                                }
                            }
                        } else if (bits != 5) {
                            int bits11 = n0cVar.readBits(7);
                            for (int i16 = 0; i16 < bits11; i16++) {
                                n0cVar.skipBits(8);
                            }
                        } else if (bits2 == 0) {
                            parseDsiSubstream(n0cVar, bVar);
                        } else {
                            int bits12 = n0cVar.readBits(3);
                            for (int i17 = 0; i17 < bits12 + 2; i17++) {
                                parseDsiSubstreamGroup(n0cVar, bVar);
                            }
                        }
                    } else if (bits2 == 0) {
                        parseDsiSubstream(n0cVar, bVar);
                    } else {
                        parseDsiSubstreamGroup(n0cVar, bVar);
                    }
                    n0cVar.skipBit();
                    bit2 = n0cVar.readBit();
                } else {
                    bit2 = true;
                }
                if (bit2) {
                    int bits13 = n0cVar.readBits(7);
                    for (int i18 = 0; i18 < bits13; i18++) {
                        n0cVar.skipBits(15);
                    }
                }
                if (bits2 > 0) {
                    if (n0cVar.readBit() && !skipDsiBitrate(n0cVar)) {
                        throw b1c.createForUnsupportedContainerFeature("Can't parse bitrate DSI.");
                    }
                    if (n0cVar.readBit()) {
                        n0cVar.byteAlign();
                        n0cVar.skipBytes(n0cVar.readBits(16));
                        int bits14 = n0cVar.readBits(5);
                        for (int i19 = 0; i19 < bits14; i19++) {
                            n0cVar.skipBits(3);
                            n0cVar.skipBits(8);
                        }
                    }
                }
                i2 = 8;
                n0cVar.byteAlign();
                if (bits5 == 1) {
                    int iBitsLeft3 = ((iBitsLeft2 - n0cVar.bitsLeft()) / 8) - iBitsLeft;
                    if (bits3 < iBitsLeft3) {
                        throw b1c.createForUnsupportedContainerFeature("pres_bytes is smaller than presentation bytes read.");
                    }
                    n0cVar.skipBytes(bits3 - iBitsLeft3);
                }
                if (bVar.a && bVar.b == -1) {
                    throw b1c.createForUnsupportedContainerFeature("Can't determine channel mode of presentation " + i6);
                }
            } else {
                i2 = 8;
            }
            if (bVar.a) {
                adjustedChannelCount = getAdjustedChannelCount(bVar.b, bVar.d, bVar.e);
            } else {
                int i20 = bVar.c;
                if (i20 > 0) {
                    int i21 = i20 + 1;
                    if (bVar.g == 4 && i21 == 17) {
                        i21 = 21;
                    }
                    adjustedChannelCount = i21;
                } else {
                    int i22 = bVar.g;
                    if (i22 == 0) {
                        i3 = 2;
                    } else if (i22 != 1) {
                        i3 = 2;
                        if (i22 == 2) {
                            adjustedChannelCount = i2;
                        } else if (i22 == 3) {
                            adjustedChannelCount = 10;
                        } else if (i22 != 4) {
                            q49.w(u, "AC-4 level " + bVar.g + " has not been defined.");
                        } else {
                            adjustedChannelCount = 12;
                        }
                    } else {
                        adjustedChannelCount = 6;
                    }
                    adjustedChannelCount = i3;
                }
            }
            if (adjustedChannelCount > 0) {
                return new androidx.media3.common.a.b().setId(str).setSampleMimeType(hfa.V).setChannelCount(adjustedChannelCount).setSampleRate(i5).setDrmInitData(drmInitData).setLanguage(str2).setCodecs(createCodecsString(bits6, bVar.f, bVar.g)).build();
            }
            throw b1c.createForUnsupportedContainerFeature("Cannot determine channel count of presentation.");
        }
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new n0c(bArr)).e;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static c parseAc4SyncframeInfo(n0c n0cVar) {
        int i2;
        int i3;
        int bits = n0cVar.readBits(16);
        int bits2 = n0cVar.readBits(16);
        if (bits2 == 65535) {
            bits2 = n0cVar.readBits(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i4 = bits2 + i2;
        if (bits == 44097) {
            i4 += 2;
        }
        int i5 = i4;
        int bits3 = n0cVar.readBits(2);
        if (bits3 == 3) {
            bits3 += readVariableBits(n0cVar, 2);
        }
        int i6 = bits3;
        int bits4 = n0cVar.readBits(10);
        if (n0cVar.readBit() && n0cVar.readBits(3) > 0) {
            n0cVar.skipBits(2);
        }
        int i7 = n0cVar.readBit() ? 48000 : 44100;
        int bits5 = n0cVar.readBits(4);
        if (i7 == 44100 && bits5 == 13) {
            i3 = y[bits5];
        } else if (i7 == 48000) {
            int[] iArr = y;
            if (bits5 < iArr.length) {
                int i8 = iArr[bits5];
                int i9 = bits4 % 5;
                if (i9 == 1) {
                    if (bits5 != 3 || bits5 == 8) {
                        i8++;
                    }
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4 && (bits5 == 3 || bits5 == 8 || bits5 == 11)) {
                            i8++;
                        }
                    } else if (bits5 != 3) {
                        i8++;
                    } else {
                        i8++;
                    }
                } else if (bits5 == 8 || bits5 == 11) {
                    i8++;
                }
                i3 = i8;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        return new c(i6, 2, i7, i5, i3);
    }

    public static int parseAc4SyncframeSize(byte[] bArr, int i2) {
        int i3 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i4 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i4 == 65535) {
            i4 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i3 = 4;
        }
        if (i2 == 44097) {
            i3 += 2;
        }
        return i4 + i3;
    }

    private static void parseDsiSubstream(n0c n0cVar, b bVar) throws b1c {
        int bits = n0cVar.readBits(5);
        n0cVar.skipBits(2);
        if (n0cVar.readBit()) {
            n0cVar.skipBits(5);
        }
        if (bits >= 7 && bits <= 10) {
            n0cVar.skipBit();
        }
        if (n0cVar.readBit()) {
            int bits2 = n0cVar.readBits(3);
            if (bVar.b == -1 && bits >= 0 && bits <= 15 && (bits2 == 0 || bits2 == 1)) {
                bVar.b = bits;
            }
            if (n0cVar.readBit()) {
                skipDsiLanguage(n0cVar);
            }
        }
    }

    private static void parseDsiSubstreamGroup(n0c n0cVar, b bVar) throws b1c {
        n0cVar.skipBits(2);
        boolean bit = n0cVar.readBit();
        int bits = n0cVar.readBits(8);
        for (int i2 = 0; i2 < bits; i2++) {
            n0cVar.skipBits(2);
            if (n0cVar.readBit()) {
                n0cVar.skipBits(5);
            }
            if (bit) {
                n0cVar.skipBits(24);
            } else {
                if (n0cVar.readBit()) {
                    if (!n0cVar.readBit()) {
                        n0cVar.skipBits(4);
                    }
                    bVar.c = n0cVar.readBits(6) + 1;
                }
                n0cVar.skipBits(4);
            }
        }
        if (n0cVar.readBit()) {
            n0cVar.skipBits(3);
            if (n0cVar.readBit()) {
                skipDsiLanguage(n0cVar);
            }
        }
    }

    private static int readVariableBits(n0c n0cVar, int i2) {
        int i3 = 0;
        while (true) {
            int bits = i3 + n0cVar.readBits(i2);
            if (!n0cVar.readBit()) {
                return bits;
            }
            i3 = (bits + 1) << i2;
        }
    }

    private static boolean skipDsiBitrate(n0c n0cVar) {
        if (n0cVar.bitsLeft() < 66) {
            return false;
        }
        n0cVar.skipBits(66);
        return true;
    }

    private static void skipDsiLanguage(n0c n0cVar) throws b1c {
        int bits = n0cVar.readBits(6);
        if (bits < 2 || bits > 42) {
            throw b1c.createForUnsupportedContainerFeature(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(bits)));
        }
        n0cVar.skipBits(bits * 8);
    }
}
