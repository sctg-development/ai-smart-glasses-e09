package defpackage;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ya1 {
    public static final String a = "BoxParsers";
    public static final int b = 1668047728;
    public static final int c = 1835299937;
    public static final int d = 1835365473;
    public static final int e = 1852009571;
    public static final int f = 1852009592;
    public static final int g = 1935832172;
    public static final int h = 1936684398;
    public static final int i = 1937072756;
    public static final int j = 1937072752;
    public static final int k = 1952807028;
    public static final int l = 1986618469;
    public static final int m = 8000;
    public static final int n = 16000;
    public static final int o = 4;
    public static final byte[] p = x8h.getUtf8Bytes("OpusHead");

    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public static final class b {
        public final int a;
        public int b;
        public int c;
        public long d;
        public final boolean e;
        public final o0c f;
        public final o0c g;
        public int h;
        public int i;

        public b(o0c o0cVar, o0c o0cVar2, boolean z) throws b1c {
            this.g = o0cVar;
            this.f = o0cVar2;
            this.e = z;
            o0cVar2.setPosition(12);
            this.a = o0cVar2.readUnsignedIntToInt();
            o0cVar.setPosition(12);
            this.i = o0cVar.readUnsignedIntToInt();
            s85.checkContainerInput(o0cVar.readInt() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean moveNext() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.readUnsignedLongToLong() : this.f.readUnsignedInt();
            if (this.b == this.h) {
                this.c = this.g.readUnsignedIntToInt();
                this.g.skipBytes(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public static final class c {
        public final String a;
        public final byte[] b;
        public final long c;
        public final long d;

        public c(String str, byte[] bArr, long j, long j2) {
            this.a = str;
            this.b = bArr;
            this.c = j;
            this.d = j2;
        }
    }

    public static final class d {
        public final g a;

        public d(g gVar) {
            this.a = gVar;
        }
    }

    public static final class e {
        public final long a;
        public final long b;

        @l1b
        public final String c;

        public e(long j, long j2, @l1b String str) {
            this.a = j;
            this.b = j2;
            this.c = str;
        }
    }

    public interface f {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public static final class g {
        public final boolean a;
        public final boolean b;
        public final boolean c;

        public g(boolean z, boolean z2, boolean z3) {
            this.a = z;
            this.b = z2;
            this.c = z3;
        }
    }

    public static final class h {
        public static final int e = 8;
        public final igg[] a;

        @l1b
        public androidx.media3.common.a b;
        public int c;
        public int d = 0;

        public h(int i) {
            this.a = new igg[i];
        }
    }

    public static final class i implements f {
        public final int a;
        public final int b;
        public final o0c c;

        public i(pka.c cVar, androidx.media3.common.a aVar) {
            o0c o0cVar = cVar.W1;
            this.c = o0cVar;
            o0cVar.setPosition(12);
            int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
            if (hfa.P.equals(aVar.o)) {
                int pcmFrameSize = x8h.getPcmFrameSize(aVar.I, aVar.G);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    q49.w(ya1.a, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.a = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.b = o0cVar.readUnsignedIntToInt();
        }

        @Override // ya1.f
        public int getFixedSampleSize() {
            return this.a;
        }

        @Override // ya1.f
        public int getSampleCount() {
            return this.b;
        }

        @Override // ya1.f
        public int readNextSampleSize() {
            int i = this.a;
            return i == -1 ? this.c.readUnsignedIntToInt() : i;
        }
    }

    public static final class j implements f {
        public final o0c a;
        public final int b;
        public final int c;
        public int d;
        public int e;

        public j(pka.c cVar) {
            o0c o0cVar = cVar.W1;
            this.a = o0cVar;
            o0cVar.setPosition(12);
            this.c = o0cVar.readUnsignedIntToInt() & 255;
            this.b = o0cVar.readUnsignedIntToInt();
        }

        @Override // ya1.f
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // ya1.f
        public int getSampleCount() {
            return this.b;
        }

        @Override // ya1.f
        public int readNextSampleSize() {
            int i = this.c;
            if (i == 8) {
                return this.a.readUnsignedByte();
            }
            if (i == 16) {
                return this.a.readUnsignedShort();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int unsignedByte = this.a.readUnsignedByte();
            this.e = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    public static final class k {
        public final int a;
        public final long b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public k(int i, long j, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = j;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
        }
    }

    public static final class l {

        @l1b
        public final d a;

        public l(d dVar) {
            this.a = dVar;
        }

        public boolean hasBothEyeViews() {
            d dVar = this.a;
            return dVar != null && dVar.a.a && this.a.a.b;
        }
    }

    private ya1() {
    }

    @l1b
    public static Pair<Integer, igg> a(o0c o0cVar, int i2, int i3) throws b1c {
        int i4 = i2 + 8;
        int i5 = -1;
        int i6 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i4 - i2 < i3) {
            o0cVar.setPosition(i4);
            int i7 = o0cVar.readInt();
            int i8 = o0cVar.readInt();
            if (i8 == 1718775137) {
                numValueOf = Integer.valueOf(o0cVar.readInt());
            } else if (i8 == 1935894637) {
                o0cVar.skipBytes(4);
                string = o0cVar.readString(4);
            } else if (i8 == 1935894633) {
                i5 = i4;
                i6 = i7;
            }
            i4 += i7;
        }
        if (!"cenc".equals(string) && !ij1.h2.equals(string) && !ij1.i2.equals(string) && !ij1.j2.equals(string)) {
            return null;
        }
        s85.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        s85.checkContainerInput(i5 != -1, "schi atom is mandatory");
        igg schiFromParent = parseSchiFromParent(o0cVar, i5, i6, string);
        s85.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (igg) x8h.castNonNull(schiFromParent));
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    @l1b
    public static l b(o0c o0cVar, int i2, int i3) throws b1c {
        o0cVar.setPosition(i2 + 8);
        int position = o0cVar.getPosition();
        d stereoViewBox = null;
        while (position - i2 < i3) {
            o0cVar.setPosition(position);
            int i4 = o0cVar.readInt();
            s85.checkContainerInput(i4 > 0, "childAtomSize must be positive");
            if (o0cVar.readInt() == 1702454643) {
                stereoViewBox = parseStereoViewBox(o0cVar, position, i4);
            }
            position += i4;
        }
        if (stereoViewBox == null) {
            return null;
        }
        return new l(stereoViewBox);
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j2, long j3, long j4) {
        int length = jArr.length - 1;
        return jArr[0] <= j3 && j3 < jArr[x8h.constrainValue(4, 0, length)] && jArr[x8h.constrainValue(jArr.length - 4, 0, length)] < j4 && j4 <= j2;
    }

    private static int findBoxPosition(o0c o0cVar, int i2, int i3, int i4) throws b1c {
        int position = o0cVar.getPosition();
        s85.checkContainerInput(position >= i3, null);
        while (position - i3 < i4) {
            o0cVar.setPosition(position);
            int i5 = o0cVar.readInt();
            s85.checkContainerInput(i5 > 0, "childAtomSize must be positive");
            if (o0cVar.readInt() == i2) {
                return position;
            }
            position += i5;
        }
        return -1;
    }

    private static String formatVobsubIdx(byte[] bArr, int i2, int i3) {
        r80.checkState(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i4 = 0; i4 < bArr.length - 3; i4 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(vobsubYuvToRgb(y08.fromBytes(bArr[i4], bArr[i4 + 1], bArr[i4 + 2], bArr[i4 + 3])))));
        }
        return "size: " + i2 + "x" + i3 + "\npalette: " + g78.on(", ").join(arrayList) + "\n";
    }

    @l1b
    private static String getLanguageFromCode(int i2) {
        char[] cArr = {(char) (((i2 >> 10) & 31) + 96), (char) (((i2 >> 5) & 31) + 96), (char) ((i2 & 31) + 96)};
        for (int i3 = 0; i3 < 3; i3++) {
            char c2 = cArr[i3];
            if (c2 < 'a' || c2 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int getTrackTypeForHdlr(int i2) {
        if (i2 == 1936684398) {
            return 1;
        }
        if (i2 == 1986618469) {
            return 2;
        }
        if (i2 == 1952807028 || i2 == 1935832172 || i2 == 1937072756 || i2 == 1668047728 || i2 == 1937072752) {
            return 3;
        }
        return i2 == 1835365473 ? 5 : -1;
    }

    public static void maybeSkipRemainingMetaBoxHeaderBytes(o0c o0cVar) {
        int position = o0cVar.getPosition();
        o0cVar.skipBytes(4);
        if (o0cVar.readInt() != 1751411826) {
            position += 4;
        }
        o0cVar.setPosition(position);
    }

    private static l92 parseApvc(o0c o0cVar) {
        l92.b bVar = new l92.b();
        n0c n0cVar = new n0c(o0cVar.getData());
        n0cVar.setPosition(o0cVar.getPosition() * 8);
        n0cVar.skipBytes(1);
        int bits = n0cVar.readBits(8);
        for (int i2 = 0; i2 < bits; i2++) {
            n0cVar.skipBytes(1);
            int bits2 = n0cVar.readBits(8);
            for (int i3 = 0; i3 < bits2; i3++) {
                n0cVar.skipBits(6);
                boolean bit = n0cVar.readBit();
                n0cVar.skipBit();
                n0cVar.skipBytes(11);
                n0cVar.skipBits(4);
                int bits3 = n0cVar.readBits(4) + 8;
                bVar.setLumaBitdepth(bits3);
                bVar.setChromaBitdepth(bits3);
                n0cVar.skipBytes(1);
                if (bit) {
                    int bits4 = n0cVar.readBits(8);
                    int bits5 = n0cVar.readBits(8);
                    n0cVar.skipBytes(1);
                    bVar.setColorSpace(l92.isoColorPrimariesToColorSpace(bits4)).setColorRange(n0cVar.readBit() ? 1 : 2).setColorTransfer(l92.isoTransferCharacteristicsToColorTransfer(bits5));
                }
            }
        }
        return bVar.build();
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:147:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:149:0x0212  */
    /* JADX WARN: Code duplicated, block: B:150:0x0221  */
    /* JADX WARN: Code duplicated, block: B:153:0x023f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0245  */
    /* JADX WARN: Code duplicated, block: B:158:0x0262  */
    /* JADX WARN: Code duplicated, block: B:160:0x0269  */
    /* JADX WARN: Code duplicated, block: B:162:0x0274  */
    /* JADX WARN: Code duplicated, block: B:164:0x027c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0281  */
    /* JADX WARN: Code duplicated, block: B:166:0x028c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0298  */
    /* JADX WARN: Code duplicated, block: B:203:0x038f A[PHI: r8 r9 r11 r12 r16 r22
      0x038f: PHI (r8v13 int) = (r8v8 int), (r8v8 int), (r8v8 int), (r8v8 int), (r8v15 int), (r8v8 int) binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r9v9 int) = (r9v5 int), (r9v5 int), (r9v5 int), (r9v5 int), (r9v15 int), (r9v5 int) binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r11v12 java.lang.String) = 
      (r11v10 java.lang.String)
      (r11v11 java.lang.String)
      (r11v11 java.lang.String)
      (r11v13 java.lang.String)
      (r11v10 java.lang.String)
      (r11v10 java.lang.String)
     binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r12v61 java.util.List<byte[]>) = 
      (r12v50 java.util.List<byte[]>)
      (r12v50 java.util.List<byte[]>)
      (r12v60 java.util.List<byte[]>)
      (r12v50 java.util.List<byte[]>)
      (r12v64 java.util.List<byte[]>)
      (r12v71 java.util.List<byte[]>)
     binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r16v2 int) = (r16v1 int), (r16v1 int), (r16v1 int), (r16v3 int), (r16v1 int), (r16v1 int) binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]
      0x038f: PHI (r22v3 ya1$c) = (r22v1 ya1$c), (r22v2 ya1$c), (r22v2 ya1$c), (r22v1 ya1$c), (r22v1 ya1$c), (r22v1 ya1$c) binds: [B:240:0x0480, B:242:0x048e, B:245:0x0498, B:232:0x0443, B:206:0x039d, B:202:0x035a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:237:0x0478  */
    /* JADX WARN: Code duplicated, block: B:239:0x047b  */
    /* JADX WARN: Code duplicated, block: B:241:0x0482  */
    /* JADX WARN: Code duplicated, block: B:243:0x0490  */
    /* JADX WARN: Code duplicated, block: B:245:0x0498  */
    /* JADX WARN: Code duplicated, block: B:246:0x049e  */
    /* JADX WARN: Code duplicated, block: B:248:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:249:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0152  */
    private static void parseAudioSampleEntry(o0c o0cVar, int i2, int i3, int i4, int i5, @l1b String str, boolean z, @l1b DrmInitData drmInitData, h hVar, int i6) throws b1c {
        int unsignedShort;
        int unsignedShort2;
        int unsignedFixedPoint1616;
        int i7;
        int i8;
        String str2;
        int i9;
        String str3;
        String str4;
        List<byte[]> listOf;
        c esdsFromParent;
        int i10;
        boolean z2;
        int i11;
        String str5;
        int iFindBoxPosition;
        byte[] bArr;
        String str6;
        String strBuildIamfCodecString;
        int pcmEncoding;
        int i12;
        int unsignedByte;
        byte[] bArr2;
        int unsignedByte2;
        String str7;
        byte[] bArr3;
        qk7 qk7VarOf;
        int iIntValue = i2;
        int i13 = i3;
        int i14 = i4;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        o0cVar.setPosition(i13 + 16);
        if (z) {
            unsignedShort = o0cVar.readUnsignedShort();
            o0cVar.skipBytes(6);
        } else {
            o0cVar.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            unsignedShort2 = o0cVar.readUnsignedShort();
            o0cVar.skipBytes(6);
            unsignedFixedPoint1616 = o0cVar.readUnsignedFixedPoint1616();
            o0cVar.setPosition(o0cVar.getPosition() - 4);
            i7 = o0cVar.readInt();
            if (unsignedShort == 1) {
                o0cVar.skipBytes(16);
            }
            i8 = -1;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            o0cVar.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(o0cVar.readDouble());
            int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
            o0cVar.skipBytes(4);
            int unsignedIntToInt2 = o0cVar.readUnsignedIntToInt();
            int unsignedIntToInt3 = o0cVar.readUnsignedIntToInt();
            boolean z3 = (unsignedIntToInt3 & 1) != 0;
            boolean z4 = (unsignedIntToInt3 & 2) != 0;
            if (z3) {
                if (unsignedIntToInt2 == 32) {
                    i8 = 4;
                } else {
                    i8 = -1;
                }
            } else if (unsignedIntToInt2 == 8) {
                i8 = 3;
            } else if (unsignedIntToInt2 == 16) {
                i8 = z4 ? 268435456 : 2;
            } else if (unsignedIntToInt2 == 24) {
                i8 = z4 ? ij1.D : 21;
            } else if (unsignedIntToInt2 == 32) {
                i8 = z4 ? ij1.F : 22;
            } else {
                i8 = -1;
            }
            o0cVar.skipBytes(8);
            unsignedShort2 = unsignedIntToInt;
            i7 = 0;
        }
        if (iIntValue == 1767992678) {
            unsignedFixedPoint1616 = -1;
            unsignedShort2 = -1;
        } else {
            if (iIntValue != 1935764850) {
                unsignedFixedPoint1616 = iIntValue == 1935767394 ? 16000 : 8000;
            }
            unsignedShort2 = 1;
        }
        int position = o0cVar.getPosition();
        if (iIntValue == 1701733217) {
            Pair<Integer, igg> sampleEntryEncryptionData = parseSampleEntryEncryptionData(o0cVar, i13, i14);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((igg) sampleEntryEncryptionData.second).b);
                hVar.a[i6] = (igg) sampleEntryEncryptionData.second;
            }
            o0cVar.setPosition(position);
        }
        String str8 = hfa.O;
        if (iIntValue == 1633889587) {
            str2 = hfa.S;
        } else if (iIntValue == 1700998451) {
            str2 = hfa.T;
        } else if (iIntValue == 1633889588) {
            str2 = hfa.V;
        } else if (iIntValue == 1685353315) {
            str2 = hfa.X;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = hfa.Y;
        } else if (iIntValue == 1685353317) {
            str2 = hfa.Z;
        } else if (iIntValue == 1685353336) {
            str2 = hfa.a0;
        } else if (iIntValue == 1935764850) {
            str2 = hfa.e0;
        } else {
            if (iIntValue != 1935767394) {
                if (iIntValue == 1936684916) {
                    str3 = hfa.P;
                    i9 = 2;
                } else if (iIntValue == 1953984371) {
                    str3 = hfa.P;
                    i9 = 268435456;
                } else if (iIntValue == 1819304813) {
                    if (i8 == -1) {
                        str3 = hfa.P;
                        i9 = 2;
                    } else {
                        i9 = i8;
                        str3 = hfa.P;
                    }
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = hfa.K;
                } else if (iIntValue == 1835557169) {
                    str2 = hfa.N;
                } else if (iIntValue == 1835560241) {
                    i9 = i8;
                    str3 = hfa.O;
                } else if (iIntValue == 1634492771) {
                    str2 = hfa.h0;
                } else if (iIntValue == 1634492791) {
                    str2 = hfa.Q;
                } else if (iIntValue == 1970037111) {
                    str2 = hfa.R;
                } else if (iIntValue == 1332770163) {
                    str2 = hfa.c0;
                } else if (iIntValue == 1716281667) {
                    str2 = hfa.g0;
                } else if (iIntValue == 1835823201) {
                    str2 = hfa.W;
                } else if (iIntValue == 1767992678) {
                    str2 = hfa.m0;
                } else {
                    i9 = i8;
                    str3 = null;
                }
                int i15 = i9;
                str4 = null;
                listOf = null;
                esdsFromParent = null;
                a btrtFromParent = null;
                while (position - i13 < i14) {
                    o0cVar.setPosition(position);
                    i10 = o0cVar.readInt();
                    if (i10 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s85.checkContainerInput(z2, "childAtomSize must be positive");
                    i11 = o0cVar.readInt();
                    if (i11 == 1835557187) {
                        o0cVar.setPosition(position + 8);
                        o0cVar.skipBytes(1);
                        unsignedByte2 = o0cVar.readUnsignedByte();
                        o0cVar.skipBytes(1);
                        if (Objects.equals(str3, str8)) {
                            str7 = String.format("mhm1.%02X", Integer.valueOf(unsignedByte2));
                        } else {
                            str7 = String.format("mha1.%02X", Integer.valueOf(unsignedByte2));
                        }
                        int unsignedShort3 = o0cVar.readUnsignedShort();
                        str4 = str7;
                        bArr3 = new byte[unsignedShort3];
                        str5 = str8;
                        o0cVar.readBytes(bArr3, 0, unsignedShort3);
                        if (listOf == null) {
                            qk7VarOf = qk7.of(bArr3);
                        } else {
                            qk7VarOf = qk7.of(bArr3, listOf.get(0));
                        }
                        listOf = qk7VarOf;
                    } else {
                        str5 = str8;
                        if (i11 == 1835557200) {
                            o0cVar.setPosition(position + 8);
                            unsignedByte = o0cVar.readUnsignedByte();
                            if (unsignedByte > 0) {
                                bArr2 = new byte[unsignedByte];
                                o0cVar.readBytes(bArr2, 0, unsignedByte);
                                if (listOf == null) {
                                    listOf = qk7.of(bArr2);
                                } else {
                                    listOf = qk7.of(listOf.get(0), bArr2);
                                }
                            }
                        } else {
                            if (i11 != 1702061171 || (z && i11 == 2002876005)) {
                                if (i11 == 1702061171) {
                                    iFindBoxPosition = position;
                                } else {
                                    iFindBoxPosition = findBoxPosition(o0cVar, pka.w0, position, i10);
                                }
                                if (iFindBoxPosition != -1) {
                                    esdsFromParent = parseEsdsFromParent(o0cVar, iFindBoxPosition);
                                    str3 = esdsFromParent.a;
                                    bArr = esdsFromParent.b;
                                    if (bArr == null) {
                                        strBuildIamfCodecString = str4;
                                    } else if (hfa.b0.equals(str3)) {
                                        listOf = unh.parseVorbisCsdFromEsdsInitializationData(bArr);
                                        strBuildIamfCodecString = str4;
                                    } else {
                                        if (hfa.H.equals(str3)) {
                                            j.c audioSpecificConfig = defpackage.j.parseAudioSpecificConfig(bArr);
                                            int i16 = audioSpecificConfig.a;
                                            int i17 = audioSpecificConfig.b;
                                            str6 = audioSpecificConfig.c;
                                            unsignedFixedPoint1616 = i16;
                                            unsignedShort2 = i17;
                                        } else {
                                            str6 = str4;
                                        }
                                        String str9 = str6;
                                        listOf = qk7.of(bArr);
                                        strBuildIamfCodecString = str9;
                                    }
                                } else {
                                    strBuildIamfCodecString = str4;
                                }
                            } else if (i11 == 1651798644) {
                                btrtFromParent = parseBtrtFromParent(o0cVar, position);
                            } else {
                                if (i11 == 1684103987) {
                                    o0cVar.setPosition(position + 8);
                                    hVar.b = x5.parseAc3AnnexFFormat(o0cVar, Integer.toString(i5), str, drmInitDataCopyWithSchemeType);
                                } else if (i11 == 1684366131) {
                                    o0cVar.setPosition(position + 8);
                                    hVar.b = x5.parseEAc3AnnexFFormat(o0cVar, Integer.toString(i5), str, drmInitDataCopyWithSchemeType);
                                } else if (i11 == 1684103988) {
                                    o0cVar.setPosition(position + 8);
                                    hVar.b = b6.parseAc4AnnexEFormat(o0cVar, Integer.toString(i5), str, drmInitDataCopyWithSchemeType);
                                } else if (i11 == 1684892784) {
                                    if (i7 <= 0) {
                                        throw b1c.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i7, null);
                                    }
                                    strBuildIamfCodecString = str4;
                                    unsignedFixedPoint1616 = i7;
                                    unsignedShort2 = 2;
                                } else if (i11 == 1684305011 || i11 == 1969517683) {
                                    hVar.b = new androidx.media3.common.a.b().setId(i5).setSampleMimeType(str3).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                                    strBuildIamfCodecString = str4;
                                } else if (i11 == 1682927731) {
                                    int i18 = i10 - 8;
                                    byte[] bArr4 = p;
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length + i18);
                                    o0cVar.setPosition(position + 8);
                                    o0cVar.readBytes(bArrCopyOf, bArr4.length, i18);
                                    listOf = qqb.buildInitializationData(bArrCopyOf);
                                } else {
                                    if (i11 == 1684425825) {
                                        byte[] bArr5 = new byte[i10 - 8];
                                        bArr5[0] = BuiltinOptions.CumsumOptions;
                                        bArr5[1] = 76;
                                        bArr5[2] = BuiltinOptions.ScatterNdOptions;
                                        bArr5[3] = BuiltinOptions.ZerosLikeOptions;
                                        o0cVar.setPosition(position + 12);
                                        o0cVar.readBytes(bArr5, 4, i10 - 12);
                                        listOf = qk7.of(bArr5);
                                    } else if (i11 == 1634492771) {
                                        int i19 = i10 - 12;
                                        byte[] bArr6 = new byte[i19];
                                        o0cVar.setPosition(position + 12);
                                        o0cVar.readBytes(bArr6, 0, i19);
                                        Pair<Integer, Integer> alacAudioSpecificConfig = m42.parseAlacAudioSpecificConfig(bArr6);
                                        int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                        int iIntValue3 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                        listOf = qk7.of(bArr6);
                                        unsignedFixedPoint1616 = iIntValue2;
                                        unsignedShort2 = iIntValue3;
                                    } else if (i11 == 1767990114) {
                                        o0cVar.setPosition(position + 9);
                                        int unsignedLeb128ToInt = o0cVar.readUnsignedLeb128ToInt();
                                        byte[] bArr7 = new byte[unsignedLeb128ToInt];
                                        o0cVar.readBytes(bArr7, 0, unsignedLeb128ToInt);
                                        strBuildIamfCodecString = m42.buildIamfCodecString(bArr7);
                                        listOf = qk7.of(bArr7);
                                    } else if (i11 == 1885564227) {
                                        o0cVar.setPosition(position + 12);
                                        ByteOrder byteOrder = (o0cVar.readUnsignedByte() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                        int unsignedByte3 = o0cVar.readUnsignedByte();
                                        if (iIntValue == 1768973165) {
                                            pcmEncoding = x8h.getPcmEncoding(unsignedByte3, byteOrder);
                                            i12 = -1;
                                        } else {
                                            pcmEncoding = (iIntValue == 1718641517 && unsignedByte3 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : i15;
                                            i12 = -1;
                                        }
                                        i15 = pcmEncoding;
                                        if (pcmEncoding != i12) {
                                            str3 = hfa.P;
                                        }
                                    } else {
                                        strBuildIamfCodecString = str4;
                                    }
                                    strBuildIamfCodecString = str4;
                                }
                                strBuildIamfCodecString = str4;
                            }
                            position += i10;
                            i14 = i4;
                            str8 = str5;
                            str4 = strBuildIamfCodecString;
                            i13 = i3;
                        }
                    }
                    strBuildIamfCodecString = str4;
                    position += i10;
                    i14 = i4;
                    str8 = str5;
                    str4 = strBuildIamfCodecString;
                    i13 = i3;
                }
                if (hVar.b == null || str3 == null) {
                }
                androidx.media3.common.a.b language = new androidx.media3.common.a.b().setId(i5).setSampleMimeType(str3).setCodecs(str4).setChannelCount(unsignedShort2).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i15).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
                if (esdsFromParent != null) {
                    language.setAverageBitrate(y08.saturatedCast(esdsFromParent.c)).setPeakBitrate(y08.saturatedCast(esdsFromParent.d));
                } else if (btrtFromParent != null) {
                    language.setAverageBitrate(y08.saturatedCast(btrtFromParent.a)).setPeakBitrate(y08.saturatedCast(btrtFromParent.b));
                }
                hVar.b = language.build();
                return;
            }
            str2 = hfa.f0;
        }
        String str10 = str2;
        i9 = i8;
        str3 = str10;
        int i110 = i9;
        str4 = null;
        listOf = null;
        esdsFromParent = null;
        a btrtFromParent2 = null;
        while (position - i13 < i14) {
            o0cVar.setPosition(position);
            i10 = o0cVar.readInt();
            if (i10 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            s85.checkContainerInput(z2, "childAtomSize must be positive");
            i11 = o0cVar.readInt();
            if (i11 == 1835557187) {
                o0cVar.setPosition(position + 8);
                o0cVar.skipBytes(1);
                unsignedByte2 = o0cVar.readUnsignedByte();
                o0cVar.skipBytes(1);
                if (Objects.equals(str3, str8)) {
                    str7 = String.format("mhm1.%02X", Integer.valueOf(unsignedByte2));
                } else {
                    str7 = String.format("mha1.%02X", Integer.valueOf(unsignedByte2));
                }
                int unsignedShort4 = o0cVar.readUnsignedShort();
                str4 = str7;
                bArr3 = new byte[unsignedShort4];
                str5 = str8;
                o0cVar.readBytes(bArr3, 0, unsignedShort4);
                if (listOf == null) {
                    qk7VarOf = qk7.of(bArr3);
                } else {
                    qk7VarOf = qk7.of(bArr3, listOf.get(0));
                }
                listOf = qk7VarOf;
            } else {
                str5 = str8;
                if (i11 == 1835557200) {
                    o0cVar.setPosition(position + 8);
                    unsignedByte = o0cVar.readUnsignedByte();
                    if (unsignedByte > 0) {
                        bArr2 = new byte[unsignedByte];
                        o0cVar.readBytes(bArr2, 0, unsignedByte);
                        if (listOf == null) {
                            listOf = qk7.of(bArr2);
                        } else {
                            listOf = qk7.of(listOf.get(0), bArr2);
                        }
                    }
                } else {
                    if (i11 != 1702061171) {
                        if (i11 == 1702061171) {
                            iFindBoxPosition = position;
                        } else {
                            iFindBoxPosition = findBoxPosition(o0cVar, pka.w0, position, i10);
                        }
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(o0cVar, iFindBoxPosition);
                            str3 = esdsFromParent.a;
                            bArr = esdsFromParent.b;
                            if (bArr == null) {
                                strBuildIamfCodecString = str4;
                            } else if (hfa.b0.equals(str3)) {
                                listOf = unh.parseVorbisCsdFromEsdsInitializationData(bArr);
                                strBuildIamfCodecString = str4;
                            } else {
                                if (hfa.H.equals(str3)) {
                                    j.c audioSpecificConfig2 = defpackage.j.parseAudioSpecificConfig(bArr);
                                    int i111 = audioSpecificConfig2.a;
                                    int i112 = audioSpecificConfig2.b;
                                    str6 = audioSpecificConfig2.c;
                                    unsignedFixedPoint1616 = i111;
                                    unsignedShort2 = i112;
                                } else {
                                    str6 = str4;
                                }
                                String str11 = str6;
                                listOf = qk7.of(bArr);
                                strBuildIamfCodecString = str11;
                            }
                        } else {
                            strBuildIamfCodecString = str4;
                        }
                    } else {
                        if (i11 == 1702061171) {
                            iFindBoxPosition = position;
                        } else {
                            iFindBoxPosition = findBoxPosition(o0cVar, pka.w0, position, i10);
                        }
                        if (iFindBoxPosition != -1) {
                            esdsFromParent = parseEsdsFromParent(o0cVar, iFindBoxPosition);
                            str3 = esdsFromParent.a;
                            bArr = esdsFromParent.b;
                            if (bArr == null) {
                                strBuildIamfCodecString = str4;
                            } else if (hfa.b0.equals(str3)) {
                                listOf = unh.parseVorbisCsdFromEsdsInitializationData(bArr);
                                strBuildIamfCodecString = str4;
                            } else {
                                if (hfa.H.equals(str3)) {
                                    j.c audioSpecificConfig3 = defpackage.j.parseAudioSpecificConfig(bArr);
                                    int i113 = audioSpecificConfig3.a;
                                    int i114 = audioSpecificConfig3.b;
                                    str6 = audioSpecificConfig3.c;
                                    unsignedFixedPoint1616 = i113;
                                    unsignedShort2 = i114;
                                } else {
                                    str6 = str4;
                                }
                                String str12 = str6;
                                listOf = qk7.of(bArr);
                                strBuildIamfCodecString = str12;
                            }
                        } else {
                            strBuildIamfCodecString = str4;
                        }
                    }
                    position += i10;
                    i14 = i4;
                    str8 = str5;
                    str4 = strBuildIamfCodecString;
                    i13 = i3;
                }
            }
            strBuildIamfCodecString = str4;
            position += i10;
            i14 = i4;
            str8 = str5;
            str4 = strBuildIamfCodecString;
            i13 = i3;
        }
        if (hVar.b == null) {
        }
    }

    private static l92 parseAv1c(o0c o0cVar) {
        l92.b bVar = new l92.b();
        n0c n0cVar = new n0c(o0cVar.getData());
        n0cVar.setPosition(o0cVar.getPosition() * 8);
        n0cVar.skipBytes(1);
        int bits = n0cVar.readBits(3);
        n0cVar.skipBits(6);
        boolean bit = n0cVar.readBit();
        boolean bit2 = n0cVar.readBit();
        if (bits == 2 && bit) {
            bVar.setLumaBitdepth(bit2 ? 12 : 10);
            bVar.setChromaBitdepth(bit2 ? 12 : 10);
        } else if (bits <= 2) {
            bVar.setLumaBitdepth(bit ? 10 : 8);
            bVar.setChromaBitdepth(bit ? 10 : 8);
        }
        n0cVar.skipBits(13);
        n0cVar.skipBit();
        int bits2 = n0cVar.readBits(4);
        if (bits2 != 1) {
            q49.i(a, "Unsupported obu_type: " + bits2);
            return bVar.build();
        }
        if (n0cVar.readBit()) {
            q49.i(a, "Unsupported obu_extension_flag");
            return bVar.build();
        }
        boolean bit3 = n0cVar.readBit();
        n0cVar.skipBit();
        if (bit3 && n0cVar.readBits(8) > 127) {
            q49.i(a, "Excessive obu_size");
            return bVar.build();
        }
        int bits3 = n0cVar.readBits(3);
        n0cVar.skipBit();
        if (n0cVar.readBit()) {
            q49.i(a, "Unsupported reduced_still_picture_header");
            return bVar.build();
        }
        if (n0cVar.readBit()) {
            q49.i(a, "Unsupported timing_info_present_flag");
            return bVar.build();
        }
        if (n0cVar.readBit()) {
            q49.i(a, "Unsupported initial_display_delay_present_flag");
            return bVar.build();
        }
        int bits4 = n0cVar.readBits(5);
        boolean z = false;
        for (int i2 = 0; i2 <= bits4; i2++) {
            n0cVar.skipBits(12);
            if (n0cVar.readBits(5) > 7) {
                n0cVar.skipBit();
            }
        }
        int bits5 = n0cVar.readBits(4);
        int bits6 = n0cVar.readBits(4);
        n0cVar.skipBits(bits5 + 1);
        n0cVar.skipBits(bits6 + 1);
        if (n0cVar.readBit()) {
            n0cVar.skipBits(7);
        }
        n0cVar.skipBits(7);
        boolean bit4 = n0cVar.readBit();
        if (bit4) {
            n0cVar.skipBits(2);
        }
        if ((n0cVar.readBit() ? 2 : n0cVar.readBits(1)) > 0 && !n0cVar.readBit()) {
            n0cVar.skipBits(1);
        }
        if (bit4) {
            n0cVar.skipBits(3);
        }
        n0cVar.skipBits(3);
        boolean bit5 = n0cVar.readBit();
        if (bits3 == 2 && bit5) {
            n0cVar.skipBit();
        }
        if (bits3 != 1 && n0cVar.readBit()) {
            z = true;
        }
        if (n0cVar.readBit()) {
            int bits7 = n0cVar.readBits(8);
            int bits8 = n0cVar.readBits(8);
            bVar.setColorSpace(l92.isoColorPrimariesToColorSpace(bits7)).setColorRange(((z || bits7 != 1 || bits8 != 13 || n0cVar.readBits(8) != 0) ? n0cVar.readBits(1) : 1) != 1 ? 2 : 1).setColorTransfer(l92.isoTransferCharacteristicsToColorTransfer(bits8));
        }
        return bVar.build();
    }

    private static a parseBtrtFromParent(o0c o0cVar, int i2) {
        o0cVar.setPosition(i2 + 8);
        o0cVar.skipBytes(4);
        return new a(o0cVar.readUnsignedInt(), o0cVar.readUnsignedInt());
    }

    @l1b
    private static Pair<long[], long[]> parseEdts(pka.b bVar) {
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.E0);
        if (leafBoxOfType == null) {
            return null;
        }
        o0c o0cVar = leafBoxOfType.W1;
        o0cVar.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(o0cVar.readInt());
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i2 = 0; i2 < unsignedIntToInt; i2++) {
            jArr[i2] = fullBoxVersion == 1 ? o0cVar.readUnsignedLongToLong() : o0cVar.readUnsignedInt();
            jArr2[i2] = fullBoxVersion == 1 ? o0cVar.readLong() : o0cVar.readInt();
            if (o0cVar.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            o0cVar.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c parseEsdsFromParent(o0c o0cVar, int i2) {
        o0cVar.setPosition(i2 + 12);
        o0cVar.skipBytes(1);
        parseExpandableClassSize(o0cVar);
        o0cVar.skipBytes(2);
        int unsignedByte = o0cVar.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            o0cVar.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            o0cVar.skipBytes(o0cVar.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            o0cVar.skipBytes(2);
        }
        o0cVar.skipBytes(1);
        parseExpandableClassSize(o0cVar);
        String mimeTypeFromMp4ObjectType = hfa.getMimeTypeFromMp4ObjectType(o0cVar.readUnsignedByte());
        if (hfa.K.equals(mimeTypeFromMp4ObjectType) || hfa.X.equals(mimeTypeFromMp4ObjectType) || hfa.Y.equals(mimeTypeFromMp4ObjectType)) {
            return new c(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        o0cVar.skipBytes(4);
        long unsignedInt = o0cVar.readUnsignedInt();
        long unsignedInt2 = o0cVar.readUnsignedInt();
        o0cVar.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(o0cVar);
        byte[] bArr = new byte[expandableClassSize];
        o0cVar.readBytes(bArr, 0, expandableClassSize);
        return new c(mimeTypeFromMp4ObjectType, bArr, unsignedInt2 > 0 ? unsignedInt2 : -1L, unsignedInt > 0 ? unsignedInt : -1L);
    }

    private static int parseExpandableClassSize(o0c o0cVar) {
        int unsignedByte = o0cVar.readUnsignedByte();
        int i2 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = o0cVar.readUnsignedByte();
            i2 = (i2 << 7) | (unsignedByte & 127);
        }
        return i2;
    }

    public static int parseFullBoxFlags(int i2) {
        return i2 & 16777215;
    }

    public static int parseFullBoxVersion(int i2) {
        return (i2 >> 24) & 255;
    }

    private static int parseHdlr(o0c o0cVar) {
        o0cVar.setPosition(16);
        return o0cVar.readInt();
    }

    @l1b
    private static ada parseIlst(o0c o0cVar, int i2) {
        o0cVar.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (o0cVar.getPosition() < i2) {
            ada.a ilstElement = cea.parseIlstElement(o0cVar);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ada(arrayList);
    }

    private static e parseMdhd(o0c o0cVar) {
        long jScaleLargeTimestamp;
        o0cVar.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(o0cVar.readInt());
        o0cVar.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        long unsignedInt = o0cVar.readUnsignedInt();
        int position = o0cVar.getPosition();
        int i2 = fullBoxVersion == 0 ? 4 : 8;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                o0cVar.skipBytes(i2);
                break;
            }
            if (o0cVar.getData()[position + i3] != -1) {
                long unsignedInt2 = fullBoxVersion == 0 ? o0cVar.readUnsignedInt() : o0cVar.readUnsignedLongToLong();
                if (unsignedInt2 == 0) {
                    break;
                }
                jScaleLargeTimestamp = x8h.scaleLargeTimestamp(unsignedInt2, 1000000L, unsignedInt);
                return new e(unsignedInt, jScaleLargeTimestamp, getLanguageFromCode(o0cVar.readUnsignedShort()));
            }
            i3++;
        }
        jScaleLargeTimestamp = -9223372036854775807L;
        return new e(unsignedInt, jScaleLargeTimestamp, getLanguageFromCode(o0cVar.readUnsignedShort()));
    }

    @l1b
    public static ada parseMdtaFromMeta(pka.b bVar) {
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.G0);
        pka.c leafBoxOfType2 = bVar.getLeafBoxOfType(pka.v1);
        pka.c leafBoxOfType3 = bVar.getLeafBoxOfType(pka.w1);
        if (leafBoxOfType == null || leafBoxOfType2 == null || leafBoxOfType3 == null || parseHdlr(leafBoxOfType.W1) != 1835299937) {
            return null;
        }
        o0c o0cVar = leafBoxOfType2.W1;
        o0cVar.setPosition(12);
        int i2 = o0cVar.readInt();
        String[] strArr = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = o0cVar.readInt();
            o0cVar.skipBytes(4);
            strArr[i3] = o0cVar.readString(i4 - 8);
        }
        o0c o0cVar2 = leafBoxOfType3.W1;
        o0cVar2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (o0cVar2.bytesLeft() > 8) {
            int position = o0cVar2.getPosition();
            int i5 = o0cVar2.readInt();
            int i6 = o0cVar2.readInt() - 1;
            if (i6 < 0 || i6 >= i2) {
                q49.w(a, "Skipped metadata with unknown key index: " + i6);
            } else {
                dy9 mdtaMetadataEntryFromIlst = cea.parseMdtaMetadataEntryFromIlst(o0cVar2, position + i5, strArr[i6]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            o0cVar2.setPosition(position + i5);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ada(arrayList);
    }

    private static void parseMetaDataSampleEntry(o0c o0cVar, int i2, int i3, int i4, h hVar) {
        o0cVar.setPosition(i3 + 16);
        if (i2 == 1835365492) {
            o0cVar.readNullTerminatedString();
            String nullTerminatedString = o0cVar.readNullTerminatedString();
            if (nullTerminatedString != null) {
                hVar.b = new androidx.media3.common.a.b().setId(i4).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static wka parseMvhd(o0c o0cVar) {
        long unsignedInt;
        long unsignedInt2;
        o0cVar.setPosition(8);
        if (parseFullBoxVersion(o0cVar.readInt()) == 0) {
            unsignedInt = o0cVar.readUnsignedInt();
            unsignedInt2 = o0cVar.readUnsignedInt();
        } else {
            unsignedInt = o0cVar.readLong();
            unsignedInt2 = o0cVar.readLong();
        }
        return new wka(unsignedInt, unsignedInt2, o0cVar.readUnsignedInt());
    }

    private static float parsePaspFromParent(o0c o0cVar, int i2) {
        o0cVar.setPosition(i2 + 8);
        return o0cVar.readUnsignedIntToInt() / o0cVar.readUnsignedIntToInt();
    }

    @l1b
    private static byte[] parseProjFromParent(o0c o0cVar, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            o0cVar.setPosition(i4);
            int i5 = o0cVar.readInt();
            if (o0cVar.readInt() == 1886547818) {
                return Arrays.copyOfRange(o0cVar.getData(), i4, i5 + i4);
            }
            i4 += i5;
        }
        return null;
    }

    @l1b
    private static Pair<Integer, igg> parseSampleEntryEncryptionData(o0c o0cVar, int i2, int i3) throws b1c {
        Pair<Integer, igg> pairA;
        int position = o0cVar.getPosition();
        while (position - i2 < i3) {
            o0cVar.setPosition(position);
            int i4 = o0cVar.readInt();
            s85.checkContainerInput(i4 > 0, "childAtomSize must be positive");
            if (o0cVar.readInt() == 1936289382 && (pairA = a(o0cVar, position, i4)) != null) {
                return pairA;
            }
            position += i4;
        }
        return null;
    }

    @l1b
    private static igg parseSchiFromParent(o0c o0cVar, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            o0cVar.setPosition(i6);
            int i7 = o0cVar.readInt();
            if (o0cVar.readInt() == 1952804451) {
                int fullBoxVersion = parseFullBoxVersion(o0cVar.readInt());
                o0cVar.skipBytes(1);
                if (fullBoxVersion == 0) {
                    o0cVar.skipBytes(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int unsignedByte = o0cVar.readUnsignedByte();
                    i4 = unsignedByte & 15;
                    i5 = (unsignedByte & 240) >> 4;
                }
                boolean z = o0cVar.readUnsignedByte() == 1;
                int unsignedByte2 = o0cVar.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                o0cVar.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = o0cVar.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    o0cVar.readBytes(bArr, 0, unsignedByte3);
                }
                return new igg(z, str, unsignedByte2, bArr2, i5, i4, bArr);
            }
            i6 += i7;
        }
    }

    public static sgg parseStbl(hgg hggVar, pka.b bVar, eq6 eq6Var) throws b1c {
        f jVar;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i2;
        int i3;
        long[] jArr;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        int i4;
        boolean z2;
        int i5;
        hgg hggVarCopyWithFormat;
        int[] iArr2;
        long[] jArr2;
        long j2;
        long j3;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr3;
        boolean z3;
        int i10;
        int i11;
        hgg hggVarCopyWithFormat2 = hggVar;
        pka.c leafBoxOfType = bVar.getLeafBoxOfType(pka.f1);
        if (leafBoxOfType != null) {
            jVar = new i(leafBoxOfType, hggVarCopyWithFormat2.g);
        } else {
            pka.c leafBoxOfType2 = bVar.getLeafBoxOfType(pka.g1);
            if (leafBoxOfType2 == null) {
                throw b1c.createForMalformedContainer("Track has no sample table size information", null);
            }
            jVar = new j(leafBoxOfType2);
        }
        int sampleCount = jVar.getSampleCount();
        if (sampleCount == 0) {
            return new sgg(hggVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (hggVarCopyWithFormat2.b == 2) {
            long j4 = hggVarCopyWithFormat2.f;
            if (j4 > 0) {
                hggVarCopyWithFormat2 = hggVarCopyWithFormat2.copyWithFormat(hggVarCopyWithFormat2.g.buildUpon().setFrameRate(sampleCount / (j4 / 1000000.0f)).build());
            }
        }
        pka.c leafBoxOfType3 = bVar.getLeafBoxOfType(pka.h1);
        if (leafBoxOfType3 == null) {
            leafBoxOfType3 = (pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.i1));
            z = true;
        } else {
            z = false;
        }
        o0c o0cVar = leafBoxOfType3.W1;
        o0c o0cVar2 = ((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.e1))).W1;
        o0c o0cVar3 = ((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.b1))).W1;
        pka.c leafBoxOfType4 = bVar.getLeafBoxOfType(pka.c1);
        o0c o0cVar4 = leafBoxOfType4 != null ? leafBoxOfType4.W1 : null;
        pka.c leafBoxOfType5 = bVar.getLeafBoxOfType(pka.d1);
        o0c o0cVar5 = leafBoxOfType5 != null ? leafBoxOfType5.W1 : null;
        b bVar2 = new b(o0cVar2, o0cVar, z);
        o0cVar3.setPosition(12);
        int unsignedIntToInt4 = o0cVar3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = o0cVar3.readUnsignedIntToInt();
        int unsignedIntToInt6 = o0cVar3.readUnsignedIntToInt();
        if (o0cVar5 != null) {
            o0cVar5.setPosition(12);
            unsignedIntToInt = o0cVar5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (o0cVar4 != null) {
            o0cVar4.setPosition(12);
            unsignedIntToInt3 = o0cVar4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = o0cVar4.readUnsignedIntToInt() - 1;
            } else {
                unsignedIntToInt2 = -1;
                o0cVar4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
        }
        int fixedSampleSize = jVar.getFixedSampleSize();
        String str = hggVarCopyWithFormat2.g.o;
        if (fixedSampleSize != -1 && (hfa.P.equals(str) || hfa.R.equals(str) || hfa.Q.equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0) {
            int i12 = bVar2.a;
            long[] jArr3 = new long[i12];
            int[] iArr4 = new int[i12];
            while (bVar2.moveNext()) {
                int i13 = bVar2.b;
                jArr3[i13] = bVar2.d;
                iArr4[i13] = bVar2.c;
            }
            br5.b bVarRechunk = br5.rechunk(fixedSampleSize, jArr3, iArr4, unsignedIntToInt6);
            jArr = bVarRechunk.a;
            int[] iArr5 = bVarRechunk.b;
            int i14 = bVarRechunk.c;
            long[] jArr4 = bVarRechunk.d;
            iArrCopyOf = bVarRechunk.e;
            long j5 = bVarRechunk.f;
            j3 = bVarRechunk.g;
            hggVarCopyWithFormat = hggVarCopyWithFormat2;
            iArr2 = iArr5;
            i2 = i14;
            jArr2 = jArr4;
            j2 = j5;
        } else {
            long[] jArr5 = new long[sampleCount];
            int[] iArr6 = new int[sampleCount];
            long[] jArr6 = new long[sampleCount];
            int[] iArr7 = new int[sampleCount];
            int i15 = unsignedIntToInt4;
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i16 = unsignedIntToInt;
            i2 = 0;
            int i17 = 0;
            int i18 = 0;
            int unsignedIntToInt8 = 0;
            long j6 = 0;
            long j7 = 0;
            long j8 = 0;
            hgg hggVar2 = hggVarCopyWithFormat2;
            int i19 = 0;
            while (true) {
                if (i19 >= sampleCount) {
                    i3 = unsignedIntToInt3;
                    jArr = jArr5;
                    iArr = iArr6;
                    jArrCopyOf = jArr6;
                    iArrCopyOf = iArr7;
                    i4 = i17;
                    break;
                }
                long j9 = j8;
                int i20 = i17;
                boolean zMoveNext = true;
                while (i20 == 0) {
                    zMoveNext = bVar2.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i21 = unsignedIntToInt6;
                    long j10 = bVar2.d;
                    i20 = bVar2.c;
                    j9 = j10;
                    unsignedIntToInt6 = i21;
                    unsignedIntToInt3 = unsignedIntToInt3;
                    sampleCount = sampleCount;
                }
                int i22 = sampleCount;
                int i23 = unsignedIntToInt6;
                i3 = unsignedIntToInt3;
                if (!zMoveNext) {
                    q49.w(a, "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr5, i19);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr6, i19);
                    jArrCopyOf = Arrays.copyOf(jArr6, i19);
                    iArrCopyOf = Arrays.copyOf(iArr7, i19);
                    jArr = jArrCopyOf2;
                    iArr = iArrCopyOf2;
                    sampleCount = i19;
                    i4 = i20;
                    break;
                }
                if (o0cVar5 != null) {
                    while (unsignedIntToInt8 == 0 && i16 > 0) {
                        unsignedIntToInt8 = o0cVar5.readUnsignedIntToInt();
                        i18 = o0cVar5.readInt();
                        i16--;
                    }
                    unsignedIntToInt8--;
                }
                int i24 = i18;
                jArr5[i19] = j9;
                int nextSampleSize = jVar.readNextSampleSize();
                iArr6[i19] = nextSampleSize;
                b bVar3 = bVar2;
                f fVar = jVar;
                j7 += (long) nextSampleSize;
                if (nextSampleSize > i2) {
                    i2 = nextSampleSize;
                }
                jArr6[i19] = j6 + ((long) i24);
                iArr7[i19] = o0cVar4 == null ? 1 : 0;
                if (i19 == unsignedIntToInt7) {
                    iArr7[i19] = 1;
                    i7 = i3 - 1;
                    if (i7 > 0) {
                        unsignedIntToInt7 = ((o0c) r80.checkNotNull(o0cVar4)).readUnsignedIntToInt() - 1;
                    }
                    i6 = unsignedIntToInt7;
                } else {
                    i6 = unsignedIntToInt7;
                    i7 = i3;
                }
                j6 += (long) i23;
                unsignedIntToInt5--;
                if (unsignedIntToInt5 != 0 || i15 <= 0) {
                    i8 = i23;
                    i9 = i15;
                } else {
                    int unsignedIntToInt9 = o0cVar3.readUnsignedIntToInt();
                    i8 = o0cVar3.readInt();
                    i9 = i15 - 1;
                    unsignedIntToInt5 = unsignedIntToInt9;
                }
                int i25 = i8;
                long j11 = j9 + ((long) iArr6[i19]);
                i17 = i20 - 1;
                i19++;
                j8 = j11;
                i18 = i24;
                unsignedIntToInt7 = i6;
                sampleCount = i22;
                bVar2 = bVar3;
                int i26 = i9;
                unsignedIntToInt6 = i25;
                i15 = i26;
                unsignedIntToInt3 = i7;
                jVar = fVar;
            }
            long j12 = j6 + ((long) i18);
            if (o0cVar5 == null) {
                z2 = true;
                break;
            }
            while (true) {
                if (i16 <= 0) {
                    z2 = true;
                    break;
                }
                if (o0cVar5.readUnsignedIntToInt() != 0) {
                    z2 = false;
                    break;
                }
                o0cVar5.readInt();
                i16--;
            }
            if (i3 == 0 && unsignedIntToInt5 == 0 && i4 == 0 && i15 == 0) {
                i5 = unsignedIntToInt8;
                if (i5 == 0 && z2) {
                    hggVarCopyWithFormat = hggVar2;
                }
                iArr2 = iArr;
                jArr2 = jArrCopyOf;
                j2 = j12;
                j3 = j7;
            } else {
                i5 = unsignedIntToInt8;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            hggVarCopyWithFormat = hggVar2;
            sb.append(hggVarCopyWithFormat.a);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i3);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(unsignedIntToInt5);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i4);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i15);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i5);
            sb.append(!z2 ? ", ctts invalid" : "");
            q49.w(a, sb.toString());
            iArr2 = iArr;
            jArr2 = jArrCopyOf;
            j2 = j12;
            j3 = j7;
        }
        int[] iArr8 = iArrCopyOf;
        long j13 = hggVarCopyWithFormat.f;
        if (j13 > 0) {
            long jScaleLargeValue = x8h.scaleLargeValue(j3 * 8, 1000000L, j13, RoundingMode.HALF_DOWN);
            if (jScaleLargeValue > 0 && jScaleLargeValue < 2147483647L) {
                hggVarCopyWithFormat = hggVarCopyWithFormat.copyWithFormat(hggVarCopyWithFormat.g.buildUpon().setAverageBitrate((int) jScaleLargeValue).build());
            }
        }
        int[] iArr9 = iArr8;
        long jScaleLargeTimestamp = x8h.scaleLargeTimestamp(j2, 1000000L, hggVarCopyWithFormat.c);
        long[] jArr7 = hggVarCopyWithFormat.i;
        if (jArr7 == null) {
            x8h.scaleLargeTimestampsInPlace(jArr2, 1000000L, hggVarCopyWithFormat.c);
            return new sgg(hggVarCopyWithFormat, jArr, iArr2, i2, jArr2, iArr9, jScaleLargeTimestamp);
        }
        if (jArr7.length == 1 && hggVarCopyWithFormat.b == 1 && jArr2.length >= 2) {
            long j14 = ((long[]) r80.checkNotNull(hggVarCopyWithFormat.j))[0];
            long jScaleLargeTimestamp2 = x8h.scaleLargeTimestamp(hggVarCopyWithFormat.i[0], hggVarCopyWithFormat.c, hggVarCopyWithFormat.d) + j14;
            if (canApplyEditWithGaplessInfo(jArr2, j2, j14, jScaleLargeTimestamp2)) {
                long j15 = j2 - jScaleLargeTimestamp2;
                long jScaleLargeTimestamp3 = x8h.scaleLargeTimestamp(j14 - jArr2[0], hggVarCopyWithFormat.g.H, hggVarCopyWithFormat.c);
                long jScaleLargeTimestamp4 = x8h.scaleLargeTimestamp(j15, hggVarCopyWithFormat.g.H, hggVarCopyWithFormat.c);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    eq6Var.a = (int) jScaleLargeTimestamp3;
                    eq6Var.b = (int) jScaleLargeTimestamp4;
                    x8h.scaleLargeTimestampsInPlace(jArr2, 1000000L, hggVarCopyWithFormat.c);
                    return new sgg(hggVarCopyWithFormat, jArr, iArr2, i2, jArr2, iArr9, x8h.scaleLargeTimestamp(hggVarCopyWithFormat.i[0], 1000000L, hggVarCopyWithFormat.d));
                }
            }
        }
        long[] jArr8 = hggVarCopyWithFormat.i;
        if (jArr8.length == 1 && jArr8[0] == 0) {
            long j16 = ((long[]) r80.checkNotNull(hggVarCopyWithFormat.j))[0];
            for (int i27 = 0; i27 < jArr2.length; i27++) {
                jArr2[i27] = x8h.scaleLargeTimestamp(jArr2[i27] - j16, 1000000L, hggVarCopyWithFormat.c);
            }
            return new sgg(hggVarCopyWithFormat, jArr, iArr2, i2, jArr2, iArr9, x8h.scaleLargeTimestamp(j2 - j16, 1000000L, hggVarCopyWithFormat.c));
        }
        boolean z4 = hggVarCopyWithFormat.b == 1;
        int[] iArr10 = new int[jArr8.length];
        int[] iArr11 = new int[jArr8.length];
        long[] jArr9 = (long[]) r80.checkNotNull(hggVarCopyWithFormat.j);
        int i28 = 0;
        boolean z5 = false;
        int i29 = 0;
        int i30 = 0;
        while (true) {
            long[] jArr10 = hggVarCopyWithFormat.i;
            if (i28 >= jArr10.length) {
                break;
            }
            int i31 = i2;
            long j17 = jArr9[i28];
            if (j17 != -1) {
                boolean z6 = z5;
                int i32 = i29;
                long jScaleLargeTimestamp5 = x8h.scaleLargeTimestamp(jArr10[i28], hggVarCopyWithFormat.c, hggVarCopyWithFormat.d);
                iArr10[i28] = x8h.binarySearchFloor(jArr2, j17, true, true);
                long j18 = j17 + jScaleLargeTimestamp5;
                iArr11[i28] = x8h.binarySearchCeil(jArr2, j18, z4, false);
                int i33 = iArr10[i28];
                while (true) {
                    i11 = iArr10[i28];
                    iArr3 = iArr9;
                    if (i11 < 0 || (iArr3[i11] & 1) != 0) {
                        break;
                    }
                    iArr10[i28] = i11 - 1;
                    iArr9 = iArr3;
                }
                if (i11 < 0) {
                    iArr10[i28] = i33;
                    while (true) {
                        int i34 = iArr10[i28];
                        if (i34 >= iArr11[i28] || (iArr3[i34] & 1) != 0) {
                            break;
                        }
                        iArr10[i28] = i34 + 1;
                    }
                }
                if (hggVarCopyWithFormat.b == 2 && iArr10[i28] != iArr11[i28]) {
                    while (true) {
                        int i35 = iArr11[i28];
                        if (i35 >= jArr2.length - 1 || jArr2[i35 + 1] > j18) {
                            break;
                        }
                        iArr11[i28] = i35 + 1;
                    }
                }
                int i36 = iArr11[i28];
                int i37 = iArr10[i28];
                i10 = i32 + (i36 - i37);
                z3 = z6 | (i30 != i37);
                i30 = i36;
            } else {
                int i38 = i29;
                iArr3 = iArr9;
                z3 = z5;
                i10 = i38;
            }
            i28++;
            iArr9 = iArr3;
            z5 = z3;
            iArr2 = iArr2;
            i29 = i10;
            i2 = i31;
            sampleCount = sampleCount;
        }
        int[] iArr12 = iArr2;
        int i39 = i29;
        int i40 = i2;
        int[] iArr13 = iArr9;
        boolean z7 = z5 | (i39 != sampleCount);
        long[] jArr11 = z7 ? new long[i39] : jArr;
        int[] iArr14 = z7 ? new int[i39] : iArr12;
        int i41 = z7 ? 0 : i40;
        int[] iArr15 = z7 ? new int[i39] : iArr13;
        long[] jArr12 = new long[i39];
        int i42 = i41;
        int i43 = 0;
        int i44 = 0;
        long j19 = 0;
        boolean z8 = false;
        while (i43 < hggVarCopyWithFormat.i.length) {
            long j20 = hggVarCopyWithFormat.j[i43];
            int i45 = iArr10[i43];
            int[] iArr16 = iArr10;
            int i46 = iArr11[i43];
            int[] iArr17 = iArr11;
            if (z7) {
                int i47 = i46 - i45;
                System.arraycopy(jArr, i45, jArr11, i44, i47);
                System.arraycopy(iArr12, i45, iArr14, i44, i47);
                System.arraycopy(iArr13, i45, iArr15, i44, i47);
            }
            int i48 = i42;
            while (i45 < i46) {
                int i49 = i46;
                int[] iArr18 = iArr13;
                long jScaleLargeTimestamp6 = x8h.scaleLargeTimestamp(j19, 1000000L, hggVarCopyWithFormat.d);
                long[] jArr13 = jArr11;
                long[] jArr14 = jArr;
                long jScaleLargeTimestamp7 = x8h.scaleLargeTimestamp(jArr2[i45] - j20, 1000000L, hggVarCopyWithFormat.c);
                if (jScaleLargeTimestamp7 < 0) {
                    z8 = true;
                }
                jArr12[i44] = jScaleLargeTimestamp6 + jScaleLargeTimestamp7;
                if (z7 && iArr14[i44] > i48) {
                    i48 = iArr12[i45];
                }
                i44++;
                i45++;
                iArr13 = iArr18;
                i46 = i49;
                jArr = jArr14;
                jArr11 = jArr13;
            }
            j19 += hggVarCopyWithFormat.i[i43];
            i43++;
            iArr13 = iArr13;
            i42 = i48;
            iArr10 = iArr16;
            iArr11 = iArr17;
            jArr11 = jArr11;
        }
        long[] jArr15 = jArr11;
        long jScaleLargeTimestamp8 = x8h.scaleLargeTimestamp(j19, 1000000L, hggVarCopyWithFormat.d);
        if (z8) {
            hggVarCopyWithFormat = hggVarCopyWithFormat.copyWithFormat(hggVarCopyWithFormat.g.buildUpon().setHasPrerollSamples(true).build());
        }
        return new sgg(hggVarCopyWithFormat, jArr15, iArr14, i42, jArr12, iArr15, jScaleLargeTimestamp8);
    }

    @l1b
    private static d parseStereoViewBox(o0c o0cVar, int i2, int i3) throws b1c {
        o0cVar.setPosition(i2 + 8);
        int position = o0cVar.getPosition();
        while (position - i2 < i3) {
            o0cVar.setPosition(position);
            int i4 = o0cVar.readInt();
            s85.checkContainerInput(i4 > 0, "childAtomSize must be positive");
            if (o0cVar.readInt() == 1937011305) {
                o0cVar.skipBytes(4);
                int unsignedByte = o0cVar.readUnsignedByte();
                return new d(new g((unsignedByte & 1) == 1, (unsignedByte & 2) == 2, (unsignedByte & 8) == 8));
            }
            position += i4;
        }
        return null;
    }

    private static h parseStsd(o0c o0cVar, k kVar, @l1b String str, @l1b DrmInitData drmInitData, boolean z) throws b1c {
        o0cVar.setPosition(12);
        int i2 = o0cVar.readInt();
        h hVar = new h(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int position = o0cVar.getPosition();
            int i4 = o0cVar.readInt();
            s85.checkContainerInput(i4 > 0, "childAtomSize must be positive");
            int i5 = o0cVar.readInt();
            if (i5 == 1635148593 || i5 == 1635148595 || i5 == 1701733238 || i5 == 1831958048 || i5 == 1836070006 || i5 == 1752589105 || i5 == 1751479857 || i5 == 1932670515 || i5 == 1211250227 || i5 == 1748121139 || i5 == 1987063864 || i5 == 1987063865 || i5 == 1635135537 || i5 == 1685479798 || i5 == 1685479729 || i5 == 1685481573 || i5 == 1685481521 || i5 == 1634760241) {
                parseVideoSampleEntry(o0cVar, i5, position, i4, kVar.a, str, kVar.d, drmInitData, hVar, i3);
            } else if (i5 == 1836069985 || i5 == 1701733217 || i5 == 1633889587 || i5 == 1700998451 || i5 == 1633889588 || i5 == 1835823201 || i5 == 1685353315 || i5 == 1685353317 || i5 == 1685353320 || i5 == 1685353324 || i5 == 1685353336 || i5 == 1935764850 || i5 == 1935767394 || i5 == 1819304813 || i5 == 1936684916 || i5 == 1953984371 || i5 == 778924082 || i5 == 778924083 || i5 == 1835557169 || i5 == 1835560241 || i5 == 1634492771 || i5 == 1634492791 || i5 == 1970037111 || i5 == 1332770163 || i5 == 1716281667 || i5 == 1767992678 || i5 == 1768973165 || i5 == 1718641517) {
                parseAudioSampleEntry(o0cVar, i5, position, i4, kVar.a, str, z, drmInitData, hVar, i3);
            } else if (i5 == 1414810956 || i5 == 1954034535 || i5 == 2004251764 || i5 == 1937010800 || i5 == 1664495672 || i5 == 1836070003) {
                parseTextSampleEntry(o0cVar, i5, position, i4, kVar, str, hVar);
            } else if (i5 == 1835365492) {
                parseMetaDataSampleEntry(o0cVar, i5, position, kVar.a, hVar);
            } else if (i5 == 1667329389) {
                hVar.b = new androidx.media3.common.a.b().setId(kVar.a).setSampleMimeType(hfa.L0).build();
            }
            o0cVar.setPosition(position + i4);
        }
        return hVar;
    }

    private static void parseTextSampleEntry(o0c o0cVar, int i2, int i3, int i4, k kVar, @l1b String str, h hVar) {
        o0cVar.setPosition(i3 + 16);
        String str2 = hfa.C0;
        qk7 qk7VarOf = null;
        long j2 = Long.MAX_VALUE;
        if (i2 != 1414810956) {
            if (i2 == 1954034535) {
                int i5 = i4 - 16;
                byte[] bArr = new byte[i5];
                o0cVar.readBytes(bArr, 0, i5);
                qk7VarOf = qk7.of(bArr);
                str2 = hfa.D0;
            } else if (i2 == 2004251764) {
                str2 = hfa.E0;
            } else if (i2 == 1937010800) {
                j2 = 0;
            } else if (i2 == 1664495672) {
                hVar.d = 1;
                str2 = hfa.F0;
            } else {
                if (i2 != 1836070003) {
                    throw new IllegalStateException();
                }
                int position = o0cVar.getPosition();
                o0cVar.skipBytes(4);
                if (o0cVar.readInt() == 1702061171) {
                    c esdsFromParent = parseEsdsFromParent(o0cVar, position);
                    if (esdsFromParent.b == null || esdsFromParent.b.length != 64) {
                        return;
                    }
                    qk7VarOf = qk7.of(x8h.getUtf8Bytes(formatVobsubIdx(esdsFromParent.b, kVar.e, kVar.f)));
                    str2 = hfa.H0;
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            hVar.b = new androidx.media3.common.a.b().setId(kVar.a).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j2).setInitializationData(qk7VarOf).build();
        }
    }

    private static k parseTkhd(o0c o0cVar) {
        long j2;
        int i2;
        o0cVar.setPosition(8);
        int fullBoxVersion = parseFullBoxVersion(o0cVar.readInt());
        o0cVar.skipBytes(fullBoxVersion == 0 ? 8 : 16);
        int i3 = o0cVar.readInt();
        o0cVar.skipBytes(4);
        int position = o0cVar.getPosition();
        int i4 = fullBoxVersion == 0 ? 4 : 8;
        int i5 = 0;
        while (true) {
            j2 = ij1.b;
            if (i5 >= i4) {
                o0cVar.skipBytes(i4);
                break;
            }
            if (o0cVar.getData()[position + i5] != -1) {
                long unsignedInt = fullBoxVersion == 0 ? o0cVar.readUnsignedInt() : o0cVar.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j2 = unsignedInt;
                break;
            }
            i5++;
        }
        o0cVar.skipBytes(10);
        int unsignedShort = o0cVar.readUnsignedShort();
        o0cVar.skipBytes(4);
        int i6 = o0cVar.readInt();
        int i7 = o0cVar.readInt();
        o0cVar.skipBytes(4);
        int i8 = o0cVar.readInt();
        int i9 = o0cVar.readInt();
        if (i6 == 0 && i7 == 65536 && ((i8 == -65536 || i8 == 65536) && i9 == 0)) {
            i2 = 90;
        } else if (i6 == 0 && i7 == -65536 && ((i8 == 65536 || i8 == -65536) && i9 == 0)) {
            i2 = 270;
        } else {
            i2 = ((i6 == -65536 || i6 == 65536) && i7 == 0 && i8 == 0 && i9 == -65536) ? 180 : 0;
        }
        o0cVar.skipBytes(16);
        short s = o0cVar.readShort();
        o0cVar.skipBytes(2);
        return new k(i3, j2, unsignedShort, i2, s, o0cVar.readShort());
    }

    @l1b
    public static hgg parseTrak(pka.b bVar, pka.c cVar, long j2, @l1b DrmInitData drmInitData, boolean z, boolean z2) throws b1c {
        long[] jArr;
        long[] jArr2;
        androidx.media3.common.a aVarBuild;
        pka.b containerBoxOfType;
        Pair<long[], long[]> edts;
        pka.b bVar2 = (pka.b) r80.checkNotNull(bVar.getContainerBoxOfType(pka.t0));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((pka.c) r80.checkNotNull(bVar2.getLeafBoxOfType(pka.G0))).W1));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        k tkhd = parseTkhd(((pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.C0))).W1);
        long jScaleLargeTimestamp = ij1.b;
        long j3 = j2 == ij1.b ? tkhd.b : j2;
        long j4 = parseMvhd(cVar.W1).c;
        if (j3 != ij1.b) {
            jScaleLargeTimestamp = x8h.scaleLargeTimestamp(j3, 1000000L, j4);
        }
        long j5 = jScaleLargeTimestamp;
        pka.b bVar3 = (pka.b) r80.checkNotNull(((pka.b) r80.checkNotNull(bVar2.getContainerBoxOfType(pka.u0))).getContainerBoxOfType(pka.v0));
        e mdhd = parseMdhd(((pka.c) r80.checkNotNull(bVar2.getLeafBoxOfType(pka.F0))).W1);
        pka.c leafBoxOfType = bVar3.getLeafBoxOfType(pka.H0);
        if (leafBoxOfType == null) {
            throw b1c.createForMalformedContainer("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        h stsd = parseStsd(leafBoxOfType.W1, tkhd, mdhd.c, drmInitData, z2);
        if (z || (containerBoxOfType = bVar.getContainerBoxOfType(pka.D0)) == null || (edts = parseEdts(containerBoxOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.b == null) {
            return null;
        }
        if (tkhd.c != 0) {
            oka okaVar = new oka(tkhd.c);
            androidx.media3.common.a.b bVarBuildUpon = stsd.b.buildUpon();
            ada adaVar = stsd.b.l;
            aVarBuild = bVarBuildUpon.setMetadata(adaVar != null ? adaVar.copyWithAppendedEntries(okaVar) : new ada(okaVar)).build();
        } else {
            aVarBuild = stsd.b;
        }
        return new hgg(tkhd.a, trackTypeForHdlr, mdhd.a, j4, j5, mdhd.b, aVarBuild, stsd.d, stsd.a, stsd.c, jArr, jArr2);
    }

    public static List<sgg> parseTraks(pka.b bVar, eq6 eq6Var, long j2, @l1b DrmInitData drmInitData, boolean z, boolean z2, bn6<hgg, hgg> bn6Var) throws b1c {
        hgg hggVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < bVar.Y1.size(); i2++) {
            pka.b bVar2 = bVar.Y1.get(i2);
            if (bVar2.a == 1953653099 && (hggVarApply = bn6Var.apply(parseTrak(bVar2, (pka.c) r80.checkNotNull(bVar.getLeafBoxOfType(pka.r0)), j2, drmInitData, z, z2))) != null) {
                arrayList.add(parseStbl(hggVarApply, (pka.b) r80.checkNotNull(((pka.b) r80.checkNotNull(((pka.b) r80.checkNotNull(bVar2.getContainerBoxOfType(pka.t0))).getContainerBoxOfType(pka.u0))).getContainerBoxOfType(pka.v0)), eq6Var));
            }
        }
        return arrayList;
    }

    public static ada parseUdta(pka.c cVar) {
        o0c o0cVar = cVar.W1;
        o0cVar.setPosition(8);
        ada adaVar = new ada(new ada.a[0]);
        while (o0cVar.bytesLeft() >= 8) {
            int position = o0cVar.getPosition();
            int i2 = o0cVar.readInt();
            int i3 = o0cVar.readInt();
            if (i3 == 1835365473) {
                o0cVar.setPosition(position);
                adaVar = adaVar.copyWithAppendedEntriesFrom(parseUdtaMeta(o0cVar, position + i2));
            } else if (i3 == 1936553057) {
                o0cVar.setPosition(position);
                adaVar = adaVar.copyWithAppendedEntriesFrom(t5f.parseSmta(o0cVar, position + i2));
            } else if (i3 == -1451722374) {
                adaVar = adaVar.copyWithAppendedEntriesFrom(parseXyz(o0cVar));
            }
            o0cVar.setPosition(position + i2);
        }
        return adaVar;
    }

    @l1b
    private static ada parseUdtaMeta(o0c o0cVar, int i2) {
        o0cVar.skipBytes(8);
        maybeSkipRemainingMetaBoxHeaderBytes(o0cVar);
        while (o0cVar.getPosition() < i2) {
            int position = o0cVar.getPosition();
            int i3 = o0cVar.readInt();
            if (o0cVar.readInt() == 1768715124) {
                o0cVar.setPosition(position);
                return parseIlst(o0cVar, position + i3);
            }
            o0cVar.setPosition(position + i3);
        }
        return null;
    }

    private static void parseVideoSampleEntry(o0c o0cVar, int i2, int i3, int i4, int i5, @l1b String str, int i6, @l1b DrmInitData drmInitData, h hVar, int i7) throws b1c {
        String str2;
        DrmInitData drmInitData2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = i3;
        int i14 = i4;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        h hVar2 = hVar;
        o0cVar.setPosition(i13 + 16);
        o0cVar.skipBytes(16);
        int unsignedShort = o0cVar.readUnsignedShort();
        int unsignedShort2 = o0cVar.readUnsignedShort();
        o0cVar.skipBytes(50);
        int position = o0cVar.getPosition();
        int iIntValue = i2;
        if (iIntValue == 1701733238) {
            Pair<Integer, igg> sampleEntryEncryptionData = parseSampleEntryEncryptionData(o0cVar, i13, i14);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((igg) sampleEntryEncryptionData.second).b);
                hVar2.a[i7] = (igg) sampleEntryEncryptionData.second;
            }
            o0cVar.setPosition(position);
        }
        String str3 = hfa.i;
        if (iIntValue == 1831958048) {
            str2 = hfa.r;
        } else {
            str2 = iIntValue == 1211250227 ? hfa.i : null;
        }
        float paspFromParent = 1.0f;
        int i15 = 8;
        int i16 = 8;
        ByteBuffer byteBufferAllocateHdrStaticInfo = null;
        List<byte[]> listBuild = null;
        String str4 = null;
        byte[] projFromParent = null;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        a btrtFromParent = null;
        c esdsFromParent = null;
        wra.k kVar = null;
        boolean z = false;
        while (position - i13 < i14) {
            o0cVar.setPosition(position);
            int position2 = o0cVar.getPosition();
            int i24 = o0cVar.readInt();
            if (i24 == 0 && o0cVar.getPosition() - i13 == i14) {
                break;
            }
            s85.checkContainerInput(i24 > 0, "childAtomSize must be positive");
            int i25 = o0cVar.readInt();
            if (i25 == 1635148611) {
                s85.checkContainerInput(str2 == null, null);
                o0cVar.setPosition(position2 + 8);
                bl0 bl0Var = bl0.parse(o0cVar);
                List<byte[]> list = bl0Var.a;
                hVar2.c = bl0Var.b;
                if (!z) {
                    paspFromParent = bl0Var.k;
                }
                String str5 = bl0Var.l;
                int i26 = bl0Var.j;
                int i27 = bl0Var.g;
                int i28 = bl0Var.h;
                int i29 = bl0Var.i;
                int i30 = bl0Var.e;
                int i31 = bl0Var.f;
                drmInitData2 = drmInitDataCopyWithSchemeType;
                i18 = i26;
                i23 = i28;
                iIsoTransferCharacteristicsToColorTransfer = i29;
                i15 = i30;
                listBuild = list;
                str2 = hfa.j;
                str4 = str5;
                i8 = i27;
                i16 = i31;
            } else {
                if (i25 == 1752589123) {
                    s85.checkContainerInput(str2 == null, null);
                    o0cVar.setPosition(position2 + 8);
                    h77 h77Var = h77.parse(o0cVar);
                    List<byte[]> list2 = h77Var.a;
                    hVar2.c = h77Var.b;
                    if (!z) {
                        paspFromParent = h77Var.n;
                    }
                    int i32 = h77Var.o;
                    int i33 = h77Var.c;
                    String str6 = h77Var.p;
                    int i34 = h77Var.m;
                    listBuild = list2;
                    if (i34 != -1) {
                        i17 = i34;
                    }
                    int i35 = h77Var.f;
                    int i36 = h77Var.g;
                    int i37 = h77Var.j;
                    int i38 = h77Var.k;
                    int i39 = h77Var.l;
                    int i40 = h77Var.h;
                    int i41 = h77Var.i;
                    kVar = h77Var.q;
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    unsignedShort2 = unsignedShort2;
                    iIntValue = iIntValue;
                    i23 = i38;
                    iIsoTransferCharacteristicsToColorTransfer = i39;
                    i19 = i33;
                    i20 = i35;
                    str4 = str6;
                    i16 = i41;
                    i18 = i32;
                    str2 = hfa.l;
                    i8 = i37;
                    i21 = i36;
                    i15 = i40;
                } else {
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    if (i25 == 1818785347) {
                        s85.checkContainerInput(hfa.l.equals(str2), "lhvC must follow hvcC atom");
                        wra.k kVar2 = kVar;
                        s85.checkContainerInput(kVar2 != null && kVar2.b.size() >= 2, "must have at least two layers");
                        o0cVar.setPosition(position2 + 8);
                        h77 layered = h77.parseLayered(o0cVar, (wra.k) r80.checkNotNull(kVar2));
                        s85.checkContainerInput(hVar2.c == layered.b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i42 = layered.j;
                        i8 = i22;
                        if (i42 != -1) {
                            s85.checkContainerInput(i8 == i42, "colorSpace must be the same for both views");
                        }
                        int i43 = layered.k;
                        int i44 = i23;
                        if (i43 != -1) {
                            s85.checkContainerInput(i44 == i43, "colorRange must be the same for both views");
                        }
                        int i45 = layered.l;
                        if (i45 != -1) {
                            int i46 = iIsoTransferCharacteristicsToColorTransfer;
                            i12 = i46;
                            s85.checkContainerInput(i46 == i45, "colorTransfer must be the same for both views");
                        } else {
                            i12 = iIsoTransferCharacteristicsToColorTransfer;
                        }
                        s85.checkContainerInput(i15 == layered.h, "bitdepthLuma must be the same for both views");
                        s85.checkContainerInput(i16 == layered.i, "bitdepthChroma must be the same for both views");
                        List<byte[]> list3 = listBuild;
                        if (list3 != null) {
                            listBuild = qk7.builder().addAll((Iterable) list3).addAll((Iterable) layered.a).build();
                        } else {
                            listBuild = list3;
                            s85.checkContainerInput(false, "initializationData must be already set from hvcC atom");
                        }
                        String str7 = layered.p;
                        kVar = kVar2;
                        str2 = hfa.D;
                        i23 = i44;
                        iIsoTransferCharacteristicsToColorTransfer = i12;
                        str4 = str7;
                    } else {
                        List<byte[]> list4 = listBuild;
                        i8 = i22;
                        i23 = i23;
                        int i47 = iIsoTransferCharacteristicsToColorTransfer;
                        wra.k kVar3 = kVar;
                        if (i25 == 1986361461) {
                            l lVarB = b(o0cVar, position2, i24);
                            if (lVarB == null || lVarB.a == null) {
                                i11 = i17;
                                i17 = i11;
                            } else if (kVar3 == null || kVar3.b.size() < 2) {
                                i11 = i17;
                                if (i11 == -1) {
                                    i17 = lVarB.a.a.c ? 5 : 4;
                                } else {
                                    i17 = i11;
                                }
                            } else {
                                s85.checkContainerInput(lVarB.hasBothEyeViews(), "both eye views must be marked as available");
                                s85.checkContainerInput(!lVarB.a.a.c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i11 = i17;
                                i17 = i11;
                            }
                            kVar = kVar3;
                            listBuild = list4;
                            i23 = i23;
                            iIsoTransferCharacteristicsToColorTransfer = i47;
                        } else {
                            int i48 = i17;
                            if (i25 == 1685480259 || i25 == 1685485123 || i25 == 1685485379) {
                                i9 = i48;
                                unsignedShort2 = unsignedShort2;
                                iIntValue = iIntValue;
                                int i49 = i16;
                                float f2 = paspFromParent;
                                int i50 = i15;
                                i10 = i47;
                                int i51 = i24 - 8;
                                byte[] bArr = new byte[i51];
                                o0cVar.readBytes(bArr, 0, i51);
                                if (list4 != null) {
                                    listBuild = qk7.builder().addAll((Iterable) list4).add(bArr).build();
                                } else {
                                    s85.checkContainerInput(false, "initializationData must already be set from hvcC or avcC atom");
                                    listBuild = list4;
                                }
                                o0cVar.setPosition(position2 + 8);
                                pc4 pc4Var = pc4.parse(o0cVar);
                                if (pc4Var != null) {
                                    String str8 = pc4Var.c;
                                    str2 = hfa.x;
                                    str4 = str8;
                                }
                                i16 = i49;
                                i15 = i50;
                                paspFromParent = f2;
                            } else if (i25 == 1987076931) {
                                s85.checkContainerInput(str2 == null, null);
                                String str9 = iIntValue == 1987063864 ? hfa.m : hfa.n;
                                o0cVar.setPosition(position2 + 12);
                                byte unsignedByte = (byte) o0cVar.readUnsignedByte();
                                byte unsignedByte2 = (byte) o0cVar.readUnsignedByte();
                                int unsignedByte3 = o0cVar.readUnsignedByte();
                                i16 = unsignedByte3 >> 4;
                                List<byte[]> listBuildVp9CodecPrivateInitializationData = str9.equals(hfa.n) ? m42.buildVp9CodecPrivateInitializationData(unsignedByte, unsignedByte2, (byte) i16, (byte) ((unsignedByte3 >> 1) & 7)) : list4;
                                boolean z2 = (unsignedByte3 & 1) != 0;
                                int unsignedByte4 = o0cVar.readUnsignedByte();
                                int unsignedByte5 = o0cVar.readUnsignedByte();
                                int iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace(unsignedByte4);
                                i23 = z2 ? 1 : 2;
                                iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(unsignedByte5);
                                str2 = str9;
                                listBuild = listBuildVp9CodecPrivateInitializationData;
                                i15 = i16;
                                kVar = kVar3;
                                i8 = iIsoColorPrimariesToColorSpace;
                                i17 = i48;
                            } else if (i25 == 1635135811) {
                                int i52 = i24 - 8;
                                byte[] bArr2 = new byte[i52];
                                o0cVar.readBytes(bArr2, 0, i52);
                                listBuild = qk7.of(bArr2);
                                o0cVar.setPosition(position2 + 8);
                                l92 av1c = parseAv1c(o0cVar);
                                int i53 = av1c.e;
                                int i54 = av1c.f;
                                i8 = av1c.a;
                                int i55 = av1c.b;
                                iIsoTransferCharacteristicsToColorTransfer = av1c.c;
                                i15 = i53;
                                unsignedShort2 = unsignedShort2;
                                iIntValue = iIntValue;
                                i23 = i55;
                                kVar = kVar3;
                                i17 = i48;
                                i16 = i54;
                                str2 = hfa.o;
                            } else if (i25 == 1668050025) {
                                if (byteBufferAllocateHdrStaticInfo == null) {
                                    byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                                }
                                ByteBuffer byteBuffer = byteBufferAllocateHdrStaticInfo;
                                byteBuffer.position(21);
                                byteBuffer.putShort(o0cVar.readShort());
                                byteBuffer.putShort(o0cVar.readShort());
                                byteBufferAllocateHdrStaticInfo = byteBuffer;
                                unsignedShort2 = unsignedShort2;
                                iIntValue = iIntValue;
                                kVar = kVar3;
                                listBuild = list4;
                                i23 = i23;
                                iIsoTransferCharacteristicsToColorTransfer = i47;
                                i17 = i48;
                            } else {
                                if (i25 == 1835295606) {
                                    if (byteBufferAllocateHdrStaticInfo == null) {
                                        byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                                    }
                                    ByteBuffer byteBuffer2 = byteBufferAllocateHdrStaticInfo;
                                    short s = o0cVar.readShort();
                                    short s2 = o0cVar.readShort();
                                    iIntValue = iIntValue;
                                    short s3 = o0cVar.readShort();
                                    short s4 = o0cVar.readShort();
                                    int i56 = i16;
                                    short s5 = o0cVar.readShort();
                                    int i57 = i15;
                                    short s6 = o0cVar.readShort();
                                    i9 = i48;
                                    short s7 = o0cVar.readShort();
                                    float f3 = paspFromParent;
                                    short s8 = o0cVar.readShort();
                                    long unsignedInt = o0cVar.readUnsignedInt();
                                    long unsignedInt2 = o0cVar.readUnsignedInt();
                                    unsignedShort2 = unsignedShort2;
                                    byteBuffer2.position(1);
                                    byteBuffer2.putShort(s5);
                                    byteBuffer2.putShort(s6);
                                    byteBuffer2.putShort(s);
                                    byteBuffer2.putShort(s2);
                                    byteBuffer2.putShort(s3);
                                    byteBuffer2.putShort(s4);
                                    byteBuffer2.putShort(s7);
                                    byteBuffer2.putShort(s8);
                                    byteBuffer2.putShort((short) (unsignedInt / 10000));
                                    byteBuffer2.putShort((short) (unsignedInt2 / 10000));
                                    byteBufferAllocateHdrStaticInfo = byteBuffer2;
                                    i16 = i56;
                                    i15 = i57;
                                    listBuild = list4;
                                    i23 = i23;
                                    iIsoTransferCharacteristicsToColorTransfer = i47;
                                    paspFromParent = f3;
                                } else {
                                    i9 = i48;
                                    unsignedShort2 = unsignedShort2;
                                    iIntValue = iIntValue;
                                    i16 = i16;
                                    float f4 = paspFromParent;
                                    i15 = i15;
                                    if (i25 == 1681012275) {
                                        s85.checkContainerInput(str2 == null, null);
                                        str2 = str3;
                                    } else {
                                        if (i25 == 1702061171) {
                                            s85.checkContainerInput(str2 == null, null);
                                            esdsFromParent = parseEsdsFromParent(o0cVar, position2);
                                            String str10 = esdsFromParent.a;
                                            byte[] bArr3 = esdsFromParent.b;
                                            listBuild = bArr3 != null ? qk7.of(bArr3) : list4;
                                            str2 = str10;
                                            i23 = i23;
                                            iIsoTransferCharacteristicsToColorTransfer = i47;
                                            paspFromParent = f4;
                                        } else if (i25 == 1651798644) {
                                            btrtFromParent = parseBtrtFromParent(o0cVar, position2);
                                        } else if (i25 == 1885434736) {
                                            paspFromParent = parsePaspFromParent(o0cVar, position2);
                                            i16 = i16;
                                            i15 = i15;
                                            listBuild = list4;
                                            i23 = i23;
                                            iIsoTransferCharacteristicsToColorTransfer = i47;
                                            z = true;
                                        } else if (i25 == 1937126244) {
                                            projFromParent = parseProjFromParent(o0cVar, position2, i24);
                                        } else if (i25 == 1936995172) {
                                            int unsignedByte6 = o0cVar.readUnsignedByte();
                                            o0cVar.skipBytes(3);
                                            if (unsignedByte6 == 0) {
                                                int unsignedByte7 = o0cVar.readUnsignedByte();
                                                if (unsignedByte7 == 0) {
                                                    i9 = 0;
                                                } else if (unsignedByte7 == 1) {
                                                    i9 = 1;
                                                } else if (unsignedByte7 == 2) {
                                                    i9 = 2;
                                                } else if (unsignedByte7 == 3) {
                                                    i9 = 3;
                                                }
                                            }
                                        } else if (i25 == 1634760259) {
                                            int i58 = i24 - 12;
                                            byte[] bArr4 = new byte[i58];
                                            o0cVar.setPosition(position2 + 12);
                                            o0cVar.readBytes(bArr4, 0, i58);
                                            listBuild = qk7.of(bArr4);
                                            l92 apvc = parseApvc(new o0c(bArr4));
                                            int i59 = apvc.e;
                                            int i60 = apvc.f;
                                            int i61 = apvc.a;
                                            int i62 = apvc.b;
                                            iIsoTransferCharacteristicsToColorTransfer = apvc.c;
                                            i15 = i59;
                                            i16 = i60;
                                            i8 = i61;
                                            i23 = i62;
                                            str2 = hfa.k;
                                            paspFromParent = f4;
                                        } else {
                                            if (i25 == 1668246642) {
                                                i10 = i47;
                                                if (i8 == -1 && i10 == -1) {
                                                    int i63 = o0cVar.readInt();
                                                    if (i63 == 1852009592 || i63 == 1852009571) {
                                                        int unsignedShort3 = o0cVar.readUnsignedShort();
                                                        int unsignedShort4 = o0cVar.readUnsignedShort();
                                                        o0cVar.skipBytes(2);
                                                        boolean z3 = i24 == 19 && (o0cVar.readUnsignedByte() & 128) != 0;
                                                        int iIsoColorPrimariesToColorSpace2 = l92.isoColorPrimariesToColorSpace(unsignedShort3);
                                                        int i64 = z3 ? 1 : 2;
                                                        i8 = iIsoColorPrimariesToColorSpace2;
                                                        i16 = i16;
                                                        i15 = i15;
                                                        listBuild = list4;
                                                        paspFromParent = f4;
                                                        iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                                        i23 = i64;
                                                    } else {
                                                        q49.w(a, "Unsupported color type: " + pka.getBoxTypeString(i63));
                                                    }
                                                }
                                            } else {
                                                i10 = i47;
                                            }
                                            i16 = i16;
                                            i15 = i15;
                                            listBuild = list4;
                                            paspFromParent = f4;
                                        }
                                        int i65 = i9;
                                        kVar = kVar3;
                                        i17 = i65;
                                    }
                                    listBuild = list4;
                                    i23 = i23;
                                    iIsoTransferCharacteristicsToColorTransfer = i47;
                                    paspFromParent = f4;
                                }
                                int i66 = i9;
                                kVar = kVar3;
                                i17 = i66;
                            }
                            iIsoTransferCharacteristicsToColorTransfer = i10;
                            int i67 = i9;
                            kVar = kVar3;
                            i17 = i67;
                        }
                    }
                }
                position += i24;
                i13 = i3;
                i14 = i4;
                hVar2 = hVar;
                iIntValue = iIntValue;
                drmInitDataCopyWithSchemeType = drmInitData2;
                unsignedShort2 = unsignedShort2;
                i22 = i8;
                str3 = str3;
            }
            position += i24;
            i13 = i3;
            i14 = i4;
            hVar2 = hVar;
            iIntValue = iIntValue;
            drmInitDataCopyWithSchemeType = drmInitData2;
            unsignedShort2 = unsignedShort2;
            i22 = i8;
            str3 = str3;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i68 = unsignedShort2;
        float f5 = paspFromParent;
        List<byte[]> list5 = listBuild;
        int i69 = i17;
        int i70 = i22;
        int i71 = i23;
        int i72 = iIsoTransferCharacteristicsToColorTransfer;
        int i73 = i16;
        int i74 = i15;
        if (str2 == null) {
            return;
        }
        androidx.media3.common.a.b colorInfo = new androidx.media3.common.a.b().setId(i5).setSampleMimeType(str2).setCodecs(str4).setWidth(unsignedShort).setHeight(i68).setDecodedWidth(i20).setDecodedHeight(i21).setPixelWidthHeightRatio(f5).setRotationDegrees(i6).setProjectionData(projFromParent).setStereoMode(i69).setInitializationData(list5).setMaxNumReorderSamples(i18).setMaxSubLayers(i19).setDrmInitData(drmInitData3).setLanguage(str).setColorInfo(new l92.b().setColorSpace(i70).setColorRange(i71).setColorTransfer(i72).setHdrStaticInfo(byteBufferAllocateHdrStaticInfo != null ? byteBufferAllocateHdrStaticInfo.array() : null).setLumaBitdepth(i74).setChromaBitdepth(i73).build());
        if (btrtFromParent != null) {
            colorInfo.setAverageBitrate(y08.saturatedCast(btrtFromParent.a)).setPeakBitrate(y08.saturatedCast(btrtFromParent.b));
        } else if (esdsFromParent != null) {
            colorInfo.setAverageBitrate(y08.saturatedCast(esdsFromParent.c)).setPeakBitrate(y08.saturatedCast(esdsFromParent.d));
        }
        hVar.b = colorInfo.build();
    }

    @l1b
    private static ada parseXyz(o0c o0cVar) {
        short s = o0cVar.readShort();
        o0cVar.skipBytes(2);
        String string = o0cVar.readString(s);
        int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
        try {
            return new ada(new uka(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int vobsubYuvToRgb(int i2) {
        int i3 = (i2 >> 16) & 255;
        int i4 = ((i2 >> 8) & 255) - 128;
        int i5 = (i2 & 255) - 128;
        return x8h.constrainValue(i3 + ((i5 * 17790) / 10000), 0, 255) | (x8h.constrainValue(((i4 * 14075) / 10000) + i3, 0, 255) << 16) | (x8h.constrainValue((i3 - ((i5 * 3455) / 10000)) - ((i4 * 7169) / 10000), 0, 255) << 8);
    }
}
