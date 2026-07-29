package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class gb1 {
    public final y0g a;
    public final int b;
    public final boolean c;
    public final gb1 d;
    public final wy3 e;
    public boolean f = true;
    public boolean g = false;

    private gb1(y0g y0gVar, int i, gb1 gb1Var, wy3 wy3Var, boolean z) {
        this.a = y0gVar;
        this.b = i;
        this.c = z;
        this.d = gb1Var;
        this.e = wy3Var;
    }

    public static gb1 image(y0g y0gVar, int i, gb1 gb1Var, wy3 wy3Var) {
        return new gb1(y0gVar, i, gb1Var, wy3Var, true);
    }

    public static gb1 link(y0g y0gVar, int i, gb1 gb1Var, wy3 wy3Var) {
        return new gb1(y0gVar, i, gb1Var, wy3Var, false);
    }
}
