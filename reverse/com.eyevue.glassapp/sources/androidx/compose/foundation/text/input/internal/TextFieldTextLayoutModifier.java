package androidx.compose.foundation.text.input.internal;

import defpackage.cz3;
import defpackage.d5g;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.h5g;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.s6g;
import defpackage.sng;
import defpackage.t08;
import defpackage.u1h;
import defpackage.u3g;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class TextFieldTextLayoutModifier extends gha<u3g> {
    public static final int C = 0;

    @dza
    public final h5g c;

    @dza
    public final sng d;

    @dza
    public final s6g e;
    public final boolean f;

    @k1b
    public final wm6<cz3, dm6<d5g>, u1h> m;

    /* JADX WARN: Multi-variable type inference failed */
    public TextFieldTextLayoutModifier(@dza h5g h5gVar, @dza sng sngVar, @dza s6g s6gVar, boolean z, @k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var) {
        this.c = h5gVar;
        this.d = sngVar;
        this.e = s6gVar;
        this.f = z;
        this.m = wm6Var;
    }

    private final h5g component1() {
        return this.c;
    }

    private final sng component2() {
        return this.d;
    }

    private final s6g component3() {
        return this.e;
    }

    private final boolean component4() {
        return this.f;
    }

    private final wm6<cz3, dm6<d5g>, u1h> component5() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextFieldTextLayoutModifier copy$default(TextFieldTextLayoutModifier textFieldTextLayoutModifier, h5g h5gVar, sng sngVar, s6g s6gVar, boolean z, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            h5gVar = textFieldTextLayoutModifier.c;
        }
        if ((i & 2) != 0) {
            sngVar = textFieldTextLayoutModifier.d;
        }
        sng sngVar2 = sngVar;
        if ((i & 4) != 0) {
            s6gVar = textFieldTextLayoutModifier.e;
        }
        s6g s6gVar2 = s6gVar;
        if ((i & 8) != 0) {
            z = textFieldTextLayoutModifier.f;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            wm6Var = textFieldTextLayoutModifier.m;
        }
        return textFieldTextLayoutModifier.copy(h5gVar, sngVar2, s6gVar2, z2, wm6Var);
    }

    @dza
    public final TextFieldTextLayoutModifier copy(@dza h5g h5gVar, @dza sng sngVar, @dza s6g s6gVar, boolean z, @k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var) {
        return new TextFieldTextLayoutModifier(h5gVar, sngVar, s6gVar, z, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldTextLayoutModifier)) {
            return false;
        }
        TextFieldTextLayoutModifier textFieldTextLayoutModifier = (TextFieldTextLayoutModifier) obj;
        return t08.areEqual(this.c, textFieldTextLayoutModifier.c) && t08.areEqual(this.d, textFieldTextLayoutModifier.d) && t08.areEqual(this.e, textFieldTextLayoutModifier.e) && this.f == textFieldTextLayoutModifier.f && t08.areEqual(this.m, textFieldTextLayoutModifier.m);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + Boolean.hashCode(this.f)) * 31;
        wm6<cz3, dm6<d5g>, u1h> wm6Var = this.m;
        return iHashCode + (wm6Var == null ? 0 : wm6Var.hashCode());
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    @dza
    public String toString() {
        return "TextFieldTextLayoutModifier(textLayoutState=" + this.c + ", textFieldState=" + this.d + ", textStyle=" + this.e + ", singleLine=" + this.f + ", onTextLayout=" + this.m + ')';
    }

    @Override // defpackage.gha
    @dza
    public u3g create() {
        return new u3g(this.c, this.d, this.e, this.f, this.m);
    }

    @Override // defpackage.gha
    public void update(@dza u3g u3gVar) {
        u3gVar.updateNode(this.c, this.d, this.e, this.f, this.m);
    }
}
