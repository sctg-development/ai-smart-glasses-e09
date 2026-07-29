package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1583:1\n275#2,6:1584\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/NodeList\n*L\n1510#1:1584,6\n*E\n"})
public final class sxa extends c49 implements tm7 {
    @Override // defpackage.tm7
    @dza
    public sxa getList() {
        return this;
    }

    @dza
    public final String getString(@dza String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        Object next = getNext();
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        boolean z = true;
        for (e49 nextNode = (e49) next; !t08.areEqual(nextNode, this); nextNode = nextNode.getNextNode()) {
            if (nextNode instanceof a78) {
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append(nextNode);
            }
        }
        sb.append("]");
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // defpackage.tm7
    public boolean isActive() {
        return true;
    }

    @Override // defpackage.e49
    @dza
    public String toString() {
        return super.toString();
    }
}
