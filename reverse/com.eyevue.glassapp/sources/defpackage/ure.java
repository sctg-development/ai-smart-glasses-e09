package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ure extends ltc<short[]> {

    @dza
    public short[] a;
    public int b;

    public ure(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "bufferWithData");
        this.a = sArr;
        this.b = sArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(short s) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        short[] sArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        sArr[position$kotlinx_serialization_core] = s;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, y6d.coerceAtLeast(i, sArr.length * 2));
            t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.a = sArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public short[] build$kotlinx_serialization_core() {
        short[] sArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }
}
