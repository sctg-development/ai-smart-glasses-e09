package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class wcd {
    public int a;
    public int b;
    public int c;
    public int d;

    public void a(int i, int i2) {
        this.a -= i;
        this.b -= i2;
        this.c += i * 2;
        this.d += i2 * 2;
    }

    public boolean b(wcd wcdVar) {
        int i;
        int i2;
        int i3 = this.a;
        int i4 = wcdVar.a;
        return i3 >= i4 && i3 < i4 + wcdVar.c && (i = this.b) >= (i2 = wcdVar.b) && i < i2 + wcdVar.d;
    }

    public boolean contains(int i, int i2) {
        int i3;
        int i4 = this.a;
        return i >= i4 && i < i4 + this.c && i2 >= (i3 = this.b) && i2 < i3 + this.d;
    }

    public int getCenterX() {
        return (this.a + this.c) / 2;
    }

    public int getCenterY() {
        return (this.b + this.d) / 2;
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
