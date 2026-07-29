package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ubh {
    public final double[] a;

    public ubh(@l1b double[] dArr) {
        this.a = dArr == null ? new double[0] : (double[]) dArr.clone();
    }

    @kya
    public List<Double> a() {
        ArrayList arrayList = new ArrayList(this.a.length);
        int i = 0;
        while (true) {
            double[] dArr = this.a;
            if (i >= dArr.length) {
                return arrayList;
            }
            arrayList.add(i, Double.valueOf(dArr[i]));
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((ubh) obj).a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @kya
    public double[] toArray() {
        return (double[]) this.a.clone();
    }
}
