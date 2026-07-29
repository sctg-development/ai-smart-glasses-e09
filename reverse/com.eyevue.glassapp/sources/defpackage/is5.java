package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class is5 extends ltc<float[]> {

    @dza
    public float[] a;
    public int b;

    public is5(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "bufferWithData");
        this.a = fArr;
        this.b = fArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(float f) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        float[] fArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        fArr[position$kotlinx_serialization_core] = f;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, y6d.coerceAtLeast(i, fArr.length * 2));
            t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.a = fArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public float[] build$kotlinx_serialization_core() {
        float[] fArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }
}
