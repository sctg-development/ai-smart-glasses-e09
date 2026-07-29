package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.gnb;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.ri8;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class OnPlacedElement extends gha<gnb> {

    @dza
    public final gm6<ri8, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public OnPlacedElement(@dza gm6<? super ri8, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnPlacedElement copy$default(OnPlacedElement onPlacedElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = onPlacedElement.c;
        }
        return onPlacedElement.copy(gm6Var);
    }

    @dza
    public final gm6<ri8, u1h> component1() {
        return this.c;
    }

    @dza
    public final OnPlacedElement copy(@dza gm6<? super ri8, u1h> gm6Var) {
        return new OnPlacedElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnPlacedElement) && t08.areEqual(this.c, ((OnPlacedElement) obj).c);
    }

    @dza
    public final gm6<ri8, u1h> getOnPlaced() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onPlaced");
        ms7Var.getProperties().set("onPlaced", this.c);
    }

    @dza
    public String toString() {
        return "OnPlacedElement(onPlaced=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public gnb create() {
        return new gnb(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza gnb gnbVar) {
        gnbVar.setCallback(this.c);
    }
}
