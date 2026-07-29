package androidx.compose.foundation.content;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.had;
import defpackage.iad;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ReceiveContentElement extends gha<iad> {
    public static final int d = 0;

    @dza
    public final had c;

    public ReceiveContentElement(@dza had hadVar) {
        this.c = hadVar;
    }

    public static /* synthetic */ ReceiveContentElement copy$default(ReceiveContentElement receiveContentElement, had hadVar, int i, Object obj) {
        if ((i & 1) != 0) {
            hadVar = receiveContentElement.c;
        }
        return receiveContentElement.copy(hadVar);
    }

    @dza
    public final had component1() {
        return this.c;
    }

    @dza
    public final ReceiveContentElement copy(@dza had hadVar) {
        return new ReceiveContentElement(hadVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReceiveContentElement) && t08.areEqual(this.c, ((ReceiveContentElement) obj).c);
    }

    @dza
    public final had getReceiveContentListener() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("receiveContent");
    }

    @dza
    public String toString() {
        return "ReceiveContentElement(receiveContentListener=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public iad create() {
        return new iad(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza iad iadVar) {
        iadVar.updateNode(this.c);
    }
}
