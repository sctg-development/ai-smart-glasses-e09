package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class swg {
    @s65
    /* JADX INFO: renamed from: partition--nroSd4, reason: not valid java name */
    private static final int m4442partitionnroSd4(long[] jArr, int i, int i2) {
        long jM2515getsVKNKU = jyg.m2515getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(jyg.m2515getsVKNKU(jArr, i), jM2515getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(jyg.m2515getsVKNKU(jArr, i2), jM2515getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM2515getsVKNKU2 = jyg.m2515getsVKNKU(jArr, i);
                jyg.m2520setk8EXiF4(jArr, i, jyg.m2515getsVKNKU(jArr, i2));
                jyg.m2520setk8EXiF4(jArr, i2, jM2515getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @s65
    /* JADX INFO: renamed from: partition-4UcCI2c, reason: not valid java name */
    private static final int m4443partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM959getw2LRezQ = bxg.m959getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM959getw2LRezQ & 255;
                if (t08.compare(bxg.m959getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (t08.compare(bxg.m959getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM959getw2LRezQ2 = bxg.m959getw2LRezQ(bArr, i);
                bxg.m964setVurrAj0(bArr, i, bxg.m959getw2LRezQ(bArr, i2));
                bxg.m964setVurrAj0(bArr, i2, bM959getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @s65
    /* JADX INFO: renamed from: partition-Aa5vz7o, reason: not valid java name */
    private static final int m4444partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM1506getMh2AYeg = dzg.m1506getMh2AYeg(sArr, i) & czg.d;
                i3 = sM1506getMh2AYeg & czg.d;
                if (t08.compare(iM1506getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (t08.compare(dzg.m1506getMh2AYeg(sArr, i2) & czg.d, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM1506getMh2AYeg2 = dzg.m1506getMh2AYeg(sArr, i);
                dzg.m1511set01HTLdE(sArr, i, dzg.m1506getMh2AYeg(sArr, i2));
                dzg.m1511set01HTLdE(sArr, i2, sM1506getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @s65
    /* JADX INFO: renamed from: partition-oBK06Vg, reason: not valid java name */
    private static final int m4445partitionoBK06Vg(int[] iArr, int i, int i2) {
        int iM6344getpVg5ArA = zxg.m6344getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(zxg.m6344getpVg5ArA(iArr, i), iM6344getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(zxg.m6344getpVg5ArA(iArr, i2), iM6344getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM6344getpVg5ArA2 = zxg.m6344getpVg5ArA(iArr, i);
                zxg.m6349setVXSXFK8(iArr, i, zxg.m6344getpVg5ArA(iArr, i2));
                zxg.m6349setVXSXFK8(iArr, i2, iM6344getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @s65
    /* JADX INFO: renamed from: quickSort--nroSd4, reason: not valid java name */
    private static final void m4446quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM4442partitionnroSd4 = m4442partitionnroSd4(jArr, i, i2);
        int i3 = iM4442partitionnroSd4 - 1;
        if (i < i3) {
            m4446quickSortnroSd4(jArr, i, i3);
        }
        if (iM4442partitionnroSd4 < i2) {
            m4446quickSortnroSd4(jArr, iM4442partitionnroSd4, i2);
        }
    }

    @s65
    /* JADX INFO: renamed from: quickSort-4UcCI2c, reason: not valid java name */
    private static final void m4447quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM4443partition4UcCI2c = m4443partition4UcCI2c(bArr, i, i2);
        int i3 = iM4443partition4UcCI2c - 1;
        if (i < i3) {
            m4447quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM4443partition4UcCI2c < i2) {
            m4447quickSort4UcCI2c(bArr, iM4443partition4UcCI2c, i2);
        }
    }

    @s65
    /* JADX INFO: renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    private static final void m4448quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM4444partitionAa5vz7o = m4444partitionAa5vz7o(sArr, i, i2);
        int i3 = iM4444partitionAa5vz7o - 1;
        if (i < i3) {
            m4448quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM4444partitionAa5vz7o < i2) {
            m4448quickSortAa5vz7o(sArr, iM4444partitionAa5vz7o, i2);
        }
    }

    @s65
    /* JADX INFO: renamed from: quickSort-oBK06Vg, reason: not valid java name */
    private static final void m4449quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM4445partitionoBK06Vg = m4445partitionoBK06Vg(iArr, i, i2);
        int i3 = iM4445partitionoBK06Vg - 1;
        if (i < i3) {
            m4449quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM4445partitionoBK06Vg < i2) {
            m4449quickSortoBK06Vg(iArr, iM4445partitionoBK06Vg, i2);
        }
    }

    @s65
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m4450sortArraynroSd4(@dza long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "array");
        m4446quickSortnroSd4(jArr, i, i2 - 1);
    }

    @s65
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m4451sortArray4UcCI2c(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "array");
        m4447quickSort4UcCI2c(bArr, i, i2 - 1);
    }

    @s65
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m4452sortArrayAa5vz7o(@dza short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "array");
        m4448quickSortAa5vz7o(sArr, i, i2 - 1);
    }

    @s65
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m4453sortArrayoBK06Vg(@dza int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "array");
        m4449quickSortoBK06Vg(iArr, i, i2 - 1);
    }
}
