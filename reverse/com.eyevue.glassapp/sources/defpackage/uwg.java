package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class uwg {

    public static final class a extends l2<qxg> implements RandomAccess {
        public final /* synthetic */ int[] a;

        public a(int[] iArr) {
            this.a = iArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof qxg) {
                return m4752containsWZ4Q5Ns(((qxg) obj).m4081unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
        public boolean m4752containsWZ4Q5Ns(int i) {
            return zxg.m6340containsWZ4Q5Ns(this.a, i);
        }

        @Override // defpackage.l2, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i) {
            return qxg.m4023boximpl(m4753getpVg5ArA(i));
        }

        /* JADX INFO: renamed from: get-pVg5ArA, reason: not valid java name */
        public int m4753getpVg5ArA(int i) {
            return zxg.m6344getpVg5ArA(this.a, i);
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return zxg.m6345getSizeimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof qxg) {
                return m4754indexOfWZ4Q5Ns(((qxg) obj).m4081unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-WZ4Q5Ns, reason: not valid java name */
        public int m4754indexOfWZ4Q5Ns(int i) {
            return a80.indexOf(this.a, i);
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return zxg.m6347isEmptyimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof qxg) {
                return m4755lastIndexOfWZ4Q5Ns(((qxg) obj).m4081unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-WZ4Q5Ns, reason: not valid java name */
        public int m4755lastIndexOfWZ4Q5Ns(int i) {
            return a80.lastIndexOf(this.a, i);
        }
    }

    public static final class b extends l2<iyg> implements RandomAccess {
        public final /* synthetic */ long[] a;

        public b(long[] jArr) {
            this.a = jArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof iyg) {
                return m4756containsVKZWuLQ(((iyg) obj).m2399unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
        public boolean m4756containsVKZWuLQ(long j) {
            return jyg.m2511containsVKZWuLQ(this.a, j);
        }

        @Override // defpackage.l2, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i) {
            return iyg.m2341boximpl(m4757getsVKNKU(i));
        }

        /* JADX INFO: renamed from: get-s-VKNKU, reason: not valid java name */
        public long m4757getsVKNKU(int i) {
            return jyg.m2515getsVKNKU(this.a, i);
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return jyg.m2516getSizeimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof iyg) {
                return m4758indexOfVKZWuLQ(((iyg) obj).m2399unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-VKZWuLQ, reason: not valid java name */
        public int m4758indexOfVKZWuLQ(long j) {
            return a80.indexOf(this.a, j);
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return jyg.m2518isEmptyimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof iyg) {
                return m4759lastIndexOfVKZWuLQ(((iyg) obj).m2399unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-VKZWuLQ, reason: not valid java name */
        public int m4759lastIndexOfVKZWuLQ(long j) {
            return a80.lastIndexOf(this.a, j);
        }
    }

    public static final class c extends l2<axg> implements RandomAccess {
        public final /* synthetic */ byte[] a;

        public c(byte[] bArr) {
            this.a = bArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof axg) {
                return m4760contains7apg3OU(((axg) obj).m852unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-7apg3OU, reason: not valid java name */
        public boolean m4760contains7apg3OU(byte b) {
            return bxg.m955contains7apg3OU(this.a, b);
        }

        @Override // defpackage.l2, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i) {
            return axg.m796boximpl(m4761getw2LRezQ(i));
        }

        /* JADX INFO: renamed from: get-w2LRezQ, reason: not valid java name */
        public byte m4761getw2LRezQ(int i) {
            return bxg.m959getw2LRezQ(this.a, i);
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return bxg.m960getSizeimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof axg) {
                return m4762indexOf7apg3OU(((axg) obj).m852unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-7apg3OU, reason: not valid java name */
        public int m4762indexOf7apg3OU(byte b) {
            return a80.indexOf(this.a, b);
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return bxg.m962isEmptyimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof axg) {
                return m4763lastIndexOf7apg3OU(((axg) obj).m852unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-7apg3OU, reason: not valid java name */
        public int m4763lastIndexOf7apg3OU(byte b) {
            return a80.lastIndexOf(this.a, b);
        }
    }

    public static final class d extends l2<czg> implements RandomAccess {
        public final /* synthetic */ short[] a;

        public d(short[] sArr) {
            this.a = sArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof czg) {
                return m4764containsxj2QHRw(((czg) obj).m1204unboximpl());
            }
            return false;
        }

        /* JADX INFO: renamed from: contains-xj2QHRw, reason: not valid java name */
        public boolean m4764containsxj2QHRw(short s) {
            return dzg.m1502containsxj2QHRw(this.a, s);
        }

        @Override // defpackage.l2, java.util.List
        public /* bridge */ /* synthetic */ Object get(int i) {
            return czg.m1148boximpl(m4765getMh2AYeg(i));
        }

        /* JADX INFO: renamed from: get-Mh2AYeg, reason: not valid java name */
        public short m4765getMh2AYeg(int i) {
            return dzg.m1506getMh2AYeg(this.a, i);
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return dzg.m1507getSizeimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof czg) {
                return m4766indexOfxj2QHRw(((czg) obj).m1204unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: indexOf-xj2QHRw, reason: not valid java name */
        public int m4766indexOfxj2QHRw(short s) {
            return a80.indexOf(this.a, s);
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return dzg.m1509isEmptyimpl(this.a);
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof czg) {
                return m4767lastIndexOfxj2QHRw(((czg) obj).m1204unboximpl());
            }
            return -1;
        }

        /* JADX INFO: renamed from: lastIndexOf-xj2QHRw, reason: not valid java name */
        public int m4767lastIndexOfxj2QHRw(short s) {
            return a80.lastIndexOf(this.a, s);
        }
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asList--ajY-9A, reason: not valid java name */
    public static final List<qxg> m4712asListajY9A(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$asList");
        return new a(iArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asList-GBYM_sE, reason: not valid java name */
    public static final List<axg> m4713asListGBYM_sE(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$asList");
        return new c(bArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asList-QwZRm1k, reason: not valid java name */
    public static final List<iyg> m4714asListQwZRm1k(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$asList");
        return new b(jArr);
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: asList-rL5Bavg, reason: not valid java name */
    public static final List<czg> m4715asListrL5Bavg(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$asList");
        return new d(sArr);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: binarySearch-2fe2U9s, reason: not valid java name */
    public static final int m4716binarySearch2fe2U9s(@dza int[] iArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "$this$binarySearch");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, zxg.m6345getSizeimpl(iArr));
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int iUintCompare = b4h.uintCompare(iArr[i5], i);
            if (iUintCompare < 0) {
                i2 = i5 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX INFO: renamed from: binarySearch-2fe2U9s$default, reason: not valid java name */
    public static /* synthetic */ int m4717binarySearch2fe2U9s$default(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = zxg.m6345getSizeimpl(iArr);
        }
        return m4716binarySearch2fe2U9s(iArr, i, i2, i3);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: binarySearch-EtDCXyQ, reason: not valid java name */
    public static final int m4718binarySearchEtDCXyQ(@dza short[] sArr, short s, int i, int i2) {
        t08.checkNotNullParameter(sArr, "$this$binarySearch");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, dzg.m1507getSizeimpl(sArr));
        int i3 = s & czg.d;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int iUintCompare = b4h.uintCompare(sArr[i5], i3);
            if (iUintCompare < 0) {
                i = i5 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: binarySearch-EtDCXyQ$default, reason: not valid java name */
    public static /* synthetic */ int m4719binarySearchEtDCXyQ$default(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dzg.m1507getSizeimpl(sArr);
        }
        return m4718binarySearchEtDCXyQ(sArr, s, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: binarySearch-K6DWlUc, reason: not valid java name */
    public static final int m4720binarySearchK6DWlUc(@dza long[] jArr, long j, int i, int i2) {
        t08.checkNotNullParameter(jArr, "$this$binarySearch");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, jyg.m2516getSizeimpl(jArr));
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iUlongCompare = b4h.ulongCompare(jArr[i4], j);
            if (iUlongCompare < 0) {
                i = i4 + 1;
            } else {
                if (iUlongCompare <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: binarySearch-K6DWlUc$default, reason: not valid java name */
    public static /* synthetic */ int m4721binarySearchK6DWlUc$default(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jyg.m2516getSizeimpl(jArr);
        }
        return m4720binarySearchK6DWlUc(jArr, j, i, i2);
    }

    @s65
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: binarySearch-WpHrYlw, reason: not valid java name */
    public static final int m4722binarySearchWpHrYlw(@dza byte[] bArr, byte b2, int i, int i2) {
        t08.checkNotNullParameter(bArr, "$this$binarySearch");
        l2.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, bxg.m960getSizeimpl(bArr));
        int i3 = b2 & 255;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int iUintCompare = b4h.uintCompare(bArr[i5], i3);
            if (iUintCompare < 0) {
                i = i5 + 1;
            } else {
                if (iUintCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: renamed from: binarySearch-WpHrYlw$default, reason: not valid java name */
    public static /* synthetic */ int m4723binarySearchWpHrYlw$default(byte[] bArr, byte b2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bxg.m960getSizeimpl(bArr);
        }
        return m4722binarySearchWpHrYlw(bArr, b2, i, i2);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAt-PpDY95g, reason: not valid java name */
    private static final byte m4724elementAtPpDY95g(byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "$this$elementAt");
        return bxg.m959getw2LRezQ(bArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAt-nggk6HY, reason: not valid java name */
    private static final short m4725elementAtnggk6HY(short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "$this$elementAt");
        return dzg.m1506getMh2AYeg(sArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAt-qFRl0hI, reason: not valid java name */
    private static final int m4726elementAtqFRl0hI(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "$this$elementAt");
        return zxg.m6344getpVg5ArA(iArr, i);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: elementAt-r7IrZao, reason: not valid java name */
    private static final long m4727elementAtr7IrZao(long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "$this$elementAt");
        return jyg.m2515getsVKNKU(jArr, i);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max--ajY-9A, reason: not valid java name */
    public static final /* synthetic */ qxg m4728maxajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$max");
        return zwg.m6009maxOrNullajY9A(iArr);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max-GBYM_sE, reason: not valid java name */
    public static final /* synthetic */ axg m4729maxGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$max");
        return zwg.m6010maxOrNullGBYM_sE(bArr);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max-QwZRm1k, reason: not valid java name */
    public static final /* synthetic */ iyg m4730maxQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$max");
        return zwg.m6011maxOrNullQwZRm1k(jArr);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max-rL5Bavg, reason: not valid java name */
    public static final /* synthetic */ czg m4731maxrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$max");
        return zwg.m6012maxOrNullrL5Bavg(sArr);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxBy-JOV_ifY, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> axg m4732maxByJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxBy-MShoTSo, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> iyg m4733maxByMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxBy-jgv0xPQ, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> qxg m4734maxByjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                    R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        iM6344getpVg5ArA = iM6344getpVg5ArA2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxBy-xTcfx_M, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> czg m4735maxByxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$maxBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxWith-XMRcp5o, reason: not valid java name */
    public static final /* synthetic */ axg m4736maxWithXMRcp5o(byte[] bArr, Comparator comparator) {
        t08.checkNotNullParameter(bArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6017maxWithOrNullXMRcp5o(bArr, comparator);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxWith-YmdZ_VM, reason: not valid java name */
    public static final /* synthetic */ qxg m4737maxWithYmdZ_VM(int[] iArr, Comparator comparator) {
        t08.checkNotNullParameter(iArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6018maxWithOrNullYmdZ_VM(iArr, comparator);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxWith-eOHTfZs, reason: not valid java name */
    public static final /* synthetic */ czg m4738maxWitheOHTfZs(short[] sArr, Comparator comparator) {
        t08.checkNotNullParameter(sArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6019maxWithOrNulleOHTfZs(sArr, comparator);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: maxWith-zrEWJaI, reason: not valid java name */
    public static final /* synthetic */ iyg m4739maxWithzrEWJaI(long[] jArr, Comparator comparator) {
        t08.checkNotNullParameter(jArr, "$this$maxWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6020maxWithOrNullzrEWJaI(jArr, comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min--ajY-9A, reason: not valid java name */
    public static final /* synthetic */ qxg m4740minajY9A(int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$min");
        return zwg.m6065minOrNullajY9A(iArr);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min-GBYM_sE, reason: not valid java name */
    public static final /* synthetic */ axg m4741minGBYM_sE(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$min");
        return zwg.m6066minOrNullGBYM_sE(bArr);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min-QwZRm1k, reason: not valid java name */
    public static final /* synthetic */ iyg m4742minQwZRm1k(long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$min");
        return zwg.m6067minOrNullQwZRm1k(jArr);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min-rL5Bavg, reason: not valid java name */
    public static final /* synthetic */ czg m4743minrL5Bavg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$min");
        return zwg.m6068minOrNullrL5Bavg(sArr);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minBy-JOV_ifY, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> axg m4744minByJOV_ifY(byte[] bArr, gm6<? super axg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bxg.m962isEmptyimpl(bArr)) {
            return null;
        }
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, 0);
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                    R rInvoke2 = gm6Var.invoke(axg.m796boximpl(bM959getw2LRezQ2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        bM959getw2LRezQ = bM959getw2LRezQ2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return axg.m796boximpl(bM959getw2LRezQ);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minBy-MShoTSo, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> iyg m4745minByMShoTSo(long[] jArr, gm6<? super iyg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jyg.m2518isEmptyimpl(jArr)) {
            return null;
        }
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, 0);
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                    R rInvoke2 = gm6Var.invoke(iyg.m2341boximpl(jM2515getsVKNKU2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        jM2515getsVKNKU = jM2515getsVKNKU2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return iyg.m2341boximpl(jM2515getsVKNKU);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minBy-jgv0xPQ, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> qxg m4746minByjgv0xPQ(int[] iArr, gm6<? super qxg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zxg.m6347isEmptyimpl(iArr)) {
            return null;
        }
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, 0);
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                    R rInvoke2 = gm6Var.invoke(qxg.m4023boximpl(iM6344getpVg5ArA2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        iM6344getpVg5ArA = iM6344getpVg5ArA2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return qxg.m4023boximpl(iM6344getpVg5ArA);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @s65
    @bq7
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minBy-xTcfx_M, reason: not valid java name */
    private static final /* synthetic */ <R extends Comparable<? super R>> czg m4747minByxTcfx_M(short[] sArr, gm6<? super czg, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$minBy");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dzg.m1509isEmptyimpl(sArr)) {
            return null;
        }
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, 0);
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                    R rInvoke2 = gm6Var.invoke(czg.m1148boximpl(sM1506getMh2AYeg2));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        sM1506getMh2AYeg = sM1506getMh2AYeg2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return czg.m1148boximpl(sM1506getMh2AYeg);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minWith-XMRcp5o, reason: not valid java name */
    public static final /* synthetic */ axg m4748minWithXMRcp5o(byte[] bArr, Comparator comparator) {
        t08.checkNotNullParameter(bArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6073minWithOrNullXMRcp5o(bArr, comparator);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minWith-YmdZ_VM, reason: not valid java name */
    public static final /* synthetic */ qxg m4749minWithYmdZ_VM(int[] iArr, Comparator comparator) {
        t08.checkNotNullParameter(iArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6074minWithOrNullYmdZ_VM(iArr, comparator);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minWith-eOHTfZs, reason: not valid java name */
    public static final /* synthetic */ czg m4750minWitheOHTfZs(short[] sArr, Comparator comparator) {
        t08.checkNotNullParameter(sArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6075minWithOrNulleOHTfZs(sArr, comparator);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @s65
    @nxe(version = "1.3")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: minWith-zrEWJaI, reason: not valid java name */
    public static final /* synthetic */ iyg m4751minWithzrEWJaI(long[] jArr, Comparator comparator) {
        t08.checkNotNullParameter(jArr, "$this$minWith");
        t08.checkNotNullParameter(comparator, "comparator");
        return zwg.m6076minWithOrNullzrEWJaI(jArr, comparator);
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(int[] iArr, gm6<? super qxg, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(int[] iArr, gm6<? super qxg, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(iArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i = 0; i < iM6345getSizeimpl; i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(qxg.m4023boximpl(zxg.m6344getpVg5ArA(iArr, i))));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(long[] jArr, gm6<? super iyg, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(long[] jArr, gm6<? super iyg, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(jArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(iyg.m2341boximpl(jyg.m2515getsVKNKU(jArr, i))));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(byte[] bArr, gm6<? super axg, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(byte[] bArr, gm6<? super axg, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(bArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(axg.m796boximpl(bxg.m959getw2LRezQ(bArr, i))));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(short[] sArr, gm6<? super czg, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @s65
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(short[] sArr, gm6<? super czg, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(sArr, "$this$sumOf");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(czg.m1148boximpl(dzg.m1506getMh2AYeg(sArr, i))));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }
}
