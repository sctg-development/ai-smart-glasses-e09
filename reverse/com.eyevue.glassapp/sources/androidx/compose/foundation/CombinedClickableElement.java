package androidx.compose.foundation;

import defpackage.asd;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.ho7;
import defpackage.k1b;
import defpackage.lb2;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.voa;

/* JADX INFO: loaded from: classes.dex */
final class CombinedClickableElement extends gha<lb2> {

    @dza
    public final dm6<u1h> C;

    @k1b
    public final String F;

    @k1b
    public final dm6<u1h> H;

    @k1b
    public final dm6<u1h> L;

    @k1b
    public final voa c;

    @k1b
    public final ho7 d;
    public final boolean e;

    @k1b
    public final String f;

    @k1b
    public final asd m;

    public /* synthetic */ CombinedClickableElement(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6 dm6Var, String str2, dm6 dm6Var2, dm6 dm6Var3, oo3 oo3Var) {
        this(voaVar, ho7Var, z, str, asdVar, dm6Var, str2, dm6Var2, dm6Var3);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return t08.areEqual(this.c, combinedClickableElement.c) && t08.areEqual(this.d, combinedClickableElement.d) && this.e == combinedClickableElement.e && t08.areEqual(this.f, combinedClickableElement.f) && t08.areEqual(this.m, combinedClickableElement.m) && this.C == combinedClickableElement.C && t08.areEqual(this.F, combinedClickableElement.F) && this.H == combinedClickableElement.H && this.L == combinedClickableElement.L;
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
        int iM768hashCodeimpl = (((iHashCode3 + (asdVar != null ? asd.m768hashCodeimpl(asdVar.m770unboximpl()) : 0)) * 31) + this.C.hashCode()) * 31;
        String str2 = this.F;
        int iHashCode4 = (iM768hashCodeimpl + (str2 != null ? str2.hashCode() : 0)) * 31;
        dm6<u1h> dm6Var = this.H;
        int iHashCode5 = (iHashCode4 + (dm6Var != null ? dm6Var.hashCode() : 0)) * 31;
        dm6<u1h> dm6Var2 = this.L;
        return iHashCode5 + (dm6Var2 != null ? dm6Var2.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("combinedClickable");
        ms7Var.getProperties().set("indicationNodeFactory", this.d);
        ms7Var.getProperties().set("interactionSource", this.c);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.e));
        ms7Var.getProperties().set("onClickLabel", this.f);
        ms7Var.getProperties().set("role", this.m);
        ms7Var.getProperties().set("onClick", this.C);
        ms7Var.getProperties().set("onDoubleClick", this.L);
        ms7Var.getProperties().set("onLongClick", this.H);
        ms7Var.getProperties().set("onLongClickLabel", this.F);
    }

    private CombinedClickableElement(voa voaVar, ho7 ho7Var, boolean z, String str, asd asdVar, dm6<u1h> dm6Var, String str2, dm6<u1h> dm6Var2, dm6<u1h> dm6Var3) {
        this.c = voaVar;
        this.d = ho7Var;
        this.e = z;
        this.f = str;
        this.m = asdVar;
        this.C = dm6Var;
        this.F = str2;
        this.H = dm6Var2;
        this.L = dm6Var3;
    }

    @Override // defpackage.gha
    @dza
    public lb2 create() {
        return new lb2(this.C, this.F, this.H, this.L, this.c, this.d, this.e, this.f, this.m, null);
    }

    @Override // defpackage.gha
    public void update(@dza lb2 lb2Var) {
        lb2Var.mo2569updatenSzSaCc(this.C, this.F, this.H, this.L, this.c, this.d, this.e, this.f, this.m);
    }
}
