package androidx.compose.foundation;

import defpackage.dza;
import defpackage.ec6;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.ri8;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class FocusedBoundsObserverElement extends gha<ec6> {

    @dza
    public final gm6<ri8, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FocusedBoundsObserverElement(@dza gm6<? super ri8, u1h> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        FocusedBoundsObserverElement focusedBoundsObserverElement = obj instanceof FocusedBoundsObserverElement ? (FocusedBoundsObserverElement) obj : null;
        return focusedBoundsObserverElement != null && this.c == focusedBoundsObserverElement.c;
    }

    @dza
    public final gm6<ri8, u1h> getOnPositioned() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onFocusedBoundsChanged");
        ms7Var.getProperties().set("onPositioned", this.c);
    }

    @Override // defpackage.gha
    @dza
    public ec6 create() {
        return new ec6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza ec6 ec6Var) {
        ec6Var.setOnPositioned(this.c);
    }
}
