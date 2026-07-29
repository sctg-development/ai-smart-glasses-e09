package defpackage;

import androidx.media3.common.DrmInitData;
import com.blankj.utilcode.util.k;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class x5 {
    public static final int a = 80000;
    public static final int b = 768000;
    public static final int c = 3062500;
    public static final int d = 16;
    public static final int e = 10;
    public static final int f = 256;
    public static final int g = 1536;
    public static final int[] h = {1, 2, 3, 6};
    public static final int[] i = {48000, 44100, oxc.h};
    public static final int[] j = {24000, 22050, 16000};
    public static final int[] k = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] l = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, u0d.x, 224, 256, 320, 384, 448, 512, zka.m, 640};
    public static final int[] m = {69, 87, 104, 121, 139, uq9.D1, 208, 243, MediaPlayer.Event.ESSelected, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class b {
        public static final int h = -1;
        public static final int i = 0;
        public static final int j = 1;
        public static final int k = 2;

        @l1b
        public final String a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private b(@l1b String str, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.a = str;
            this.b = i2;
            this.d = i3;
            this.c = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
        }
    }

    private x5() {
    }

    private static int calculateEac3Bitrate(int i2, int i3, int i4) {
        return (i2 * i3) / (i4 * 32);
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i2 = iPosition; i2 <= iLimit; i2++) {
            if ((x8h.getBigEndianInt(byteBuffer, i2 + 4) & (-2)) == -126718022) {
                return i2 - iPosition;
            }
        }
        return -1;
    }

    private static int getAc3SyncframeSize(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0) {
            return -1;
        }
        int[] iArr = i;
        if (i2 >= iArr.length || i3 < 0) {
            return -1;
        }
        int[] iArr2 = m;
        if (i4 >= iArr2.length) {
            return -1;
        }
        int i5 = iArr[i2];
        if (i5 == 44100) {
            return (iArr2[i4] + (i3 % 2)) * 2;
        }
        int i6 = l[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static androidx.media3.common.a parseAc3AnnexFFormat(o0c o0cVar, String str, @l1b String str2, @l1b DrmInitData drmInitData) {
        n0c n0cVar = new n0c();
        n0cVar.reset(o0cVar);
        int i2 = i[n0cVar.readBits(2)];
        n0cVar.skipBits(8);
        int i3 = k[n0cVar.readBits(3)];
        if (n0cVar.readBits(1) != 0) {
            i3++;
        }
        int i4 = l[n0cVar.readBits(5)] * 1000;
        n0cVar.byteAlign();
        o0cVar.setPosition(n0cVar.getBytePosition());
        return new androidx.media3.common.a.b().setId(str).setSampleMimeType(hfa.S).setChannelCount(i3).setSampleRate(i2).setDrmInitData(drmInitData).setLanguage(str2).setAverageBitrate(i4).setPeakBitrate(i4).build();
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & k.i) >> 3) > 10) {
            return h[((byteBuffer.get(byteBuffer.position() + 4) & b15.o7) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return g;
    }

    public static b parseAc3SyncframeInfo(n0c n0cVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int position = n0cVar.getPosition();
        n0cVar.skipBits(40);
        boolean z = n0cVar.readBits(5) > 10;
        n0cVar.setPosition(position);
        int i14 = -1;
        if (z) {
            n0cVar.skipBits(16);
            int bits = n0cVar.readBits(2);
            if (bits == 0) {
                i14 = 0;
            } else if (bits == 1) {
                i14 = 1;
            } else if (bits == 2) {
                i14 = 2;
            }
            n0cVar.skipBits(3);
            int bits2 = (n0cVar.readBits(11) + 1) * 2;
            int bits3 = n0cVar.readBits(2);
            if (bits3 == 3) {
                i9 = j[n0cVar.readBits(2)];
                i8 = 3;
                i10 = 6;
            } else {
                int bits4 = n0cVar.readBits(2);
                int i15 = h[bits4];
                i8 = bits4;
                i9 = i[bits3];
                i10 = i15;
            }
            int i16 = i10 * 256;
            int iCalculateEac3Bitrate = calculateEac3Bitrate(bits2, i9, i10);
            int bits5 = n0cVar.readBits(3);
            boolean bit = n0cVar.readBit();
            i2 = k[bits5] + (bit ? 1 : 0);
            n0cVar.skipBits(10);
            if (n0cVar.readBit()) {
                n0cVar.skipBits(8);
            }
            if (bits5 == 0) {
                n0cVar.skipBits(5);
                if (n0cVar.readBit()) {
                    n0cVar.skipBits(8);
                }
            }
            if (i14 == 1 && n0cVar.readBit()) {
                n0cVar.skipBits(16);
            }
            if (n0cVar.readBit()) {
                if (bits5 > 2) {
                    n0cVar.skipBits(2);
                }
                if ((bits5 & 1) == 0 || bits5 <= 2) {
                    i12 = 6;
                } else {
                    i12 = 6;
                    n0cVar.skipBits(6);
                }
                if ((bits5 & 4) != 0) {
                    n0cVar.skipBits(i12);
                }
                if (bit && n0cVar.readBit()) {
                    n0cVar.skipBits(5);
                }
                if (i14 == 0) {
                    if (n0cVar.readBit()) {
                        i13 = 6;
                        n0cVar.skipBits(6);
                    } else {
                        i13 = 6;
                    }
                    if (bits5 == 0 && n0cVar.readBit()) {
                        n0cVar.skipBits(i13);
                    }
                    if (n0cVar.readBit()) {
                        n0cVar.skipBits(i13);
                    }
                    int bits6 = n0cVar.readBits(2);
                    if (bits6 == 1) {
                        n0cVar.skipBits(5);
                    } else if (bits6 == 2) {
                        n0cVar.skipBits(12);
                    } else if (bits6 == 3) {
                        int bits7 = n0cVar.readBits(5);
                        if (n0cVar.readBit()) {
                            n0cVar.skipBits(5);
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(4);
                            }
                            if (n0cVar.readBit()) {
                                if (n0cVar.readBit()) {
                                    n0cVar.skipBits(4);
                                }
                                if (n0cVar.readBit()) {
                                    n0cVar.skipBits(4);
                                }
                            }
                        }
                        if (n0cVar.readBit()) {
                            n0cVar.skipBits(5);
                            if (n0cVar.readBit()) {
                                n0cVar.skipBits(7);
                                if (n0cVar.readBit()) {
                                    n0cVar.skipBits(8);
                                }
                            }
                        }
                        n0cVar.skipBits((bits7 + 2) * 8);
                        n0cVar.byteAlign();
                    }
                    if (bits5 < 2) {
                        if (n0cVar.readBit()) {
                            n0cVar.skipBits(14);
                        }
                        if (bits5 == 0 && n0cVar.readBit()) {
                            n0cVar.skipBits(14);
                        }
                    }
                    if (n0cVar.readBit()) {
                        if (i8 == 0) {
                            n0cVar.skipBits(5);
                        } else {
                            for (int i17 = 0; i17 < i10; i17++) {
                                if (n0cVar.readBit()) {
                                    n0cVar.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (n0cVar.readBit()) {
                n0cVar.skipBits(5);
                if (bits5 == 2) {
                    n0cVar.skipBits(4);
                }
                if (bits5 >= 6) {
                    n0cVar.skipBits(2);
                }
                if (n0cVar.readBit()) {
                    n0cVar.skipBits(8);
                }
                if (bits5 == 0 && n0cVar.readBit()) {
                    n0cVar.skipBits(8);
                }
                if (bits3 < 3) {
                    n0cVar.skipBit();
                }
            }
            if (i14 == 0 && i8 != 3) {
                n0cVar.skipBit();
            }
            if (i14 == 2 && (i8 == 3 || n0cVar.readBit())) {
                i11 = 6;
                n0cVar.skipBits(6);
            } else {
                i11 = 6;
            }
            str = (n0cVar.readBit() && n0cVar.readBits(i11) == 1 && n0cVar.readBits(8) == 1) ? hfa.U : hfa.T;
            i3 = i14;
            i4 = i16;
            i6 = bits2;
            i7 = i9;
            i5 = iCalculateEac3Bitrate;
        } else {
            n0cVar.skipBits(32);
            int bits8 = n0cVar.readBits(2);
            String str2 = bits8 == 3 ? null : hfa.S;
            int bits9 = n0cVar.readBits(6);
            int i18 = l[bits9 / 2] * 1000;
            int ac3SyncframeSize = getAc3SyncframeSize(bits8, bits9);
            n0cVar.skipBits(8);
            int bits10 = n0cVar.readBits(3);
            if ((bits10 & 1) != 0 && bits10 != 1) {
                n0cVar.skipBits(2);
            }
            if ((bits10 & 4) != 0) {
                n0cVar.skipBits(2);
            }
            if (bits10 == 2) {
                n0cVar.skipBits(2);
            }
            int[] iArr = i;
            int i19 = bits8 < iArr.length ? iArr[bits8] : -1;
            i2 = k[bits10] + (n0cVar.readBit() ? 1 : 0);
            i3 = -1;
            str = str2;
            i4 = 1536;
            i5 = i18;
            i6 = ac3SyncframeSize;
            i7 = i19;
        }
        return new b(str, i3, i2, i7, i6, i4, i5);
    }

    public static int parseAc3SyncframeSize(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & k.i) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return getAc3SyncframeSize((b2 & b15.o7) >> 6, b2 & 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static androidx.media3.common.a parseEAc3AnnexFFormat(o0c o0cVar, String str, @l1b String str2, @l1b DrmInitData drmInitData) {
        String str3;
        n0c n0cVar = new n0c();
        n0cVar.reset(o0cVar);
        int bits = n0cVar.readBits(13) * 1000;
        n0cVar.skipBits(3);
        int i2 = i[n0cVar.readBits(2)];
        n0cVar.skipBits(10);
        int i3 = k[n0cVar.readBits(3)];
        if (n0cVar.readBits(1) != 0) {
            i3++;
        }
        n0cVar.skipBits(3);
        int bits2 = n0cVar.readBits(4);
        n0cVar.skipBits(1);
        if (bits2 > 0) {
            n0cVar.skipBits(6);
            if (n0cVar.readBits(1) != 0) {
                i3 += 2;
            }
            n0cVar.skipBits(1);
        }
        if (n0cVar.bitsLeft() > 7) {
            n0cVar.skipBits(7);
            if (n0cVar.readBits(1) != 0) {
                str3 = hfa.U;
            } else {
                str3 = hfa.T;
            }
        } else {
            str3 = hfa.T;
        }
        n0cVar.byteAlign();
        o0cVar.setPosition(n0cVar.getBytePosition());
        return new androidx.media3.common.a.b().setId(str).setSampleMimeType(str3).setChannelCount(i3).setSampleRate(i2).setDrmInitData(drmInitData).setLanguage(str2).setPeakBitrate(bits).build();
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer byteBuffer, int i2) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i2) + ((byteBuffer.get((byteBuffer.position() + i2) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }
}
