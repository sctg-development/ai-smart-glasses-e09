package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rl4 implements xpf {
    public static final byte[] A = {0, 7, 8, 15};
    public static final byte[] B = {0, BuiltinOptions.UnsortedSegmentMaxOptions, -120, -1};
    public static final byte[] C = {0, 17, BuiltinOptions.TopKV2Options, 51, BuiltinOptions.FillOptions, BuiltinOptions.WhereOptions, BuiltinOptions.CumsumOptions, BuiltinOptions.UnsortedSegmentMaxOptions, -120, -103, -86, -69, -52, -35, -18, -1};
    public static final int h = 2;
    public static final String i = "DvbParser";
    public static final int j = 16;
    public static final int k = 17;
    public static final int l = 18;
    public static final int m = 19;
    public static final int n = 20;
    public static final int o = 0;
    public static final int p = 2;
    public static final int q = 3;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 16;
    public static final int u = 17;
    public static final int v = 18;
    public static final int w = 32;
    public static final int x = 33;
    public static final int y = 34;
    public static final int z = 240;
    public final Paint a;
    public final Paint b;
    public final Canvas c;
    public final b d;
    public final a e;
    public final h f;
    public Bitmap g;

    public static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    public static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }

    public static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray<e> d;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = sparseArray;
        }
    }

    public static final class e {
        public final int a;
        public final int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = sparseArray;
        }

        public void mergeFrom(f fVar) {
            SparseArray<g> sparseArray = fVar.k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    public static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    public static final class h {
        public final int a;
        public final int b;
        public final SparseArray<f> c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();

        @l1b
        public b h;

        @l1b
        public d i;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public void reset() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public rl4(List<byte[]> list) {
        o0c o0cVar = new o0c(list.get(0));
        int unsignedShort = o0cVar.readUnsignedShort();
        int unsignedShort2 = o0cVar.readUnsignedShort();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new b(mh.F, 575, 0, mh.F, 0, 575);
        this.e = new a(0, generateDefault2BitClutEntries(), generateDefault4BitClutEntries(), generateDefault8BitClutEntries());
        this.f = new h(unsignedShort, unsignedShort2);
    }

    private static byte[] buildClutMapTable(int i2, int i3, n0c n0cVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) n0cVar.readBits(i3);
        }
        return bArr;
    }

    private static int[] generateDefault2BitClutEntries() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] generateDefault4BitClutEntries() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = getColor(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = getColor(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] generateDefault8BitClutEntries() {
        int i2;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = getColor(63, (i3 & 1) != 0 ? 255 : 0, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                int i5 = ld4.f;
                if (i4 == 0) {
                    int i6 = ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0);
                    int i7 = ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0);
                    i2 = (i3 & 4) == 0 ? 0 : 85;
                    if ((i3 & 64) == 0) {
                        i5 = 0;
                    }
                    iArr[i3] = getColor(255, i6, i7, i2 + i5);
                } else if (i4 == 8) {
                    int i8 = ((i3 & 1) != 0 ? 85 : 0) + ((i3 & 16) != 0 ? 170 : 0);
                    int i9 = ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0);
                    i2 = (i3 & 4) == 0 ? 0 : 85;
                    if ((i3 & 64) == 0) {
                        i5 = 0;
                    }
                    iArr[i3] = getColor(127, i8, i9, i2 + i5);
                } else if (i4 == 128) {
                    iArr[i3] = getColor(255, ((i3 & 1) != 0 ? 43 : 0) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = getColor(255, ((i3 & 1) != 0 ? 43 : 0) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int getColor(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    private static int paint2BitPixelCodeString(n0c n0cVar, int[] iArr, @l1b byte[] bArr, int i2, int i3, @l1b Paint paint, Canvas canvas) {
        int i4;
        int bits;
        int bits2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int bits3 = n0cVar.readBits(2);
            if (bits3 != 0) {
                z2 = z2;
                i4 = 1;
            } else {
                if (n0cVar.readBit()) {
                    bits = n0cVar.readBits(3) + 3;
                    bits2 = n0cVar.readBits(2);
                } else {
                    if (n0cVar.readBit()) {
                        i4 = 1;
                    } else {
                        int bits4 = n0cVar.readBits(2);
                        if (bits4 == 0) {
                            z2 = true;
                        } else if (bits4 == 1) {
                            i4 = 2;
                        } else if (bits4 == 2) {
                            bits = n0cVar.readBits(4) + 12;
                            bits2 = n0cVar.readBits(2);
                        } else if (bits4 != 3) {
                            z2 = z2;
                        } else {
                            bits = n0cVar.readBits(8) + 29;
                            bits2 = n0cVar.readBits(2);
                        }
                        bits3 = 0;
                        i4 = 0;
                    }
                    bits3 = 0;
                }
                z2 = z2;
                i4 = bits;
                bits3 = bits2;
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
            }
            i5 += i4;
            if (z2) {
                return i5;
            }
            z2 = z2;
        }
    }

    private static int paint4BitPixelCodeString(n0c n0cVar, int[] iArr, @l1b byte[] bArr, int i2, int i3, @l1b Paint paint, Canvas canvas) {
        int i4;
        int bits;
        int bits2;
        int i5 = i2;
        boolean z2 = false;
        while (true) {
            int bits3 = n0cVar.readBits(4);
            if (bits3 != 0) {
                z2 = z2;
                i4 = 1;
            } else if (n0cVar.readBit()) {
                if (n0cVar.readBit()) {
                    int bits4 = n0cVar.readBits(2);
                    if (bits4 == 0) {
                        i4 = 1;
                    } else if (bits4 == 1) {
                        i4 = 2;
                    } else if (bits4 == 2) {
                        bits = n0cVar.readBits(4) + 9;
                        bits2 = n0cVar.readBits(4);
                    } else if (bits4 != 3) {
                        z2 = z2;
                        bits3 = 0;
                        i4 = 0;
                    } else {
                        bits = n0cVar.readBits(8) + 25;
                        bits2 = n0cVar.readBits(4);
                    }
                    bits3 = 0;
                } else {
                    bits = n0cVar.readBits(2) + 4;
                    bits2 = n0cVar.readBits(4);
                }
                z2 = z2;
                i4 = bits;
                bits3 = bits2;
            } else {
                int bits5 = n0cVar.readBits(3);
                if (bits5 != 0) {
                    i4 = bits5 + 2;
                    bits3 = 0;
                } else {
                    z2 = true;
                    bits3 = 0;
                    i4 = 0;
                }
            }
            if (i4 != 0 && paint != null) {
                if (bArr != null) {
                    bits3 = bArr[bits3];
                }
                paint.setColor(iArr[bits3]);
                canvas.drawRect(i5, i3, i5 + i4, i3 + 1, paint);
            }
            i5 += i4;
            if (z2) {
                return i5;
            }
            z2 = z2;
        }
    }

    private static int paint8BitPixelCodeString(n0c n0cVar, int[] iArr, @l1b byte[] bArr, int i2, int i3, @l1b Paint paint, Canvas canvas) {
        boolean z2;
        int bits;
        int i4 = i2;
        boolean z3 = false;
        while (true) {
            int bits2 = n0cVar.readBits(8);
            if (bits2 != 0) {
                z2 = z3;
                bits = 1;
            } else if (n0cVar.readBit()) {
                z2 = z3;
                bits = n0cVar.readBits(7);
                bits2 = n0cVar.readBits(8);
            } else {
                int bits3 = n0cVar.readBits(7);
                if (bits3 != 0) {
                    z2 = z3;
                    bits = bits3;
                    bits2 = 0;
                } else {
                    z2 = true;
                    bits2 = 0;
                    bits = 0;
                }
            }
            if (bits != 0 && paint != null) {
                if (bArr != null) {
                    bits2 = bArr[bits2];
                }
                paint.setColor(iArr[bits2]);
                canvas.drawRect(i4, i3, i4 + bits, i3 + 1, paint);
            }
            i4 += bits;
            if (z2) {
                return i4;
            }
            z3 = z2;
        }
    }

    private static void paintPixelDataSubBlock(byte[] bArr, int[] iArr, int i2, int i3, int i4, @l1b Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        n0c n0cVar = new n0c(bArr);
        int iPaint2BitPixelCodeString = i3;
        int i5 = i4;
        byte[] bArrBuildClutMapTable = null;
        byte[] bArrBuildClutMapTable2 = null;
        byte[] bArrBuildClutMapTable3 = null;
        while (n0cVar.bitsLeft() != 0) {
            int bits = n0cVar.readBits(8);
            if (bits != 240) {
                switch (bits) {
                    case 16:
                        if (i2 != 3) {
                            if (i2 == 2) {
                                bArr3 = bArrBuildClutMapTable3 == null ? A : bArrBuildClutMapTable3;
                            } else {
                                bArr2 = null;
                            }
                            iPaint2BitPixelCodeString = paint2BitPixelCodeString(n0cVar, iArr, bArr2, iPaint2BitPixelCodeString, i5, paint, canvas);
                            n0cVar.byteAlign();
                        } else {
                            bArr3 = bArrBuildClutMapTable == null ? B : bArrBuildClutMapTable;
                        }
                        bArr2 = bArr3;
                        iPaint2BitPixelCodeString = paint2BitPixelCodeString(n0cVar, iArr, bArr2, iPaint2BitPixelCodeString, i5, paint, canvas);
                        n0cVar.byteAlign();
                        break;
                    case 17:
                        iPaint2BitPixelCodeString = paint4BitPixelCodeString(n0cVar, iArr, i2 == 3 ? bArrBuildClutMapTable2 == null ? C : bArrBuildClutMapTable2 : null, iPaint2BitPixelCodeString, i5, paint, canvas);
                        n0cVar.byteAlign();
                        break;
                    case 18:
                        iPaint2BitPixelCodeString = paint8BitPixelCodeString(n0cVar, iArr, null, iPaint2BitPixelCodeString, i5, paint, canvas);
                        break;
                    default:
                        switch (bits) {
                            case 32:
                                bArrBuildClutMapTable3 = buildClutMapTable(4, 4, n0cVar);
                                break;
                            case 33:
                                bArrBuildClutMapTable = buildClutMapTable(4, 8, n0cVar);
                                break;
                            case 34:
                                bArrBuildClutMapTable2 = buildClutMapTable(16, 8, n0cVar);
                                break;
                        }
                        break;
                }
            } else {
                i5 += 2;
                iPaint2BitPixelCodeString = i3;
            }
        }
    }

    private static void paintPixelDataSubBlocks(c cVar, a aVar, int i2, int i3, int i4, @l1b Paint paint, Canvas canvas) {
        int[] iArr;
        if (i2 == 3) {
            iArr = aVar.d;
        } else {
            iArr = i2 == 2 ? aVar.c : aVar.b;
        }
        int[] iArr2 = iArr;
        paintPixelDataSubBlock(cVar.c, iArr2, i2, i3, i4, paint, canvas);
        paintPixelDataSubBlock(cVar.d, iArr2, i2, i3, i4 + 1, paint, canvas);
    }

    private static a parseClutDefinition(n0c n0cVar, int i2) {
        int[] iArr;
        int bits;
        int i3;
        int bits2;
        int bits3;
        int bits4;
        int i4 = 8;
        int bits5 = n0cVar.readBits(8);
        n0cVar.skipBits(8);
        int i5 = 2;
        int i6 = i2 - 2;
        int[] iArrGenerateDefault2BitClutEntries = generateDefault2BitClutEntries();
        int[] iArrGenerateDefault4BitClutEntries = generateDefault4BitClutEntries();
        int[] iArrGenerateDefault8BitClutEntries = generateDefault8BitClutEntries();
        while (i6 > 0) {
            int bits6 = n0cVar.readBits(i4);
            int bits7 = n0cVar.readBits(i4);
            if ((bits7 & 128) != 0) {
                iArr = iArrGenerateDefault2BitClutEntries;
            } else {
                iArr = (bits7 & 64) != 0 ? iArrGenerateDefault4BitClutEntries : iArrGenerateDefault8BitClutEntries;
            }
            if ((bits7 & 1) != 0) {
                bits3 = n0cVar.readBits(i4);
                bits4 = n0cVar.readBits(i4);
                bits = n0cVar.readBits(i4);
                bits2 = n0cVar.readBits(i4);
                i3 = i6 - 6;
            } else {
                int bits8 = n0cVar.readBits(6) << i5;
                int bits9 = n0cVar.readBits(4) << 4;
                bits = n0cVar.readBits(4) << 4;
                i3 = i6 - 4;
                bits2 = n0cVar.readBits(i5) << 6;
                bits3 = bits8;
                bits4 = bits9;
            }
            if (bits3 == 0) {
                bits2 = 255;
                bits4 = 0;
                bits = 0;
            }
            double d2 = bits3;
            double d3 = bits4 - 128;
            double d4 = bits - 128;
            iArr[bits6] = getColor((byte) (255 - (bits2 & 255)), x8h.constrainValue((int) (d2 + (1.402d * d3)), 0, 255), x8h.constrainValue((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), x8h.constrainValue((int) (d2 + (d4 * 1.772d)), 0, 255));
            i6 = i3;
            bits5 = bits5;
            i4 = 8;
            i5 = 2;
        }
        return new a(bits5, iArrGenerateDefault2BitClutEntries, iArrGenerateDefault4BitClutEntries, iArrGenerateDefault8BitClutEntries);
    }

    private static b parseDisplayDefinition(n0c n0cVar) {
        int i2;
        int i3;
        int i4;
        int bits;
        n0cVar.skipBits(4);
        boolean bit = n0cVar.readBit();
        n0cVar.skipBits(3);
        int bits2 = n0cVar.readBits(16);
        int bits3 = n0cVar.readBits(16);
        if (bit) {
            int bits4 = n0cVar.readBits(16);
            int bits5 = n0cVar.readBits(16);
            int bits6 = n0cVar.readBits(16);
            bits = n0cVar.readBits(16);
            i4 = bits5;
            i3 = bits6;
            i2 = bits4;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = bits2;
            bits = bits3;
        }
        return new b(bits2, bits3, i2, i4, i3, bits);
    }

    private static c parseObjectData(n0c n0cVar) {
        byte[] bArr;
        int bits = n0cVar.readBits(16);
        n0cVar.skipBits(4);
        int bits2 = n0cVar.readBits(2);
        boolean bit = n0cVar.readBit();
        n0cVar.skipBits(1);
        byte[] bArr2 = x8h.f;
        if (bits2 != 1) {
            if (bits2 == 0) {
                int bits3 = n0cVar.readBits(16);
                int bits4 = n0cVar.readBits(16);
                if (bits3 > 0) {
                    bArr2 = new byte[bits3];
                    n0cVar.readBytes(bArr2, 0, bits3);
                }
                if (bits4 > 0) {
                    bArr = new byte[bits4];
                    n0cVar.readBytes(bArr, 0, bits4);
                }
            }
            return new c(bits, bit, bArr2, bArr);
        }
        n0cVar.skipBits(n0cVar.readBits(8) * 16);
        bArr = bArr2;
        return new c(bits, bit, bArr2, bArr);
    }

    private static d parsePageComposition(n0c n0cVar, int i2) {
        int bits = n0cVar.readBits(8);
        int bits2 = n0cVar.readBits(4);
        int bits3 = n0cVar.readBits(2);
        n0cVar.skipBits(2);
        int i3 = i2 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i3 > 0) {
            int bits4 = n0cVar.readBits(8);
            n0cVar.skipBits(8);
            i3 -= 6;
            sparseArray.put(bits4, new e(n0cVar.readBits(16), n0cVar.readBits(16)));
        }
        return new d(bits, bits2, bits3, sparseArray);
    }

    private static f parseRegionComposition(n0c n0cVar, int i2) {
        int i3;
        int bits;
        int bits2;
        int bits3 = n0cVar.readBits(8);
        n0cVar.skipBits(4);
        boolean bit = n0cVar.readBit();
        n0cVar.skipBits(3);
        int i4 = 16;
        int bits4 = n0cVar.readBits(16);
        int bits5 = n0cVar.readBits(16);
        int bits6 = n0cVar.readBits(3);
        int bits7 = n0cVar.readBits(3);
        int i5 = 2;
        n0cVar.skipBits(2);
        int bits8 = n0cVar.readBits(8);
        int bits9 = n0cVar.readBits(8);
        int bits10 = n0cVar.readBits(4);
        int bits11 = n0cVar.readBits(2);
        n0cVar.skipBits(2);
        int i6 = i2 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i6 > 0) {
            int bits12 = n0cVar.readBits(i4);
            int bits13 = n0cVar.readBits(i5);
            int bits14 = n0cVar.readBits(i5);
            int bits15 = n0cVar.readBits(12);
            int i7 = bits11;
            n0cVar.skipBits(4);
            int bits16 = n0cVar.readBits(12);
            int i8 = i6 - 6;
            if (bits13 != 1) {
                i3 = 2;
                if (bits13 != 2) {
                    bits2 = 0;
                    bits = 0;
                    i6 = i8;
                }
                sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
                i5 = i3;
                bits11 = i7;
                i4 = 16;
            } else {
                i3 = 2;
            }
            i6 -= 8;
            bits2 = n0cVar.readBits(8);
            bits = n0cVar.readBits(8);
            sparseArray.put(bits12, new g(bits13, bits14, bits15, bits16, bits2, bits));
            i5 = i3;
            bits11 = i7;
            i4 = 16;
        }
        return new f(bits3, bit, bits4, bits5, bits6, bits7, bits8, bits9, bits10, bits11, sparseArray);
    }

    private static void parseSubtitlingSegment(n0c n0cVar, h hVar) {
        f fVar;
        int bits = n0cVar.readBits(8);
        int bits2 = n0cVar.readBits(16);
        int bits3 = n0cVar.readBits(16);
        int bytePosition = n0cVar.getBytePosition() + bits3;
        if (bits3 * 8 > n0cVar.bitsLeft()) {
            q49.w(i, "Data field length exceeds limit");
            n0cVar.skipBits(n0cVar.bitsLeft());
            return;
        }
        switch (bits) {
            case 16:
                if (bits2 == hVar.a) {
                    d dVar = hVar.i;
                    d pageComposition = parsePageComposition(n0cVar, bits3);
                    if (pageComposition.c != 0) {
                        hVar.i = pageComposition;
                        hVar.c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                    } else if (dVar != null && dVar.b != pageComposition.b) {
                        hVar.i = pageComposition;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (bits2 == hVar.a && dVar2 != null) {
                    f regionComposition = parseRegionComposition(n0cVar, bits3);
                    if (dVar2.c == 0 && (fVar = hVar.c.get(regionComposition.a)) != null) {
                        regionComposition.mergeFrom(fVar);
                    }
                    hVar.c.put(regionComposition.a, regionComposition);
                }
                break;
            case 18:
                if (bits2 == hVar.a) {
                    a clutDefinition = parseClutDefinition(n0cVar, bits3);
                    hVar.d.put(clutDefinition.a, clutDefinition);
                } else if (bits2 == hVar.b) {
                    a clutDefinition2 = parseClutDefinition(n0cVar, bits3);
                    hVar.f.put(clutDefinition2.a, clutDefinition2);
                }
                break;
            case 19:
                if (bits2 == hVar.a) {
                    c objectData = parseObjectData(n0cVar);
                    hVar.e.put(objectData.a, objectData);
                } else if (bits2 == hVar.b) {
                    c objectData2 = parseObjectData(n0cVar);
                    hVar.g.put(objectData2.a, objectData2);
                }
                break;
            case 20:
                if (bits2 == hVar.a) {
                    hVar.h = parseDisplayDefinition(n0cVar);
                }
                break;
        }
        n0cVar.skipBytes(bytePosition - n0cVar.getBytePosition());
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        n0c n0cVar = new n0c(bArr, i3 + i2);
        n0cVar.setPosition(i2);
        qu2Var.accept(parse(n0cVar));
    }

    @Override // defpackage.xpf
    public void reset() {
        this.f.reset();
    }

    private m93 parse(n0c n0cVar) {
        int i2;
        while (n0cVar.bitsLeft() >= 48 && n0cVar.readBits(8) == 15) {
            parseSubtitlingSegment(n0cVar, this.f);
        }
        h hVar = this.f;
        d dVar = hVar.i;
        if (dVar == null) {
            return new m93(qk7.of(), ij1.b, ij1.b);
        }
        b bVar = hVar.h;
        if (bVar == null) {
            bVar = this.d;
        }
        Bitmap bitmap = this.g;
        if (bitmap == null || bVar.a + 1 != bitmap.getWidth() || bVar.b + 1 != this.g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.a + 1, bVar.b + 1, Bitmap.Config.ARGB_8888);
            this.g = bitmapCreateBitmap;
            this.c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray = dVar.d;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            this.c.save();
            e eVarValueAt = sparseArray.valueAt(i3);
            f fVar = this.f.c.get(sparseArray.keyAt(i3));
            int i4 = eVarValueAt.a + bVar.c;
            int i5 = eVarValueAt.b + bVar.e;
            this.c.clipRect(i4, i5, Math.min(fVar.c + i4, bVar.d), Math.min(fVar.d + i5, bVar.f));
            a aVar = this.f.d.get(fVar.g);
            if (aVar == null && (aVar = this.f.f.get(fVar.g)) == null) {
                aVar = this.e;
            }
            int i6 = 0;
            for (SparseArray<g> sparseArray2 = fVar.k; i6 < sparseArray2.size(); sparseArray2 = sparseArray2) {
                int iKeyAt = sparseArray2.keyAt(i6);
                g gVarValueAt = sparseArray2.valueAt(i6);
                c cVar = this.f.e.get(iKeyAt);
                c cVar2 = cVar == null ? this.f.g.get(iKeyAt) : cVar;
                if (cVar2 != null) {
                    paintPixelDataSubBlocks(cVar2, aVar, fVar.f, gVarValueAt.c + i4, i5 + gVarValueAt.d, cVar2.b ? null : this.a, this.c);
                }
                i6++;
            }
            if (fVar.b) {
                int i7 = fVar.f;
                if (i7 == 3) {
                    i2 = aVar.d[fVar.h];
                } else if (i7 == 2) {
                    i2 = aVar.c[fVar.i];
                } else {
                    i2 = aVar.b[fVar.j];
                }
                this.b.setColor(i2);
                this.c.drawRect(i4, i5, fVar.c + i4, fVar.d + i5, this.b);
            }
            arrayList.add(new d93.c().setBitmap(Bitmap.createBitmap(this.g, i4, i5, fVar.c, fVar.d)).setPosition(i4 / bVar.a).setPositionAnchor(0).setLine(i5 / bVar.b, 0).setLineAnchor(0).setSize(fVar.c / bVar.a).setBitmapHeight(fVar.d / bVar.b).build());
            this.c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.c.restore();
        }
        return new m93(arrayList, ij1.b, ij1.b);
    }
}
