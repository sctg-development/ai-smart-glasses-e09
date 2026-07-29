package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class d64 {
    public static final d64 c;
    public static final d64 d;
    public static final d64 e;
    public static final d64 f;
    public static final d64 g;
    public static final d64 h;
    public static final d64 i;
    public static final d64 j;
    public static final d64 k;
    public static final d64 l;
    public static final d64 m;
    public static final d64 n;
    public static final d64[] o;
    public final int a;
    public final boolean b;

    static {
        d64 d64Var = new d64(0, false);
        c = d64Var;
        d64 d64Var2 = new d64(1, true);
        d = d64Var2;
        d64 d64Var3 = new d64(2, false);
        e = d64Var3;
        d64 d64Var4 = new d64(3, true);
        f = d64Var4;
        d64 d64Var5 = new d64(4, false);
        g = d64Var5;
        d64 d64Var6 = new d64(5, true);
        h = d64Var6;
        d64 d64Var7 = new d64(6, false);
        i = d64Var7;
        d64 d64Var8 = new d64(7, true);
        j = d64Var8;
        d64 d64Var9 = new d64(8, false);
        k = d64Var9;
        d64 d64Var10 = new d64(9, true);
        l = d64Var10;
        d64 d64Var11 = new d64(10, false);
        m = d64Var11;
        d64 d64Var12 = new d64(10, true);
        n = d64Var12;
        o = new d64[]{d64Var, d64Var2, d64Var3, d64Var4, d64Var5, d64Var6, d64Var7, d64Var8, d64Var9, d64Var10, d64Var11, d64Var12};
    }

    private d64(int i2, boolean z) {
        this.a = i2;
        this.b = z;
    }

    public boolean canReplaceWith(d64 d64Var) {
        int i2 = this.a;
        int i3 = d64Var.a;
        return i2 < i3 || ((!this.b || l == this) && i2 == i3);
    }

    public d64 notified() {
        return !this.b ? o[this.a + 1] : this;
    }

    public d64 unNotify() {
        if (!this.b) {
            return this;
        }
        d64 d64Var = o[this.a - 1];
        return !d64Var.b ? d64Var : c;
    }
}
