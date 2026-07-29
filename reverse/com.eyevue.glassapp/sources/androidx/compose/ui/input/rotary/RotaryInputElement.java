package androidx.compose.ui.input.rotary;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.xsd;
import defpackage.ysd;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends gha<xsd> {

    @k1b
    public final gm6<ysd, Boolean> c;

    @k1b
    public final gm6<ysd, Boolean> d;

    /* JADX WARN: Multi-variable type inference failed */
    public RotaryInputElement(@k1b gm6<? super ysd, Boolean> gm6Var, @k1b gm6<? super ysd, Boolean> gm6Var2) {
        this.c = gm6Var;
        this.d = gm6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotaryInputElement copy$default(RotaryInputElement rotaryInputElement, gm6 gm6Var, gm6 gm6Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = rotaryInputElement.c;
        }
        if ((i & 2) != 0) {
            gm6Var2 = rotaryInputElement.d;
        }
        return rotaryInputElement.copy(gm6Var, gm6Var2);
    }

    @k1b
    public final gm6<ysd, Boolean> component1() {
        return this.c;
    }

    @k1b
    public final gm6<ysd, Boolean> component2() {
        return this.d;
    }

    @dza
    public final RotaryInputElement copy(@k1b gm6<? super ysd, Boolean> gm6Var, @k1b gm6<? super ysd, Boolean> gm6Var2) {
        return new RotaryInputElement(gm6Var, gm6Var2);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        RotaryInputElement rotaryInputElement = (RotaryInputElement) obj;
        return t08.areEqual(this.c, rotaryInputElement.c) && t08.areEqual(this.d, rotaryInputElement.d);
    }

    @k1b
    public final gm6<ysd, Boolean> getOnPreRotaryScrollEvent() {
        return this.d;
    }

    @k1b
    public final gm6<ysd, Boolean> getOnRotaryScrollEvent() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        gm6<ysd, Boolean> gm6Var = this.c;
        int iHashCode = (gm6Var == null ? 0 : gm6Var.hashCode()) * 31;
        gm6<ysd, Boolean> gm6Var2 = this.d;
        return iHashCode + (gm6Var2 != null ? gm6Var2.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        gm6<ysd, Boolean> gm6Var = this.c;
        if (gm6Var != null) {
            ms7Var.setName("onRotaryScrollEvent");
            ms7Var.getProperties().set("onRotaryScrollEvent", gm6Var);
        }
        gm6<ysd, Boolean> gm6Var2 = this.d;
        if (gm6Var2 != null) {
            ms7Var.setName("onPreRotaryScrollEvent");
            ms7Var.getProperties().set("onPreRotaryScrollEvent", gm6Var2);
        }
    }

    @dza
    public String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.c + ", onPreRotaryScrollEvent=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public xsd create() {
        return new xsd(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza xsd xsdVar) {
        xsdVar.setOnEvent(this.c);
        xsdVar.setOnPreEvent(this.d);
    }
}
