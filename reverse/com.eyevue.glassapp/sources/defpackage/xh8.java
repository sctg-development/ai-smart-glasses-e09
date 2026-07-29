package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class xh8 implements cgd {
    public static final int d = 8;

    @dza
    public final wm6<r13, uy2<? super u1h>, Object> a;

    @dza
    public final r13 b;

    @k1b
    public s68 c;

    /* JADX WARN: Multi-variable type inference failed */
    public xh8(@dza y03 y03Var, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.a = wm6Var;
        this.b = s13.CoroutineScope(y03Var);
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
        s68 s68Var = this.c;
        if (s68Var != null) {
            s68Var.cancel((CancellationException) new tq8());
        }
        this.c = null;
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        s68 s68Var = this.c;
        if (s68Var != null) {
            s68Var.cancel((CancellationException) new tq8());
        }
        this.c = null;
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        s68 s68Var = this.c;
        if (s68Var != null) {
            z68.cancel$default(s68Var, "Old job was still running!", null, 2, null);
        }
        this.c = of1.launch$default(this.b, null, null, this.a, 3, null);
    }
}
