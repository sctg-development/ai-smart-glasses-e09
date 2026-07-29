package androidx.compose.ui.input.pointer;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.gkc;
import defpackage.hkc;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class PointerHoverIconModifierElement extends gha<gkc> {
    public static final int e = 0;

    @dza
    public final hkc c;
    public final boolean d;

    public /* synthetic */ PointerHoverIconModifierElement(hkc hkcVar, boolean z, int i, oo3 oo3Var) {
        this(hkcVar, (i & 2) != 0 ? false : z);
    }

    public static /* synthetic */ PointerHoverIconModifierElement copy$default(PointerHoverIconModifierElement pointerHoverIconModifierElement, hkc hkcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            hkcVar = pointerHoverIconModifierElement.c;
        }
        if ((i & 2) != 0) {
            z = pointerHoverIconModifierElement.d;
        }
        return pointerHoverIconModifierElement.copy(hkcVar, z);
    }

    @dza
    public final hkc component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    @dza
    public final PointerHoverIconModifierElement copy(@dza hkc hkcVar, boolean z) {
        return new PointerHoverIconModifierElement(hkcVar, z);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) obj;
        return t08.areEqual(this.c, pointerHoverIconModifierElement.c) && this.d == pointerHoverIconModifierElement.d;
    }

    @dza
    public final hkc getIcon() {
        return this.c;
    }

    public final boolean getOverrideDescendants() {
        return this.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.c.hashCode() * 31) + Boolean.hashCode(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("pointerHoverIcon");
        ms7Var.getProperties().set("icon", this.c);
        ms7Var.getProperties().set("overrideDescendants", Boolean.valueOf(this.d));
    }

    @dza
    public String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.c + ", overrideDescendants=" + this.d + ')';
    }

    public PointerHoverIconModifierElement(@dza hkc hkcVar, boolean z) {
        this.c = hkcVar;
        this.d = z;
    }

    @Override // defpackage.gha
    @dza
    public gkc create() {
        return new gkc(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza gkc gkcVar) {
        gkcVar.setIcon(this.c);
        gkcVar.setOverrideDescendants(this.d);
    }
}
