package androidx.compose.ui.layout;

import defpackage.amb;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.ri8;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends gha<amb> {

    @dza
    public final gm6<ri8, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public OnGloballyPositionedElement(@dza gm6<? super ri8, u1h> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnGloballyPositionedElement) && this.c == ((OnGloballyPositionedElement) obj).c;
    }

    @dza
    public final gm6<ri8, u1h> getOnGloballyPositioned() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onGloballyPositioned");
        ms7Var.getProperties().set("onGloballyPositioned", this.c);
    }

    @Override // defpackage.gha
    @dza
    public amb create() {
        return new amb(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza amb ambVar) {
        ambVar.setCallback(this.c);
    }
}
