package androidx.compose.ui.semantics;

import defpackage.ddf;
import defpackage.dfe;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.j03;
import defpackage.k1b;
import defpackage.mee;
import defpackage.ms7;
import defpackage.oee;
import defpackage.pee;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ClearAndSetSemanticsElement extends gha<j03> implements oee {
    public static final int d = 0;

    @dza
    public final gm6<dfe, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public ClearAndSetSemanticsElement(@dza gm6<? super dfe, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClearAndSetSemanticsElement copy$default(ClearAndSetSemanticsElement clearAndSetSemanticsElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = clearAndSetSemanticsElement.c;
        }
        return clearAndSetSemanticsElement.copy(gm6Var);
    }

    @dza
    public final gm6<dfe, u1h> component1() {
        return this.c;
    }

    @dza
    public final ClearAndSetSemanticsElement copy(@dza gm6<? super dfe, u1h> gm6Var) {
        return new ClearAndSetSemanticsElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClearAndSetSemanticsElement) && t08.areEqual(this.c, ((ClearAndSetSemanticsElement) obj).c);
    }

    @dza
    public final gm6<dfe, u1h> getProperties() {
        return this.c;
    }

    @Override // defpackage.oee
    @dza
    public mee getSemanticsConfiguration() {
        mee meeVar = new mee();
        meeVar.setMergingSemanticsOfDescendants(false);
        meeVar.setClearingSemantics(true);
        this.c.invoke(meeVar);
        return meeVar;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("clearAndSetSemantics");
        pee.addSemanticsPropertiesFrom(ms7Var, getSemanticsConfiguration());
    }

    @dza
    public String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public j03 create() {
        return new j03(false, true, this.c);
    }

    @Override // defpackage.gha
    public void update(@dza j03 j03Var) {
        j03Var.setProperties(this.c);
    }
}
