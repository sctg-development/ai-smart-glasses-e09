package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class byg {
    @s65
    @bq7
    @nxe(version = "1.3")
    private static final int[] UIntArray(int i, gm6<? super Integer, qxg> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = gm6Var.invoke(Integer.valueOf(i2)).m4081unboximpl();
        }
        return zxg.m6339constructorimpl(iArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: uintArrayOf--ajY-9A, reason: not valid java name */
    private static final int[] m970uintArrayOfajY9A(int... iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        return iArr;
    }
}
