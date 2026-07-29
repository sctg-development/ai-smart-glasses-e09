package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class i60 {
    @dza
    public static final ki1 iterator(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "array");
        return new n50(bArr);
    }

    @dza
    public static final st1 iterator(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "array");
        return new o50(cArr);
    }

    @dza
    public static final xre iterator(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "array");
        return new f70(sArr);
    }

    @dza
    public static final ut7 iterator(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "array");
        return new d60(iArr);
    }

    @dza
    public static final x79 iterator(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "array");
        return new s60(jArr);
    }

    @dza
    public static final ws5 iterator(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "array");
        return new c60(fArr);
    }

    @dza
    public static final kd4 iterator(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "array");
        return new b60(dArr);
    }

    @dza
    public static final d91 iterator(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "array");
        return new m50(zArr);
    }
}
