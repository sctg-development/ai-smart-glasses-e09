package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class cya extends x0 implements s68 {

    @dza
    public static final cya b = new cya();

    @dza
    public static final String c = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited";

    private cya() {
        super(s68.y);
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void getChildren$annotations() {
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void getOnJoin$annotations() {
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void getParent$annotations() {
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void isActive$annotations() {
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void isCancelled$annotations() {
    }

    @qz3(level = uz3.WARNING, message = c)
    public static /* synthetic */ void isCompleted$annotations() {
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    @dza
    public sw1 attachChild(@dza uw1 uw1Var) {
        return dya.a;
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    @dza
    public CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.s68
    @dza
    public yfe<s68> getChildren() {
        return kge.emptySequence();
    }

    @Override // defpackage.s68
    @dza
    public gce getOnJoin() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.s68
    @k1b
    public s68 getParent() {
        return null;
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    @dza
    public b94 invokeOnCompletion(@dza gm6<? super Throwable, u1h> gm6Var) {
        return dya.a;
    }

    @Override // defpackage.s68
    public boolean isActive() {
        return true;
    }

    @Override // defpackage.s68
    public boolean isCancelled() {
        return false;
    }

    @Override // defpackage.s68
    public boolean isCompleted() {
        return false;
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    @k1b
    public Object join(@dza uy2<? super u1h> uy2Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.s68
    @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @dza
    public s68 plus(@dza s68 s68Var) {
        return s68.a.plus((s68) this, s68Var);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    public boolean start() {
        return false;
    }

    @dza
    public String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    public void cancel(@k1b CancellationException cancellationException) {
    }

    @Override // defpackage.s68
    @qz3(level = uz3.WARNING, message = c)
    @dza
    public b94 invokeOnCompletion(boolean z, boolean z2, @dza gm6<? super Throwable, u1h> gm6Var) {
        return dya.a;
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable th) {
        return false;
    }
}
