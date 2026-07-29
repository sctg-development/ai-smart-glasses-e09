package androidx.compose.ui.focus;

import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class FocusRestorerElement extends gha<p> {

    @k1b
    public final dm6<l> c;

    public FocusRestorerElement(@k1b dm6<l> dm6Var) {
        this.c = dm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FocusRestorerElement copy$default(FocusRestorerElement focusRestorerElement, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = focusRestorerElement.c;
        }
        return focusRestorerElement.copy(dm6Var);
    }

    @k1b
    public final dm6<l> component1() {
        return this.c;
    }

    @dza
    public final FocusRestorerElement copy(@k1b dm6<l> dm6Var) {
        return new FocusRestorerElement(dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRestorerElement) && t08.areEqual(this.c, ((FocusRestorerElement) obj).c);
    }

    @k1b
    public final dm6<l> getOnRestoreFailed() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        dm6<l> dm6Var = this.c;
        if (dm6Var == null) {
            return 0;
        }
        return dm6Var.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("focusRestorer");
        ms7Var.getProperties().set("onRestoreFailed", this.c);
    }

    @dza
    public String toString() {
        return "FocusRestorerElement(onRestoreFailed=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public p create() {
        return new p(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza p pVar) {
        pVar.setOnRestoreFailed(this.c);
    }
}
