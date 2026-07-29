package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.kb6;
import defpackage.lb6;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends gha<kb6> {

    @dza
    public final lb6 c;

    public FocusPropertiesElement(@dza lb6 lb6Var) {
        this.c = lb6Var;
    }

    public static /* synthetic */ FocusPropertiesElement copy$default(FocusPropertiesElement focusPropertiesElement, lb6 lb6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            lb6Var = focusPropertiesElement.c;
        }
        return focusPropertiesElement.copy(lb6Var);
    }

    @dza
    public final lb6 component1() {
        return this.c;
    }

    @dza
    public final FocusPropertiesElement copy(@dza lb6 lb6Var) {
        return new FocusPropertiesElement(lb6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && t08.areEqual(this.c, ((FocusPropertiesElement) obj).c);
    }

    @dza
    public final lb6 getScope() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("focusProperties");
        ms7Var.getProperties().set("scope", this.c);
    }

    @dza
    public String toString() {
        return "FocusPropertiesElement(scope=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public kb6 create() {
        return new kb6(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza kb6 kb6Var) {
        kb6Var.setFocusPropertiesScope(this.c);
    }
}
