package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class bl0 {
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
    public final float k;

    @l1b
    public final String l;

    private bl0(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, @l1b String str) {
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
        this.k = f;
        this.l = str;
    }

    private static byte[] buildNalUnitForChild(o0c o0cVar) {
        int unsignedShort = o0cVar.readUnsignedShort();
        int position = o0cVar.getPosition();
        o0cVar.skipBytes(unsignedShort);
        return m42.buildNalUnit(o0cVar.getData(), position, unsignedShort);
    }

    public static bl0 parse(o0c o0cVar) throws b1c {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        String strBuildAvcCodecString;
        int i8;
        try {
            o0cVar.skipBytes(4);
            int unsignedByte = (o0cVar.readUnsignedByte() & 3) + 1;
            if (unsignedByte == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int unsignedByte2 = o0cVar.readUnsignedByte() & 31;
            for (int i9 = 0; i9 < unsignedByte2; i9++) {
                arrayList.add(buildNalUnitForChild(o0cVar));
            }
            int unsignedByte3 = o0cVar.readUnsignedByte();
            for (int i10 = 0; i10 < unsignedByte3; i10++) {
                arrayList.add(buildNalUnitForChild(o0cVar));
            }
            if (unsignedByte2 > 0) {
                wra.m spsNalUnit = wra.parseSpsNalUnit((byte[]) arrayList.get(0), wra.C.length, ((byte[]) arrayList.get(0)).length);
                int i11 = spsNalUnit.f;
                int i12 = spsNalUnit.g;
                int i13 = spsNalUnit.i + 8;
                int i14 = spsNalUnit.j + 8;
                int i15 = spsNalUnit.q;
                int i16 = spsNalUnit.r;
                int i17 = spsNalUnit.s;
                int i18 = spsNalUnit.t;
                float f2 = spsNalUnit.h;
                strBuildAvcCodecString = m42.buildAvcCodecString(spsNalUnit.a, spsNalUnit.b, spsNalUnit.c);
                i7 = i17;
                i8 = i18;
                f = f2;
                i4 = i14;
                i5 = i15;
                i6 = i16;
                i = i11;
                i2 = i12;
                i3 = i13;
            } else {
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                f = 1.0f;
                strBuildAvcCodecString = null;
                i8 = 16;
            }
            return new bl0(arrayList, unsignedByte, i, i2, i3, i4, i5, i6, i7, i8, f, strBuildAvcCodecString);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw b1c.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
