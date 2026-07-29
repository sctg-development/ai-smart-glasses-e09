package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotIdSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n317#1,28:385\n317#1,28:413\n317#1,28:441\n317#1,28:469\n317#1,28:497\n325#1,20:525\n13600#2,2:383\n1549#3:545\n1620#3,3:546\n*S KotlinDebug\n*F\n+ 1 SnapshotIdSet.kt\nandroidx/compose/runtime/snapshots/SnapshotIdSet\n*L\n236#1:385,28\n257#1:413,28\n261#1:441,28\n283#1:469,28\n286#1:497,28\n318#1:525,20\n107#1:383,2\n354#1:545\n354#1:546,3\n*E\n"})
@bk7
public final class t6f implements Iterable<Integer>, cc8 {
    public static final int f = 0;
    public final long a;
    public final long b;
    public final int c;

    @k1b
    public final int[] d;

    @dza
    public static final a e = new a(null);

    @dza
    public static final t6f m = new t6f(0, 0, 0, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final t6f getEMPTY() {
            return t6f.m;
        }

        private a() {
        }
    }

    @si3(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {295, 300, 307}, m = "invokeSuspend", n = {"$this$sequence", "belowBound", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
    public static final class b extends jpd implements wm6<age<? super Integer>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public int d;
        public /* synthetic */ Object e;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = t6f.this.new b(uy2Var);
            bVar.e = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza age<? super Integer> ageVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0072 -> B:19:0x0075). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0092 -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ab -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ca -> B:43:0x00ea). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e8 -> B:42:0x00e9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: t6f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private t6f(long j, long j2, int i, int[] iArr) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = iArr;
    }

    @dza
    public final t6f and(@dza t6f t6fVar) {
        t6f t6fVar2 = m;
        if (t08.areEqual(t6fVar, t6fVar2) || t08.areEqual(this, t6fVar2)) {
            return t6fVar2;
        }
        int i = t6fVar.c;
        int i2 = this.c;
        if (i == i2) {
            int[] iArr = t6fVar.d;
            int[] iArr2 = this.d;
            if (iArr == iArr2) {
                long j = this.a;
                long j2 = t6fVar.a;
                long j3 = j & j2;
                long j4 = this.b;
                t6f t6fVar3 = t6fVar2;
                long j5 = t6fVar.b;
                long j6 = j4 & j5;
                if (j3 != 0 || j6 != 0 || iArr2 != null) {
                    t6fVar3 = new t6f(j & j2, j5 & j4, i2, iArr2);
                }
                return t6fVar3;
            }
        }
        t6f t6fVar4 = t6fVar2;
        int i3 = 0;
        if (this.d != null) {
            int[] iArr3 = t6fVar.d;
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    if (get(i4)) {
                        t6fVar4 = t6fVar4.set(i4);
                    }
                }
            }
            t6f t6fVar5 = t6fVar4;
            long j7 = 0;
            if (t6fVar.b != 0) {
                int i5 = 0;
                while (i5 < 64) {
                    if ((t6fVar.b & (1 << i5)) != j7) {
                        int i6 = t6fVar.c + i5;
                        if (get(i6)) {
                            t6fVar5 = t6fVar5.set(i6);
                        }
                    }
                    i5++;
                    j7 = 0;
                }
            }
            if (t6fVar.a == 0) {
                return t6fVar5;
            }
            while (i3 < 64) {
                if ((t6fVar.a & (1 << i3)) != 0) {
                    int i7 = i3 + 64 + t6fVar.c;
                    if (get(i7)) {
                        t6fVar5 = t6fVar5.set(i7);
                    }
                }
                i3++;
            }
            return t6fVar5;
        }
        int[] iArr4 = this.d;
        if (iArr4 != null) {
            for (int i8 : iArr4) {
                if (t6fVar.get(i8)) {
                    t6fVar4 = t6fVar4.set(i8);
                }
            }
        }
        t6f t6fVar6 = t6fVar4;
        long j8 = 0;
        if (this.b != 0) {
            int i9 = 0;
            while (i9 < 64) {
                if ((this.b & (1 << i9)) != j8) {
                    int i10 = this.c + i9;
                    if (t6fVar.get(i10)) {
                        t6fVar6 = t6fVar6.set(i10);
                    }
                }
                i9++;
                j8 = 0;
            }
        }
        long j9 = 0;
        if (this.a == 0) {
            return t6fVar6;
        }
        while (i3 < 64) {
            if ((this.a & (1 << i3)) != j9) {
                int i11 = i3 + 64 + this.c;
                if (t6fVar.get(i11)) {
                    t6fVar6 = t6fVar6.set(i11);
                }
            }
            i3++;
            j9 = 0;
        }
        return t6fVar6;
    }

    @dza
    public final t6f andNot(@dza t6f t6fVar) {
        t6f t6fVarClear;
        t6f t6fVar2 = m;
        if (t6fVar == t6fVar2) {
            return this;
        }
        if (this == t6fVar2) {
            return t6fVar2;
        }
        int i = t6fVar.c;
        int i2 = this.c;
        if (i == i2) {
            int[] iArr = t6fVar.d;
            int[] iArr2 = this.d;
            if (iArr == iArr2) {
                return new t6f(this.a & (~t6fVar.a), this.b & (~t6fVar.b), i2, iArr2);
            }
        }
        int[] iArr3 = t6fVar.d;
        if (iArr3 != null) {
            t6fVarClear = this;
            for (int i3 : iArr3) {
                t6fVarClear = t6fVarClear.clear(i3);
            }
        } else {
            t6fVarClear = this;
        }
        if (t6fVar.b != 0) {
            for (int i4 = 0; i4 < 64; i4++) {
                if ((t6fVar.b & (1 << i4)) != 0) {
                    t6fVarClear = t6fVarClear.clear(t6fVar.c + i4);
                }
            }
        }
        if (t6fVar.a != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if ((t6fVar.a & (1 << i5)) != 0) {
                    t6fVarClear = t6fVarClear.clear(i5 + 64 + t6fVar.c);
                }
            }
        }
        return t6fVarClear;
    }

    @dza
    public final t6f clear(int i) {
        int[] iArr;
        int iBinarySearch;
        int i2 = this.c;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 64) {
            long j = 1 << i3;
            long j2 = this.b;
            if ((j2 & j) != 0) {
                return new t6f(this.a, j2 & (~j), i2, this.d);
            }
        } else if (i3 >= 64 && i3 < 128) {
            long j3 = 1 << (i3 - 64);
            long j4 = this.a;
            if ((j4 & j3) != 0) {
                return new t6f(j4 & (~j3), this.b, i2, this.d);
            }
        } else if (i3 < 0 && (iArr = this.d) != null && (iBinarySearch = u6f.binarySearch(iArr, i)) >= 0) {
            int length = iArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                return new t6f(this.a, this.b, this.c, null);
            }
            int[] iArr2 = new int[i4];
            if (iBinarySearch > 0) {
                q70.copyInto(iArr, iArr2, 0, 0, iBinarySearch);
            }
            if (iBinarySearch < i4) {
                q70.copyInto(iArr, iArr2, iBinarySearch, iBinarySearch + 1, length);
            }
            return new t6f(this.a, this.b, this.c, iArr2);
        }
        return this;
    }

    @dza
    public final t6f fastFold(@dza t6f t6fVar, @dza wm6<? super t6f, ? super Integer, t6f> wm6Var) {
        int[] iArr = this.d;
        if (iArr != null) {
            for (int i : iArr) {
                t6fVar = wm6Var.invoke(t6fVar, Integer.valueOf(i));
            }
        }
        if (this.b != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if ((this.b & (1 << i2)) != 0) {
                    t6fVar = wm6Var.invoke(t6fVar, Integer.valueOf(this.c + i2));
                }
            }
        }
        if (this.a != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if ((this.a & (1 << i3)) != 0) {
                    t6fVar = wm6Var.invoke(t6fVar, Integer.valueOf(i3 + 64 + this.c));
                }
            }
        }
        return t6fVar;
    }

    public final void fastForEach(@dza gm6<? super Integer, u1h> gm6Var) {
        int[] iArr = this.d;
        if (iArr != null) {
            for (int i : iArr) {
                gm6Var.invoke(Integer.valueOf(i));
            }
        }
        if (this.b != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if ((this.b & (1 << i2)) != 0) {
                    gm6Var.invoke(Integer.valueOf(this.c + i2));
                }
            }
        }
        if (this.a != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if ((this.a & (1 << i3)) != 0) {
                    gm6Var.invoke(Integer.valueOf(i3 + 64 + this.c));
                }
            }
        }
    }

    public final boolean get(int i) {
        int[] iArr;
        int i2 = i - this.c;
        if (i2 >= 0 && i2 < 64) {
            return ((1 << i2) & this.b) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return ((1 << (i2 - 64)) & this.a) != 0;
        }
        if (i2 <= 0 && (iArr = this.d) != null) {
            return u6f.binarySearch(iArr, i) >= 0;
        }
        return false;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<Integer> iterator() {
        return dge.sequence(new b(null)).iterator();
    }

    public final int lowest(int i) {
        int[] iArr = this.d;
        if (iArr != null) {
            return iArr[0];
        }
        long j = this.b;
        if (j != 0) {
            return this.c + Long.numberOfTrailingZeros(j);
        }
        long j2 = this.a;
        return j2 != 0 ? this.c + 64 + Long.numberOfTrailingZeros(j2) : i;
    }

    @dza
    public final t6f or(@dza t6f t6fVar) {
        t6f t6fVar2;
        t6f t6fVar3 = m;
        if (t6fVar == t6fVar3) {
            return this;
        }
        if (this == t6fVar3) {
            return t6fVar;
        }
        int i = t6fVar.c;
        int i2 = this.c;
        if (i == i2) {
            int[] iArr = t6fVar.d;
            int[] iArr2 = this.d;
            if (iArr == iArr2) {
                return new t6f(this.a | t6fVar.a, this.b | t6fVar.b, i2, iArr2);
            }
        }
        int i3 = 0;
        if (this.d == null) {
            int[] iArr3 = this.d;
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    t6fVar = t6fVar.set(i4);
                }
            }
            if (this.b != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if ((this.b & (1 << i5)) != 0) {
                        t6fVar = t6fVar.set(this.c + i5);
                    }
                }
            }
            if (this.a != 0) {
                while (i3 < 64) {
                    if ((this.a & (1 << i3)) != 0) {
                        t6fVar = t6fVar.set(i3 + 64 + this.c);
                    }
                    i3++;
                }
            }
            return t6fVar;
        }
        int[] iArr4 = t6fVar.d;
        if (iArr4 != null) {
            t6fVar2 = this;
            for (int i6 : iArr4) {
                t6fVar2 = t6fVar2.set(i6);
            }
        } else {
            t6fVar2 = this;
        }
        if (t6fVar.b != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if ((t6fVar.b & (1 << i7)) != 0) {
                    t6fVar2 = t6fVar2.set(t6fVar.c + i7);
                }
            }
        }
        if (t6fVar.a != 0) {
            while (i3 < 64) {
                if ((t6fVar.a & (1 << i3)) != 0) {
                    t6fVar2 = t6fVar2.set(i3 + 64 + t6fVar.c);
                }
                i3++;
            }
        }
        return t6fVar2;
    }

    @dza
    public final t6f set(int i) {
        int i2;
        int[] intArray;
        int i3 = this.c;
        int i4 = i - i3;
        long j = 0;
        if (i4 >= 0 && i4 < 64) {
            long j2 = 1 << i4;
            long j3 = this.b;
            if ((j3 & j2) == 0) {
                return new t6f(this.a, j3 | j2, i3, this.d);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j4 = 1 << (i4 - 64);
            long j5 = this.a;
            if ((j5 & j4) == 0) {
                return new t6f(j5 | j4, this.b, i3, this.d);
            }
        } else if (i4 < 128) {
            int[] iArr = this.d;
            if (iArr == null) {
                return new t6f(this.a, this.b, i3, new int[]{i});
            }
            int iBinarySearch = u6f.binarySearch(iArr, i);
            if (iBinarySearch < 0) {
                int i5 = -(iBinarySearch + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                q70.copyInto(iArr, iArr2, 0, 0, i5);
                q70.copyInto(iArr, iArr2, i5 + 1, i5, length);
                iArr2[i5] = i;
                return new t6f(this.a, this.b, this.c, iArr2);
            }
        } else if (!get(i)) {
            long j6 = this.a;
            long j7 = this.b;
            int i6 = this.c;
            int i7 = ((i + 1) / 64) * 64;
            ArrayList arrayList = null;
            long j8 = j7;
            long j9 = j6;
            while (true) {
                if (i6 >= i7) {
                    i2 = i6;
                    break;
                }
                if (j8 != j) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        int[] iArr3 = this.d;
                        if (iArr3 != null) {
                            for (int i8 : iArr3) {
                                arrayList.add(Integer.valueOf(i8));
                            }
                        }
                    }
                    for (int i9 = 0; i9 < 64; i9++) {
                        if (((1 << i9) & j8) != 0) {
                            arrayList.add(Integer.valueOf(i9 + i6));
                        }
                    }
                    j = 0;
                }
                if (j9 == j) {
                    i2 = i7;
                    j8 = j;
                    break;
                }
                i6 += 64;
                j8 = j9;
                j9 = j;
            }
            if (arrayList == null || (intArray = d92.toIntArray(arrayList)) == null) {
                intArray = this.d;
            }
            return new t6f(j9, j8, i2, intArray).set(i);
        }
        return this;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        sb.append(xw8.fastJoinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(g2.l);
        return sb.toString();
    }
}
