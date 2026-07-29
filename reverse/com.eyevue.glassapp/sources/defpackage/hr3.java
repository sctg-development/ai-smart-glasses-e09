package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hr3<T> implements wgb<T> {
    public o84 a;

    public final void a() {
        o84 o84Var = this.a;
        this.a = c94.DISPOSED;
        o84Var.dispose();
    }

    public void b() {
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(@iya o84 d) {
        if (qt4.validate(this.a, d, getClass())) {
            this.a = d;
            b();
        }
    }
}
