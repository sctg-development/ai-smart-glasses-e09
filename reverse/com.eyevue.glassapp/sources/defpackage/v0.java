package defpackage;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class v0 extends gcg {
    public final int e;
    public final use f;
    public final boolean g;

    public v0(boolean z, use useVar) {
        this.g = z;
        this.f = useVar;
        this.e = useVar.getLength();
    }

    public static Object getChildPeriodUidFromConcatenatedUid(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object getChildTimelineUidFromConcatenatedUid(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object getConcatenatedUid(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int getNextChildIndex(int i, boolean z) {
        if (z) {
            return this.f.getNextIndex(i);
        }
        if (i < this.e - 1) {
            return i + 1;
        }
        return -1;
    }

    private int getPreviousChildIndex(int i, boolean z) {
        if (z) {
            return this.f.getPreviousIndex(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    public abstract int a(Object obj);

    public abstract int b(int i);

    public abstract Object c(int i);

    public abstract int d(int i);

    public abstract int e(int i);

    public abstract gcg f(int i);

    public abstract int getChildIndexByPeriodIndex(int i);

    @Override // defpackage.gcg
    public int getFirstWindowIndex(boolean z) {
        if (this.e == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int firstIndex = z ? this.f.getFirstIndex() : 0;
        while (f(firstIndex).isEmpty()) {
            firstIndex = getNextChildIndex(firstIndex, z);
            if (firstIndex == -1) {
                return -1;
            }
        }
        return e(firstIndex) + f(firstIndex).getFirstWindowIndex(z);
    }

    @Override // defpackage.gcg
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iA = a(childTimelineUidFromConcatenatedUid);
        if (iA == -1 || (indexOfPeriod = f(iA).getIndexOfPeriod(childPeriodUidFromConcatenatedUid)) == -1) {
            return -1;
        }
        return d(iA) + indexOfPeriod;
    }

    @Override // defpackage.gcg
    public int getLastWindowIndex(boolean z) {
        int i = this.e;
        if (i == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int lastIndex = z ? this.f.getLastIndex() : i - 1;
        while (f(lastIndex).isEmpty()) {
            lastIndex = getPreviousChildIndex(lastIndex, z);
            if (lastIndex == -1) {
                return -1;
            }
        }
        return e(lastIndex) + f(lastIndex).getLastWindowIndex(z);
    }

    @Override // defpackage.gcg
    public int getNextWindowIndex(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iB = b(i);
        int iE = e(iB);
        int nextWindowIndex = f(iB).getNextWindowIndex(i - iE, i2 != 2 ? i2 : 0, z);
        if (nextWindowIndex != -1) {
            return iE + nextWindowIndex;
        }
        int nextChildIndex = getNextChildIndex(iB, z);
        while (nextChildIndex != -1 && f(nextChildIndex).isEmpty()) {
            nextChildIndex = getNextChildIndex(nextChildIndex, z);
        }
        if (nextChildIndex != -1) {
            return e(nextChildIndex) + f(nextChildIndex).getFirstWindowIndex(z);
        }
        if (i2 == 2) {
            return getFirstWindowIndex(z);
        }
        return -1;
    }

    @Override // defpackage.gcg
    public final gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
        int childIndexByPeriodIndex = getChildIndexByPeriodIndex(i);
        int iE = e(childIndexByPeriodIndex);
        f(childIndexByPeriodIndex).getPeriod(i - d(childIndexByPeriodIndex), bVar, z);
        bVar.c += iE;
        if (z) {
            bVar.b = getConcatenatedUid(c(childIndexByPeriodIndex), r80.checkNotNull(bVar.b));
        }
        return bVar;
    }

    @Override // defpackage.gcg
    public final gcg.b getPeriodByUid(Object obj, gcg.b bVar) {
        Object childTimelineUidFromConcatenatedUid = getChildTimelineUidFromConcatenatedUid(obj);
        Object childPeriodUidFromConcatenatedUid = getChildPeriodUidFromConcatenatedUid(obj);
        int iA = a(childTimelineUidFromConcatenatedUid);
        int iE = e(iA);
        f(iA).getPeriodByUid(childPeriodUidFromConcatenatedUid, bVar);
        bVar.c += iE;
        bVar.b = obj;
        return bVar;
    }

    @Override // defpackage.gcg
    public int getPreviousWindowIndex(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iB = b(i);
        int iE = e(iB);
        int previousWindowIndex = f(iB).getPreviousWindowIndex(i - iE, i2 != 2 ? i2 : 0, z);
        if (previousWindowIndex != -1) {
            return iE + previousWindowIndex;
        }
        int previousChildIndex = getPreviousChildIndex(iB, z);
        while (previousChildIndex != -1 && f(previousChildIndex).isEmpty()) {
            previousChildIndex = getPreviousChildIndex(previousChildIndex, z);
        }
        if (previousChildIndex != -1) {
            return e(previousChildIndex) + f(previousChildIndex).getLastWindowIndex(z);
        }
        if (i2 == 2) {
            return getLastWindowIndex(z);
        }
        return -1;
    }

    @Override // defpackage.gcg
    public final Object getUidOfPeriod(int i) {
        int childIndexByPeriodIndex = getChildIndexByPeriodIndex(i);
        return getConcatenatedUid(c(childIndexByPeriodIndex), f(childIndexByPeriodIndex).getUidOfPeriod(i - d(childIndexByPeriodIndex)));
    }

    @Override // defpackage.gcg
    public final gcg.d getWindow(int i, gcg.d dVar, long j) {
        int iB = b(i);
        int iE = e(iB);
        int iD = d(iB);
        f(iB).getWindow(i - iE, dVar, j);
        Object objC = c(iB);
        if (!gcg.d.q.equals(dVar.a)) {
            objC = getConcatenatedUid(objC, dVar.a);
        }
        dVar.a = objC;
        dVar.n += iD;
        dVar.o += iD;
        return dVar;
    }
}
