package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class h77 {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final float n;
    public final int o;

    @l1b
    public final String p;

    @l1b
    public final wra.k q;

    private h77(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f, int i13, @l1b String str, @l1b wra.k kVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = i10;
        this.l = i11;
        this.m = i12;
        this.n = f;
        this.o = i13;
        this.p = str;
        this.q = kVar;
    }

    public static h77 parse(o0c o0cVar) throws b1c {
        return parseImpl(o0cVar, false, null);
    }

    private static h77 parseImpl(o0c o0cVar, boolean z, @l1b wra.k kVar) throws b1c {
        int i;
        wra.g h265Sei3dRefDisplayInfo;
        try {
            if (z) {
                o0cVar.skipBytes(4);
            } else {
                o0cVar.skipBytes(21);
            }
            int unsignedByte = o0cVar.readUnsignedByte() & 3;
            int unsignedByte2 = o0cVar.readUnsignedByte();
            int position = o0cVar.getPosition();
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < unsignedByte2; i4++) {
                o0cVar.skipBytes(1);
                int unsignedShort = o0cVar.readUnsignedShort();
                for (int i5 = 0; i5 < unsignedShort; i5++) {
                    int unsignedShort2 = o0cVar.readUnsignedShort();
                    i3 += unsignedShort2 + 4;
                    o0cVar.skipBytes(unsignedShort2);
                }
            }
            o0cVar.setPosition(position);
            byte[] bArr = new byte[i3];
            wra.k kVar2 = kVar;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String strBuildHevcCodecString = null;
            int i18 = 0;
            int i19 = 0;
            while (i18 < unsignedByte2) {
                int unsignedByte3 = o0cVar.readUnsignedByte() & 63;
                int unsignedShort3 = o0cVar.readUnsignedShort();
                int i20 = i2;
                wra.k h265VpsNalUnit = kVar2;
                while (i20 < unsignedShort3) {
                    int unsignedShort4 = o0cVar.readUnsignedShort();
                    byte[] bArr2 = wra.C;
                    int i21 = unsignedByte2;
                    System.arraycopy(bArr2, i2, bArr, i19, bArr2.length);
                    int length = i19 + bArr2.length;
                    System.arraycopy(o0cVar.getData(), o0cVar.getPosition(), bArr, length, unsignedShort4);
                    if (unsignedByte3 == 32 && i20 == 0) {
                        h265VpsNalUnit = wra.parseH265VpsNalUnit(bArr, length, length + unsignedShort4);
                        i = i2;
                        unsignedShort3 = unsignedShort3;
                    } else if (unsignedByte3 == 33 && i20 == 0) {
                        wra.h h265SpsNalUnit = wra.parseH265SpsNalUnit(bArr, length, length + unsignedShort4, h265VpsNalUnit);
                        int i22 = h265SpsNalUnit.b + 1;
                        int i23 = h265SpsNalUnit.h;
                        int i24 = h265SpsNalUnit.i;
                        int i25 = h265SpsNalUnit.j;
                        int i26 = h265SpsNalUnit.k;
                        i11 = h265SpsNalUnit.e + 8;
                        i12 = h265SpsNalUnit.f + 8;
                        int i27 = h265SpsNalUnit.n;
                        int i28 = h265SpsNalUnit.o;
                        int i29 = h265SpsNalUnit.p;
                        float f2 = h265SpsNalUnit.l;
                        int i30 = h265SpsNalUnit.m;
                        wra.c cVar = h265SpsNalUnit.c;
                        if (cVar != null) {
                            strBuildHevcCodecString = m42.buildHevcCodecString(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f);
                        }
                        i6 = i22;
                        i7 = i23;
                        i = 0;
                        i9 = i25;
                        i8 = i24;
                        i17 = i30;
                        f = f2;
                        i15 = i29;
                        i14 = i28;
                        i13 = i27;
                        i10 = i26;
                    } else {
                        unsignedShort3 = unsignedShort3;
                        if (unsignedByte3 != 39 || i20 != 0 || (h265Sei3dRefDisplayInfo = wra.parseH265Sei3dRefDisplayInfo(bArr, length, length + unsignedShort4)) == null || h265VpsNalUnit == null) {
                            i = 0;
                        } else {
                            i = 0;
                            i16 = h265Sei3dRefDisplayInfo.d == h265VpsNalUnit.b.get(0).b ? 4 : 5;
                        }
                    }
                    i19 = length + unsignedShort4;
                    o0cVar.skipBytes(unsignedShort4);
                    i20++;
                    i2 = i;
                    unsignedByte2 = i21;
                    unsignedShort3 = unsignedShort3;
                }
                i18++;
                kVar2 = h265VpsNalUnit;
            }
            return new h77(i3 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), unsignedByte + 1, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, f, i17, strBuildHevcCodecString, kVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error parsing");
            sb.append(z ? "L-HEVC config" : "HEVC config");
            throw b1c.createForMalformedContainer(sb.toString(), e);
        }
    }

    public static h77 parseLayered(o0c o0cVar, wra.k kVar) throws b1c {
        return parseImpl(o0cVar, true, kVar);
    }
}
