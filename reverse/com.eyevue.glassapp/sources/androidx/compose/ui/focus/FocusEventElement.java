package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.qb6;
import defpackage.t08;
import defpackage.u1h;
import defpackage.xa6;

/* JADX INFO: loaded from: classes.dex */
final class FocusEventElement extends gha<xa6> {

    @dza
    public final gm6<qb6, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public FocusEventElement(@dza gm6<? super qb6, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FocusEventElement copy$default(FocusEventElement focusEventElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = focusEventElement.c;
        }
        return focusEventElement.copy(gm6Var);
    }

    @dza
    public final gm6<qb6, u1h> component1() {
        return this.c;
    }

    @dza
    public final FocusEventElement copy(@dza gm6<? super qb6, u1h> gm6Var) {
        return new FocusEventElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusEventElement) && t08.areEqual(this.c, ((FocusEventElement) obj).c);
    }

    @dza
    public final gm6<qb6, u1h> getOnFocusEvent() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onFocusEvent");
        ms7Var.getProperties().set("onFocusEvent", this.c);
    }

    @dza
    public String toString() {
        return "FocusEventElement(onFocusEvent=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public xa6 create() {
        return new xa6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza xa6 xa6Var) {
        xa6Var.setOnFocusEvent(this.c);
    }
}
