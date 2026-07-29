package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@o1d
public final class do2 implements cgd {
    public static final int b = 8;

    @dza
    public final r13 a;

    public do2(@dza r13 r13Var) {
        this.a = r13Var;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.a;
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
        s13.cancel(this.a, new tq8());
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        s13.cancel(this.a, new tq8());
    }

    @Override // defpackage.cgd
    public void onRemembered() {
    }
}
