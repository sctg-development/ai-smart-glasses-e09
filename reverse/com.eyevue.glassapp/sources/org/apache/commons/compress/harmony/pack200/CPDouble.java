package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes7.dex */
public class CPDouble extends CPConstant<CPDouble> {
    private final double theDouble;

    public CPDouble(double d) {
        this.theDouble = d;
    }

    public double getDouble() {
        return this.theDouble;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPDouble cPDouble) {
        return Double.compare(this.theDouble, cPDouble.theDouble);
    }
}
