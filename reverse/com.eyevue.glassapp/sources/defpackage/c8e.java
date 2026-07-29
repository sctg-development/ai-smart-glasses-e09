package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class c8e<T> extends w0<T> implements u13 {

    @dza
    @cb8
    public final uy2<T> d;

    /* JADX WARN: Multi-variable type inference failed */
    public c8e(@dza y03 y03Var, @dza uy2<? super T> uy2Var) {
        super(y03Var, true, true);
        this.d = uy2Var;
    }

    @Override // defpackage.b78
    public void a(@k1b Object obj) {
        z74.resumeCancellableWith(v08.intercepted(this.d), bj2.recoverResult(obj, this.d));
    }

    @Override // defpackage.u13
    @k1b
    public final u13 getCallerFrame() {
        uy2<T> uy2Var = this.d;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.u13
    @k1b
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.b78
    public final boolean j() {
        return true;
    }

    @Override // defpackage.w0
    public void o(@k1b Object obj) {
        uy2<T> uy2Var = this.d;
        uy2Var.resumeWith(bj2.recoverResult(obj, uy2Var));
    }
}
