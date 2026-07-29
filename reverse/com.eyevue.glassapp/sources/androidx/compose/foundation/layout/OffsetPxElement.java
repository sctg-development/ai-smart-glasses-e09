package androidx.compose.foundation.layout;

import defpackage.cz3;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.tib;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class OffsetPxElement extends gha<tib> {

    @dza
    public final gm6<cz3, gu7> c;
    public final boolean d;

    @dza
    public final gm6<ms7, u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public OffsetPxElement(@dza gm6<? super cz3, gu7> gm6Var, boolean z, @dza gm6<? super ms7, u1h> gm6Var2) {
        this.c = gm6Var;
        this.d = z;
        this.e = gm6Var2;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetPxElement offsetPxElement = obj instanceof OffsetPxElement ? (OffsetPxElement) obj : null;
        if (offsetPxElement == null) {
            return false;
        }
        return this.c == offsetPxElement.c && this.d == offsetPxElement.d;
    }

    @dza
    public final gm6<ms7, u1h> getInspectorInfo() {
        return this.e;
    }

    @dza
    public final gm6<cz3, gu7> getOffset() {
        return this.c;
    }

    public final boolean getRtlAware() {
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

    @dza
    public String toString() {
        return "OffsetPxModifier(offset=" + this.c + ", rtlAware=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public tib create() {
        return new tib(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza tib tibVar) {
        tibVar.setOffset(this.c);
        tibVar.setRtlAware(this.d);
    }
}
