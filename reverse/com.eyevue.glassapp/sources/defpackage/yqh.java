package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yqh implements npf {
    public final List<sqh> a;
    public final long[] b;
    public final long[] c;

    public yqh(List<sqh> list) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            sqh sqhVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.b;
            jArr[i2] = sqhVar.b;
            jArr[i2 + 1] = sqhVar.c;
        }
        long[] jArr2 = this.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getCues$0(sqh sqhVar, sqh sqhVar2) {
        return Long.compare(sqhVar.b, sqhVar2.b);
    }

    @Override // defpackage.npf
    public List<d93> getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            long[] jArr = this.b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                sqh sqhVar = this.a.get(i);
                d93 d93Var = sqhVar.a;
                if (d93Var.e == -3.4028235E38f) {
                    arrayList2.add(sqhVar);
                } else {
                    arrayList.add(d93Var);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: xqh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return yqh.lambda$getCues$0((sqh) obj, (sqh) obj2);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((sqh) arrayList2.get(i3)).a.buildUpon().setLine((-1) - i3, 1).build());
        }
        return arrayList;
    }

    @Override // defpackage.npf
    public long getEventTime(int i) {
        r80.checkArgument(i >= 0);
        r80.checkArgument(i < this.c.length);
        return this.c[i];
    }

    @Override // defpackage.npf
    public int getEventTimeCount() {
        return this.c.length;
    }

    @Override // defpackage.npf
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = x8h.binarySearchCeil(this.c, j, false, false);
        if (iBinarySearchCeil < this.c.length) {
            return iBinarySearchCeil;
        }
        return -1;
    }
}
