package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public abstract class w0<T> extends b78 implements s68, uy2<T>, r13 {

    @dza
    public final y03 c;

    public w0(@dza y03 y03Var, boolean z, boolean z2) {
        super(z2);
        if (z) {
            i((s68) y03Var.get(s68.y));
        }
        this.c = y03Var.plus(this);
    }

    public static /* synthetic */ void getContext$annotations() {
    }

    @Override // defpackage.b78
    @dza
    public String c() {
        return aj3.getClassSimpleName(this) + " was cancelled";
    }

    @Override // defpackage.uy2
    @dza
    public final y03 getContext() {
        return this.c;
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.c;
    }

    @Override // defpackage.b78
    public final void handleOnCompletionException$kotlinx_coroutines_core(@dza Throwable th) {
        k13.handleCoroutineException(this.c, th);
    }

    @Override // defpackage.b78, defpackage.s68
    public boolean isActive() {
        return super.isActive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b78
    public final void l(@k1b Object obj) {
        if (!(obj instanceof xi2)) {
            onCompleted(obj);
        } else {
            xi2 xi2Var = (xi2) obj;
            p(xi2Var.a, xi2Var.getHandled());
        }
    }

    @Override // defpackage.b78
    @dza
    public String nameString$kotlinx_coroutines_core() {
        String coroutineName = d13.getCoroutineName(this.c);
        if (coroutineName == null) {
            return super.nameString$kotlinx_coroutines_core();
        }
        return '\"' + coroutineName + "\":" + super.nameString$kotlinx_coroutines_core();
    }

    public void o(@k1b Object obj) {
        a(obj);
    }

    public void onCompleted(T t) {
    }

    public void p(@dza Throwable th, boolean z) {
    }

    @Override // defpackage.uy2
    public final void resumeWith(@dza Object obj) throws Throwable {
        Object objMakeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(bj2.toState(obj));
        if (objMakeCompletingOnce$kotlinx_coroutines_core == c78.b) {
            return;
        }
        o(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public final <R> void start(@dza v13 v13Var, R r, @dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var) {
        v13Var.invoke(wm6Var, r, this);
    }
}
