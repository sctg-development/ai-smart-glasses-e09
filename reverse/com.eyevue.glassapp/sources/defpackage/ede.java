package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ede extends g02 {
    public boolean B1;

    public /* synthetic */ ede(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(z, voaVar, ho7Var, z2, asdVar, dm6Var);
    }

    @Override // defpackage.p0
    public void applyAdditionalSemantics(@dza dfe dfeVar) {
        afe.setSelected(dfeVar, this.B1);
    }

    /* JADX INFO: renamed from: update-QzZPfjk, reason: not valid java name */
    public final void m1661updateQzZPfjk(boolean z, @k1b voa voaVar, @k1b ho7 ho7Var, boolean z2, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        if (this.B1 != z) {
            this.B1 = z;
            ree.invalidateSemantics(this);
        }
        super.m1914updateQzZPfjk(voaVar, ho7Var, z2, (String) null, asdVar, dm6Var);
    }

    private ede(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, dm6<u1h> dm6Var) {
        super(voaVar, ho7Var, z2, null, asdVar, dm6Var, null);
        this.B1 = z;
    }
}
