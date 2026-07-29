package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class kyg extends ltc<jyg> {

    @dza
    public long[] a;
    public int b;

    public /* synthetic */ kyg(long[] jArr, oo3 oo3Var) {
        this(jArr);
    }

    /* JADX INFO: renamed from: append-VKZWuLQ$kotlinx_serialization_core, reason: not valid java name */
    public final void m3039appendVKZWuLQ$kotlinx_serialization_core(long j) {
        ltc.ensureCapacity$kotlinx_serialization_core$default(this, 0, 1, null);
        long[] jArr = this.a;
        int position$kotlinx_serialization_core = getPosition$kotlinx_serialization_core();
        this.b = position$kotlinx_serialization_core + 1;
        jyg.m2520setk8EXiF4(jArr, position$kotlinx_serialization_core, j);
    }

    @Override // defpackage.ltc
    public /* bridge */ /* synthetic */ jyg build$kotlinx_serialization_core() {
        return jyg.m2508boximpl(m3040buildY2RjT0g$kotlinx_serialization_core());
    }

    @dza
    /* JADX INFO: renamed from: build-Y2RjT0g$kotlinx_serialization_core, reason: not valid java name */
    public long[] m3040buildY2RjT0g$kotlinx_serialization_core() {
        long[] jArrCopyOf = Arrays.copyOf(this.a, getPosition$kotlinx_serialization_core());
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jyg.m2510constructorimpl(jArrCopyOf);
    }

    @Override // defpackage.ltc
    public void ensureCapacity$kotlinx_serialization_core(int i) {
        if (jyg.m2516getSizeimpl(this.a) < i) {
            long[] jArr = this.a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, y6d.coerceAtLeast(i, jyg.m2516getSizeimpl(jArr) * 2));
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.a = jyg.m2510constructorimpl(jArrCopyOf);
        }
    }

    @Override // defpackage.ltc
    public int getPosition$kotlinx_serialization_core() {
        return this.b;
    }

    private kyg(long[] jArr) {
        t08.checkNotNullParameter(jArr, "bufferWithData");
        this.a = jArr;
        this.b = jyg.m2516getSizeimpl(jArr);
        ensureCapacity$kotlinx_serialization_core(10);
    }
}
