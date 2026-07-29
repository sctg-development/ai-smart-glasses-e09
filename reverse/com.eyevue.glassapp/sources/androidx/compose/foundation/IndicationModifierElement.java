package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gha;
import defpackage.go7;
import defpackage.ho7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.ww7;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends gha<go7> {

    @dza
    public final ww7 c;

    @dza
    public final ho7 d;

    public IndicationModifierElement(@dza ww7 ww7Var, @dza ho7 ho7Var) {
        this.c = ww7Var;
        this.d = ho7Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return t08.areEqual(this.c, indicationModifierElement.c) && t08.areEqual(this.d, indicationModifierElement.d);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.c.hashCode() * 31) + this.d.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("indication");
        ms7Var.getProperties().set("interactionSource", this.c);
        ms7Var.getProperties().set("indication", this.d);
    }

    @Override // defpackage.gha
    @dza
    public go7 create() {
        return new go7(this.d.create(this.c));
    }

    @Override // defpackage.gha
    public void update(@dza go7 go7Var) {
        go7Var.update(this.d.create(this.c));
    }
}
