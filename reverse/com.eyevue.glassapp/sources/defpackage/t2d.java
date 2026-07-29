package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class t2d implements o2d {
    public static final int g = 5;
    public static final int h = 33;
    public static final int i = 35937;
    public int[] a;
    public int[] b;
    public int[] c;
    public int[] d;
    public double[] e;
    public b[] f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.GREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.BLUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class c {
        public int a;

        public c(int i, int i2) {
            this.a = i2;
        }
    }

    public enum d {
        RED,
        GREEN,
        BLUE
    }

    public static final class e {
        public int a;
        public double b;

        public e(int i, double d) {
            this.a = i;
            this.b = d;
        }
    }

    public static int a(b bVar, d dVar, int[] iArr) {
        int i2;
        int i3;
        int i4 = a.a[dVar.ordinal()];
        if (i4 == 1) {
            i2 = (-iArr[g(bVar.a, bVar.d, bVar.f)]) + iArr[g(bVar.a, bVar.d, bVar.e)] + iArr[g(bVar.a, bVar.c, bVar.f)];
            i3 = iArr[g(bVar.a, bVar.c, bVar.e)];
        } else if (i4 == 2) {
            i2 = (-iArr[g(bVar.b, bVar.c, bVar.f)]) + iArr[g(bVar.b, bVar.c, bVar.e)] + iArr[g(bVar.a, bVar.c, bVar.f)];
            i3 = iArr[g(bVar.a, bVar.c, bVar.e)];
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException("unexpected direction " + dVar);
            }
            i2 = (-iArr[g(bVar.b, bVar.d, bVar.e)]) + iArr[g(bVar.b, bVar.c, bVar.e)] + iArr[g(bVar.a, bVar.d, bVar.e)];
            i3 = iArr[g(bVar.a, bVar.c, bVar.e)];
        }
        return i2 - i3;
    }

    public static int g(int i2, int i3, int i4) {
        return (i2 << 10) + (i2 << 6) + i2 + (i3 << 5) + i3 + i4;
    }

    public static int i(b bVar, d dVar, int i2, int[] iArr) {
        int i3;
        int i4;
        int i5 = a.a[dVar.ordinal()];
        if (i5 == 1) {
            i3 = (iArr[g(i2, bVar.d, bVar.f)] - iArr[g(i2, bVar.d, bVar.e)]) - iArr[g(i2, bVar.c, bVar.f)];
            i4 = iArr[g(i2, bVar.c, bVar.e)];
        } else if (i5 == 2) {
            i3 = (iArr[g(bVar.b, i2, bVar.f)] - iArr[g(bVar.b, i2, bVar.e)]) - iArr[g(bVar.a, i2, bVar.f)];
            i4 = iArr[g(bVar.a, i2, bVar.e)];
        } else {
            if (i5 != 3) {
                throw new IllegalArgumentException("unexpected direction " + dVar);
            }
            i3 = (iArr[g(bVar.b, bVar.d, i2)] - iArr[g(bVar.b, bVar.c, i2)]) - iArr[g(bVar.a, bVar.d, i2)];
            i4 = iArr[g(bVar.a, bVar.c, i2)];
        }
        return i3 + i4;
    }

    public static int k(b bVar, int[] iArr) {
        return ((((((iArr[g(bVar.b, bVar.d, bVar.f)] - iArr[g(bVar.b, bVar.d, bVar.e)]) - iArr[g(bVar.b, bVar.c, bVar.f)]) + iArr[g(bVar.b, bVar.c, bVar.e)]) - iArr[g(bVar.a, bVar.d, bVar.f)]) + iArr[g(bVar.a, bVar.d, bVar.e)]) + iArr[g(bVar.a, bVar.c, bVar.f)]) - iArr[g(bVar.a, bVar.c, bVar.e)];
    }

    public void b(Map<Integer, Integer> map) {
        this.a = new int[i];
        this.b = new int[i];
        this.c = new int[i];
        this.d = new int[i];
        this.e = new double[i];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int iRedFromArgb = cb2.redFromArgb(iIntValue);
            int iGreenFromArgb = cb2.greenFromArgb(iIntValue);
            int iBlueFromArgb = cb2.blueFromArgb(iIntValue);
            int iG = g((iRedFromArgb >> 3) + 1, (iGreenFromArgb >> 3) + 1, (iBlueFromArgb >> 3) + 1);
            int[] iArr = this.a;
            iArr[iG] = iArr[iG] + iIntValue2;
            int[] iArr2 = this.b;
            iArr2[iG] = iArr2[iG] + (iRedFromArgb * iIntValue2);
            int[] iArr3 = this.c;
            iArr3[iG] = iArr3[iG] + (iGreenFromArgb * iIntValue2);
            int[] iArr4 = this.d;
            iArr4[iG] = iArr4[iG] + (iBlueFromArgb * iIntValue2);
            double[] dArr = this.e;
            dArr[iG] = dArr[iG] + ((double) (iIntValue2 * ((iRedFromArgb * iRedFromArgb) + (iGreenFromArgb * iGreenFromArgb) + (iBlueFromArgb * iBlueFromArgb))));
        }
    }

    public c c(int i2) {
        int i3;
        this.f = new b[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            this.f[i4] = new b(null);
        }
        double[] dArr = new double[i2];
        b bVar = this.f[0];
        bVar.b = 32;
        bVar.d = 32;
        bVar.f = 32;
        int i5 = 0;
        int i6 = 1;
        while (i6 < i2) {
            b[] bVarArr = this.f;
            if (f(bVarArr[i5], bVarArr[i6]).booleanValue()) {
                b bVar2 = this.f[i5];
                dArr[i5] = bVar2.g > 1 ? j(bVar2) : 0.0d;
                b bVar3 = this.f[i6];
                dArr[i6] = bVar3.g > 1 ? j(bVar3) : 0.0d;
            } else {
                dArr[i5] = 0.0d;
                i6--;
            }
            double d2 = dArr[0];
            int i7 = 0;
            for (int i8 = 1; i8 <= i6; i8++) {
                double d3 = dArr[i8];
                if (d3 > d2) {
                    i7 = i8;
                    d2 = d3;
                }
            }
            if (d2 <= 0.0d) {
                i3 = i6 + 1;
                return new c(i2, i3);
            }
            i6++;
            i5 = i7;
        }
        i3 = i2;
        return new c(i2, i3);
    }

    public void d() {
        int i2 = 1;
        while (true) {
            int i3 = 33;
            if (i2 >= 33) {
                return;
            }
            int[] iArr = new int[33];
            int[] iArr2 = new int[33];
            int[] iArr3 = new int[33];
            int[] iArr4 = new int[33];
            double[] dArr = new double[33];
            int i4 = 1;
            while (i4 < i3) {
                int i5 = 0;
                int i6 = 0;
                double d2 = 0.0d;
                int i7 = 1;
                int i8 = 0;
                int i9 = 0;
                while (i7 < i3) {
                    int iG = g(i2, i4, i7);
                    int i10 = i5 + this.a[iG];
                    i8 += this.b[iG];
                    i9 += this.c[iG];
                    i6 += this.d[iG];
                    d2 += this.e[iG];
                    iArr[i7] = iArr[i7] + i10;
                    iArr2[i7] = iArr2[i7] + i8;
                    iArr3[i7] = iArr3[i7] + i9;
                    iArr4[i7] = iArr4[i7] + i6;
                    dArr[i7] = dArr[i7] + d2;
                    int iG2 = g(i2 - 1, i4, i7);
                    int[] iArr5 = this.a;
                    iArr5[iG] = iArr5[iG2] + iArr[i7];
                    int[] iArr6 = this.b;
                    iArr6[iG] = iArr6[iG2] + iArr2[i7];
                    int[] iArr7 = this.c;
                    iArr7[iG] = iArr7[iG2] + iArr3[i7];
                    int[] iArr8 = this.d;
                    iArr8[iG] = iArr8[iG2] + iArr4[i7];
                    double[] dArr2 = this.e;
                    dArr2[iG] = dArr2[iG2] + dArr[i7];
                    i7++;
                    i5 = i10;
                    i3 = 33;
                }
                i4++;
                i3 = 33;
            }
            i2++;
        }
    }

    public List<Integer> e(int i2) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            b bVar = this.f[i3];
            int iK = k(bVar, this.a);
            if (iK > 0) {
                int iK2 = k(bVar, this.b) / iK;
                int iK3 = k(bVar, this.c) / iK;
                arrayList.add(Integer.valueOf(((k(bVar, this.d) / iK) & 255) | ((iK2 & 255) << 16) | (-16777216) | ((iK3 & 255) << 8)));
            }
        }
        return arrayList;
    }

    public Boolean f(b bVar, b bVar2) {
        int iK = k(bVar, this.b);
        int iK2 = k(bVar, this.c);
        int iK3 = k(bVar, this.d);
        int iK4 = k(bVar, this.a);
        d dVar = d.RED;
        e eVarH = h(bVar, dVar, bVar.a + 1, bVar.b, iK, iK2, iK3, iK4);
        d dVar2 = d.GREEN;
        e eVarH2 = h(bVar, dVar2, bVar.c + 1, bVar.d, iK, iK2, iK3, iK4);
        d dVar3 = d.BLUE;
        e eVarH3 = h(bVar, dVar3, bVar.e + 1, bVar.f, iK, iK2, iK3, iK4);
        double d2 = eVarH.b;
        double d3 = eVarH2.b;
        double d4 = eVarH3.b;
        if (d2 < d3 || d2 < d4) {
            dVar = (d3 < d2 || d3 < d4) ? dVar3 : dVar2;
        } else if (eVarH.a < 0) {
            return Boolean.FALSE;
        }
        bVar2.b = bVar.b;
        bVar2.d = bVar.d;
        bVar2.f = bVar.f;
        int i2 = a.a[dVar.ordinal()];
        if (i2 == 1) {
            int i3 = eVarH.a;
            bVar.b = i3;
            bVar2.a = i3;
            bVar2.c = bVar.c;
            bVar2.e = bVar.e;
        } else if (i2 == 2) {
            int i4 = eVarH2.a;
            bVar.d = i4;
            bVar2.a = bVar.a;
            bVar2.c = i4;
            bVar2.e = bVar.e;
        } else if (i2 == 3) {
            int i5 = eVarH3.a;
            bVar.f = i5;
            bVar2.a = bVar.a;
            bVar2.c = bVar.c;
            bVar2.e = i5;
        }
        bVar.g = (bVar.b - bVar.a) * (bVar.d - bVar.c) * (bVar.f - bVar.e);
        bVar2.g = (bVar2.b - bVar2.a) * (bVar2.d - bVar2.c) * (bVar2.f - bVar2.e);
        return Boolean.TRUE;
    }

    public e h(b bVar, d dVar, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        t2d t2dVar = this;
        b bVar2 = bVar;
        d dVar2 = dVar;
        int iA = a(bVar2, dVar2, t2dVar.b);
        int iA2 = a(bVar2, dVar2, t2dVar.c);
        int iA3 = a(bVar2, dVar2, t2dVar.d);
        int iA4 = a(bVar2, dVar2, t2dVar.a);
        int i9 = -1;
        double d2 = 0.0d;
        int i10 = i2;
        while (i10 < i3) {
            int i11 = i(bVar2, dVar2, i10, t2dVar.b) + iA;
            int i12 = i(bVar2, dVar2, i10, t2dVar.c) + iA2;
            int i13 = i(bVar2, dVar2, i10, t2dVar.d) + iA3;
            int i14 = i(bVar2, dVar2, i10, t2dVar.a) + iA4;
            if (i14 == 0) {
                i8 = iA;
            } else {
                i8 = iA;
                double d3 = ((double) (((i11 * i11) + (i12 * i12)) + (i13 * i13))) / ((double) i14);
                int i15 = i4 - i11;
                int i16 = i5 - i12;
                int i17 = i6 - i13;
                int i18 = i7 - i14;
                if (i18 != 0) {
                    double d4 = d3 + (((double) (((i15 * i15) + (i16 * i16)) + (i17 * i17))) / ((double) i18));
                    if (d4 > d2) {
                        d2 = d4;
                        i9 = i10;
                    }
                }
            }
            i10++;
            t2dVar = this;
            bVar2 = bVar;
            dVar2 = dVar;
            iA = i8;
        }
        return new e(i9, d2);
    }

    public double j(b bVar) {
        int iK = k(bVar, this.b);
        int iK2 = k(bVar, this.c);
        int iK3 = k(bVar, this.d);
        return (((((((this.e[g(bVar.b, bVar.d, bVar.f)] - this.e[g(bVar.b, bVar.d, bVar.e)]) - this.e[g(bVar.b, bVar.c, bVar.f)]) + this.e[g(bVar.b, bVar.c, bVar.e)]) - this.e[g(bVar.a, bVar.d, bVar.f)]) + this.e[g(bVar.a, bVar.d, bVar.e)]) + this.e[g(bVar.a, bVar.c, bVar.f)]) - this.e[g(bVar.a, bVar.c, bVar.e)]) - (((double) (((iK * iK) + (iK2 * iK2)) + (iK3 * iK3))) / ((double) k(bVar, this.a)));
    }

    @Override // defpackage.o2d
    public r2d quantize(int[] iArr, int i2) {
        b(new q2d().quantize(iArr, i2).a);
        d();
        List<Integer> listE = e(c(i2).a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Integer num : listE) {
            num.intValue();
            linkedHashMap.put(num, 0);
        }
        return new r2d(linkedHashMap);
    }

    public static final class b {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        private b() {
            this.a = 0;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }
}
