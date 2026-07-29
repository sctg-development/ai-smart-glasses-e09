package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k08;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicHeightElement extends gha<k08> {

    @dza
    public final p08 c;
    public final boolean d;

    @dza
    public final gm6<ms7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public IntrinsicHeightElement(@dza p08 p08Var, boolean z, @dza gm6<? super ms7, u1h> gm6Var) {
        this.c = p08Var;
        this.d = z;
        this.e = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        IntrinsicHeightElement intrinsicHeightElement = obj instanceof IntrinsicHeightElement ? (IntrinsicHeightElement) obj : null;
        if (intrinsicHeightElement == null) {
            return false;
        }
        return this.c == intrinsicHeightElement.c && this.d == intrinsicHeightElement.d;
    }

    public final boolean getEnforceIncoming() {
        return this.d;
    }

    @dza
    public final p08 getHeight() {
        return this.c;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.e;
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
    public k08 create() {
        return new k08(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza k08 k08Var) {
        k08Var.setHeight(this.c);
        k08Var.setEnforceIncoming(this.d);
    }
}
