package defpackage;

import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wra {
    public static final int A = 40;
    public static final int B = 48;
    public static final int D = 255;
    public static final int F = -1;
    public static final String a = "NalUnitUtil";
    public static final int b = 1;

    @Deprecated
    public static final int c = 1;
    public static final int d = 2;

    @Deprecated
    public static final int e = 2;
    public static final int f = 5;

    @Deprecated
    public static final int g = 5;
    public static final int h = 6;

    @Deprecated
    public static final int i = 6;
    public static final int j = 7;

    @Deprecated
    public static final int k = 7;
    public static final int l = 8;

    @Deprecated
    public static final int m = 8;
    public static final int n = 9;

    @Deprecated
    public static final int o = 9;
    public static final int p = 14;

    @Deprecated
    public static final int q = 14;
    public static final int r = 24;
    public static final int s = 9;
    public static final int t = 16;
    public static final int u = 21;
    public static final int v = 32;
    public static final int w = 33;
    public static final int x = 34;
    public static final int y = 35;
    public static final int z = 39;
    public static final byte[] C = {0, 0, 0, 1};
    public static final float[] E = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object G = new Object();
    public static int[] H = new int[10];

    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static final class c {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int[] e;
        public final int f;

        public c(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = iArr;
            this.f = i4;
        }
    }

    public static final class d {
        public final qk7<c> a;
        public final int[] b;

        public d(List<c> list, int[] iArr) {
            this.a = qk7.copyOf((Collection) list);
            this.b = iArr;
        }
    }

    public static final class e {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public e(int i, int i2, int i3, int i4, int i5) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }
    }

    public static final class f {
        public final qk7<e> a;
        public final int[] b;

        public f(List<e> list, int[] iArr) {
            this.a = qk7.copyOf((Collection) list);
            this.b = iArr;
        }
    }

    public static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;

        public g(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
        }
    }

    public static final class h {
        public final b a;
        public final int b;

        @l1b
        public final c c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final float l;
        public final int m;
        public final int n;
        public final int o;
        public final int p;

        public h(b bVar, int i, @l1b c cVar, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, int i10, int i11, int i12, int i13) {
            this.a = bVar;
            this.b = i;
            this.c = cVar;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = i7;
            this.l = f;
            this.m = i10;
            this.n = i11;
            this.o = i12;
            this.p = i13;
            this.j = i8;
            this.k = i9;
        }
    }

    public static final class i {
        public final int a;
        public final int b;
        public final int c;

        public i(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static final class j {
        public final qk7<i> a;
        public final int[] b;

        public j(List<i> list, int[] iArr) {
            this.a = qk7.copyOf((Collection) list);
            this.b = iArr;
        }
    }

    public static final class k {
        public final b a;
        public final qk7<a> b;
        public final d c;

        @l1b
        public final f d;

        @l1b
        public final j e;

        public k(b bVar, @l1b List<a> list, d dVar, @l1b f fVar, @l1b j jVar) {
            this.a = bVar;
            this.b = list != null ? qk7.copyOf((Collection) list) : qk7.of();
            this.c = dVar;
            this.d = fVar;
            this.e = jVar;
        }
    }

    public static final class l {
        public final int a;
        public final int b;
        public final boolean c;

        public l(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    public static final class m {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final float h;
        public final int i;
        public final int j;
        public final boolean k;
        public final boolean l;
        public final int m;
        public final int n;
        public final int o;
        public final boolean p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;

        public m(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, int i8, int i9, boolean z, boolean z2, int i10, int i11, int i12, boolean z3, int i13, int i14, int i15, int i16) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = f;
            this.i = i8;
            this.j = i9;
            this.k = z;
            this.l = z2;
            this.m = i10;
            this.n = i11;
            this.o = i12;
            this.p = z3;
            this.q = i13;
            this.r = i14;
            this.s = i15;
            this.t = i16;
        }
    }

    private wra() {
    }

    private static int applyConformanceWindowToHeight(int i2, int i3, int i4, int i5) {
        return i2 - ((i3 == 1 ? 2 : 1) * (i4 + i5));
    }

    private static int applyConformanceWindowToWidth(int i2, int i3, int i4, int i5) {
        int i6 = 2;
        if (i3 != 1 && i3 != 2) {
            i6 = 1;
        }
        return i2 - (i6 * (i4 + i5));
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    @l1b
    private static String createCodecStringFromH265SpsPalyoad(p0c p0cVar) {
        p0cVar.skipBits(4);
        int bits = p0cVar.readBits(3);
        p0cVar.skipBit();
        c h265ProfileTierLevel = parseH265ProfileTierLevel(p0cVar, true, bits, null);
        return m42.buildHevcCodecString(h265ProfileTierLevel.a, h265ProfileTierLevel.b, h265ProfileTierLevel.c, h265ProfileTierLevel.d, h265ProfileTierLevel.e, h265ProfileTierLevel.f);
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i5 = byteBuffer.get(i2) & 255;
            if (i3 == 3) {
                if (i5 == 1 && (byteBuffer.get(i4) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i2 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i5 == 0) {
                i3++;
            }
            if (i5 != 0) {
                i3 = 0;
            }
            i2 = i4;
        }
    }

    public static int findNalUnit(byte[] bArr, int i2, int i3, boolean[] zArr) {
        int i4 = i3 - i2;
        r80.checkState(i4 >= 0);
        if (i4 == 0) {
            return i3;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i2 - 3;
        }
        if (i4 > 1 && zArr[1] && bArr[i2] == 1) {
            clearPrefixFlags(zArr);
            return i2 - 2;
        }
        if (i4 > 2 && zArr[2] && bArr[i2] == 0 && bArr[i2 + 1] == 1) {
            clearPrefixFlags(zArr);
            return i2 - 1;
        }
        int i5 = i3 - 1;
        int i6 = i2 + 2;
        while (i6 < i5) {
            byte b2 = bArr[i6];
            if ((b2 & 254) == 0) {
                int i7 = i6 - 2;
                if (bArr[i7] == 0 && bArr[i6 - 1] == 0 && b2 == 1) {
                    clearPrefixFlags(zArr);
                    return i7;
                }
                i6 -= 2;
            }
            i6 += 3;
        }
        zArr[0] = i4 <= 2 ? !(i4 != 2 ? !(zArr[1] && bArr[i5] == 1) : !(zArr[2] && bArr[i3 + (-2)] == 0 && bArr[i5] == 1)) : bArr[i3 + (-3)] == 0 && bArr[i3 + (-2)] == 0 && bArr[i5] == 1;
        zArr[1] = i4 <= 1 ? zArr[2] && bArr[i5] == 0 : bArr[i3 + (-2)] == 0 && bArr[i5] == 0;
        zArr[2] = bArr[i5] == 0;
        return i3;
    }

    private static qk7<Integer> findNalUnitPositions(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        qk7.a aVarBuilder = qk7.builder();
        int i2 = 0;
        while (i2 < bArr.length) {
            int iFindNalUnit = findNalUnit(bArr, i2, bArr.length, zArr);
            if (iFindNalUnit != bArr.length) {
                aVarBuilder.add(Integer.valueOf(iFindNalUnit));
            }
            i2 = iFindNalUnit + 3;
        }
        return aVarBuilder.build();
    }

    private static int findNextUnescapeIndex(byte[] bArr, int i2, int i3) {
        while (i2 < i3 - 2) {
            if (bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == 3) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    @l1b
    public static String getH265BaseLayerCodecsString(List<byte[]> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            byte[] bArr = list.get(i2);
            int length = bArr.length;
            if (length > 3) {
                qk7<Integer> qk7VarFindNalUnitPositions = findNalUnitPositions(bArr);
                for (int i3 = 0; i3 < qk7VarFindNalUnitPositions.size(); i3++) {
                    if (qk7VarFindNalUnitPositions.get(i3).intValue() + 3 < length) {
                        p0c p0cVar = new p0c(bArr, qk7VarFindNalUnitPositions.get(i3).intValue() + 3, length);
                        b h265NalHeader = parseH265NalHeader(p0cVar);
                        if (h265NalHeader.a == 33 && h265NalHeader.b == 0) {
                            return createCodecStringFromH265SpsPalyoad(p0cVar);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static int getH265NalUnitType(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & BuiltinOptions.RightShiftOptions) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i2) {
        return bArr[i2 + 3] & 31;
    }

    public static boolean isDependedOn(byte[] bArr, int i2, int i3, androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, hfa.j)) {
            return isH264NalUnitDependedOn(bArr[i2]);
        }
        if (Objects.equals(aVar.o, hfa.l)) {
            return isH265NalUnitDependedOn(bArr, i2, i3, aVar);
        }
        return true;
    }

    public static boolean isH264NalUnitDependedOn(byte b2) {
        if (((b2 & BuiltinOptions.NonMaxSuppressionV5Options) >> 5) != 0) {
            return true;
        }
        int i2 = b2 & 31;
        return (i2 == 1 || i2 == 9 || i2 == 14) ? false : true;
    }

    private static boolean isH265NalUnitDependedOn(byte[] bArr, int i2, int i3, androidx.media3.common.a aVar) {
        b h265NalHeader = parseH265NalHeader(new p0c(bArr, i2, i3 + i2));
        int i4 = h265NalHeader.a;
        if (i4 == 35) {
            return false;
        }
        return (i4 <= 14 && i4 % 2 == 0 && h265NalHeader.c == aVar.F - 1) ? false : true;
    }

    @Deprecated
    public static boolean isNalUnitSei(@l1b String str, byte b2) {
        if (hfa.j.equals(str) && (b2 & 31) == 6) {
            return true;
        }
        return hfa.l.equals(str) && ((b2 & BuiltinOptions.RightShiftOptions) >> 1) == 39;
    }

    public static int numberOfBytesInNalUnitHeader(androidx.media3.common.a aVar) {
        if (Objects.equals(aVar.o, hfa.j)) {
            return 1;
        }
        return (Objects.equals(aVar.o, hfa.l) || hfa.containsCodecsCorrespondingToMimeType(aVar.k, hfa.l)) ? 2 : 0;
    }

    private static b parseH265NalHeader(p0c p0cVar) {
        p0cVar.skipBit();
        return new b(p0cVar.readBits(6), p0cVar.readBits(6), p0cVar.readBits(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    private static c parseH265ProfileTierLevel(p0c p0cVar, boolean z2, int i2, @l1b c cVar) {
        int[] iArr;
        int i3;
        boolean z3;
        int i4;
        int i5;
        boolean bit;
        int bits;
        int i6;
        int i7;
        int[] iArr2 = new int[6];
        if (!z2) {
            if (cVar != null) {
                int i8 = cVar.a;
                bit = cVar.b;
                bits = cVar.c;
                i6 = cVar.d;
                iArr2 = cVar.e;
                i3 = i8;
            } else {
                iArr = iArr2;
                i3 = 0;
                z3 = false;
                i4 = 0;
                i5 = 0;
            }
            int bits2 = p0cVar.readBits(8);
            i7 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                if (p0cVar.readBit()) {
                    i7 += 88;
                }
                if (p0cVar.readBit()) {
                    i7 += 8;
                }
            }
            p0cVar.skipBits(i7);
            if (i2 > 0) {
                p0cVar.skipBits((8 - i2) * 2);
            }
            return new c(i3, z3, i4, i5, iArr, bits2);
        }
        int bits3 = p0cVar.readBits(2);
        bit = p0cVar.readBit();
        bits = p0cVar.readBits(5);
        i6 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (p0cVar.readBit()) {
                i6 |= 1 << i10;
            }
        }
        for (int i11 = 0; i11 < 6; i11++) {
            iArr2[i11] = p0cVar.readBits(8);
        }
        i3 = bits3;
        iArr = iArr2;
        z3 = bit;
        i4 = bits;
        i5 = i6;
        int bits4 = p0cVar.readBits(8);
        i7 = 0;
        while (i9 < i2) {
            if (p0cVar.readBit()) {
                i7 += 88;
            }
            if (p0cVar.readBit()) {
                i7 += 8;
            }
        }
        p0cVar.skipBits(i7);
        if (i2 > 0) {
            p0cVar.skipBits((8 - i2) * 2);
        }
        return new c(i3, z3, i4, i5, iArr, bits4);
    }

    private static e parseH265RepFormat(p0c p0cVar) {
        int i2;
        int i3;
        int bits;
        int bits2 = p0cVar.readBits(16);
        int bits3 = p0cVar.readBits(16);
        if (p0cVar.readBit()) {
            int bits4 = p0cVar.readBits(2);
            if (bits4 == 3) {
                p0cVar.skipBit();
            }
            int bits5 = p0cVar.readBits(4);
            bits = p0cVar.readBits(4);
            i3 = bits5;
            i2 = bits4;
        } else {
            i2 = 0;
            i3 = 0;
            bits = 0;
        }
        if (p0cVar.readBit()) {
            int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt4 = p0cVar.readUnsignedExpGolombCodedInt();
            bits2 = applyConformanceWindowToWidth(bits2, i2, unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2);
            bits3 = applyConformanceWindowToHeight(bits3, i2, unsignedExpGolombCodedInt3, unsignedExpGolombCodedInt4);
        }
        return new e(i2, i3, bits, bits2, bits3);
    }

    private static f parseH265RepFormatsAndIndices(p0c p0cVar, int i2) {
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
        int i3 = unsignedExpGolombCodedInt + 1;
        qk7.a aVarBuilderWithExpectedSize = qk7.builderWithExpectedSize(i3);
        int[] iArr = new int[i2];
        for (int i4 = 0; i4 < i3; i4++) {
            aVarBuilderWithExpectedSize.add(parseH265RepFormat(p0cVar));
        }
        int i5 = 1;
        if (i3 <= 1 || !p0cVar.readBit()) {
            while (i5 < i2) {
                iArr[i5] = Math.min(i5, unsignedExpGolombCodedInt);
                i5++;
            }
        } else {
            int iLog2 = ld4.log2(i3, RoundingMode.CEILING);
            while (i5 < i2) {
                iArr[i5] = p0cVar.readBits(iLog2);
                i5++;
            }
        }
        return new f(aVarBuilderWithExpectedSize.build(), iArr);
    }

    @l1b
    public static g parseH265Sei3dRefDisplayInfo(byte[] bArr, int i2, int i3) {
        byte b2;
        int i4 = i2 + 2;
        int i5 = i3 - 1;
        while (true) {
            b2 = bArr[i5];
            if (b2 != 0 || i5 <= i4) {
                break;
            }
            i5--;
        }
        if (b2 != 0 && i5 > i4) {
            p0c p0cVar = new p0c(bArr, i4, i5 + 1);
            while (p0cVar.canReadBits(16)) {
                int bits = p0cVar.readBits(8);
                int i6 = 0;
                while (bits == 255) {
                    i6 += 255;
                    bits = p0cVar.readBits(8);
                }
                int i7 = i6 + bits;
                int bits2 = p0cVar.readBits(8);
                int i8 = 0;
                while (bits2 == 255) {
                    i8 += 255;
                    bits2 = p0cVar.readBits(8);
                }
                int i9 = i8 + bits2;
                if (i9 == 0 || !p0cVar.canReadBits(i9)) {
                    break;
                }
                if (i7 == 176) {
                    int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
                    boolean bit = p0cVar.readBit();
                    int unsignedExpGolombCodedInt2 = bit ? p0cVar.readUnsignedExpGolombCodedInt() : 0;
                    int unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt();
                    int unsignedExpGolombCodedInt4 = -1;
                    int unsignedExpGolombCodedInt5 = -1;
                    int bits3 = -1;
                    int bits4 = -1;
                    int i10 = -1;
                    int bits5 = -1;
                    for (int i11 = 0; i11 <= unsignedExpGolombCodedInt3; i11++) {
                        unsignedExpGolombCodedInt4 = p0cVar.readUnsignedExpGolombCodedInt();
                        unsignedExpGolombCodedInt5 = p0cVar.readUnsignedExpGolombCodedInt();
                        bits3 = p0cVar.readBits(6);
                        if (bits3 == 63) {
                            return null;
                        }
                        bits4 = p0cVar.readBits(bits3 == 0 ? Math.max(0, unsignedExpGolombCodedInt - 30) : Math.max(0, (bits3 + unsignedExpGolombCodedInt) - 31));
                        if (bit) {
                            int bits6 = p0cVar.readBits(6);
                            if (bits6 == 63) {
                                return null;
                            }
                            bits5 = p0cVar.readBits(bits6 == 0 ? Math.max(0, unsignedExpGolombCodedInt2 - 30) : Math.max(0, (bits6 + unsignedExpGolombCodedInt2) - 31));
                            i10 = bits6;
                        }
                        if (p0cVar.readBit()) {
                            p0cVar.skipBits(10);
                        }
                    }
                    return new g(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3 + 1, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, bits3, bits4, i10, bits5);
                }
                p0cVar.skipBits(i9 * 8);
            }
        }
        return null;
    }

    public static h parseH265SpsNalUnit(byte[] bArr, int i2, int i3, @l1b k kVar) {
        return parseH265SpsNalUnitPayload(bArr, i2 + 2, i3, parseH265NalHeader(new p0c(bArr, i2, i3)), kVar);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    public static h parseH265SpsNalUnitPayload(byte[] bArr, int i2, int i3, b bVar, @l1b k kVar) {
        int iApplyConformanceWindowToWidth;
        int iApplyConformanceWindowToHeight;
        int unsignedExpGolombCodedInt;
        int i4;
        int i5;
        int unsignedExpGolombCodedInt2;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        int i10;
        int i11;
        int i12;
        int i13;
        int iIsoColorPrimariesToColorSpace;
        int i14;
        j jVar;
        int i15;
        int iIsoTransferCharacteristicsToColorTransfer;
        f fVar;
        p0c p0cVar = new p0c(bArr, i2, i3);
        p0cVar.skipBits(4);
        int bits = p0cVar.readBits(3);
        boolean z2 = bVar.b != 0 && bits == 7;
        int i16 = (kVar == null || kVar.b.isEmpty()) ? 0 : kVar.b.get(Math.min(bVar.b, kVar.b.size() - 1)).a;
        c h265ProfileTierLevel = null;
        if (!z2) {
            p0cVar.skipBit();
            h265ProfileTierLevel = parseH265ProfileTierLevel(p0cVar, true, bits, null);
        } else if (kVar != null) {
            d dVar = kVar.c;
            int i17 = dVar.b[i16];
            if (dVar.a.size() > i17) {
                h265ProfileTierLevel = kVar.c.a.get(i17);
            }
        }
        int unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt();
        if (z2) {
            int bits2 = p0cVar.readBit() ? p0cVar.readBits(8) : -1;
            if (kVar == null || (fVar = kVar.d) == null) {
                i8 = 0;
                unsignedExpGolombCodedInt = 0;
                unsignedExpGolombCodedInt2 = 0;
                i7 = 0;
                i6 = 0;
                i4 = 0;
                i5 = 0;
            } else {
                if (bits2 == -1) {
                    bits2 = fVar.b[i16];
                }
                if (bits2 == -1 || fVar.a.size() <= bits2) {
                    i8 = 0;
                    unsignedExpGolombCodedInt = 0;
                    unsignedExpGolombCodedInt2 = 0;
                    i7 = 0;
                    i6 = 0;
                    i4 = 0;
                    i5 = 0;
                } else {
                    e eVar = kVar.d.a.get(bits2);
                    i7 = eVar.a;
                    i6 = eVar.d;
                    i8 = eVar.e;
                    int i18 = eVar.b;
                    unsignedExpGolombCodedInt2 = eVar.c;
                    i5 = i8;
                    unsignedExpGolombCodedInt = i18;
                    i4 = i6;
                }
            }
        } else {
            int unsignedExpGolombCodedInt4 = p0cVar.readUnsignedExpGolombCodedInt();
            if (unsignedExpGolombCodedInt4 == 3) {
                p0cVar.skipBit();
            }
            int unsignedExpGolombCodedInt5 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt6 = p0cVar.readUnsignedExpGolombCodedInt();
            if (p0cVar.readBit()) {
                int unsignedExpGolombCodedInt7 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt8 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt9 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt10 = p0cVar.readUnsignedExpGolombCodedInt();
                iApplyConformanceWindowToWidth = applyConformanceWindowToWidth(unsignedExpGolombCodedInt5, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt7, unsignedExpGolombCodedInt8);
                iApplyConformanceWindowToHeight = applyConformanceWindowToHeight(unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt9, unsignedExpGolombCodedInt10);
            } else {
                iApplyConformanceWindowToWidth = unsignedExpGolombCodedInt5;
                iApplyConformanceWindowToHeight = unsignedExpGolombCodedInt6;
            }
            unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
            i4 = unsignedExpGolombCodedInt5;
            i5 = unsignedExpGolombCodedInt6;
            unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
            i6 = iApplyConformanceWindowToWidth;
            i7 = unsignedExpGolombCodedInt4;
            i8 = iApplyConformanceWindowToHeight;
        }
        int unsignedExpGolombCodedInt11 = p0cVar.readUnsignedExpGolombCodedInt();
        if (z2) {
            i9 = -1;
        } else {
            int iMax = -1;
            for (int i19 = p0cVar.readBit() ? 0 : bits; i19 <= bits; i19++) {
                p0cVar.readUnsignedExpGolombCodedInt();
                iMax = Math.max(p0cVar.readUnsignedExpGolombCodedInt(), iMax);
                p0cVar.readUnsignedExpGolombCodedInt();
            }
            i9 = iMax;
        }
        p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.readUnsignedExpGolombCodedInt();
        if (p0cVar.readBit()) {
            if (z2 ? p0cVar.readBit() : false) {
                p0cVar.skipBits(6);
            } else if (p0cVar.readBit()) {
                skipH265ScalingList(p0cVar);
            }
        }
        p0cVar.skipBits(2);
        if (p0cVar.readBit()) {
            p0cVar.skipBits(8);
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.skipBit();
        }
        skipH265ShortTermReferencePictureSets(p0cVar);
        if (p0cVar.readBit()) {
            int unsignedExpGolombCodedInt12 = p0cVar.readUnsignedExpGolombCodedInt();
            for (int i20 = 0; i20 < unsignedExpGolombCodedInt12; i20++) {
                p0cVar.skipBits(unsignedExpGolombCodedInt11 + 5);
            }
        }
        p0cVar.skipBits(2);
        float f3 = 1.0f;
        if (p0cVar.readBit()) {
            if (p0cVar.readBit()) {
                int bits3 = p0cVar.readBits(8);
                if (bits3 == 255) {
                    int bits4 = p0cVar.readBits(16);
                    int bits5 = p0cVar.readBits(16);
                    if (bits4 != 0 && bits5 != 0) {
                        f3 = bits4 / bits5;
                    }
                } else {
                    float[] fArr = E;
                    if (bits3 < fArr.length) {
                        f3 = fArr[bits3];
                    } else {
                        q49.w(a, "Unexpected aspect_ratio_idc value: " + bits3);
                    }
                }
            }
            if (p0cVar.readBit()) {
                p0cVar.skipBit();
            }
            if (p0cVar.readBit()) {
                p0cVar.skipBits(3);
                i14 = p0cVar.readBit() ? 1 : 2;
                if (p0cVar.readBit()) {
                    int bits6 = p0cVar.readBits(8);
                    int bits7 = p0cVar.readBits(8);
                    p0cVar.skipBits(8);
                    iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace(bits6);
                    iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(bits7);
                } else {
                    iIsoColorPrimariesToColorSpace = -1;
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                }
            } else if (kVar == null || (jVar = kVar.e) == null || jVar.a.size() <= (i15 = jVar.b[i16])) {
                iIsoColorPrimariesToColorSpace = -1;
                i14 = -1;
                iIsoTransferCharacteristicsToColorTransfer = -1;
            } else {
                i iVar = kVar.e.a.get(i15);
                int i21 = iVar.a;
                int i22 = iVar.b;
                iIsoTransferCharacteristicsToColorTransfer = iVar.c;
                iIsoColorPrimariesToColorSpace = i21;
                i14 = i22;
            }
            if (p0cVar.readBit()) {
                p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
            }
            p0cVar.skipBit();
            if (p0cVar.readBit()) {
                i8 *= 2;
            }
            i11 = iIsoColorPrimariesToColorSpace;
            i12 = i14;
            i13 = iIsoTransferCharacteristicsToColorTransfer;
            f2 = f3;
            i10 = i8;
        } else {
            f2 = 1.0f;
            i10 = i8;
            i11 = -1;
            i12 = -1;
            i13 = -1;
        }
        return new h(bVar, bits, h265ProfileTierLevel, i7, unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3, i6, i10, i4, i5, f2, i9, i11, i12, i13);
    }

    private static i parseH265VideoSignalInfo(p0c p0cVar) {
        p0cVar.skipBits(3);
        int i2 = p0cVar.readBit() ? 1 : 2;
        int iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace(p0cVar.readBits(8));
        int iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(p0cVar.readBits(8));
        p0cVar.skipBits(8);
        return new i(iIsoColorPrimariesToColorSpace, i2, iIsoTransferCharacteristicsToColorTransfer);
    }

    private static j parseH265VideoSignalInfosAndIndices(p0c p0cVar, int i2, int i3, int[] iArr) {
        if (!p0cVar.readBit() ? p0cVar.readBit() : true) {
            p0cVar.skipBit();
        }
        boolean bit = p0cVar.readBit();
        boolean bit2 = p0cVar.readBit();
        if (bit || bit2) {
            for (int i4 = 0; i4 < i3; i4++) {
                for (int i5 = 0; i5 < iArr[i4]; i5++) {
                    boolean bit3 = bit ? p0cVar.readBit() : false;
                    boolean bit4 = bit2 ? p0cVar.readBit() : false;
                    if (bit3) {
                        p0cVar.skipBits(32);
                    }
                    if (bit4) {
                        p0cVar.skipBits(18);
                    }
                }
            }
        }
        boolean bit5 = p0cVar.readBit();
        int bits = bit5 ? p0cVar.readBits(4) + 1 : i2;
        qk7.a aVarBuilderWithExpectedSize = qk7.builderWithExpectedSize(bits);
        int[] iArr2 = new int[i2];
        for (int i6 = 0; i6 < bits; i6++) {
            aVarBuilderWithExpectedSize.add(parseH265VideoSignalInfo(p0cVar));
        }
        if (bit5 && bits > 1) {
            for (int i7 = 0; i7 < i2; i7++) {
                iArr2[i7] = p0cVar.readBits(4);
            }
        }
        return new j(aVarBuilderWithExpectedSize.build(), iArr2);
    }

    public static k parseH265VpsNalUnit(byte[] bArr, int i2, int i3) {
        p0c p0cVar = new p0c(bArr, i2, i3);
        return parseH265VpsNalUnitPayload(p0cVar, parseH265NalHeader(p0cVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static k parseH265VpsNalUnitPayload(p0c p0cVar, b bVar) {
        int[][] iArr;
        int i2;
        int i3;
        int i4;
        j h265VideoSignalInfosAndIndices;
        int i5;
        int i6;
        boolean[][] zArr;
        int i7;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        p0cVar.skipBits(4);
        boolean bit = p0cVar.readBit();
        boolean bit2 = p0cVar.readBit();
        int bits = p0cVar.readBits(6);
        int i8 = bits + 1;
        int bits2 = p0cVar.readBits(3);
        p0cVar.skipBits(17);
        boolean z2 = true;
        c h265ProfileTierLevel = parseH265ProfileTierLevel(p0cVar, true, bits2, null);
        for (int i9 = p0cVar.readBit() ? 0 : bits2; i9 <= bits2; i9++) {
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.readUnsignedExpGolombCodedInt();
        }
        int bits3 = p0cVar.readBits(6);
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt() + 1;
        d dVar = new d(qk7.of(h265ProfileTierLevel), new int[1]);
        Object[] objArr = i8 >= 2 && unsignedExpGolombCodedInt >= 2;
        Object[] objArr2 = bit && bit2;
        int i10 = bits3 + 1;
        Object[] objArr3 = i10 >= i8;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new k(bVar, null, dVar, null, null);
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, unsignedExpGolombCodedInt, i10);
        int[] iArr5 = new int[unsignedExpGolombCodedInt];
        int[] iArr6 = new int[unsignedExpGolombCodedInt];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i11 = 1; i11 < unsignedExpGolombCodedInt; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 <= bits3; i13++) {
                if (p0cVar.readBit()) {
                    iArr4[i11][i12] = i13;
                    iArr6[i11] = i13;
                    i12++;
                }
                iArr5[i11] = i12;
            }
        }
        if (p0cVar.readBit()) {
            p0cVar.skipBits(64);
            if (p0cVar.readBit()) {
                p0cVar.readUnsignedExpGolombCodedInt();
            }
            int unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
            int i14 = 0;
            while (i14 < unsignedExpGolombCodedInt2) {
                p0cVar.readUnsignedExpGolombCodedInt();
                if (i14 != 0 && !p0cVar.readBit()) {
                    z2 = false;
                }
                skipH265HrdParameters(p0cVar, z2, bits2);
                i14++;
                z2 = true;
            }
        }
        if (!p0cVar.readBit()) {
            return new k(bVar, null, dVar, null, null);
        }
        p0cVar.byteAlign();
        c h265ProfileTierLevel2 = parseH265ProfileTierLevel(p0cVar, false, bits2, h265ProfileTierLevel);
        boolean bit3 = p0cVar.readBit();
        boolean[] zArr3 = new boolean[16];
        int i15 = 0;
        for (int i16 = 0; i16 < 16; i16++) {
            boolean bit4 = p0cVar.readBit();
            zArr3[i16] = bit4;
            if (bit4) {
                i15++;
            }
        }
        if (i15 == 0 || !zArr3[1]) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr7 = new int[i15];
        for (int i17 = 0; i17 < i15 - (bit3 ? 1 : 0); i17++) {
            iArr7[i17] = p0cVar.readBits(3);
        }
        int[] iArr8 = new int[i15 + 1];
        if (bit3) {
            int i18 = 1;
            while (i18 < i15) {
                int[][] iArr9 = iArr4;
                for (int i19 = 0; i19 < i18; i19++) {
                    iArr8[i18] = iArr8[i18] + iArr7[i19] + 1;
                }
                i18++;
                iArr4 = iArr9;
            }
            iArr = iArr4;
            iArr8[i15] = 6;
        } else {
            iArr = iArr4;
        }
        int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i8, i15);
        int[] iArr11 = new int[i8];
        iArr11[0] = 0;
        boolean bit5 = p0cVar.readBit();
        int i20 = 1;
        while (i20 < i8) {
            if (bit5) {
                iArr11[i20] = p0cVar.readBits(6);
            } else {
                iArr11[i20] = i20;
            }
            if (bit3) {
                iArr3 = iArr7;
                int i21 = 0;
                while (i21 < i15) {
                    int i22 = i21 + 1;
                    iArr10[i20][i21] = (iArr11[i20] & ((1 << iArr8[i22]) - 1)) >> iArr8[i21];
                    i21 = i22;
                }
            } else {
                int i23 = 0;
                while (i23 < i15) {
                    iArr10[i20][i23] = p0cVar.readBits(iArr7[i23] + 1);
                    i23++;
                    iArr7 = iArr7;
                }
                iArr3 = iArr7;
            }
            i20++;
            bits2 = bits2;
            iArr7 = iArr3;
        }
        int i24 = bits2;
        int[] iArr12 = new int[i10];
        int i25 = 1;
        for (int i26 = 0; i26 < i8; i26++) {
            iArr12[iArr11[i26]] = -1;
            int i27 = 0;
            for (int i28 = 0; i28 < 16; i28++) {
                if (zArr3[i28]) {
                    if (i28 == 1) {
                        iArr12[iArr11[i26]] = iArr10[i26][i27];
                    }
                    i27++;
                }
            }
            if (i26 > 0) {
                int i29 = 0;
                while (true) {
                    if (i29 >= i26) {
                        i25++;
                        break;
                    }
                    if (iArr12[iArr11[i26]] == iArr12[iArr11[i29]]) {
                        break;
                    }
                    i29++;
                }
            }
        }
        int bits4 = p0cVar.readBits(4);
        if (i25 < 2 || bits4 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr13 = new int[i25];
        for (int i30 = 0; i30 < i25; i30++) {
            iArr13[i30] = p0cVar.readBits(bits4);
        }
        int[] iArr14 = new int[i10];
        for (int i31 = 0; i31 < i8; i31++) {
            iArr14[Math.min(iArr11[i31], bits3)] = i31;
        }
        qk7.a aVarBuilder = qk7.builder();
        int i32 = 0;
        while (i32 <= bits3) {
            int iMin = Math.min(iArr12[i32], i25 - 1);
            aVarBuilder.add(new a(iArr14[i32], iMin >= 0 ? iArr13[iMin] : -1));
            i32++;
            iArr12 = iArr12;
        }
        qk7 qk7VarBuild = aVarBuilder.build();
        if (((a) qk7VarBuild.get(0)).b == -1) {
            return new k(bVar, null, dVar, null, null);
        }
        int i33 = 1;
        while (true) {
            if (i33 > bits3) {
                i2 = -1;
                i3 = -1;
                break;
            }
            i2 = -1;
            if (((a) qk7VarBuild.get(i33)).b != -1) {
                i3 = i33;
                break;
            }
            i33++;
        }
        if (i3 == i2) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, i8, i8);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls, i8, i8);
        for (int i34 = 1; i34 < i8; i34++) {
            for (int i35 = 0; i35 < i34; i35++) {
                boolean[] zArr6 = zArr4[i34];
                boolean[] zArr7 = zArr5[i34];
                boolean bit6 = p0cVar.readBit();
                zArr7[i35] = bit6;
                zArr6[i35] = bit6;
            }
        }
        for (int i36 = 1; i36 < i8; i36++) {
            for (int i37 = 0; i37 < bits; i37++) {
                for (int i38 = 0; i38 < i36; i38++) {
                    boolean[] zArr8 = zArr5[i36];
                    if (zArr8[i38] && zArr5[i38][i37]) {
                        zArr8[i37] = true;
                        break;
                    }
                }
            }
        }
        int[] iArr15 = new int[i10];
        for (int i39 = 0; i39 < i8; i39++) {
            int i40 = 0;
            for (int i41 = 0; i41 < i39; i41++) {
                i40 += zArr4[i39][i41] ? 1 : 0;
            }
            iArr15[iArr11[i39]] = i40;
        }
        int i42 = 0;
        for (int i43 = 0; i43 < i8; i43++) {
            if (iArr15[iArr11[i43]] == 0) {
                i42++;
            }
        }
        if (i42 > 1) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr16 = new int[i8];
        int[] iArr17 = new int[unsignedExpGolombCodedInt];
        if (p0cVar.readBit()) {
            for (int i44 = 0; i44 < i8; i44++) {
                iArr16[i44] = p0cVar.readBits(3);
            }
            i4 = i24;
        } else {
            i4 = i24;
            Arrays.fill(iArr16, 0, i8, i4);
        }
        int i45 = 0;
        while (i45 < unsignedExpGolombCodedInt) {
            boolean[][] zArr9 = zArr5;
            int[] iArr18 = iArr15;
            int[] iArr19 = iArr11;
            int iMax = 0;
            for (int i46 = 0; i46 < iArr5[i45]; i46++) {
                iMax = Math.max(iMax, iArr16[((a) qk7VarBuild.get(iArr[i45][i46])).a]);
            }
            iArr17[i45] = iMax + 1;
            i45++;
            iArr11 = iArr19;
            iArr15 = iArr18;
            zArr5 = zArr9;
        }
        boolean[][] zArr10 = zArr5;
        int[] iArr20 = iArr15;
        int[] iArr21 = iArr11;
        if (p0cVar.readBit()) {
            int i47 = 0;
            while (i47 < bits) {
                int i48 = i47 + 1;
                for (int i49 = i48; i49 < i8; i49++) {
                    if (zArr4[i49][i47]) {
                        p0cVar.skipBits(3);
                    }
                }
                i47 = i48;
            }
        }
        p0cVar.skipBit();
        int unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt() + 1;
        qk7.a aVarBuilder2 = qk7.builder();
        aVarBuilder2.add(h265ProfileTierLevel);
        if (unsignedExpGolombCodedInt3 > 1) {
            c h265ProfileTierLevel3 = h265ProfileTierLevel2;
            aVarBuilder2.add(h265ProfileTierLevel3);
            for (int i50 = 2; i50 < unsignedExpGolombCodedInt3; i50++) {
                h265ProfileTierLevel3 = parseH265ProfileTierLevel(p0cVar, p0cVar.readBit(), i4, h265ProfileTierLevel3);
                aVarBuilder2.add(h265ProfileTierLevel3);
            }
        }
        qk7 qk7VarBuild2 = aVarBuilder2.build();
        int unsignedExpGolombCodedInt4 = p0cVar.readUnsignedExpGolombCodedInt() + unsignedExpGolombCodedInt;
        if (unsignedExpGolombCodedInt4 > unsignedExpGolombCodedInt) {
            return new k(bVar, null, dVar, null, null);
        }
        int bits5 = p0cVar.readBits(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, unsignedExpGolombCodedInt4, i10);
        int[] iArr22 = new int[unsignedExpGolombCodedInt4];
        int[] iArr23 = new int[unsignedExpGolombCodedInt4];
        int i51 = 0;
        while (i51 < unsignedExpGolombCodedInt) {
            int i52 = unsignedExpGolombCodedInt;
            iArr22[i51] = 0;
            iArr23[i51] = iArr6[i51];
            if (bits5 == 0) {
                zArr2 = zArr4;
                iArr2 = iArr17;
                i7 = i8;
                Arrays.fill(zArr11[i51], 0, iArr5[i51], true);
                iArr22[i51] = iArr5[i51];
            } else {
                i7 = i8;
                zArr2 = zArr4;
                iArr2 = iArr17;
                if (bits5 == 1) {
                    int i53 = iArr6[i51];
                    for (int i54 = 0; i54 < iArr5[i51]; i54++) {
                        zArr11[i51][i54] = iArr[i51][i54] == i53;
                    }
                    iArr22[i51] = 1;
                } else {
                    zArr11[0][0] = true;
                    iArr22[0] = 1;
                }
                i51++;
                unsignedExpGolombCodedInt = i52;
                zArr4 = zArr2;
                iArr17 = iArr2;
                i8 = i7;
            }
            i51++;
            unsignedExpGolombCodedInt = i52;
            zArr4 = zArr2;
            iArr17 = iArr2;
            i8 = i7;
        }
        int i55 = i8;
        boolean[][] zArr12 = zArr4;
        int[] iArr24 = iArr17;
        int i56 = unsignedExpGolombCodedInt;
        int[] iArr25 = new int[i10];
        int i57 = 2;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, unsignedExpGolombCodedInt4, i10);
        int i58 = 1;
        int i59 = 0;
        while (i58 < unsignedExpGolombCodedInt4) {
            if (bits5 == i57) {
                for (int i60 = 0; i60 < iArr5[i58]; i60++) {
                    zArr11[i58][i60] = p0cVar.readBit();
                    int i61 = iArr22[i58];
                    boolean z3 = zArr11[i58][i60];
                    iArr22[i58] = i61 + (z3 ? 1 : 0);
                    if (z3) {
                        iArr23[i58] = iArr[i58][i60];
                    }
                }
            }
            if (i59 == 0 && iArr[i58][0] == 0 && zArr11[i58][0]) {
                for (int i62 = 1; i62 < iArr5[i58]; i62++) {
                    if (iArr[i58][i62] == i3 && zArr11[i58][i3]) {
                        i59 = i58;
                    }
                }
            }
            int i63 = 0;
            while (i63 < iArr5[i58]) {
                if (unsignedExpGolombCodedInt3 > 1) {
                    zArr13[i58][i63] = zArr11[i58][i63];
                    zArr = zArr11;
                    i5 = unsignedExpGolombCodedInt3;
                    int iLog2 = ld4.log2(unsignedExpGolombCodedInt3, RoundingMode.CEILING);
                    if (zArr13[i58][i63]) {
                        i6 = i3;
                        break;
                    }
                    int i64 = ((a) qk7VarBuild.get(iArr[i58][i63])).a;
                    int i65 = 0;
                    while (true) {
                        if (i65 >= i63) {
                            i6 = i3;
                            break;
                        }
                        i6 = i3;
                        if (zArr10[i64][((a) qk7VarBuild.get(iArr[i58][i65])).a]) {
                            zArr13[i58][i63] = true;
                            break;
                        }
                        i65++;
                        i3 = i6;
                    }
                    if (zArr13[i58][i63]) {
                        if (i59 <= 0 || i58 != i59) {
                            p0cVar.skipBits(iLog2);
                        } else {
                            iArr25[i63] = p0cVar.readBits(iLog2);
                        }
                    }
                } else {
                    i5 = unsignedExpGolombCodedInt3;
                    i6 = i3;
                    zArr = zArr11;
                }
                i63++;
                zArr11 = zArr;
                unsignedExpGolombCodedInt3 = i5;
                i3 = i6;
            }
            int i66 = unsignedExpGolombCodedInt3;
            int i67 = i3;
            boolean[][] zArr14 = zArr11;
            if (iArr22[i58] == 1 && iArr20[iArr23[i58]] > 0) {
                p0cVar.skipBit();
            }
            i58++;
            zArr11 = zArr14;
            unsignedExpGolombCodedInt3 = i66;
            i3 = i67;
            i57 = 2;
        }
        if (i59 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        f h265RepFormatsAndIndices = parseH265RepFormatsAndIndices(p0cVar, i55);
        p0cVar.skipBits(2);
        for (int i68 = 1; i68 < i55; i68++) {
            if (iArr20[iArr21[i68]] == 0) {
                p0cVar.skipBit();
            }
        }
        skipH265DpbSize(p0cVar, unsignedExpGolombCodedInt4, iArr24, iArr5, zArr13);
        skipToH265VuiPresentFlagAfterDpbSize(p0cVar, i55, zArr12);
        if (p0cVar.readBit()) {
            p0cVar.byteAlign();
            h265VideoSignalInfosAndIndices = parseH265VideoSignalInfosAndIndices(p0cVar, i55, i56, iArr24);
        } else {
            h265VideoSignalInfosAndIndices = null;
        }
        return new k(bVar, qk7VarBuild, new d(qk7VarBuild2, iArr25), h265RepFormatsAndIndices, h265VideoSignalInfosAndIndices);
    }

    public static l parsePpsNalUnit(byte[] bArr, int i2, int i3) {
        return parsePpsNalUnitPayload(bArr, i2 + 1, i3);
    }

    public static l parsePpsNalUnitPayload(byte[] bArr, int i2, int i3) {
        p0c p0cVar = new p0c(bArr, i2, i3);
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.skipBit();
        return new l(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, p0cVar.readBit());
    }

    public static m parseSpsNalUnit(byte[] bArr, int i2, int i3) {
        return parseSpsNalUnitPayload(bArr, i2 + 1, i3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:122:0x0200  */
    /* JADX WARN: Code duplicated, block: B:125:0x020c  */
    /* JADX WARN: Code duplicated, block: B:127:0x022b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0114  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:84:0x015e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0181  */
    /* JADX WARN: Code duplicated, block: B:96:0x019d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a6  */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x0181, please report this as an issue */
    public static m parseSpsNalUnitPayload(byte[] bArr, int i2, int i3) {
        int unsignedExpGolombCodedInt;
        boolean bit;
        int unsignedExpGolombCodedInt2;
        int unsignedExpGolombCodedInt3;
        int unsignedExpGolombCodedInt4;
        boolean z2;
        boolean bit2;
        int i4;
        int i5;
        int unsignedExpGolombCodedInt5;
        int iIsoColorPrimariesToColorSpace;
        float f2;
        int i6;
        int i7;
        float f3;
        int i8;
        int iIsoTransferCharacteristicsToColorTransfer;
        int i9;
        boolean bit3;
        boolean bit4;
        int bits;
        float[] fArr;
        int bits2;
        int bits3;
        int i10;
        int i11;
        int i12;
        p0c p0cVar = new p0c(bArr, i2, i3);
        int bits4 = p0cVar.readBits(8);
        int bits5 = p0cVar.readBits(8);
        int bits6 = p0cVar.readBits(8);
        int unsignedExpGolombCodedInt6 = p0cVar.readUnsignedExpGolombCodedInt();
        if (bits4 == 100 || bits4 == 110 || bits4 == 122 || bits4 == 244 || bits4 == 44 || bits4 == 83 || bits4 == 86 || bits4 == 118 || bits4 == 128 || bits4 == 138) {
            unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
            bit = unsignedExpGolombCodedInt == 3 ? p0cVar.readBit() : false;
            unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.skipBit();
            if (p0cVar.readBit()) {
                int i13 = unsignedExpGolombCodedInt == 3 ? 12 : 8;
                int i14 = 0;
                while (i14 < i13) {
                    if (p0cVar.readBit()) {
                        skipScalingList(p0cVar, i14 < 6 ? 16 : 64);
                    }
                    i14++;
                }
            }
        } else {
            unsignedExpGolombCodedInt = 1;
            bit = false;
            unsignedExpGolombCodedInt2 = 0;
            unsignedExpGolombCodedInt3 = 0;
        }
        int unsignedExpGolombCodedInt7 = p0cVar.readUnsignedExpGolombCodedInt() + 4;
        int unsignedExpGolombCodedInt8 = p0cVar.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt8 != 0) {
            if (unsignedExpGolombCodedInt8 == 1) {
                boolean bit5 = p0cVar.readBit();
                p0cVar.readSignedExpGolombCodedInt();
                p0cVar.readSignedExpGolombCodedInt();
                bits4 = bits4;
                long unsignedExpGolombCodedInt9 = p0cVar.readUnsignedExpGolombCodedInt();
                for (int i15 = 0; i15 < unsignedExpGolombCodedInt9; i15++) {
                    p0cVar.readUnsignedExpGolombCodedInt();
                }
                z2 = bit5;
                unsignedExpGolombCodedInt4 = 0;
            } else {
                unsignedExpGolombCodedInt4 = 0;
            }
            int unsignedExpGolombCodedInt10 = p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.skipBit();
            int unsignedExpGolombCodedInt11 = p0cVar.readUnsignedExpGolombCodedInt() + 1;
            int unsignedExpGolombCodedInt12 = p0cVar.readUnsignedExpGolombCodedInt() + 1;
            bit2 = p0cVar.readBit();
            int i16 = (2 - (bit2 ? 1 : 0)) * unsignedExpGolombCodedInt12;
            if (!bit2) {
                p0cVar.skipBit();
            }
            p0cVar.skipBit();
            i4 = unsignedExpGolombCodedInt11 * 16;
            i5 = i16 * 16;
            if (p0cVar.readBit()) {
                int unsignedExpGolombCodedInt13 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt14 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt15 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt16 = p0cVar.readUnsignedExpGolombCodedInt();
                if (unsignedExpGolombCodedInt == 0) {
                    i12 = 2 - (bit2 ? 1 : 0);
                    i10 = 1;
                } else {
                    if (unsignedExpGolombCodedInt == 3) {
                        i10 = 1;
                    } else {
                        i10 = 2;
                    }
                    if (unsignedExpGolombCodedInt == 1) {
                        i11 = 2;
                    } else {
                        i11 = 1;
                    }
                    i12 = i11 * (2 - (bit2 ? 1 : 0));
                }
                i4 -= (unsignedExpGolombCodedInt13 + unsignedExpGolombCodedInt14) * i10;
                i5 -= (unsignedExpGolombCodedInt15 + unsignedExpGolombCodedInt16) * i12;
            }
            int i17 = i5;
            int i18 = bits4;
            int i19 = i4;
            unsignedExpGolombCodedInt5 = ((i18 != 44 || i18 == 86 || i18 == 100 || i18 == 110 || i18 == 122 || i18 == 244) && (bits5 & 16) != 0) ? 0 : 16;
            iIsoColorPrimariesToColorSpace = -1;
            f2 = 1.0f;
            if (p0cVar.readBit()) {
                if (p0cVar.readBit()) {
                    bits = p0cVar.readBits(8);
                    if (bits == 255) {
                        bits2 = p0cVar.readBits(16);
                        bits3 = p0cVar.readBits(16);
                        if (bits2 != 0 && bits3 != 0) {
                            f2 = bits2 / bits3;
                        }
                    } else {
                        fArr = E;
                        if (bits < fArr.length) {
                            f2 = fArr[bits];
                        } else {
                            q49.w(a, "Unexpected aspect_ratio_idc value: " + bits);
                        }
                    }
                }
                if (p0cVar.readBit()) {
                    p0cVar.skipBit();
                }
                if (p0cVar.readBit()) {
                    p0cVar.skipBits(3);
                    i9 = p0cVar.readBit() ? 1 : 2;
                    if (p0cVar.readBit()) {
                        int bits7 = p0cVar.readBits(8);
                        int bits8 = p0cVar.readBits(8);
                        p0cVar.skipBits(8);
                        iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace(bits7);
                        iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(bits8);
                    } else {
                        iIsoTransferCharacteristicsToColorTransfer = -1;
                    }
                } else {
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                    i9 = -1;
                }
                if (p0cVar.readBit()) {
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                }
                if (p0cVar.readBit()) {
                    p0cVar.skipBits(65);
                }
                bit3 = p0cVar.readBit();
                if (bit3) {
                    skipHrdParameters(p0cVar);
                }
                bit4 = p0cVar.readBit();
                if (bit4) {
                    skipHrdParameters(p0cVar);
                }
                if (bit3 || bit4) {
                    p0cVar.skipBit();
                }
                p0cVar.skipBit();
                if (p0cVar.readBit()) {
                    p0cVar.skipBit();
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                    unsignedExpGolombCodedInt5 = p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                }
                i6 = unsignedExpGolombCodedInt5;
                i7 = iIsoTransferCharacteristicsToColorTransfer;
                f3 = f2;
                i8 = i9;
            } else {
                i6 = unsignedExpGolombCodedInt5;
                i7 = -1;
                f3 = 1.0f;
                i8 = -1;
            }
            return new m(i18, bits5, bits6, unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt10, i19, i17, f3, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3, bit, bit2, unsignedExpGolombCodedInt7, unsignedExpGolombCodedInt8, unsignedExpGolombCodedInt4, z2, iIsoColorPrimariesToColorSpace, i8, i7, i6);
        }
        unsignedExpGolombCodedInt4 = p0cVar.readUnsignedExpGolombCodedInt() + 4;
        z2 = false;
        int unsignedExpGolombCodedInt17 = p0cVar.readUnsignedExpGolombCodedInt();
        p0cVar.skipBit();
        int unsignedExpGolombCodedInt18 = p0cVar.readUnsignedExpGolombCodedInt() + 1;
        int unsignedExpGolombCodedInt19 = p0cVar.readUnsignedExpGolombCodedInt() + 1;
        bit2 = p0cVar.readBit();
        int i110 = (2 - (bit2 ? 1 : 0)) * unsignedExpGolombCodedInt19;
        if (!bit2) {
            p0cVar.skipBit();
        }
        p0cVar.skipBit();
        i4 = unsignedExpGolombCodedInt18 * 16;
        i5 = i110 * 16;
        if (p0cVar.readBit()) {
            int unsignedExpGolombCodedInt110 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt111 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt112 = p0cVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt113 = p0cVar.readUnsignedExpGolombCodedInt();
            if (unsignedExpGolombCodedInt == 0) {
                i12 = 2 - (bit2 ? 1 : 0);
                i10 = 1;
            } else {
                if (unsignedExpGolombCodedInt == 3) {
                    i10 = 1;
                } else {
                    i10 = 2;
                }
                if (unsignedExpGolombCodedInt == 1) {
                    i11 = 2;
                } else {
                    i11 = 1;
                }
                i12 = i11 * (2 - (bit2 ? 1 : 0));
            }
            i4 -= (unsignedExpGolombCodedInt110 + unsignedExpGolombCodedInt111) * i10;
            i5 -= (unsignedExpGolombCodedInt112 + unsignedExpGolombCodedInt113) * i12;
        }
        int i111 = i5;
        int i112 = bits4;
        int i113 = i4;
        if (i112 != 44) {
        }
        iIsoColorPrimariesToColorSpace = -1;
        f2 = 1.0f;
        if (p0cVar.readBit()) {
            if (p0cVar.readBit()) {
                bits = p0cVar.readBits(8);
                if (bits == 255) {
                    bits2 = p0cVar.readBits(16);
                    bits3 = p0cVar.readBits(16);
                    if (bits2 != 0) {
                        f2 = bits2 / bits3;
                    }
                } else {
                    fArr = E;
                    if (bits < fArr.length) {
                        f2 = fArr[bits];
                    } else {
                        q49.w(a, "Unexpected aspect_ratio_idc value: " + bits);
                    }
                }
            }
            if (p0cVar.readBit()) {
                p0cVar.skipBit();
            }
            if (p0cVar.readBit()) {
                p0cVar.skipBits(3);
                if (p0cVar.readBit()) {
                }
                if (p0cVar.readBit()) {
                    int bits9 = p0cVar.readBits(8);
                    int bits10 = p0cVar.readBits(8);
                    p0cVar.skipBits(8);
                    iIsoColorPrimariesToColorSpace = l92.isoColorPrimariesToColorSpace(bits9);
                    iIsoTransferCharacteristicsToColorTransfer = l92.isoTransferCharacteristicsToColorTransfer(bits10);
                } else {
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                }
            } else {
                iIsoTransferCharacteristicsToColorTransfer = -1;
                i9 = -1;
            }
            if (p0cVar.readBit()) {
                p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
            }
            if (p0cVar.readBit()) {
                p0cVar.skipBits(65);
            }
            bit3 = p0cVar.readBit();
            if (bit3) {
                skipHrdParameters(p0cVar);
            }
            bit4 = p0cVar.readBit();
            if (bit4) {
                skipHrdParameters(p0cVar);
            }
            if (bit3) {
                p0cVar.skipBit();
            } else {
                p0cVar.skipBit();
            }
            p0cVar.skipBit();
            if (p0cVar.readBit()) {
                p0cVar.skipBit();
                p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
                unsignedExpGolombCodedInt5 = p0cVar.readUnsignedExpGolombCodedInt();
                p0cVar.readUnsignedExpGolombCodedInt();
            }
            i6 = unsignedExpGolombCodedInt5;
            i7 = iIsoTransferCharacteristicsToColorTransfer;
            f3 = f2;
            i8 = i9;
        } else {
            i6 = unsignedExpGolombCodedInt5;
            i7 = -1;
            f3 = 1.0f;
            i8 = -1;
        }
        return new m(i112, bits5, bits6, unsignedExpGolombCodedInt6, unsignedExpGolombCodedInt17, i113, i111, f3, unsignedExpGolombCodedInt2, unsignedExpGolombCodedInt3, bit, bit2, unsignedExpGolombCodedInt7, unsignedExpGolombCodedInt8, unsignedExpGolombCodedInt4, z2, iIsoColorPrimariesToColorSpace, i8, i7, i6);
    }

    private static void skipH265DpbSize(p0c p0cVar, int i2, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i3 = 1; i3 < i2; i3++) {
            boolean bit = p0cVar.readBit();
            int i4 = 0;
            while (i4 < iArr[i3]) {
                if ((i4 <= 0 || !bit) ? i4 == 0 : p0cVar.readBit()) {
                    for (int i5 = 0; i5 < iArr2[i3]; i5++) {
                        if (zArr[i3][i5]) {
                            p0cVar.readUnsignedExpGolombCodedInt();
                        }
                    }
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                }
                i4++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    private static void skipH265HrdParameters(p0c p0cVar, boolean z2, int i2) {
        ?? r9;
        ?? r1;
        boolean bit;
        boolean bit2;
        if (z2) {
            boolean bit3 = p0cVar.readBit();
            boolean bit4 = p0cVar.readBit();
            if (bit3 || bit4) {
                bit = p0cVar.readBit();
                if (bit) {
                    p0cVar.skipBits(19);
                }
                p0cVar.skipBits(8);
                if (bit) {
                    p0cVar.skipBits(4);
                }
                p0cVar.skipBits(15);
                r1 = bit4;
                r9 = bit3;
            } else {
                bit = false;
                r1 = bit4;
                r9 = bit3;
            }
        } else {
            r9 = 0;
            r1 = 0;
            bit = false;
        }
        for (int i3 = 0; i3 <= i2; i3++) {
            boolean bit5 = p0cVar.readBit();
            if (!bit5) {
                bit5 = p0cVar.readBit();
            }
            if (bit5) {
                p0cVar.readUnsignedExpGolombCodedInt();
                bit2 = false;
            } else {
                bit2 = p0cVar.readBit();
            }
            int unsignedExpGolombCodedInt = !bit2 ? p0cVar.readUnsignedExpGolombCodedInt() : 0;
            int i4 = r9 + r1;
            for (int i5 = 0; i5 < i4; i5++) {
                for (int i6 = 0; i6 <= unsignedExpGolombCodedInt; i6++) {
                    p0cVar.readUnsignedExpGolombCodedInt();
                    p0cVar.readUnsignedExpGolombCodedInt();
                    if (bit) {
                        p0cVar.readUnsignedExpGolombCodedInt();
                        p0cVar.readUnsignedExpGolombCodedInt();
                    }
                    p0cVar.skipBit();
                }
            }
        }
    }

    private static void skipH265ScalingList(p0c p0cVar) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = 0;
            while (i3 < 6) {
                int i4 = 1;
                if (p0cVar.readBit()) {
                    int iMin = Math.min(64, 1 << ((i2 << 1) + 4));
                    if (i2 > 1) {
                        p0cVar.readSignedExpGolombCodedInt();
                    }
                    for (int i5 = 0; i5 < iMin; i5++) {
                        p0cVar.readSignedExpGolombCodedInt();
                    }
                } else {
                    p0cVar.readUnsignedExpGolombCodedInt();
                }
                if (i2 == 3) {
                    i4 = 3;
                }
                i3 += i4;
            }
        }
    }

    private static void skipH265ShortTermReferencePictureSets(p0c p0cVar) {
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < unsignedExpGolombCodedInt; i4++) {
            if (i4 == 0 || !p0cVar.readBit()) {
                int unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = p0cVar.readUnsignedExpGolombCodedInt();
                int[] iArr2 = new int[unsignedExpGolombCodedInt2];
                int i5 = 0;
                while (i5 < unsignedExpGolombCodedInt2) {
                    iArr2[i5] = (i5 > 0 ? iArr2[i5 - 1] : 0) - (p0cVar.readUnsignedExpGolombCodedInt() + 1);
                    p0cVar.skipBit();
                    i5++;
                }
                int[] iArr3 = new int[unsignedExpGolombCodedInt3];
                int i6 = 0;
                while (i6 < unsignedExpGolombCodedInt3) {
                    iArr3[i6] = (i6 > 0 ? iArr3[i6 - 1] : 0) + p0cVar.readUnsignedExpGolombCodedInt() + 1;
                    p0cVar.skipBit();
                    i6++;
                }
                i2 = unsignedExpGolombCodedInt2;
                iArr = iArr2;
                i3 = unsignedExpGolombCodedInt3;
                iArrCopyOf = iArr3;
            } else {
                int i7 = i2 + i3;
                int unsignedExpGolombCodedInt4 = (1 - ((p0cVar.readBit() ? 1 : 0) * 2)) * (p0cVar.readUnsignedExpGolombCodedInt() + 1);
                int i8 = i7 + 1;
                boolean[] zArr = new boolean[i8];
                for (int i9 = 0; i9 <= i7; i9++) {
                    if (p0cVar.readBit()) {
                        zArr[i9] = true;
                    } else {
                        zArr[i9] = p0cVar.readBit();
                    }
                }
                int[] iArr4 = new int[i8];
                int[] iArr5 = new int[i8];
                int i10 = 0;
                for (int i11 = i3 - 1; i11 >= 0; i11--) {
                    int i12 = iArrCopyOf[i11] + unsignedExpGolombCodedInt4;
                    if (i12 < 0 && zArr[i2 + i11]) {
                        iArr4[i10] = i12;
                        i10++;
                    }
                }
                if (unsignedExpGolombCodedInt4 < 0 && zArr[i7]) {
                    iArr4[i10] = unsignedExpGolombCodedInt4;
                    i10++;
                }
                for (int i13 = 0; i13 < i2; i13++) {
                    int i14 = iArr[i13] + unsignedExpGolombCodedInt4;
                    if (i14 < 0 && zArr[i13]) {
                        iArr4[i10] = i14;
                        i10++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i10);
                int i15 = 0;
                for (int i16 = i2 - 1; i16 >= 0; i16--) {
                    int i17 = iArr[i16] + unsignedExpGolombCodedInt4;
                    if (i17 > 0 && zArr[i16]) {
                        iArr5[i15] = i17;
                        i15++;
                    }
                }
                if (unsignedExpGolombCodedInt4 > 0 && zArr[i7]) {
                    iArr5[i15] = unsignedExpGolombCodedInt4;
                    i15++;
                }
                for (int i18 = 0; i18 < i3; i18++) {
                    int i19 = iArrCopyOf[i18] + unsignedExpGolombCodedInt4;
                    if (i19 > 0 && zArr[i2 + i18]) {
                        iArr5[i15] = i19;
                        i15++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i15);
                iArr = iArrCopyOf2;
                i2 = i10;
                i3 = i15;
            }
        }
    }

    private static void skipHrdParameters(p0c p0cVar) {
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt() + 1;
        p0cVar.skipBits(8);
        for (int i2 = 0; i2 < unsignedExpGolombCodedInt; i2++) {
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.readUnsignedExpGolombCodedInt();
            p0cVar.skipBit();
        }
        p0cVar.skipBits(20);
    }

    private static void skipScalingList(p0c p0cVar, int i2) {
        int signedExpGolombCodedInt = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i2; i4++) {
            if (signedExpGolombCodedInt != 0) {
                signedExpGolombCodedInt = ((p0cVar.readSignedExpGolombCodedInt() + i3) + 256) % 256;
            }
            if (signedExpGolombCodedInt != 0) {
                i3 = signedExpGolombCodedInt;
            }
        }
    }

    private static void skipToH265VuiPresentFlagAfterDpbSize(p0c p0cVar, int i2, boolean[][] zArr) {
        int unsignedExpGolombCodedInt = p0cVar.readUnsignedExpGolombCodedInt() + 2;
        if (p0cVar.readBit()) {
            p0cVar.skipBits(unsignedExpGolombCodedInt);
        } else {
            for (int i3 = 1; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i3; i4++) {
                    if (zArr[i3][i4]) {
                        p0cVar.skipBits(unsignedExpGolombCodedInt);
                    }
                }
            }
        }
        int unsignedExpGolombCodedInt2 = p0cVar.readUnsignedExpGolombCodedInt();
        for (int i5 = 1; i5 <= unsignedExpGolombCodedInt2; i5++) {
            p0cVar.skipBits(8);
        }
    }

    public static int unescapeStream(byte[] bArr, int i2) {
        int i3;
        synchronized (G) {
            int iFindNextUnescapeIndex = 0;
            int i4 = 0;
            while (iFindNextUnescapeIndex < i2) {
                try {
                    iFindNextUnescapeIndex = findNextUnescapeIndex(bArr, iFindNextUnescapeIndex, i2);
                    if (iFindNextUnescapeIndex < i2) {
                        int[] iArr = H;
                        if (iArr.length <= i4) {
                            H = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        H[i4] = iFindNextUnescapeIndex;
                        iFindNextUnescapeIndex += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i2 - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = H[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i3 - i5);
        }
        return i3;
    }

    public static boolean isNalUnitSei(androidx.media3.common.a aVar, byte b2) {
        if ((Objects.equals(aVar.o, hfa.j) || hfa.containsCodecsCorrespondingToMimeType(aVar.k, hfa.j)) && (b2 & 31) == 6) {
            return true;
        }
        return (Objects.equals(aVar.o, hfa.l) || hfa.containsCodecsCorrespondingToMimeType(aVar.k, hfa.l)) && ((b2 & BuiltinOptions.RightShiftOptions) >> 1) == 39;
    }
}
