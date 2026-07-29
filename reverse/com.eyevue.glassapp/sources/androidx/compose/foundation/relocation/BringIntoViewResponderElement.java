package androidx.compose.foundation.relocation;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u55;
import defpackage.zb1;

/* JADX INFO: loaded from: classes.dex */
@u55
final class BringIntoViewResponderElement extends gha<c> {

    @dza
    public final zb1 c;

    public BringIntoViewResponderElement(@dza zb1 zb1Var) {
        this.c = zb1Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return this == obj || ((obj instanceof BringIntoViewResponderElement) && t08.areEqual(this.c, ((BringIntoViewResponderElement) obj).c));
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("bringIntoViewResponder");
        ms7Var.getProperties().set("responder", this.c);
    }

    @Override // defpackage.gha
    @dza
    public c create() {
        return new c(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza c cVar) {
        cVar.setResponder(this.c);
    }
}
