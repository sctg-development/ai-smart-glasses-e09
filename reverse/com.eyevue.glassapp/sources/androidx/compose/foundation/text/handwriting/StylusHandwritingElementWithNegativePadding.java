package androidx.compose.foundation.text.handwriting;

import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.tnf;

/* JADX INFO: loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends gha<tnf> {

    @dza
    public final dm6<Boolean> c;

    public StylusHandwritingElementWithNegativePadding(@dza dm6<Boolean> dm6Var) {
        this.c = dm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StylusHandwritingElementWithNegativePadding copy$default(StylusHandwritingElementWithNegativePadding stylusHandwritingElementWithNegativePadding, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = stylusHandwritingElementWithNegativePadding.c;
        }
        return stylusHandwritingElementWithNegativePadding.copy(dm6Var);
    }

    @dza
    public final dm6<Boolean> component1() {
        return this.c;
    }

    @dza
    public final StylusHandwritingElementWithNegativePadding copy(@dza dm6<Boolean> dm6Var) {
        return new StylusHandwritingElementWithNegativePadding(dm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && t08.areEqual(this.c, ((StylusHandwritingElementWithNegativePadding) obj).c);
    }

    @dza
    public final dm6<Boolean> getOnHandwritingSlopExceeded() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("stylusHandwriting");
        ms7Var.getProperties().set("onHandwritingSlopExceeded", this.c);
    }

    @dza
    public String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public tnf create() {
        return new tnf(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza tnf tnfVar) {
        tnfVar.setOnHandwritingSlopExceeded(this.c);
    }
}
