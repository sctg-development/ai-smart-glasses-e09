package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyGridSpanLayoutProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
public final class dm8 {
    public static final int j = 8;

    @dza
    public final bl8 a;

    @dza
    public final ArrayList<a> b;
    public int c;
    public int d;
    public int e;
    public int f;

    @dza
    public final List<Integer> g;

    @dza
    public List<vy6> h;
    public int i;

    public static final class b implements il8 {

        @dza
        public static final b a = new b();
        public static int b;
        public static int c;

        private b() {
        }

        @Override // defpackage.il8
        public int getMaxCurrentLineSpan() {
            return b;
        }

        @Override // defpackage.il8
        public int getMaxLineSpan() {
            return c;
        }

        public void setMaxCurrentLineSpan(int i) {
            b = i;
        }

        public void setMaxLineSpan(int i) {
            c = i;
        }
    }

    @ddf(parameters = 0)
    public static final class c {
        public static final int c = 8;
        public final int a;

        @dza
        public final List<vy6> b;

        public c(int i, @dza List<vy6> list) {
            this.a = i;
            this.b = list;
        }

        public final int getFirstItemIndex() {
            return this.a;
        }

        @dza
        public final List<vy6> getSpans() {
            return this.b;
        }
    }

    public static final class d extends ah8 implements gm6<a, Integer> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(1);
            this.a = i;
        }

        @Override // defpackage.gm6
        @dza
        public final Integer invoke(@dza a aVar) {
            return Integer.valueOf(aVar.getFirstItemIndex() - this.a);
        }
    }

    public dm8(@dza bl8 bl8Var) {
        this.a = bl8Var;
        ArrayList<a> arrayList = new ArrayList<>();
        int i = 0;
        arrayList.add(new a(i, i, 2, null));
        this.b = arrayList;
        this.f = -1;
        this.g = new ArrayList();
        this.h = t82.emptyList();
    }

    private final int getBucketSize() {
        return ((int) Math.sqrt((((double) getTotalSize()) * 1.0d) / ((double) this.i))) + 1;
    }

    private final List<vy6> getDefaultSpans(int i) {
        if (i == this.h.size()) {
            return this.h;
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(vy6.m4975boximpl(cm8.GridItemSpan(1)));
        }
        this.h = arrayList;
        return arrayList;
    }

    private final void invalidateCache() {
        this.b.clear();
        int i = 0;
        this.b.add(new a(i, i, 2, null));
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = -1;
        this.g.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    @dza
    public final c getLineConfiguration(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (!this.a.getHasCustomSpans$foundation_release()) {
            int i5 = i * this.i;
            return new c(i5, getDefaultSpans(y6d.coerceAtLeast(y6d.coerceAtMost(this.i, getTotalSize() - i5), 0)));
        }
        int iMin = Math.min(i / getBucketSize(), this.b.size() - 1);
        int bucketSize = getBucketSize() * iMin;
        int firstItemIndex = this.b.get(iMin).getFirstItemIndex();
        int firstItemKnownSpan = this.b.get(iMin).getFirstItemKnownSpan();
        int i6 = this.c;
        if (bucketSize <= i6 && i6 <= i) {
            firstItemIndex = this.d;
            firstItemKnownSpan = this.e;
            bucketSize = i6;
        } else if (iMin == this.f && (i2 = i - bucketSize) < this.g.size()) {
            firstItemIndex = this.g.get(i2).intValue();
            bucketSize = i;
            firstItemKnownSpan = 0;
        }
        if (bucketSize % getBucketSize() == 0) {
            int i7 = i - bucketSize;
            z = 2 <= i7 && i7 < getBucketSize();
        }
        if (z) {
            this.f = iMin;
            this.g.clear();
        }
        if (bucketSize > i) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while (bucketSize < i && firstItemIndex < getTotalSize()) {
            if (z) {
                this.g.add(Integer.valueOf(firstItemIndex));
            }
            int i8 = 0;
            while (i8 < this.i && firstItemIndex < getTotalSize()) {
                if (firstItemKnownSpan == 0) {
                    i4 = firstItemKnownSpan;
                    firstItemKnownSpan = spanOf(firstItemIndex, this.i - i8);
                } else {
                    i4 = 0;
                }
                i8 += firstItemKnownSpan;
                if (i8 > this.i) {
                    break;
                }
                firstItemIndex++;
                firstItemKnownSpan = i4;
            }
            bucketSize++;
            if (bucketSize % getBucketSize() == 0 && firstItemIndex < getTotalSize()) {
                if (this.b.size() != bucketSize / getBucketSize()) {
                    throw new IllegalStateException("invalid starting point");
                }
                this.b.add(new a(firstItemIndex, firstItemKnownSpan));
            }
        }
        this.c = i;
        this.d = firstItemIndex;
        this.e = firstItemKnownSpan;
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = firstItemIndex;
        while (i9 < this.i && i10 < getTotalSize()) {
            if (firstItemKnownSpan == 0) {
                int i11 = firstItemKnownSpan;
                firstItemKnownSpan = spanOf(i10, this.i - i9);
                i3 = i11;
            } else {
                i3 = 0;
            }
            i9 += firstItemKnownSpan;
            if (i9 > this.i) {
                break;
            }
            i10++;
            arrayList.add(vy6.m4975boximpl(cm8.GridItemSpan(firstItemKnownSpan)));
            firstItemKnownSpan = i3;
        }
        return new c(firstItemIndex, arrayList);
    }

    public final int getLineIndexOfItem(int i) {
        int i2 = 0;
        if (getTotalSize() <= 0) {
            return 0;
        }
        if (i >= getTotalSize()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!this.a.getHasCustomSpans$foundation_release()) {
            return i / this.i;
        }
        int iBinarySearch$default = t82.binarySearch$default(this.b, 0, 0, new d(i), 3, (Object) null);
        int i3 = 2;
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = (-iBinarySearch$default) - 2;
        }
        int bucketSize = getBucketSize() * iBinarySearch$default;
        int firstItemIndex = this.b.get(iBinarySearch$default).getFirstItemIndex();
        if (firstItemIndex > i) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i4 = 0;
        while (firstItemIndex < i) {
            int i5 = firstItemIndex + 1;
            int iSpanOf = spanOf(firstItemIndex, this.i - i4);
            i4 += iSpanOf;
            int i6 = this.i;
            if (i4 >= i6) {
                if (i4 == i6) {
                    bucketSize++;
                    i4 = 0;
                } else {
                    bucketSize++;
                    i4 = iSpanOf;
                }
            }
            if (bucketSize % getBucketSize() == 0 && bucketSize / getBucketSize() >= this.b.size()) {
                this.b.add(new a(i5 - (i4 > 0 ? 1 : 0), i2, i3, null));
            }
            firstItemIndex = i5;
        }
        return i4 + spanOf(i, this.i - i4) > this.i ? bucketSize + 1 : bucketSize;
    }

    public final int getSlotsPerLine() {
        return this.i;
    }

    public final int getTotalSize() {
        return this.a.getIntervals().getSize();
    }

    public final void setSlotsPerLine(int i) {
        if (i != this.i) {
            this.i = i;
            invalidateCache();
        }
    }

    public final int spanOf(int i, int i2) {
        b bVar = b.a;
        bVar.setMaxCurrentLineSpan(i2);
        bVar.setMaxLineSpan(this.i);
        d08.a<al8> aVar = this.a.getIntervals().get(i);
        return vy6.m4979getCurrentLineSpanimpl(aVar.getValue().getSpan().invoke(bVar, Integer.valueOf(i - aVar.getStartIndex())).m4982unboximpl());
    }

    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final int getFirstItemIndex() {
            return this.a;
        }

        public final int getFirstItemKnownSpan() {
            return this.b;
        }

        public /* synthetic */ a(int i, int i2, int i3, oo3 oo3Var) {
            this(i, (i3 & 2) != 0 ? 0 : i2);
        }
    }
}
