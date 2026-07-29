package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ijc extends v0 {
    public final int h;
    public final int i;
    public final int[] j;
    public final int[] k;
    public final gcg[] l;
    public final Object[] m;
    public final HashMap<Object, Integer> n;

    public class a extends zh6 {
        public final gcg.d f;

        public a(gcg gcgVar) {
            super(gcgVar);
            this.f = new gcg.d();
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            gcg.b period = super.getPeriod(i, bVar, z);
            if (super.getWindow(period.c, this.f).isLive()) {
                period.set(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, mf.l, true);
            } else {
                period.f = true;
            }
            return period;
        }
    }

    public ijc(Collection<? extends a9a> collection, use useVar) {
        this(getTimelines(collection), getUids(collection), useVar);
    }

    private static gcg[] getTimelines(Collection<? extends a9a> collection) {
        gcg[] gcgVarArr = new gcg[collection.size()];
        Iterator<? extends a9a> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            gcgVarArr[i] = it.next().getTimeline();
            i++;
        }
        return gcgVarArr;
    }

    private static Object[] getUids(Collection<? extends a9a> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends a9a> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next().getUid();
            i++;
        }
        return objArr;
    }

    @Override // defpackage.v0
    public int a(Object obj) {
        Integer num = this.n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // defpackage.v0
    public int b(int i) {
        return x8h.binarySearchFloor(this.k, i + 1, false, false);
    }

    @Override // defpackage.v0
    public Object c(int i) {
        return this.m[i];
    }

    public ijc copyWithPlaceholderTimeline(use useVar) {
        gcg[] gcgVarArr = new gcg[this.l.length];
        int i = 0;
        while (true) {
            gcg[] gcgVarArr2 = this.l;
            if (i >= gcgVarArr2.length) {
                return new ijc(gcgVarArr, this.m, useVar);
            }
            gcgVarArr[i] = new a(gcgVarArr2[i]);
            i++;
        }
    }

    @Override // defpackage.v0
    public int d(int i) {
        return this.j[i];
    }

    @Override // defpackage.v0
    public int e(int i) {
        return this.k[i];
    }

    @Override // defpackage.v0
    public gcg f(int i) {
        return this.l[i];
    }

    public List<gcg> g() {
        return Arrays.asList(this.l);
    }

    @Override // defpackage.v0
    public int getChildIndexByPeriodIndex(int i) {
        return x8h.binarySearchFloor(this.j, i + 1, false, false);
    }

    @Override // defpackage.gcg
    public int getPeriodCount() {
        return this.i;
    }

    @Override // defpackage.gcg
    public int getWindowCount() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ijc(gcg[] gcgVarArr, Object[] objArr, use useVar) {
        super(false, useVar);
        int i = 0;
        int length = gcgVarArr.length;
        this.l = gcgVarArr;
        this.j = new int[length];
        this.k = new int[length];
        this.m = objArr;
        this.n = new HashMap<>();
        int length2 = gcgVarArr.length;
        int windowCount = 0;
        int periodCount = 0;
        int i2 = 0;
        while (i < length2) {
            gcg gcgVar = gcgVarArr[i];
            this.l[i2] = gcgVar;
            this.k[i2] = windowCount;
            this.j[i2] = periodCount;
            windowCount += gcgVar.getWindowCount();
            periodCount += this.l[i2].getPeriodCount();
            this.n.put(objArr[i2], Integer.valueOf(i2));
            i++;
            i2++;
        }
        this.h = windowCount;
        this.i = periodCount;
    }
}
