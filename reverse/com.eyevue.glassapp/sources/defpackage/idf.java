package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class idf<T> implements uy2<T>, u13 {

    @dza
    public final uy2<T> a;

    @dza
    public final y03 b;

    /* JADX WARN: Multi-variable type inference failed */
    public idf(@dza uy2<? super T> uy2Var, @dza y03 y03Var) {
        this.a = uy2Var;
        this.b = y03Var;
    }

    @Override // defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<T> uy2Var = this.a;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return this.b;
    }

    @Override // defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        this.a.resumeWith(obj);
    }
}
