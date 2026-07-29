package androidx.compose.foundation;

import defpackage.asd;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.h02;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class ClickableSemanticsElement extends gha<h02> {

    @dza
    public final dm6<u1h> C;
    public final boolean c;

    @k1b
    public final asd d;

    @k1b
    public final String e;

    @k1b
    public final dm6<u1h> f;

    @k1b
    public final String m;

    public /* synthetic */ ClickableSemanticsElement(boolean z, asd asdVar, String str, dm6 dm6Var, String str2, dm6 dm6Var2, oo3 oo3Var) {
        this(z, asdVar, str, dm6Var, str2, dm6Var2);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickableSemanticsElement)) {
            return false;
        }
        ClickableSemanticsElement clickableSemanticsElement = (ClickableSemanticsElement) obj;
        return this.c == clickableSemanticsElement.c && t08.areEqual(this.d, clickableSemanticsElement.d) && t08.areEqual(this.e, clickableSemanticsElement.e) && this.f == clickableSemanticsElement.f && t08.areEqual(this.m, clickableSemanticsElement.m) && this.C == clickableSemanticsElement.C;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.c) * 31;
        asd asdVar = this.d;
        int iHashCode2 = (iHashCode + (asdVar != null ? asdVar.hashCode() : 0)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        dm6<u1h> dm6Var = this.f;
        int iHashCode4 = (iHashCode3 + (dm6Var != null ? dm6Var.hashCode() : 0)) * 31;
        String str2 = this.m;
        return ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.C.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    private ClickableSemanticsElement(boolean z, asd asdVar, String str, dm6<u1h> dm6Var, String str2, dm6<u1h> dm6Var2) {
        this.c = z;
        this.d = asdVar;
        this.e = str;
        this.f = dm6Var;
        this.m = str2;
        this.C = dm6Var2;
    }

    @Override // defpackage.gha
    @dza
    public h02 create() {
        return new h02(this.c, this.m, this.d, this.C, this.e, this.f, null);
    }

    @Override // defpackage.gha
    public void update(@dza h02 h02Var) {
        h02Var.m2121updateUMe6uN4(this.c, this.m, this.d, this.C, this.e, this.f);
    }
}
