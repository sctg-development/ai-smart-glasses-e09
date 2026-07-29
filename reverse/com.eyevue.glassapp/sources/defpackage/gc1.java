package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,124:1\n732#2,3:125\n732#2,3:128\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n*L\n73#1:125,3\n79#1:128,3\n*E\n"})
public class gc1<E> extends w0<u1h> implements yvc<E>, dc1<E> {

    @dza
    public final dc1<E> d;

    public gc1(@dza y03 y03Var, @dza dc1<E> dc1Var, boolean z) {
        super(y03Var, false, z);
        this.d = dc1Var;
        i((s68) y03Var.get(s68.y));
    }

    @Override // defpackage.b78, defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th) {
        if (th == null) {
            th = new t68(c(), null, this);
        }
        cancelInternal(th);
        return true;
    }

    @Override // defpackage.b78
    public void cancelInternal(@dza Throwable th) {
        CancellationException cancellationException$default = b78.toCancellationException$default(this, th, null, 1, null);
        this.d.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @Override // defpackage.pfe
    public boolean close(@k1b Throwable th) {
        boolean zClose = this.d.close(th);
        start();
        return zClose;
    }

    @Override // defpackage.yvc
    @dza
    public pfe<E> getChannel() {
        return this;
    }

    @Override // defpackage.pfe
    @dza
    public kce<E, pfe<E>> getOnSend() {
        return this.d.getOnSend();
    }

    @Override // defpackage.pfe
    public void invokeOnClose(@dza gm6<? super Throwable, u1h> gm6Var) {
        this.d.invokeOnClose(gm6Var);
    }

    @Override // defpackage.w0, defpackage.b78, defpackage.s68
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.pfe
    public boolean isClosedForSend() {
        return this.d.isClosedForSend();
    }

    @Override // defpackage.pfe
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e) {
        return this.d.offer(e);
    }

    @Override // defpackage.dc1
    @dza
    public bad<E> openSubscription() {
        return this.d.openSubscription();
    }

    @Override // defpackage.w0
    public void p(@dza Throwable th, boolean z) {
        if (this.d.close(th) || z) {
            return;
        }
        k13.handleCoroutineException(getContext(), th);
    }

    @dza
    public final dc1<E> q() {
        return this.d;
    }

    @Override // defpackage.w0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@dza u1h u1hVar) {
        pfe.a.close$default(this.d, null, 1, null);
    }

    @Override // defpackage.pfe
    @k1b
    public Object send(E e, @dza uy2<? super u1h> uy2Var) {
        return this.d.send(e, uy2Var);
    }

    @Override // defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e) {
        return this.d.mo1088trySendJP2dKIU(e);
    }

    @Override // defpackage.b78, defpackage.s68
    public final void cancel(@k1b CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new t68(c(), null, this);
        }
        cancelInternal(cancellationException);
    }
}
