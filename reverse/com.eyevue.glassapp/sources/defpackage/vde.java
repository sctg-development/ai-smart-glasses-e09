package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class vde {
    public static final int l = 8;
    public final long a;
    public final long b;

    @dza
    public final ri8 c;
    public final boolean d;

    @k1b
    public final fde e;

    @dza
    public final Comparator<Long> f;

    @dza
    public final bpa g;

    @dza
    public final List<dde> h;
    public int i;
    public int j;
    public int k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s64.values().length];
            try {
                iArr[s64.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s64.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s64.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ vde(long j, long j2, ri8 ri8Var, boolean z, fde fdeVar, Comparator comparator, oo3 oo3Var) {
        this(j, j2, ri8Var, z, fdeVar, comparator);
    }

    private final int updateSlot(int i, s64 s64Var, s64 s64Var2) {
        if (i != -1) {
            return i;
        }
        int i2 = a.a[wde.resolve2dDirection(s64Var, s64Var2).ordinal()];
        if (i2 == 1) {
            return this.k - 1;
        }
        if (i2 == 2) {
            return this.k;
        }
        if (i2 == 3) {
            return i;
        }
        throw new ixa();
    }

    @dza
    public final dde appendInfo(long j, int i, @dza s64 s64Var, @dza s64 s64Var2, int i2, @dza s64 s64Var3, @dza s64 s64Var4, int i3, @dza d5g d5gVar) {
        this.k += 2;
        dde ddeVar = new dde(j, this.k, i, i2, i3, d5gVar);
        this.i = updateSlot(this.i, s64Var, s64Var2);
        this.j = updateSlot(this.j, s64Var3, s64Var4);
        this.g.set(j, this.h.size());
        this.h.add(ddeVar);
        return ddeVar;
    }

    @dza
    public final ude build() {
        int i = this.k + 1;
        int size = this.h.size();
        if (size == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size == 1) {
            dde ddeVar = (dde) d92.single((List) this.h);
            int i2 = this.i;
            int i3 = i2 == -1 ? i : i2;
            int i4 = this.j;
            return new m2f(this.d, i3, i4 == -1 ? i : i4, this.e, ddeVar);
        }
        bpa bpaVar = this.g;
        List<dde> list = this.h;
        int i5 = this.i;
        int i6 = i5 == -1 ? i : i5;
        int i7 = this.j;
        return new pma(bpaVar, list, i6, i7 == -1 ? i : i7, this.d, this.e);
    }

    @dza
    public final ri8 getContainerCoordinates() {
        return this.c;
    }

    /* JADX INFO: renamed from: getCurrentPosition-F1C5BW0, reason: not valid java name */
    public final long m4845getCurrentPositionF1C5BW0() {
        return this.a;
    }

    /* JADX INFO: renamed from: getPreviousHandlePosition-F1C5BW0, reason: not valid java name */
    public final long m4846getPreviousHandlePositionF1C5BW0() {
        return this.b;
    }

    @k1b
    public final fde getPreviousSelection() {
        return this.e;
    }

    @dza
    public final Comparator<Long> getSelectableIdOrderingComparator() {
        return this.f;
    }

    public final boolean isStartHandle() {
        return this.d;
    }

    private vde(long j, long j2, ri8 ri8Var, boolean z, fde fdeVar, Comparator<Long> comparator) {
        this.a = j;
        this.b = j2;
        this.c = ri8Var;
        this.d = z;
        this.e = fdeVar;
        this.f = comparator;
        this.g = w79.mutableLongIntMapOf();
        this.h = new ArrayList();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }
}
