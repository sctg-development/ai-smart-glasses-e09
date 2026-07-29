package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridLaneInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n*L\n1#1,208:1\n1#2:209\n388#3,7:210\n388#3,7:217\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n*L\n167#1:210,7\n187#1:217,7\n*E\n"})
public final class op8 {

    @dza
    public static final a d = new a(null);
    public static final int e = 8;
    public static final int f = 131072;
    public static final int g = -1;
    public static final int h = -2;
    public int a;

    @dza
    public int[] b = new int[16];

    @dza
    public final a60<b> c = new a60<>();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b {
        public final int a;

        @dza
        public int[] b;

        public b(int i, @dza int[] iArr) {
            this.a = i;
            this.b = iArr;
        }

        @dza
        public final int[] getGaps() {
            return this.b;
        }

        public final int getIndex() {
            return this.a;
        }

        public final void setGaps(@dza int[] iArr) {
            this.b = iArr;
        }
    }

    @p9f({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1\n+ 2 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n*L\n1#1,471:1\n187#2:472\n*E\n"})
    public static final class c extends ah8 implements gm6<b, Integer> {
        public final /* synthetic */ Comparable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Comparable comparable) {
            super(1);
            this.a = comparable;
        }

        @Override // defpackage.gm6
        @dza
        public final Integer invoke(b bVar) {
            return Integer.valueOf(wd2.compareValues(Integer.valueOf(bVar.getIndex()), this.a));
        }
    }

    @p9f({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1\n+ 2 LazyStaggeredGridLaneInfo.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo\n*L\n1#1,471:1\n167#2:472\n*E\n"})
    public static final class d extends ah8 implements gm6<b, Integer> {
        public final /* synthetic */ Comparable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Comparable comparable) {
            super(1);
            this.a = comparable;
        }

        @Override // defpackage.gm6
        @dza
        public final Integer invoke(b bVar) {
            return Integer.valueOf(wd2.compareValues(Integer.valueOf(bVar.getIndex()), this.a));
        }
    }

    public static /* synthetic */ void a(op8 op8Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        op8Var.ensureCapacity(i, i2);
    }

    private final void ensureCapacity(int i, int i2) {
        if (i > 131072) {
            throw new IllegalArgumentException(("Requested item capacity " + i + " is larger than max supported: 131072!").toString());
        }
        int[] iArr = this.b;
        if (iArr.length < i) {
            int length = iArr.length;
            while (length < i) {
                length *= 2;
            }
            this.b = q70.copyInto$default(this.b, new int[length], i2, 0, 0, 12, (Object) null);
        }
    }

    public final boolean assignedToLane(int i, int i2) {
        int lane = getLane(i);
        return lane == i2 || lane == -1 || lane == -2;
    }

    public final void ensureValidIndex(int i) {
        int i2 = this.a;
        int i3 = i - i2;
        if (i3 < 0 || i3 >= 131072) {
            int iMax = Math.max(i - (this.b.length / 2), 0);
            this.a = iMax;
            int i4 = iMax - i2;
            if (i4 >= 0) {
                int[] iArr = this.b;
                if (i4 < iArr.length) {
                    q70.copyInto(iArr, iArr, 0, i4, iArr.length);
                }
                int[] iArr2 = this.b;
                q70.fill(iArr2, 0, Math.max(0, iArr2.length - i4), this.b.length);
            } else {
                int i5 = -i4;
                int[] iArr3 = this.b;
                if (iArr3.length + i5 < 131072) {
                    ensureCapacity(iArr3.length + i5 + 1, i5);
                } else {
                    if (i5 < iArr3.length) {
                        q70.copyInto(iArr3, iArr3, i5, 0, iArr3.length - i5);
                    }
                    int[] iArr4 = this.b;
                    q70.fill(iArr4, 0, 0, Math.min(iArr4.length, i5));
                }
            }
        } else {
            a(this, i3 + 1, 0, 2, null);
        }
        while (!this.c.isEmpty() && this.c.first().getIndex() < lowerBound()) {
            this.c.removeFirst();
        }
        while (!this.c.isEmpty() && this.c.last().getIndex() > upperBound()) {
            this.c.removeLast();
        }
    }

    public final int findNextItemIndex(int i, int i2) {
        int iUpperBound = upperBound();
        for (int i3 = i + 1; i3 < iUpperBound; i3++) {
            if (assignedToLane(i3, i2)) {
                return i3;
            }
        }
        return upperBound();
    }

    public final int findPreviousItemIndex(int i, int i2) {
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!assignedToLane(i, i2));
        return i;
    }

    @k1b
    public final int[] getGaps(int i) {
        a60<b> a60Var = this.c;
        b bVar = (b) d92.getOrNull(this.c, t82.binarySearch(a60Var, 0, a60Var.size(), new c(Integer.valueOf(i))));
        if (bVar != null) {
            return bVar.getGaps();
        }
        return null;
    }

    public final int getLane(int i) {
        if (i < lowerBound() || i >= upperBound()) {
            return -1;
        }
        return this.b[i - this.a] - 1;
    }

    public final int lowerBound() {
        return this.a;
    }

    public final void reset() {
        q70.fill$default(this.b, 0, 0, 0, 6, (Object) null);
        this.c.clear();
    }

    public final void setGaps(int i, @k1b int[] iArr) {
        a60<b> a60Var = this.c;
        int iBinarySearch = t82.binarySearch(a60Var, 0, a60Var.size(), new d(Integer.valueOf(i)));
        if (iBinarySearch < 0) {
            if (iArr == null) {
                return;
            }
            this.c.add(-(iBinarySearch + 1), new b(i, iArr));
            return;
        }
        if (iArr == null) {
            this.c.remove(iBinarySearch);
        } else {
            this.c.get(iBinarySearch).setGaps(iArr);
        }
    }

    public final void setLane(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
        ensureValidIndex(i);
        this.b[i - this.a] = i2 + 1;
    }

    public final int upperBound() {
        return this.a + this.b.length;
    }
}
