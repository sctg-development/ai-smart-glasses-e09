package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class by2 implements r13 {

    @dza
    public final y03 a;

    public by2(@dza y03 y03Var) {
        this.a = y03Var;
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.a;
    }

    @dza
    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
