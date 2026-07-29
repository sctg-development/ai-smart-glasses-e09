package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fx1 {
    public final Map<Long, ex1> a = new LinkedHashMap();

    public void add(ex1 ex1Var) {
        long[] jArr = ex1Var.h;
        if (jArr.length <= 0 || this.a.containsKey(Long.valueOf(jArr[0]))) {
            return;
        }
        this.a.put(Long.valueOf(ex1Var.h[0]), ex1Var);
    }

    public void clear() {
        this.a.clear();
    }

    public ex1 merge() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ex1 ex1Var : this.a.values()) {
            arrayList.add(ex1Var.e);
            arrayList2.add(ex1Var.f);
            arrayList3.add(ex1Var.g);
            arrayList4.add(ex1Var.h);
        }
        return new ex1(y08.concat((int[][]) arrayList.toArray(new int[arrayList.size()][])), z89.concat((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), z89.concat((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), z89.concat((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public int size() {
        return this.a.size();
    }
}
