package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.compose.foundation.lazy.layout.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyLayoutKeyIndexMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 4 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n*L\n1#1,103:1\n1#2:104\n26#3:105\n360#4,5:106\n*S KotlinDebug\n*F\n+ 1 LazyLayoutKeyIndexMap.kt\nandroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap\n*L\n73#1:105\n98#1:106,5\n*E\n"})
@u55
public final class hta implements b {
    public static final int e = 8;

    @dza
    public final f3b<Object> b;

    @dza
    public final Object[] c;
    public final int d;

    public static final class a extends ah8 implements gm6<d08.a<? extends vm8.a>, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ opa<Object> c;
        public final /* synthetic */ hta d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, opa<Object> opaVar, hta htaVar) {
            super(1);
            this.a = i;
            this.b = i2;
            this.c = opaVar;
            this.d = htaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(d08.a<? extends vm8.a> aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0039  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza d08.a<? extends vm8.a> aVar) {
            Object defaultLazyLayoutKey;
            gm6<Integer, Object> key = aVar.getValue().getKey();
            int iMax = Math.max(this.a, aVar.getStartIndex());
            int iMin = Math.min(this.b, (aVar.getStartIndex() + aVar.getSize()) - 1);
            if (iMax > iMin) {
                return;
            }
            while (true) {
                if (key == null) {
                    defaultLazyLayoutKey = e.getDefaultLazyLayoutKey(iMax);
                } else {
                    defaultLazyLayoutKey = key.invoke(Integer.valueOf(iMax - aVar.getStartIndex()));
                    if (defaultLazyLayoutKey == null) {
                        defaultLazyLayoutKey = e.getDefaultLazyLayoutKey(iMax);
                    }
                }
                this.c.set(defaultLazyLayoutKey, iMax);
                this.d.c[iMax - this.d.d] = defaultLazyLayoutKey;
                if (iMax == iMin) {
                    return;
                } else {
                    iMax++;
                }
            }
        }
    }

    public hta(@dza lu7 lu7Var, @dza vm8<?> vm8Var) {
        d08<Interval> intervals = vm8Var.getIntervals();
        int first = lu7Var.getFirst();
        if (first < 0) {
            throw new IllegalStateException("negative nearestRange.first");
        }
        int iMin = Math.min(lu7Var.getLast(), intervals.getSize() - 1);
        if (iMin < first) {
            this.b = g3b.emptyObjectIntMap();
            this.c = new Object[0];
            this.d = 0;
        } else {
            int i = (iMin - first) + 1;
            this.c = new Object[i];
            this.d = first;
            opa opaVar = new opa(i);
            intervals.forEach(first, iMin, new a(first, iMin, opaVar, this));
            this.b = opaVar;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    public int getIndex(@dza Object obj) {
        f3b<Object> f3bVar = this.b;
        int iFindKeyIndex = f3bVar.findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            return f3bVar.c[iFindKeyIndex];
        }
        return -1;
    }

    @Override // androidx.compose.foundation.lazy.layout.b
    @k1b
    public Object getKey(int i) {
        Object[] objArr = this.c;
        int i2 = i - this.d;
        if (i2 < 0 || i2 > a80.getLastIndex(objArr)) {
            return null;
        }
        return objArr[i2];
    }
}
