package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class q2d implements o2d {
    public Map<Integer, Integer> a;

    public Map<Integer, Integer> getColorToCount() {
        return this.a;
    }

    @Override // defpackage.o2d
    public r2d quantize(int[] iArr, int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i2 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i2));
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            linkedHashMap.put(Integer.valueOf(i2), Integer.valueOf(iIntValue));
        }
        this.a = linkedHashMap;
        return new r2d(linkedHashMap);
    }
}
