package androidx.compose.foundation.relocation;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u55;
import defpackage.vb1;
import defpackage.yb1;

/* JADX INFO: loaded from: classes.dex */
@u55
final class BringIntoViewRequesterElement extends gha<yb1> {

    @dza
    public final vb1 c;

    public BringIntoViewRequesterElement(@dza vb1 vb1Var) {
        this.c = vb1Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return this == obj || ((obj instanceof BringIntoViewRequesterElement) && t08.areEqual(this.c, ((BringIntoViewRequesterElement) obj).c));
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("bringIntoViewRequester");
        ms7Var.getProperties().set("bringIntoViewRequester", this.c);
    }

    @Override // defpackage.gha
    @dza
    public yb1 create() {
        return new yb1(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza yb1 yb1Var) {
        yb1Var.updateRequester(this.c);
    }
}
