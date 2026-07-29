package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.l;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.h5g;
import defpackage.i2g;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.n3g;
import defpackage.qc1;
import defpackage.sng;
import defpackage.t08;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class TextFieldCoreModifier extends gha<i2g> {
    public static final int M = 0;

    @dza
    public final qc1 C;
    public final boolean F;

    @dza
    public final l H;

    @dza
    public final xqb L;
    public final boolean c;
    public final boolean d;

    @dza
    public final h5g e;

    @dza
    public final sng f;

    @dza
    public final n3g m;

    public TextFieldCoreModifier(boolean z, boolean z2, @dza h5g h5gVar, @dza sng sngVar, @dza n3g n3gVar, @dza qc1 qc1Var, boolean z3, @dza l lVar, @dza xqb xqbVar) {
        this.c = z;
        this.d = z2;
        this.e = h5gVar;
        this.f = sngVar;
        this.m = n3gVar;
        this.C = qc1Var;
        this.F = z3;
        this.H = lVar;
        this.L = xqbVar;
    }

    private final boolean component1() {
        return this.c;
    }

    private final boolean component2() {
        return this.d;
    }

    private final h5g component3() {
        return this.e;
    }

    private final sng component4() {
        return this.f;
    }

    private final n3g component5() {
        return this.m;
    }

    private final qc1 component6() {
        return this.C;
    }

    private final boolean component7() {
        return this.F;
    }

    private final l component8() {
        return this.H;
    }

    private final xqb component9() {
        return this.L;
    }

    @dza
    public final TextFieldCoreModifier copy(boolean z, boolean z2, @dza h5g h5gVar, @dza sng sngVar, @dza n3g n3gVar, @dza qc1 qc1Var, boolean z3, @dza l lVar, @dza xqb xqbVar) {
        return new TextFieldCoreModifier(z, z2, h5gVar, sngVar, n3gVar, qc1Var, z3, lVar, xqbVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldCoreModifier)) {
            return false;
        }
        TextFieldCoreModifier textFieldCoreModifier = (TextFieldCoreModifier) obj;
        return this.c == textFieldCoreModifier.c && this.d == textFieldCoreModifier.d && t08.areEqual(this.e, textFieldCoreModifier.e) && t08.areEqual(this.f, textFieldCoreModifier.f) && t08.areEqual(this.m, textFieldCoreModifier.m) && t08.areEqual(this.C, textFieldCoreModifier.C) && this.F == textFieldCoreModifier.F && t08.areEqual(this.H, textFieldCoreModifier.H) && this.L == textFieldCoreModifier.L;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.c) * 31) + Boolean.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.m.hashCode()) * 31) + this.C.hashCode()) * 31) + Boolean.hashCode(this.F)) * 31) + this.H.hashCode()) * 31) + this.L.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @dza
    public String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.c + ", isDragHovered=" + this.d + ", textLayoutState=" + this.e + ", textFieldState=" + this.f + ", textFieldSelectionState=" + this.m + ", cursorBrush=" + this.C + ", writeable=" + this.F + ", scrollState=" + this.H + ", orientation=" + this.L + ')';
    }

    @Override // defpackage.gha
    @dza
    public i2g create() {
        return new i2g(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L);
    }

    @Override // defpackage.gha
    public void update(@dza i2g i2gVar) {
        i2gVar.updateNode(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L);
    }
}
