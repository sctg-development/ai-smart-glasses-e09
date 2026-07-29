package androidx.compose.foundation.text.input.internal;

import defpackage.dr8;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.k3g;
import defpackage.ms7;
import defpackage.t08;
import defpackage.uq8;
import defpackage.xq8;

/* JADX INFO: loaded from: classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends gha<uq8> {

    @dza
    public final xq8 c;

    @dza
    public final dr8 d;

    @dza
    public final k3g e;

    public LegacyAdaptingPlatformTextInputModifier(@dza xq8 xq8Var, @dza dr8 dr8Var, @dza k3g k3gVar) {
        this.c = xq8Var;
        this.d = dr8Var;
        this.e = k3gVar;
    }

    public static /* synthetic */ LegacyAdaptingPlatformTextInputModifier copy$default(LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier, xq8 xq8Var, dr8 dr8Var, k3g k3gVar, int i, Object obj) {
        if ((i & 1) != 0) {
            xq8Var = legacyAdaptingPlatformTextInputModifier.c;
        }
        if ((i & 2) != 0) {
            dr8Var = legacyAdaptingPlatformTextInputModifier.d;
        }
        if ((i & 4) != 0) {
            k3gVar = legacyAdaptingPlatformTextInputModifier.e;
        }
        return legacyAdaptingPlatformTextInputModifier.copy(xq8Var, dr8Var, k3gVar);
    }

    @dza
    public final xq8 component1() {
        return this.c;
    }

    @dza
    public final dr8 component2() {
        return this.d;
    }

    @dza
    public final k3g component3() {
        return this.e;
    }

    @dza
    public final LegacyAdaptingPlatformTextInputModifier copy(@dza xq8 xq8Var, @dza dr8 dr8Var, @dza k3g k3gVar) {
        return new LegacyAdaptingPlatformTextInputModifier(xq8Var, dr8Var, k3gVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return t08.areEqual(this.c, legacyAdaptingPlatformTextInputModifier.c) && t08.areEqual(this.d, legacyAdaptingPlatformTextInputModifier.d) && t08.areEqual(this.e, legacyAdaptingPlatformTextInputModifier.e);
    }

    @dza
    public final dr8 getLegacyTextFieldState() {
        return this.d;
    }

    @dza
    public final xq8 getServiceAdapter() {
        return this.c;
    }

    @dza
    public final k3g getTextFieldSelectionManager() {
        return this.e;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @dza
    public String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.c + ", legacyTextFieldState=" + this.d + ", textFieldSelectionManager=" + this.e + ')';
    }

    @Override // defpackage.gha
    @dza
    public uq8 create() {
        return new uq8(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza uq8 uq8Var) {
        uq8Var.setServiceAdapter(this.c);
        uq8Var.setLegacyTextFieldState(this.d);
        uq8Var.setTextFieldSelectionManager(this.e);
    }
}
