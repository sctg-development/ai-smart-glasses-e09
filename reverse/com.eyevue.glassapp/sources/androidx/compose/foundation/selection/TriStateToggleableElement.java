package androidx.compose.foundation.selection;

import androidx.mediarouter.media.c;
import defpackage.asd;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.ho7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.trg;
import defpackage.u1h;
import defpackage.voa;
import defpackage.ydg;

/* JADX INFO: loaded from: classes.dex */
final class TriStateToggleableElement extends gha<trg> {

    @dza
    public final dm6<u1h> C;

    @dza
    public final ydg c;

    @k1b
    public final voa d;

    @k1b
    public final ho7 e;
    public final boolean f;

    @k1b
    public final asd m;

    public /* synthetic */ TriStateToggleableElement(ydg ydgVar, voa voaVar, ho7 ho7Var, boolean z, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(ydgVar, voaVar, ho7Var, z, asdVar, dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TriStateToggleableElement.class != obj.getClass()) {
            return false;
        }
        TriStateToggleableElement triStateToggleableElement = (TriStateToggleableElement) obj;
        return this.c == triStateToggleableElement.c && t08.areEqual(this.d, triStateToggleableElement.d) && t08.areEqual(this.e, triStateToggleableElement.e) && this.f == triStateToggleableElement.f && t08.areEqual(this.m, triStateToggleableElement.m) && this.C == triStateToggleableElement.C;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        voa voaVar = this.d;
        int iHashCode2 = (iHashCode + (voaVar != null ? voaVar.hashCode() : 0)) * 31;
        ho7 ho7Var = this.e;
        int iHashCode3 = (((iHashCode2 + (ho7Var != null ? ho7Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f)) * 31;
        asd asdVar = this.m;
        return ((iHashCode3 + (asdVar != null ? asd.m768hashCodeimpl(asdVar.m770unboximpl()) : 0)) * 31) + this.C.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("triStateToggleable");
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
        ms7Var.getProperties().set("interactionSource", this.d);
        ms7Var.getProperties().set("indicationNodeFactory", this.e);
        ms7Var.getProperties().set(c.i, Boolean.valueOf(this.f));
        ms7Var.getProperties().set("role", this.m);
        ms7Var.getProperties().set("onClick", this.C);
    }

    private TriStateToggleableElement(ydg ydgVar, voa voaVar, ho7 ho7Var, boolean z, asd asdVar, dm6<u1h> dm6Var) {
        this.c = ydgVar;
        this.d = voaVar;
        this.e = ho7Var;
        this.f = z;
        this.m = asdVar;
        this.C = dm6Var;
    }

    @Override // defpackage.gha
    @dza
    public trg create() {
        return new trg(this.c, this.d, this.e, this.f, this.m, this.C, null);
    }

    @Override // defpackage.gha
    public void update(@dza trg trgVar) {
        trgVar.m4510updateQzZPfjk(this.c, this.d, this.e, this.f, this.m, this.C);
    }
}
