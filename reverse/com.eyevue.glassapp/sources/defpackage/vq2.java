package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@qz3(level = uz3.ERROR, message = "ConflatedBroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
@ehb
public final class vq2<E> implements dc1<E> {

    @dza
    public final ec1<E> a;

    private vq2(ec1<E> ec1Var) {
        this.a = ec1Var;
    }

    @Override // defpackage.dc1
    public void cancel(@k1b CancellationException cancellationException) {
        this.a.cancel(cancellationException);
    }

    @Override // defpackage.pfe
    public boolean close(@k1b Throwable th) {
        return this.a.close(th);
    }

    @Override // defpackage.pfe
    @dza
    public kce<E, pfe<E>> getOnSend() {
        return this.a.getOnSend();
    }

    public final E getValue() {
        return this.a.getValue();
    }

    @k1b
    public final E getValueOrNull() {
        return this.a.getValueOrNull();
    }

    @Override // defpackage.pfe
    public void invokeOnClose(@dza gm6<? super Throwable, u1h> gm6Var) {
        this.a.invokeOnClose(gm6Var);
    }

    @Override // defpackage.pfe
    public boolean isClosedForSend() {
        return this.a.isClosedForSend();
    }

    @Override // defpackage.pfe
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e) {
        return this.a.offer(e);
    }

    @Override // defpackage.dc1
    @dza
    public bad<E> openSubscription() {
        return this.a.openSubscription();
    }

    @Override // defpackage.pfe
    @k1b
    public Object send(E e, @dza uy2<? super u1h> uy2Var) {
        return this.a.send(e, uy2Var);
    }

    @Override // defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e) {
        return this.a.mo1088trySendJP2dKIU(e);
    }

    @Override // defpackage.dc1
    @qz3(level = uz3.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ boolean cancel(Throwable th) {
        return this.a.cancel(th);
    }

    public vq2() {
        this(new ec1(-1));
    }

    public vq2(E e) {
        this();
        mo1088trySendJP2dKIU(e);
    }
}
