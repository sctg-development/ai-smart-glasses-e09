package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@n55
public final class bo2 {
    public static final int c = 8;

    @k1b
    public zn2 a;
    public boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public bo2() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    @k1b
    public final zn2 getObserver() {
        return this.a;
    }

    public final boolean getRoot() {
        return this.b;
    }

    public final void setObserver(@k1b zn2 zn2Var) {
        this.a = zn2Var;
    }

    public final void setRoot(boolean z) {
        this.b = z;
    }

    public bo2(@k1b zn2 zn2Var, boolean z) {
        this.a = zn2Var;
        this.b = z;
    }

    public /* synthetic */ bo2(zn2 zn2Var, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : zn2Var, (i & 2) != 0 ? false : z);
    }
}
