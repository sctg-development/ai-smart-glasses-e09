package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jl1 implements zj1.b {
    public static final String f = "CachedRegionTracker";
    public static final int g = -1;
    public static final int h = -2;
    public final zj1 a;
    public final String b;
    public final ex1 c;
    public final TreeSet<a> d = new TreeSet<>();
    public final a e = new a(0, 0);

    public static class a implements Comparable<a> {
        public long a;
        public long b;
        public int c;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        @Override // java.lang.Comparable
        public int compareTo(a aVar) {
            return Long.compare(this.a, aVar.a);
        }
    }

    public jl1(zj1 zj1Var, String str, ex1 ex1Var) {
        this.a = zj1Var;
        this.b = str;
        this.c = ex1Var;
        synchronized (this) {
            try {
                Iterator<bl1> itDescendingIterator = zj1Var.addListener(str, this).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    mergeSpan(itDescendingIterator.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void mergeSpan(bl1 bl1Var) {
        long j = bl1Var.b;
        a aVar = new a(j, bl1Var.c + j);
        a aVarFloor = this.d.floor(aVar);
        a aVarCeiling = this.d.ceiling(aVar);
        boolean zRegionsConnect = regionsConnect(aVarFloor, aVar);
        if (regionsConnect(aVar, aVarCeiling)) {
            if (zRegionsConnect) {
                aVarFloor.b = aVarCeiling.b;
                aVarFloor.c = aVarCeiling.c;
            } else {
                aVar.b = aVarCeiling.b;
                aVar.c = aVarCeiling.c;
                this.d.add(aVar);
            }
            this.d.remove(aVarCeiling);
            return;
        }
        if (!zRegionsConnect) {
            int iBinarySearch = Arrays.binarySearch(this.c.f, aVar.b);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar.c = iBinarySearch;
            this.d.add(aVar);
            return;
        }
        aVarFloor.b = aVar.b;
        int i = aVarFloor.c;
        while (true) {
            ex1 ex1Var = this.c;
            if (i >= ex1Var.d - 1) {
                break;
            }
            int i2 = i + 1;
            if (ex1Var.f[i2] > aVarFloor.b) {
                break;
            } else {
                i = i2;
            }
        }
        aVarFloor.c = i;
    }

    private boolean regionsConnect(@l1b a aVar, @l1b a aVar2) {
        return (aVar == null || aVar2 == null || aVar.b != aVar2.a) ? false : true;
    }

    public synchronized int getRegionEndTimeMs(long j) {
        int i;
        a aVar = this.e;
        aVar.a = j;
        a aVarFloor = this.d.floor(aVar);
        if (aVarFloor != null) {
            long j2 = aVarFloor.b;
            if (j <= j2 && (i = aVarFloor.c) != -1) {
                ex1 ex1Var = this.c;
                if (i == ex1Var.d - 1) {
                    if (j2 == ex1Var.f[i] + ((long) ex1Var.e[i])) {
                        return -2;
                    }
                }
                return (int) ((ex1Var.h[i] + ((ex1Var.g[i] * (j2 - ex1Var.f[i])) / ((long) ex1Var.e[i]))) / 1000);
            }
        }
        return -1;
    }

    @Override // zj1.b
    public synchronized void onSpanAdded(zj1 zj1Var, bl1 bl1Var) {
        mergeSpan(bl1Var);
    }

    @Override // zj1.b
    public synchronized void onSpanRemoved(zj1 zj1Var, bl1 bl1Var) {
        long j = bl1Var.b;
        a aVar = new a(j, bl1Var.c + j);
        a aVarFloor = this.d.floor(aVar);
        if (aVarFloor == null) {
            q49.e(f, "Removed a span we were not aware of");
            return;
        }
        this.d.remove(aVarFloor);
        long j2 = aVarFloor.a;
        long j3 = aVar.a;
        if (j2 < j3) {
            a aVar2 = new a(j2, j3);
            int iBinarySearch = Arrays.binarySearch(this.c.f, aVar2.b);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 2;
            }
            aVar2.c = iBinarySearch;
            this.d.add(aVar2);
        }
        long j4 = aVarFloor.b;
        long j5 = aVar.b;
        if (j4 > j5) {
            a aVar3 = new a(j5 + 1, j4);
            aVar3.c = aVarFloor.c;
            this.d.add(aVar3);
        }
    }

    @Override // zj1.b
    public void onSpanTouched(zj1 zj1Var, bl1 bl1Var, bl1 bl1Var2) {
    }

    public void release() {
        this.a.removeListener(this.b, this);
    }
}
