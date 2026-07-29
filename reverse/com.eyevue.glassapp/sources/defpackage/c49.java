package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class c49 extends e49 {
    public final void forEach(@dza gm6<? super e49, u1h> gm6Var) {
        Object next = getNext();
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        for (e49 nextNode = (e49) next; !t08.areEqual(nextNode, this); nextNode = nextNode.getNextNode()) {
            gm6Var.invoke(nextNode);
        }
    }

    @Override // defpackage.e49
    public boolean isRemoved() {
        return false;
    }

    @Override // defpackage.e49
    /* JADX INFO: renamed from: remove, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ boolean mo982remove() {
        return ((Boolean) remove()).booleanValue();
    }

    @dza
    public final Void remove() {
        throw new IllegalStateException("head cannot be removed");
    }
}
