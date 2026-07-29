package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class dxg {
    @s65
    @bq7
    @nxe(version = "1.3")
    private static final byte[] UByteArray(int i, gm6<? super Integer, axg> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = gm6Var.invoke(Integer.valueOf(i2)).m852unboximpl();
        }
        return bxg.m954constructorimpl(bArr);
    }

    @s65
    @bq7
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: ubyteArrayOf-GBYM_sE, reason: not valid java name */
    private static final byte[] m1498ubyteArrayOfGBYM_sE(byte... bArr) {
        t08.checkNotNullParameter(bArr, "elements");
        return bArr;
    }
}
