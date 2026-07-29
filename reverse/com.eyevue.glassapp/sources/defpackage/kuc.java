package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class kuc {
    public static SparseArray<guc> a = new SparseArray<>();
    public static HashMap<guc, Integer> b;

    static {
        HashMap<guc, Integer> map = new HashMap<>();
        b = map;
        map.put(guc.DEFAULT, 0);
        b.put(guc.VERY_LOW, 1);
        b.put(guc.HIGHEST, 2);
        for (guc gucVar : b.keySet()) {
            a.append(b.get(gucVar).intValue(), gucVar);
        }
    }

    public static int toInt(@kya guc gucVar) {
        Integer num = b.get(gucVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + gucVar);
    }

    @kya
    public static guc valueOf(int i) {
        guc gucVar = a.get(i);
        if (gucVar != null) {
            return gucVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
