package defpackage;

import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public final class dg8 extends Random {

    @dza
    public static final a c = new a(null);
    private static final long serialVersionUID = 0;

    @dza
    public final j6d a;
    public boolean b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public dg8(@dza j6d j6dVar) {
        t08.checkNotNullParameter(j6dVar, "impl");
        this.a = j6dVar;
    }

    @dza
    public final j6d getImpl() {
        return this.a;
    }

    @Override // java.util.Random
    public int next(int i) {
        return this.a.nextBits(i);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.a.nextBoolean();
    }

    @Override // java.util.Random
    public void nextBytes(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "bytes");
        this.a.nextBytes(bArr);
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.a.nextDouble();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.a.nextFloat();
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.a.nextInt();
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.a.nextLong();
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        if (this.b) {
            throw new UnsupportedOperationException("Setting seed is not supported.");
        }
        this.b = true;
    }

    @Override // java.util.Random
    public int nextInt(int i) {
        return this.a.nextInt(i);
    }
}
