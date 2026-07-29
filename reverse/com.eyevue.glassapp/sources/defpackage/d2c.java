package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPathGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n+ 2 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n1#1,362:1\n562#2:363\n*S KotlinDebug\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n*L\n148#1:363\n*E\n"})
public final class d2c {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c3c.a.values().length];
            try {
                iArr[c3c.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c3c.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c3c.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c3c.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c3c.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c3c.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c3c.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    @dza
    public static final w1c.c computeDirection(@dza w1c w1cVar) {
        float fCubicArea;
        j2c it = w1cVar.iterator();
        float[] fArr = new float[8];
        c3c.a aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
        boolean z = true;
        float fCubicArea2 = 0.0f;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (aVarNext$default != c3c.a.Done) {
            switch (a.a[aVarNext$default.ordinal()]) {
                case 1:
                    if (z) {
                        f3 = fArr[0];
                        f4 = fArr[1];
                        z = false;
                        aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    }
                    break;
                case 2:
                    float f5 = fArr[0];
                    float f6 = fArr[1];
                    f = fArr[2];
                    f2 = fArr[3];
                    fCubicArea = zy0.cubicArea(f5, f6, f5, f6, f, f2, f, f2);
                    fCubicArea2 += fCubicArea;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 3:
                    float f7 = fArr[0];
                    float f8 = fArr[1];
                    float f9 = fArr[2];
                    float f10 = fArr[3];
                    f = fArr[4];
                    f2 = fArr[5];
                    fCubicArea = zy0.cubicArea(f7, f8, f7 + ((f9 - f7) * 0.6666667f), f8 + ((f10 - f8) * 0.6666667f), f + ((f9 - f) * 0.6666667f), f2 + ((f10 - f2) * 0.6666667f), f, f2);
                    fCubicArea2 += fCubicArea;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 4:
                    break;
                case 5:
                    fCubicArea2 += zy0.cubicArea(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]);
                    f = fArr[6];
                    f2 = fArr[7];
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 6:
                    if (Math.abs(f - f3) >= 8.34465E-7f || Math.abs(f2 - f4) >= 8.34465E-7f) {
                        fCubicArea2 += zy0.cubicArea(f, f2, f, f2, f3, f4, f3, f4);
                        f = f3;
                        f2 = f4;
                    }
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 7:
                    break;
                default:
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
            }
            return fCubicArea2 >= 0.0f ? w1c.c.Clockwise : w1c.c.CounterClockwise;
        }
        if (fCubicArea2 >= 0.0f) {
        }
    }

    @dza
    public static final List<w1c> divide(@dza w1c w1cVar, @dza List<w1c> list) {
        w1c w1cVarPath = hu.Path();
        j2c it = w1cVar.iterator();
        float[] fArr = new float[8];
        c3c.a aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
        boolean z = true;
        boolean z2 = true;
        while (aVarNext$default != c3c.a.Done) {
            switch (a.a[aVarNext$default.ordinal()]) {
                case 1:
                    if (!z2 && !z) {
                        list.add(w1cVarPath);
                        w1cVarPath = hu.Path();
                    }
                    w1cVarPath.moveTo(fArr[0], fArr[1]);
                    z2 = false;
                    z = true;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 2:
                    w1cVarPath.lineTo(fArr[2], fArr[3]);
                    z = false;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 3:
                    w1cVarPath.quadraticTo(fArr[2], fArr[3], fArr[4], fArr[5]);
                    z = false;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 4:
                case 7:
                    break;
                case 5:
                    w1cVarPath.cubicTo(fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]);
                    z = false;
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                case 6:
                    w1cVarPath.close();
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
                default:
                    aVarNext$default = j2c.next$default(it, fArr, 0, 2, null);
                    break;
            }
        }
        if (!z2 && !z) {
            list.add(w1cVarPath);
        }
        return list;
    }

    public static /* synthetic */ List divide$default(w1c w1cVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        return divide(w1cVar, list);
    }

    private static final int floatCountForType(c3c.a aVar) {
        switch (a.a[aVar.ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 6;
            case 4:
            case 5:
                return 8;
            case 6:
            case 7:
                return 0;
            default:
                throw new ixa();
        }
    }

    @dza
    public static final w1c reverse(@dza w1c w1cVar, @dza w1c w1cVar2) {
        int i;
        boolean z;
        float[] fArr;
        j2c it = w1cVar.iterator();
        int iCalculateSize = it.calculateSize(false);
        ArrayList arrayList = new ArrayList(iCalculateSize);
        ArrayList arrayList2 = new ArrayList(iCalculateSize);
        float[] fArr2 = new float[8];
        for (c3c.a aVarNext$default = j2c.next$default(it, fArr2, 0, 2, null); aVarNext$default != c3c.a.Done; aVarNext$default = j2c.next$default(it, fArr2, 0, 2, null)) {
            arrayList.add(aVarNext$default);
            if (aVarNext$default != c3c.a.Close) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, floatCountForType(aVarNext$default));
                t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
                arrayList2.add(fArrCopyOf);
            }
        }
        int size = arrayList2.size();
        boolean z2 = false;
        boolean z3 = true;
        for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
            if (z3) {
                int i2 = size - 1;
                fArr = (float[]) arrayList2.get(i2);
                int lastIndex = a80.getLastIndex(fArr);
                w1cVar2.moveTo(fArr[lastIndex - 1], fArr[lastIndex]);
                i = i2;
                z = false;
            } else {
                i = size;
                z = z3;
                fArr = (float[]) arrayList2.get(size);
            }
            int i3 = a.a[((c3c.a) arrayList.get(size2)).ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    w1cVar2.lineTo(fArr[0], fArr[1]);
                } else if (i3 != 3) {
                    if (i3 == 5) {
                        w1cVar2.cubicTo(fArr[4], fArr[5], fArr[2], fArr[3], fArr[0], fArr[1]);
                    } else if (i3 == 6) {
                        z2 = true;
                    }
                    size = i;
                    z3 = z;
                } else {
                    w1cVar2.quadraticTo(fArr[2], fArr[3], fArr[0], fArr[1]);
                }
                i--;
                size = i;
                z3 = z;
            } else {
                if (z2) {
                    w1cVar2.close();
                    z2 = false;
                }
                z3 = true;
                size = i;
            }
        }
        if (z2) {
            w1cVar2.close();
        }
        return w1cVar2;
    }

    public static /* synthetic */ w1c reverse$default(w1c w1cVar, w1c w1cVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            w1cVar2 = hu.Path();
        }
        return reverse(w1cVar, w1cVar2);
    }
}
