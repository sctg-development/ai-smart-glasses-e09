package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ku6 {
    public int a;
    public int b;
    public int c;
    public int d;

    public ku6(int i, int i2) {
        this(0, 0, i, i2);
    }

    public ku6(int i, int i2, int i3, int i4) {
        r80.checkArgument(i <= i3 && i2 <= i4);
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
