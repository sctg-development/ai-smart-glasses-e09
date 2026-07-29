package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class ayg extends ltc<zxg> {

    @dza
    public int[] a;
    public int b;

    public /* synthetic */ ayg(int[] iArr, oo3 oo3Var) {
        this(iArr);
    }

    /* JADX INFO: renamed from: append-WZ4Q5Ns$kotlinx_serialization_core, reason: not valid java name */
    public final void m853appendWZ4Q5Ns$kotlinx_serialization_core(int i) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        int[] iArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        zxg.m6349setVXSXFK8(iArr, position$kotlinx_serialization_core, i);
    }

    @Override // defpackage.ltc
    public /* bridge */ /* synthetic */ zxg build$kotlinx_serialization_core() {
        return zxg.m6337boximpl(m854buildhP7Qyg$kotlinx_serialization_core());
    }

    @dza
    /* JADX INFO: renamed from: build--hP7Qyg$kotlinx_serialization_core, reason: not valid java name */
    public int[] m854buildhP7Qyg$kotlinx_serialization_core() {
        int[] iArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return zxg.m6339constructorimpl(iArrCopyOf);
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        if (zxg.m6345getSizeimpl(this.a) < i) {
            int[] iArr = this.a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, y6d.coerceAtLeast(i, zxg.m6345getSizeimpl(iArr) * 2));
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.a = zxg.m6339constructorimpl(iArrCopyOf);
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    private ayg(int[] iArr) {
        t08.checkNotNullParameter(iArr, "bufferWithData");
        this.a = iArr;
        this.b = zxg.m6345getSizeimpl(iArr);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
