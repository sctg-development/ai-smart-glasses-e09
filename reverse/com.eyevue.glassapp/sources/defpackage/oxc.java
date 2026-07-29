package defpackage;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class oxc {
    public static final int a = 2037673328;
    public static final int b = 1836279920;
    public static final int c = 1918990112;
    public static final int d = 1684433976;
    public static final int e = 1835365224;
    public static final int f = 1886547818;
    public static final int g = 10000;
    public static final int h = 32000;
    public static final int i = 128000;

    private oxc() {
    }

    @l1b
    public static nxc decode(byte[] bArr, int i2) {
        ArrayList<nxc.b> proj;
        o0c o0cVar = new o0c(bArr);
        try {
            proj = isProj(o0cVar) ? parseProj(o0cVar) : parseMshp(o0cVar);
        } catch (ArrayIndexOutOfBoundsException unused) {
            proj = null;
        }
        if (proj == null) {
            return null;
        }
        int size = proj.size();
        if (size == 1) {
            return new nxc(proj.get(0), i2);
        }
        if (size != 2) {
            return null;
        }
        return new nxc(proj.get(0), proj.get(1), i2);
    }

    private static int decodeZigZag(int i2) {
        return (-(i2 & 1)) ^ (i2 >> 1);
    }

    private static boolean isProj(o0c o0cVar) {
        o0cVar.skipBytes(4);
        int i2 = o0cVar.readInt();
        o0cVar.setPosition(0);
        return i2 == 1886547818;
    }

    @l1b
    private static nxc.b parseMesh(o0c o0cVar) {
        int i2 = o0cVar.readInt();
        if (i2 > 10000) {
            return null;
        }
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = o0cVar.readFloat();
        }
        int i4 = o0cVar.readInt();
        if (i4 > 32000) {
            return null;
        }
        double d2 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) i2) * 2.0d) / dLog);
        n0c n0cVar = new n0c(o0cVar.getData());
        int i5 = 8;
        n0cVar.setPosition(o0cVar.getPosition() * 8);
        float[] fArr2 = new float[i4 * 5];
        int i6 = 5;
        int[] iArr = new int[5];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i4) {
            int i9 = 0;
            while (i9 < i6) {
                int iDecodeZigZag = iArr[i9] + decodeZigZag(n0cVar.readBits(iCeil));
                if (iDecodeZigZag >= i2 || iDecodeZigZag < 0) {
                    return null;
                }
                fArr2[i8] = fArr[iDecodeZigZag];
                iArr[i9] = iDecodeZigZag;
                i9++;
                i8++;
                i6 = 5;
            }
            i7++;
            i6 = 5;
        }
        n0cVar.setPosition((n0cVar.getPosition() + 7) & (-8));
        int i10 = 32;
        int bits = n0cVar.readBits(32);
        nxc.c[] cVarArr = new nxc.c[bits];
        int i11 = 0;
        while (i11 < bits) {
            int bits2 = n0cVar.readBits(i5);
            int bits3 = n0cVar.readBits(i5);
            int bits4 = n0cVar.readBits(i10);
            if (bits4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) i4) * d2) / dLog);
            float[] fArr3 = new float[bits4 * 3];
            float[] fArr4 = new float[bits4 * 2];
            int iDecodeZigZag2 = 0;
            for (int i12 = 0; i12 < bits4; i12++) {
                iDecodeZigZag2 += decodeZigZag(n0cVar.readBits(iCeil2));
                if (iDecodeZigZag2 < 0 || iDecodeZigZag2 >= i4) {
                    return null;
                }
                int i13 = i12 * 3;
                int i14 = iDecodeZigZag2 * 5;
                fArr3[i13] = fArr2[i14];
                fArr3[i13 + 1] = fArr2[i14 + 1];
                fArr3[i13 + 2] = fArr2[i14 + 2];
                int i15 = i12 * 2;
                fArr4[i15] = fArr2[i14 + 3];
                fArr4[i15 + 1] = fArr2[i14 + 4];
            }
            cVarArr[i11] = new nxc.c(bits2, fArr3, fArr4, bits3);
            i11++;
            i10 = 32;
            d2 = 2.0d;
            i5 = 8;
        }
        return new nxc.b(cVarArr);
    }

    @l1b
    private static ArrayList<nxc.b> parseMshp(o0c o0cVar) {
        if (o0cVar.readUnsignedByte() != 0) {
            return null;
        }
        o0cVar.skipBytes(7);
        int i2 = o0cVar.readInt();
        if (i2 == 1684433976) {
            o0c o0cVar2 = new o0c();
            Inflater inflater = new Inflater(true);
            try {
                if (!x8h.inflate(o0cVar, o0cVar2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                o0cVar = o0cVar2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (i2 != 1918990112) {
            return null;
        }
        return parseRawMshpData(o0cVar);
    }

    @l1b
    private static ArrayList<nxc.b> parseProj(o0c o0cVar) {
        int i2;
        o0cVar.skipBytes(8);
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        while (position < iLimit && (i2 = o0cVar.readInt() + position) > position && i2 <= iLimit) {
            int i3 = o0cVar.readInt();
            if (i3 == 2037673328 || i3 == 1836279920) {
                o0cVar.setLimit(i2);
                return parseMshp(o0cVar);
            }
            o0cVar.setPosition(i2);
            position = i2;
        }
        return null;
    }

    @l1b
    private static ArrayList<nxc.b> parseRawMshpData(o0c o0cVar) {
        ArrayList<nxc.b> arrayList = new ArrayList<>();
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        while (position < iLimit) {
            int i2 = o0cVar.readInt() + position;
            if (i2 <= position || i2 > iLimit) {
                return null;
            }
            if (o0cVar.readInt() == 1835365224) {
                nxc.b mesh = parseMesh(o0cVar);
                if (mesh == null) {
                    return null;
                }
                arrayList.add(mesh);
            }
            o0cVar.setPosition(i2);
            position = i2;
        }
        return arrayList;
    }
}
