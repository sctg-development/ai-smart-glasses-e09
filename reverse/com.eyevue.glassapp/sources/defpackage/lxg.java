package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;

/* JADX INFO: loaded from: classes7.dex */
public final class lxg {
    public static /* synthetic */ byte a(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return axg.m802constructorimpl(i77.hexToByte(str, j77Var));
    }

    public static /* synthetic */ byte[] b(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return bxg.m954constructorimpl(i77.hexToByteArray(str, j77Var));
    }

    public static /* synthetic */ int c(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return qxg.m4029constructorimpl(i77.hexToInt(str, j77Var));
    }

    public static /* synthetic */ long d(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return iyg.m2347constructorimpl(i77.hexToLong(str, j77Var));
    }

    public static /* synthetic */ short e(String str, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return czg.m1154constructorimpl(i77.hexToShort(str, j77Var));
    }

    public static /* synthetic */ String f(int i, j77 j77Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(i, j77Var);
    }

    public static /* synthetic */ String g(long j, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(j, j77Var);
    }

    public static /* synthetic */ String h(byte b, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(b, j77Var);
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    private static final byte hexToUByte(String str, j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return axg.m802constructorimpl(i77.hexToByte(str, j77Var));
    }

    @s65
    @bq7
    @l65
    @nxe(version = "1.9")
    private static final byte[] hexToUByteArray(String str, j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return bxg.m954constructorimpl(i77.hexToByteArray(str, j77Var));
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    private static final int hexToUInt(String str, j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return qxg.m4029constructorimpl(i77.hexToInt(str, j77Var));
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    private static final long hexToULong(String str, j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return iyg.m2347constructorimpl(i77.hexToLong(str, j77Var));
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    private static final short hexToUShort(String str, j77 j77Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return czg.m1154constructorimpl(i77.hexToShort(str, j77Var));
    }

    public static /* synthetic */ String i(byte[] bArr, int i, int i2, j77 j77Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bxg.m960getSizeimpl(bArr);
        }
        if ((i3 & 4) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(bArr, "$this$toHexString");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(bArr, i, i2, j77Var);
    }

    public static /* synthetic */ String j(short s, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(s, j77Var);
    }

    public static /* synthetic */ String k(byte[] bArr, j77 j77Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j77Var = j77.d.getDefault();
        }
        t08.checkNotNullParameter(bArr, "$this$toHexString");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(bArr, j77Var);
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-8M7LxHw, reason: not valid java name */
    private static final String m3195toHexString8M7LxHw(int i, j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(i, j77Var);
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-8UJCm-I, reason: not valid java name */
    private static final String m3196toHexString8UJCmI(long j, j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(j, j77Var);
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-ZQbaR00, reason: not valid java name */
    private static final String m3197toHexStringZQbaR00(byte b, j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(b, j77Var);
    }

    @s65
    @bq7
    @l65
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-lZCiFrA, reason: not valid java name */
    private static final String m3198toHexStringlZCiFrA(byte[] bArr, int i, int i2, j77 j77Var) {
        t08.checkNotNullParameter(bArr, "$this$toHexString");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(bArr, i, i2, j77Var);
    }

    @l65
    @bq7
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-r3ox_E0, reason: not valid java name */
    private static final String m3199toHexStringr3ox_E0(short s, j77 j77Var) {
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(s, j77Var);
    }

    @s65
    @bq7
    @l65
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: toHexString-zHuV2wU, reason: not valid java name */
    private static final String m3200toHexStringzHuV2wU(byte[] bArr, j77 j77Var) {
        t08.checkNotNullParameter(bArr, "$this$toHexString");
        t08.checkNotNullParameter(j77Var, MediaInformation.KEY_FORMAT_PROPERTIES);
        return i77.toHexString(bArr, j77Var);
    }
}
