package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p08;
import defpackage.s08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends gha<s08> {

    @dza
    public final p08 c;
    public final boolean d;

    @dza
    public final gm6<ms7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public IntrinsicWidthElement(@dza p08 p08Var, boolean z, @dza gm6<? super ms7, u1h> gm6Var) {
        this.c = p08Var;
        this.d = z;
        this.e = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicWidthElement intrinsicWidthElement = obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null;
        if (intrinsicWidthElement == null) {
            return false;
        }
        return this.c == intrinsicWidthElement.c && this.d == intrinsicWidthElement.d;
    }

    public final boolean getEnforceIncoming() {
        return this.d;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.e;
    }

    @dza
    public final p08 getWidth() {
        return this.c;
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
    public s08 create() {
        return new s08(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza s08 s08Var) {
        s08Var.setWidth(this.c);
        s08Var.setEnforceIncoming(this.d);
    }
}
