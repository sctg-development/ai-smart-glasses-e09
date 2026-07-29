package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.om;
import defpackage.t08;
import defpackage.u1h;
import defpackage.va1;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends gha<va1> {

    @dza
    public final om c;
    public final boolean d;

    @dza
    public final gm6<ms7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public BoxChildDataElement(@dza om omVar, boolean z, @dza gm6<? super ms7, u1h> gm6Var) {
        this.c = omVar;
        this.d = z;
        this.e = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return t08.areEqual(this.c, boxChildDataElement.c) && this.d == boxChildDataElement.d;
    }

    @dza
    public final om getAlignment() {
        return this.c;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.e;
    }

    public final boolean getMatchParentSize() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.c.hashCode() * 31) + Boolean.hashCode(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        this.e.invoke(ms7Var);
    }

    @Override // defpackage.gha
    @dza
    public va1 create() {
        return new va1(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza va1 va1Var) {
        va1Var.setAlignment(this.c);
        va1Var.setMatchParentSize(this.d);
    }
}
