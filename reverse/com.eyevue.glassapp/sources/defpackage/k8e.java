package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class k8e {
    public static final double a = 15.0d;
    public static final double b = 0.01d;
    public static final double c = 10.0d;
    public static final double d = 48.0d;
    public static final double e = 0.7d;
    public static final double f = 0.3d;
    public static final double g = 0.1d;

    public static class a implements Comparator<Map.Entry<Integer, Double>> {
        @Override // java.util.Comparator
        public int compare(Map.Entry<Integer, Double> entry, Map.Entry<Integer, Double> entry2) {
            return -entry.getValue().compareTo(entry2.getValue());
        }
    }

    private k8e() {
    }

    private static List<Integer> filter(Map<Integer, Double> map, Map<Integer, gn1> map2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, gn1> entry : map2.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            gn1 value = entry.getValue();
            double dDoubleValue = map.get(key).doubleValue();
            if (value.getChroma() >= 15.0d && cb2.lstarFromArgb(iIntValue) >= 10.0d && dDoubleValue >= 0.01d) {
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    public static List<Integer> score(Map<Integer, Integer> map) {
        Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
        double dIntValue = 0.0d;
        while (it.hasNext()) {
            dIntValue += (double) it.next().getValue().intValue();
        }
        HashMap map2 = new HashMap();
        double[] dArr = new double[361];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            double dIntValue2 = ((double) entry.getValue().intValue()) / dIntValue;
            gn1 gn1VarFromInt = gn1.fromInt(iIntValue);
            map2.put(key, gn1VarFromInt);
            int iRound = (int) Math.round(gn1VarFromInt.getHue());
            dArr[iRound] = dArr[iRound] + dIntValue2;
        }
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            Integer num = (Integer) entry2.getKey();
            num.intValue();
            int iRound2 = (int) Math.round(((gn1) entry2.getValue()).getHue());
            double d2 = 0.0d;
            for (int i = iRound2 - 15; i < iRound2 + 15; i++) {
                d2 += dArr[iq9.sanitizeDegreesInt(i)];
            }
            map3.put(num, Double.valueOf(d2));
        }
        HashMap map4 = new HashMap();
        for (Map.Entry entry3 : map2.entrySet()) {
            Integer num2 = (Integer) entry3.getKey();
            num2.intValue();
            gn1 gn1Var = (gn1) entry3.getValue();
            map4.put(num2, Double.valueOf((((Double) map3.get(num2)).doubleValue() * 100.0d * 0.7d) + ((gn1Var.getChroma() - 48.0d) * (gn1Var.getChroma() < 48.0d ? 0.1d : 0.3d))));
        }
        List<Integer> listFilter = filter(map3, map2);
        HashMap map5 = new HashMap();
        for (Integer num3 : listFilter) {
            num3.intValue();
            map5.put(num3, (Double) map4.get(num3));
        }
        ArrayList<Map.Entry> arrayList = new ArrayList(map5.entrySet());
        Collections.sort(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry4 : arrayList) {
            Integer num4 = (Integer) entry4.getKey();
            num4.intValue();
            gn1 gn1Var2 = (gn1) map2.get(num4);
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    arrayList2.add((Integer) entry4.getKey());
                    break;
                }
            } while (iq9.differenceDegrees(gn1Var2.getHue(), ((gn1) map2.get((Integer) it2.next())).getHue()) >= 15.0d);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(-12417548);
        }
        return arrayList2;
    }
}
