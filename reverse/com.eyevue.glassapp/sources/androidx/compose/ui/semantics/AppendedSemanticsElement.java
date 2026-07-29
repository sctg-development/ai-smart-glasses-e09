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
public final class AppendedSemanticsElement extends gha<j03> implements oee {
    public static final int e = 0;
    public final boolean c;

    @dza
    public final gm6<dfe, u1h> d;

    /* JADX WARN: Multi-variable type inference failed */
    public AppendedSemanticsElement(boolean z, @dza gm6<? super dfe, u1h> gm6Var) {
        this.c = z;
        this.d = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppendedSemanticsElement copy$default(AppendedSemanticsElement appendedSemanticsElement, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = appendedSemanticsElement.c;
        }
        if ((i & 2) != 0) {
            gm6Var = appendedSemanticsElement.d;
        }
        return appendedSemanticsElement.copy(z, gm6Var);
    }

    public final boolean component1() {
        return this.c;
    }

    @dza
    public final gm6<dfe, u1h> component2() {
        return this.d;
    }

    @dza
    public final AppendedSemanticsElement copy(boolean z, @dza gm6<? super dfe, u1h> gm6Var) {
        return new AppendedSemanticsElement(z, gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.c == appendedSemanticsElement.c && t08.areEqual(this.d, appendedSemanticsElement.d);
    }

    public final boolean getMergeDescendants() {
        return this.c;
    }

    @dza
    public final gm6<dfe, u1h> getProperties() {
        return this.d;
    }

    @Override // defpackage.oee
    @dza
    public mee getSemanticsConfiguration() {
        mee meeVar = new mee();
        meeVar.setMergingSemanticsOfDescendants(this.c);
        this.d.invoke(meeVar);
        return meeVar;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (Boolean.hashCode(this.c) * 31) + this.d.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("semantics");
        ms7Var.getProperties().set("mergeDescendants", Boolean.valueOf(this.c));
        pee.addSemanticsPropertiesFrom(ms7Var, getSemanticsConfiguration());
    }

    @dza
    public String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.c + ", properties=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public j03 create() {
        return new j03(this.c, false, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza j03 j03Var) {
        j03Var.setMergeDescendants(this.c);
        j03Var.setProperties(this.d);
    }
}
