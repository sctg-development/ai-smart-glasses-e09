package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPlatformRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformRandom.kt\nkotlin/random/AbstractPlatformRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public abstract class b4 extends j6d {
    @dza
    public abstract Random getImpl();

    @Override // defpackage.j6d
    public int nextBits(int i) {
        return l6d.takeUpperBits(getImpl().nextInt(), i);
    }

    @Override // defpackage.j6d
    public boolean nextBoolean() {
        return getImpl().nextBoolean();
    }

    @Override // defpackage.j6d
    @dza
    public byte[] nextBytes(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "array");
        getImpl().nextBytes(bArr);
        return bArr;
    }

    @Override // defpackage.j6d
    public double nextDouble() {
        return getImpl().nextDouble();
    }

    @Override // defpackage.j6d
    public float nextFloat() {
        return getImpl().nextFloat();
    }

    @Override // defpackage.j6d
    public int nextInt() {
        return getImpl().nextInt();
    }

    @Override // defpackage.j6d
    public long nextLong() {
        return getImpl().nextLong();
    }

    @Override // defpackage.j6d
    public int nextInt(int i) {
        return getImpl().nextInt(i);
    }
}
