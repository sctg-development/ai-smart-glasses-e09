package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class h79 extends ltc<long[]> {

    @dza
    public long[] a;
    public int b;

    public h79(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "bufferWithData");
        this.a = jArr;
        this.b = jArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(long j) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        jArr[position$kotlinx_serialization_core] = j;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, y6d.coerceAtLeast(i, jArr.length * 2));
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.a = jArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public long[] build$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}
