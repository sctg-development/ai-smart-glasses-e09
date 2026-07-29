package androidx.compose.foundation;

import defpackage.asd;
import defpackage.dm6;
import defpackage.dza;
import defpackage.g02;
import defpackage.gha;
import defpackage.ho7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends gha<g02> {

    @dza
    public final dm6<u1h> C;

    @k1b
    public final voa c;

    @k1b
    public final ho7 d;
    public final boolean e;

    @k1b
    public final String f;

    @k1b
    public final asd m;

    public /* synthetic */ ClickableElement(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(voaVar, ho7Var, z, str, asdVar, dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return t08.areEqual(this.c, clickableElement.c) && t08.areEqual(this.d, clickableElement.d) && this.e == clickableElement.e && t08.areEqual(this.f, clickableElement.f) && t08.areEqual(this.m, clickableElement.m) && this.C == clickableElement.C;
    }

    @Override // defpackage.gha
    public int hashCode() {
        voa voaVar = this.c;
        int iHashCode = (voaVar != null ? voaVar.hashCode() : 0) * 31;
        ho7 ho7Var = this.d;
        int iHashCode2 = (((iHashCode + (ho7Var != null ? ho7Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.e)) * 31;
        String str = this.f;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        asd asdVar = this.m;
        return ((iHashCode3 + (asdVar != null ? asd.m768hashCodeimpl(asdVar.m770unboximpl()) : 0)) * 31) + this.C.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("clickable");
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.e));
        ms7Var.getProperties().set("onClick", this.C);
        ms7Var.getProperties().set("onClickLabel", this.f);
        ms7Var.getProperties().set("role", this.m);
        ms7Var.getProperties().set("interactionSource", this.c);
        ms7Var.getProperties().set("indicationNodeFactory", this.d);
    }

    private ClickableElement(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6<u1h> dm6Var) {
        this.c = voaVar;
        this.d = ho7Var;
        this.e = z;
        this.f = str;
        this.m = asdVar;
        this.C = dm6Var;
    }

    @Override // defpackage.gha
    @dza
    public g02 create() {
        return new g02(this.c, this.d, this.e, this.f, this.m, this.C, null);
    }

    @Override // defpackage.gha
    public void update(@dza g02 g02Var) {
        g02Var.m1914updateQzZPfjk(this.c, this.d, this.e, this.f, this.m, this.C);
    }
}
