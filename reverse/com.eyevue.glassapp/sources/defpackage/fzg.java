package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class fzg {
    @s65
    @bq7
    @nxe(version = "1.3")
    private static final short[] UShortArray(int i, gm6<? super Integer, czg> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        short[] sArr = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            sArr[i2] = gm6Var.invoke(Integer.valueOf(i2)).m1204unboximpl();
        }
        return dzg.m1501constructorimpl(sArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: ushortArrayOf-rL5Bavg, reason: not valid java name */
    private static final short[] m1913ushortArrayOfrL5Bavg(short... sArr) {
        t08.checkNotNullParameter(sArr, "elements");
        return sArr;
    }
}
