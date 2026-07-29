package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,39:1\n732#2,3:40\n732#2,3:43\n732#2,3:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n17#1:40,3\n23#1:43,3\n30#1:46,3\n*E\n"})
public class cs1<E> extends w0<u1h> implements zr1<E> {

    @dza
    public final zr1<E> d;

    public cs1(@dza y03 y03Var, @dza zr1<E> zr1Var, boolean z, boolean z2) {
        super(y03Var, z, z2);
        this.d = zr1Var;
    }

    @Override // defpackage.b78, defpackage.s68
    public final void cancel(@k1b CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new t68(c(), null, this);
        }
        cancelInternal(cancellationException);
    }

    @Override // defpackage.b78
    public void cancelInternal(@dza Throwable th) {
        CancellationException cancellationException$default = b78.toCancellationException$default(this, th, null, 1, null);
        this.d.cancel(cancellationException$default);
        cancelCoroutine(cancellationException$default);
    }

    @Override // defpackage.pfe
    public boolean close(@k1b Throwable th) {
        return this.d.close(th);
    }

    @dza
    public final zr1<E> getChannel() {
        return this;
    }

    @Override // defpackage.bad
    @dza
    public ice<E> getOnReceive() {
        return this.d.getOnReceive();
    }

    @Override // defpackage.bad
    @dza
    public ice<ts1<E>> getOnReceiveCatching() {
        return this.d.getOnReceiveCatching();
    }

    @Override // defpackage.bad
    @dza
    public ice<E> getOnReceiveOrNull() {
        return this.d.getOnReceiveOrNull();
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

    @Override // defpackage.bad
    public boolean isClosedForReceive() {
        return this.d.isClosedForReceive();
    }

    @Override // defpackage.pfe
    public boolean isClosedForSend() {
        return this.d.isClosedForSend();
    }

    @Override // defpackage.bad
    public boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // defpackage.bad
    @dza
    public ls1<E> iterator() {
        return this.d.iterator();
    }

    @Override // defpackage.pfe
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e) {
        return this.d.offer(e);
    }

    @Override // defpackage.bad
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
    @k1b
    public E poll() {
        return this.d.poll();
    }

    @dza
    public final zr1<E> q() {
        return this.d;
    }

    @Override // defpackage.bad
    @k1b
    public Object receive(@dza uy2<? super E> uy2Var) {
        return this.d.receive(uy2Var);
    }

    @Override // defpackage.bad
    @k1b
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    public Object mo877receiveCatchingJP2dKIU(@dza uy2<? super ts1<? extends E>> uy2Var) {
        Object objMo877receiveCatchingJP2dKIU = this.d.mo877receiveCatchingJP2dKIU(uy2Var);
        w08.getCOROUTINE_SUSPENDED();
        return objMo877receiveCatchingJP2dKIU;
    }

    @Override // defpackage.bad
    @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
    @zb9
    @k1b
    public Object receiveOrNull(@dza uy2<? super E> uy2Var) {
        return this.d.receiveOrNull(uy2Var);
    }

    @Override // defpackage.pfe
    @k1b
    public Object send(E e, @dza uy2<? super u1h> uy2Var) {
        return this.d.send(e, uy2Var);
    }

    @Override // defpackage.bad
    @dza
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    public Object mo878tryReceivePtdJZtk() {
        return this.d.mo878tryReceivePtdJZtk();
    }

    @Override // defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name */
    public Object mo1088trySendJP2dKIU(E e) {
        return this.d.mo1088trySendJP2dKIU(e);
    }

    @Override // defpackage.b78, defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancelInternal(new t68(c(), null, this));
    }

    @Override // defpackage.b78, defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th) {
        cancelInternal(new t68(c(), null, this));
        return true;
    }
}
