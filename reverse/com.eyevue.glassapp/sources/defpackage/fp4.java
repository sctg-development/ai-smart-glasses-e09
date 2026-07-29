package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@c03
public final class fp4 {

    @dza
    public static final a e = new a(null);

    @dza
    public static final long[] f = new long[0];

    @dza
    public final hhe a;

    @dza
    public final wm6<hhe, Integer, Boolean> b;
    public long c;

    @dza
    public final long[] d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fp4(@dza hhe hheVar, @dza wm6<? super hhe, ? super Integer, Boolean> wm6Var) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(wm6Var, "readIfAbsent");
        this.a = hheVar;
        this.b = wm6Var;
        int elementsCount = hheVar.getElementsCount();
        if (elementsCount <= 64) {
            this.c = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.d = f;
        } else {
            this.c = 0L;
            this.d = prepareHighMarksArray(elementsCount);
        }
    }

    private final void markHigh(int i) {
        int i2 = (i >>> 6) - 1;
        long[] jArr = this.d;
        jArr[i2] = jArr[i2] | (1 << (i & 63));
    }

    private final int nextUnmarkedHighIndex() {
        int length = this.d.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i2 * 64;
            long j = this.d[i];
            while (j != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                j |= 1 << iNumberOfTrailingZeros;
                int i4 = iNumberOfTrailingZeros + i3;
                if (this.b.invoke(this.a, Integer.valueOf(i4)).booleanValue()) {
                    this.d[i] = j;
                    return i4;
                }
            }
            this.d[i] = j;
            i = i2;
        }
        return -1;
    }

    private final long[] prepareHighMarksArray(int i) {
        long[] jArr = new long[(i - 1) >>> 6];
        if ((i & 63) != 0) {
            jArr[a80.getLastIndex(jArr)] = (-1) << i;
        }
        return jArr;
    }

    public final void mark(int i) {
        if (i < 64) {
            this.c |= 1 << i;
        } else {
            markHigh(i);
        }
    }

    public final int nextUnmarkedIndex() {
        int iNumberOfTrailingZeros;
        int elementsCount = this.a.getElementsCount();
        do {
            long j = this.c;
            if (j == -1) {
                if (elementsCount > 64) {
                    return nextUnmarkedHighIndex();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            this.c |= 1 << iNumberOfTrailingZeros;
        } while (!this.b.invoke(this.a, Integer.valueOf(iNumberOfTrailingZeros)).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
