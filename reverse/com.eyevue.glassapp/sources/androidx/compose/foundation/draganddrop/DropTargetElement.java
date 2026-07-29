package androidx.compose.foundation.draganddrop;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.hg4;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.qg4;
import defpackage.rg4;
import defpackage.t08;
import defpackage.u55;

/* JADX INFO: loaded from: classes.dex */
@u55
final class DropTargetElement extends gha<rg4> {

    @dza
    public final gm6<hg4, Boolean> c;

    @dza
    public final qg4 d;

    /* JADX WARN: Multi-variable type inference failed */
    public DropTargetElement(@dza gm6<? super hg4, Boolean> gm6Var, @dza qg4 qg4Var) {
        this.c = gm6Var;
        this.d = qg4Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropTargetElement)) {
            return false;
        }
        DropTargetElement dropTargetElement = (DropTargetElement) obj;
        return t08.areEqual(this.d, dropTargetElement.d) && this.c == dropTargetElement.c;
    }

    @dza
    public final gm6<hg4, Boolean> getShouldStartDragAndDrop() {
        return this.c;
    }

    @dza
    public final qg4 getTarget() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.d.hashCode() * 31) + this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("dropTarget");
        ms7Var.getProperties().set("target", this.d);
        ms7Var.getProperties().set("shouldStartDragAndDrop", this.c);
    }

    @Override // defpackage.gha
    @dza
    public rg4 create() {
        return new rg4(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza rg4 rg4Var) {
        rg4Var.update(this.c, this.d);
    }
}
