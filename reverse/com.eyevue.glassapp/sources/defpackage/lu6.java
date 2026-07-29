package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class lu6 {
    public static final lu6 f = new lu6(-1, -1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public lu6(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public void release() throws mu6.a {
        int i = this.a;
        if (i != -1) {
            mu6.deleteTexture(i);
        }
        int i2 = this.b;
        if (i2 != -1) {
            mu6.deleteFbo(i2);
        }
        int i3 = this.c;
        if (i3 != -1) {
            mu6.deleteRbo(i3);
        }
    }
}
