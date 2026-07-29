package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class cxg extends ltc<bxg> {

    @dza
    public byte[] a;
    public int b;

    public /* synthetic */ cxg(byte[] bArr, oo3 oo3Var) {
        this(bArr);
    }

    /* JADX INFO: renamed from: append-7apg3OU$kotlinx_serialization_core, reason: not valid java name */
    public final void m1109append7apg3OU$kotlinx_serialization_core(byte b) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        byte[] bArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        bxg.m964setVurrAj0(bArr, position$kotlinx_serialization_core, b);
    }

    @Override // defpackage.ltc
    public /* bridge */ /* synthetic */ bxg build$kotlinx_serialization_core() {
        return bxg.m952boximpl(m1110buildTcUX1vc$kotlinx_serialization_core());
    }

    @dza
    /* JADX INFO: renamed from: build-TcUX1vc$kotlinx_serialization_core, reason: not valid java name */
    public byte[] m1110buildTcUX1vc$kotlinx_serialization_core() {
        byte[] bArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bxg.m954constructorimpl(bArrCopyOf);
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        if (bxg.m960getSizeimpl(this.a) < i) {
            byte[] bArr = this.a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, y6d.coerceAtLeast(i, bxg.m960getSizeimpl(bArr) * 2));
            t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.a = bxg.m954constructorimpl(bArrCopyOf);
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    private cxg(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "bufferWithData");
        this.a = bArr;
        this.b = bxg.m960getSizeimpl(bArr);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
