package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class td5 {
    public final int a;
    public final int b;
    public final boolean c;

    private td5(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public static td5 a(int i, int i2) {
        return new td5(i, i2, true);
    }

    public static td5 b(int i, int i2) {
        return new td5(i, i2, false);
    }
}
