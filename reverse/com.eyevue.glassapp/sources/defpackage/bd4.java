package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class bd4 extends ltc<double[]> {

    @dza
    public double[] a;
    public int b;

    public bd4(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "bufferWithData");
        this.a = dArr;
        this.b = dArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(double d) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        double[] dArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        dArr[position$kotlinx_serialization_core] = d;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        double[] dArr = this.a;
        if (dArr.length < i) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, y6d.coerceAtLeast(i, dArr.length * 2));
            t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.a = dArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public double[] build$kotlinx_serialization_core() {
        double[] dArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }
}
