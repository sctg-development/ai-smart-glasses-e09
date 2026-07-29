package androidx.compose.foundation;

import defpackage.bc6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends gha<bc6> {

    @k1b
    public final voa c;

    public FocusableElement(@k1b voa voaVar) {
        this.c = voaVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusableElement) && t08.areEqual(this.c, ((FocusableElement) obj).c);
    }

    @Override // defpackage.gha
    public int hashCode() {
        voa voaVar = this.c;
        if (voaVar != null) {
            return voaVar.hashCode();
        }
        return 0;
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("focusable");
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.TRUE);
        ms7Var.getProperties().set("interactionSource", this.c);
    }

    @Override // defpackage.gha
    @dza
    public bc6 create() {
        return new bc6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza bc6 bc6Var) {
        bc6Var.update(this.c);
    }
}
