package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lyg {
    @s65
    @bq7
    @nxe(version = "1.3")
    private static final long[] ULongArray(int i, gm6<? super Integer, iyg> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        long[] jArr = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = gm6Var.invoke(Integer.valueOf(i2)).m2399unboximpl();
        }
        return jyg.m2510constructorimpl(jArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: ulongArrayOf-QwZRm1k, reason: not valid java name */
    private static final long[] m3202ulongArrayOfQwZRm1k(long... jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        return jArr;
    }
}
