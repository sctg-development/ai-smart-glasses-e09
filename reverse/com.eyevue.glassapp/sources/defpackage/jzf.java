package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class jzf {
    public final t57 a;
    public t57 b;
    public List<t57> c;
    public List<t57> d;
    public Map<t57, Double> e;

    private jzf() {
        throw new UnsupportedOperationException();
    }

    private t57 getColdest() {
        return getHctsByTemp().get(0);
    }

    private List<t57> getHctsByHue() {
        List<t57> list = this.d;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (double d = 0.0d; d <= 360.0d; d += 1.0d) {
            arrayList.add(t57.from(d, this.a.getChroma(), this.a.getTone()));
        }
        List<t57> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.d = listUnmodifiableList;
        return listUnmodifiableList;
    }

    private List<t57> getHctsByTemp() {
        List<t57> list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.a);
        Collections.sort(arrayList, Comparator.comparing(new Function() { // from class: hzf
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.lambda$getHctsByTemp$0((t57) obj);
            }
        }, new Comparator() { // from class: izf
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Double) obj).compareTo((Double) obj2);
            }
        }));
        this.c = arrayList;
        return arrayList;
    }

    private Map<t57, Double> getTempsByHct() {
        Map<t57, Double> map = this.e;
        if (map != null) {
            return map;
        }
        ArrayList<t57> arrayList = new ArrayList(getHctsByHue());
        arrayList.add(this.a);
        HashMap map2 = new HashMap();
        for (t57 t57Var : arrayList) {
            map2.put(t57Var, Double.valueOf(rawTemperature(t57Var)));
        }
        this.e = map2;
        return map2;
    }

    private t57 getWarmest() {
        return getHctsByTemp().get(getHctsByTemp().size() - 1);
    }

    private static boolean isBetween(double d, double d2, double d3) {
        if (d2 < d3) {
            return d2 <= d && d <= d3;
        }
        return d2 <= d || d <= d3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Double lambda$getHctsByTemp$0(t57 t57Var) {
        return getTempsByHct().get(t57Var);
    }

    public static double rawTemperature(t57 t57Var) {
        double[] dArrLabFromArgb = cb2.labFromArgb(t57Var.toInt());
        return ((Math.pow(Math.hypot(dArrLabFromArgb[1], dArrLabFromArgb[2]), 1.07d) * 0.02d) * Math.cos(Math.toRadians(iq9.sanitizeDegreesDouble(iq9.sanitizeDegreesDouble(Math.toDegrees(Math.atan2(dArrLabFromArgb[2], dArrLabFromArgb[1]))) - 50.0d)))) - 0.5d;
    }

    public List<t57> getAnalogousColors() {
        return getAnalogousColors(5, 12);
    }

    public t57 getComplement() {
        t57 t57Var = this.b;
        if (t57Var != null) {
            return t57Var;
        }
        double hue = getColdest().getHue();
        double dDoubleValue = getTempsByHct().get(getColdest()).doubleValue();
        double hue2 = getWarmest().getHue();
        double dDoubleValue2 = getTempsByHct().get(getWarmest()).doubleValue() - dDoubleValue;
        boolean zIsBetween = isBetween(this.a.getHue(), hue, hue2);
        double d = zIsBetween ? hue2 : hue;
        if (!zIsBetween) {
            hue = hue2;
        }
        t57 t57Var2 = getHctsByHue().get((int) Math.round(this.a.getHue()));
        double relativeTemperature = 1.0d - getRelativeTemperature(this.a);
        double d2 = 1000.0d;
        for (double d3 = 0.0d; d3 <= 360.0d; d3 += 1.0d) {
            double dSanitizeDegreesDouble = iq9.sanitizeDegreesDouble(d + (1.0d * d3));
            if (isBetween(dSanitizeDegreesDouble, d, hue)) {
                t57 t57Var3 = getHctsByHue().get((int) Math.round(dSanitizeDegreesDouble));
                double dAbs = Math.abs(relativeTemperature - ((getTempsByHct().get(t57Var3).doubleValue() - dDoubleValue) / dDoubleValue2));
                if (dAbs < d2) {
                    t57Var2 = t57Var3;
                    d2 = dAbs;
                }
            }
        }
        this.b = t57Var2;
        return t57Var2;
    }

    public double getRelativeTemperature(t57 t57Var) {
        double dDoubleValue = getTempsByHct().get(getWarmest()).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        double dDoubleValue2 = getTempsByHct().get(t57Var).doubleValue() - getTempsByHct().get(getColdest()).doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.5d;
        }
        return dDoubleValue2 / dDoubleValue;
    }

    public List<t57> getAnalogousColors(int i, int i2) {
        int iRound = (int) Math.round(this.a.getHue());
        t57 t57Var = getHctsByHue().get(iRound);
        double relativeTemperature = getRelativeTemperature(t57Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(t57Var);
        double dAbs = 0.0d;
        double dAbs2 = 0.0d;
        int i3 = 0;
        while (i3 < 360) {
            double relativeTemperature2 = getRelativeTemperature(getHctsByHue().get(iq9.sanitizeDegreesInt(iRound + i3)));
            dAbs2 += Math.abs(relativeTemperature2 - relativeTemperature);
            i3++;
            relativeTemperature = relativeTemperature2;
        }
        double d = dAbs2 / ((double) i2);
        double relativeTemperature3 = getRelativeTemperature(t57Var);
        int i4 = 1;
        while (arrayList.size() < i2) {
            t57 t57Var2 = getHctsByHue().get(iq9.sanitizeDegreesInt(iRound + i4));
            double relativeTemperature4 = getRelativeTemperature(t57Var2);
            dAbs += Math.abs(relativeTemperature4 - relativeTemperature3);
            boolean z = dAbs >= ((double) arrayList.size()) * d;
            int i5 = 1;
            while (z && arrayList.size() < i2) {
                arrayList.add(t57Var2);
                z = dAbs >= ((double) (arrayList.size() + i5)) * d;
                i5++;
            }
            i4++;
            if (i4 > 360) {
                while (arrayList.size() < i2) {
                    arrayList.add(t57Var2);
                }
                break;
            }
            relativeTemperature3 = relativeTemperature4;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.a);
        int iFloor = (int) Math.floor((((double) i) - 1.0d) / 2.0d);
        for (int i6 = 1; i6 < iFloor + 1; i6++) {
            int size = 0 - i6;
            while (size < 0) {
                size += arrayList.size();
            }
            if (size >= arrayList.size()) {
                size %= arrayList.size();
            }
            arrayList2.add(0, (t57) arrayList.get(size));
        }
        int i7 = i - iFloor;
        for (int i8 = 1; i8 < i7; i8++) {
            int size2 = i8;
            while (size2 < 0) {
                size2 += arrayList.size();
            }
            if (size2 >= arrayList.size()) {
                size2 %= arrayList.size();
            }
            arrayList2.add((t57) arrayList.get(size2));
        }
        return arrayList2;
    }

    public jzf(t57 t57Var) {
        this.a = t57Var;
    }
}
