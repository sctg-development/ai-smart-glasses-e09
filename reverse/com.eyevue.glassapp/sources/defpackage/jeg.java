package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class jeg {
    public Map<Integer, Integer> a = new HashMap();
    public double b;
    public double c;

    private jeg(double d, double d2) {
        this.b = d;
        this.c = d2;
    }

    public static final jeg fromHct(t57 t57Var) {
        return fromHueAndChroma(t57Var.getHue(), t57Var.getChroma());
    }

    public static final jeg fromHueAndChroma(double d, double d2) {
        return new jeg(d, d2);
    }

    public static final jeg fromInt(int i) {
        return fromHct(t57.fromInt(i));
    }

    public double getChroma() {
        return this.c;
    }

    public t57 getHct(double d) {
        return t57.from(this.b, this.c, d);
    }

    public double getHue() {
        return this.b;
    }

    public int tone(int i) {
        Integer numValueOf = this.a.get(Integer.valueOf(i));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(t57.from(this.b, this.c, i).toInt());
            this.a.put(Integer.valueOf(i), numValueOf);
        }
        return numValueOf.intValue();
    }
}
