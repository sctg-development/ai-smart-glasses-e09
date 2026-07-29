package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class fs1<T> extends es1<T> {

    @dza
    public final wm6<yvc<? super T>, uy2<? super u1h>, Object> d;

    public /* synthetic */ fs1(wm6 wm6Var, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(wm6Var, (i2 & 2) != 0 ? tr4.a : y03Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? pe1.SUSPEND : pe1Var);
    }

    public static /* synthetic */ <T> Object e(fs1<T> fs1Var, yvc<? super T> yvcVar, uy2<? super u1h> uy2Var) {
        Object objInvoke = fs1Var.d.invoke(yvcVar, uy2Var);
        return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
    }

    @Override // defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        return e(this, yvcVar, uy2Var);
    }

    @Override // defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new fs1(this.d, y03Var, i, pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fs1(@dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(y03Var, i, pe1Var);
        this.d = wm6Var;
    }
}
