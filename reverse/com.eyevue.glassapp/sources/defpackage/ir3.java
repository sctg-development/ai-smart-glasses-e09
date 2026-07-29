package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ir3<T> implements vgb<T> {
    public p84 a;

    public final void a() {
        p84 p84Var = this.a;
        this.a = d94.DISPOSED;
        p84Var.dispose();
    }

    public void b() {
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public final void onSubscribe(@hya p84 p84Var) {
        if (rt4.validate(this.a, p84Var, getClass())) {
            this.a = p84Var;
            b();
        }
    }
}
