package androidx.compose.ui.input.nestedscroll;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.ota;
import defpackage.pta;
import defpackage.sta;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends gha<sta> {

    @dza
    public final ota c;

    @k1b
    public final pta d;

    public NestedScrollElement(@dza ota otaVar, @k1b pta ptaVar) {
        this.c = otaVar;
        this.d = ptaVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return t08.areEqual(nestedScrollElement.c, this.c) && t08.areEqual(nestedScrollElement.d, this.d);
    }

    @dza
    public final ota getConnection() {
        return this.c;
    }

    @k1b
    public final pta getDispatcher() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        pta ptaVar = this.d;
        return iHashCode + (ptaVar != null ? ptaVar.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("nestedScroll");
        ms7Var.getProperties().set("connection", this.c);
        ms7Var.getProperties().set("dispatcher", this.d);
    }

    @Override // defpackage.gha
    @dza
    public sta create() {
        return new sta(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza sta staVar) {
        staVar.updateNode$ui_release(this.c, this.d);
    }
}
