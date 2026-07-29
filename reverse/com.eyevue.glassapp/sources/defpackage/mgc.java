package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class mgc {
    @dza
    @nxe(version = "1.3")
    public static final Random asJavaRandom(@dza j6d j6dVar) {
        Random impl;
        t08.checkNotNullParameter(j6dVar, "<this>");
        b4 b4Var = j6dVar instanceof b4 ? (b4) j6dVar : null;
        return (b4Var == null || (impl = b4Var.getImpl()) == null) ? new dg8(j6dVar) : impl;
    }

    @dza
    @nxe(version = "1.3")
    public static final j6d asKotlinRandom(@dza Random random) {
        j6d impl;
        t08.checkNotNullParameter(random, "<this>");
        dg8 dg8Var = random instanceof dg8 ? (dg8) random : null;
        return (dg8Var == null || (impl = dg8Var.getImpl()) == null) ? new lgc(random) : impl;
    }

    @bq7
    private static final j6d defaultPlatformRandom() {
        return bgc.a.defaultPlatformRandom();
    }

    public static final double doubleFromParts(int i, int i2) {
        return ((((long) i) << 27) + ((long) i2)) / 9.007199254740992E15d;
    }
}
