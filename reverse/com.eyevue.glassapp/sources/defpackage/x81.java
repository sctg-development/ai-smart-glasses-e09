package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class x81 extends ltc<boolean[]> {

    @dza
    public boolean[] a;
    public int b;

    public x81(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "bufferWithData");
        this.a = zArr;
        this.b = zArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(boolean z) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        boolean[] zArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        zArr[position$kotlinx_serialization_core] = z;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        boolean[] zArr = this.a;
        if (zArr.length < i) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, y6d.coerceAtLeast(i, zArr.length * 2));
            t08.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
            this.a = zArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public boolean[] build$kotlinx_serialization_core() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }
}
