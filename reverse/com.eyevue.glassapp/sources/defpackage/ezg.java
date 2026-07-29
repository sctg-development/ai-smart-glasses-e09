package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class ezg extends ltc<dzg> {

    @dza
    public short[] a;
    public int b;

    public /* synthetic */ ezg(short[] sArr, oo3 oo3Var) {
        this(sArr);
    }

    /* JADX INFO: renamed from: append-xj2QHRw$kotlinx_serialization_core, reason: not valid java name */
    public final void m1753appendxj2QHRw$kotlinx_serialization_core(short s) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        short[] sArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        dzg.m1511set01HTLdE(sArr, position$kotlinx_serialization_core, s);
    }

    @Override // defpackage.ltc
    public /* bridge */ /* synthetic */ dzg build$kotlinx_serialization_core() {
        return dzg.m1499boximpl(m1754buildamswpOA$kotlinx_serialization_core());
    }

    @dza
    /* JADX INFO: renamed from: build-amswpOA$kotlinx_serialization_core, reason: not valid java name */
    public short[] m1754buildamswpOA$kotlinx_serialization_core() {
        short[] sArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return dzg.m1501constructorimpl(sArrCopyOf);
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        if (dzg.m1507getSizeimpl(this.a) < i) {
            short[] sArr = this.a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, y6d.coerceAtLeast(i, dzg.m1507getSizeimpl(sArr) * 2));
            t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.a = dzg.m1501constructorimpl(sArrCopyOf);
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    private ezg(short[] sArr) {
        t08.checkNotNullParameter(sArr, "bufferWithData");
        this.a = sArr;
        this.b = dzg.m1507getSizeimpl(sArr);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
