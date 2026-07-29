package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ci5 {
    public final int a;
    public final int b;

    public ci5(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public int getLen() {
        return this.b;
    }

    public int getOffset() {
        return this.a;
    }

    public String toString() {
        return "FileOffset{offset=" + this.a + ", len=" + this.b + '}';
    }
}
