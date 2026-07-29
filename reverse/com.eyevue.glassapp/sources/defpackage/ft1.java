package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ft1 extends ltc<char[]> {

    @dza
    public char[] a;
    public int b;

    public ft1(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "bufferWithData");
        this.a = cArr;
        this.b = cArr.length;
        ensureCapacity$kotlinx_serialization_core(10);
    }

    public final void append$kotlinx_serialization_core(char c) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        char[] cArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        cArr[position$kotlinx_serialization_core] = c;
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, y6d.coerceAtLeast(i, cArr.length * 2));
            t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.a = cArrCopyOf;
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    @Override // defpackage.ltc
    @dza
    public char[] build$kotlinx_serialization_core() {
        char[] cArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }
}
