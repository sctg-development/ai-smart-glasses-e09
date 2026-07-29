package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public class sd5 {
    public final int a;
    public final int b;
    public final boolean c;

    private sd5(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public static sd5 a(int i, int i2) {
        return new sd5(i, i2, true);
    }

    public static sd5 b(int i, int i2) {
        return new sd5(i, i2, false);
    }
}
