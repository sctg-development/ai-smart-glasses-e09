package androidx.compose.foundation.text.input.internal;

import defpackage.ddf;
import defpackage.dza;
import defpackage.ef8;
import defpackage.gha;
import defpackage.h5g;
import defpackage.k1b;
import defpackage.m2g;
import defpackage.ms7;
import defpackage.n3g;
import defpackage.nr7;
import defpackage.sng;
import defpackage.t08;
import defpackage.voa;
import defpackage.ye8;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class TextFieldDecoratorModifier extends gha<m2g> {
    public static final int N = 0;
    public final boolean C;

    @dza
    public final ef8 F;

    @k1b
    public final ye8 H;
    public final boolean L;

    @dza
    public final voa M;

    @dza
    public final sng c;

    @dza
    public final h5g d;

    @dza
    public final n3g e;

    @k1b
    public final nr7 f;
    public final boolean m;

    public TextFieldDecoratorModifier(@dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, @k1b nr7 nr7Var, boolean z, boolean z2, @dza ef8 ef8Var, @k1b ye8 ye8Var, boolean z3, @dza voa voaVar) {
        this.c = sngVar;
        this.d = h5gVar;
        this.e = n3gVar;
        this.f = nr7Var;
        this.m = z;
        this.C = z2;
        this.F = ef8Var;
        this.H = ye8Var;
        this.L = z3;
        this.M = voaVar;
    }

    private final sng component1() {
        return this.c;
    }

    private final voa component10() {
        return this.M;
    }

    private final h5g component2() {
        return this.d;
    }

    private final n3g component3() {
        return this.e;
    }

    private final nr7 component4() {
        return this.f;
    }

    private final boolean component5() {
        return this.m;
    }

    private final boolean component6() {
        return this.C;
    }

    private final ef8 component7() {
        return this.F;
    }

    private final ye8 component8() {
        return this.H;
    }

    private final boolean component9() {
        return this.L;
    }

    @dza
    public final TextFieldDecoratorModifier copy(@dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, @k1b nr7 nr7Var, boolean z, boolean z2, @dza ef8 ef8Var, @k1b ye8 ye8Var, boolean z3, @dza voa voaVar) {
        return new TextFieldDecoratorModifier(sngVar, h5gVar, n3gVar, nr7Var, z, z2, ef8Var, ye8Var, z3, voaVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldDecoratorModifier)) {
            return false;
        }
        TextFieldDecoratorModifier textFieldDecoratorModifier = (TextFieldDecoratorModifier) obj;
        return t08.areEqual(this.c, textFieldDecoratorModifier.c) && t08.areEqual(this.d, textFieldDecoratorModifier.d) && t08.areEqual(this.e, textFieldDecoratorModifier.e) && t08.areEqual(this.f, textFieldDecoratorModifier.f) && this.m == textFieldDecoratorModifier.m && this.C == textFieldDecoratorModifier.C && t08.areEqual(this.F, textFieldDecoratorModifier.F) && t08.areEqual(this.H, textFieldDecoratorModifier.H) && this.L == textFieldDecoratorModifier.L && t08.areEqual(this.M, textFieldDecoratorModifier.M);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        nr7 nr7Var = this.f;
        int iHashCode2 = (((((((iHashCode + (nr7Var == null ? 0 : nr7Var.hashCode())) * 31) + Boolean.hashCode(this.m)) * 31) + Boolean.hashCode(this.C)) * 31) + this.F.hashCode()) * 31;
        ye8 ye8Var = this.H;
        return ((((iHashCode2 + (ye8Var != null ? ye8Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.L)) * 31) + this.M.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @dza
    public String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.c + ", textLayoutState=" + this.d + ", textFieldSelectionState=" + this.e + ", filter=" + this.f + ", enabled=" + this.m + ", readOnly=" + this.C + ", keyboardOptions=" + this.F + ", keyboardActionHandler=" + this.H + ", singleLine=" + this.L + ", interactionSource=" + this.M + ')';
    }

    @Override // defpackage.gha
    @dza
    public m2g create() {
        return new m2g(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M);
    }

    @Override // defpackage.gha
    public void update(@dza m2g m2gVar) {
        m2gVar.updateNode(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M);
    }
}
