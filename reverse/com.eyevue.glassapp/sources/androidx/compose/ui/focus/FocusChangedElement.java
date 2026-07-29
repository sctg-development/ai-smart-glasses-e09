package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.qb6;
import defpackage.t08;
import defpackage.ta6;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends gha<ta6> {

    @dza
    public final gm6<qb6, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FocusChangedElement(@dza gm6<? super qb6, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FocusChangedElement copy$default(FocusChangedElement focusChangedElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = focusChangedElement.c;
        }
        return focusChangedElement.copy(gm6Var);
    }

    @dza
    public final gm6<qb6, u1h> component1() {
        return this.c;
    }

    @dza
    public final FocusChangedElement copy(@dza gm6<? super qb6, u1h> gm6Var) {
        return new FocusChangedElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && t08.areEqual(this.c, ((FocusChangedElement) obj).c);
    }

    @dza
    public final gm6<qb6, u1h> getOnFocusChanged() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onFocusChanged");
        ms7Var.getProperties().set("onFocusChanged", this.c);
    }

    @dza
    public String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public ta6 create() {
        return new ta6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza ta6 ta6Var) {
        ta6Var.setOnFocusChanged(this.c);
    }
}
