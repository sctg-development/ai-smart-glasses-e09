package androidx.compose.foundation.selection;

import androidx.mediarouter.media.c;
import defpackage.asd;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ede;
import defpackage.gha;
import defpackage.ho7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
final class SelectableElement extends gha<ede> {

    @dza
    public final dm6<u1h> C;
    public final boolean c;

    @k1b
    public final voa d;

    @k1b
    public final ho7 e;
    public final boolean f;

    @k1b
    public final asd m;

    public /* synthetic */ SelectableElement(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(z, voaVar, ho7Var, z2, asdVar, dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.c == selectableElement.c && t08.areEqual(this.d, selectableElement.d) && t08.areEqual(this.e, selectableElement.e) && this.f == selectableElement.f && t08.areEqual(this.m, selectableElement.m) && this.C == selectableElement.C;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.c) * 31;
        voa voaVar = this.d;
        int iHashCode2 = (iHashCode + (voaVar != null ? voaVar.hashCode() : 0)) * 31;
        ho7 ho7Var = this.e;
        int iHashCode3 = (((iHashCode2 + (ho7Var != null ? ho7Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f)) * 31;
        asd asdVar = this.m;
        return ((iHashCode3 + (asdVar != null ? asd.m768hashCodeimpl(asdVar.m770unboximpl()) : 0)) * 31) + this.C.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("selectable");
        ms7Var.getProperties().set("selected", Boolean.valueOf(this.c));
        ms7Var.getProperties().set("interactionSource", this.d);
        ms7Var.getProperties().set("indicationNodeFactory", this.e);
        ms7Var.getProperties().set(c.i, Boolean.valueOf(this.f));
        ms7Var.getProperties().set("role", this.m);
        ms7Var.getProperties().set("onClick", this.C);
    }

    private SelectableElement(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, dm6<u1h> dm6Var) {
        this.c = z;
        this.d = voaVar;
        this.e = ho7Var;
        this.f = z2;
        this.m = asdVar;
        this.C = dm6Var;
    }

    @Override // defpackage.gha
    @dza
    public ede create() {
        return new ede(this.c, this.d, this.e, this.f, this.m, this.C, null);
    }

    @Override // defpackage.gha
    public void update(@dza ede edeVar) {
        edeVar.m1661updateQzZPfjk(this.c, this.d, this.e, this.f, this.m, this.C);
    }
}
