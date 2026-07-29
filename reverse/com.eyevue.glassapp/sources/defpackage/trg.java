package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class trg extends g02 {

    @dza
    public ydg B1;

    public /* synthetic */ trg(ydg ydgVar, voa voaVar, ho7 ho7Var, boolean z, asd asdVar, dm6 dm6Var, oo3 oo3Var) {
        this(ydgVar, voaVar, ho7Var, z, asdVar, dm6Var);
    }

    @Override // defpackage.p0
    public void applyAdditionalSemantics(@dza dfe dfeVar) {
        afe.setToggleableState(dfeVar, this.B1);
    }

    /* JADX INFO: renamed from: update-QzZPfjk, reason: not valid java name */
    public final void m4510updateQzZPfjk(@dza ydg ydgVar, @k1b voa voaVar, @k1b ho7 ho7Var, boolean z, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        if (this.B1 != ydgVar) {
            this.B1 = ydgVar;
            ree.invalidateSemantics(this);
        }
        super.m1914updateQzZPfjk(voaVar, ho7Var, z, (String) null, asdVar, dm6Var);
    }

    private trg(ydg ydgVar, voa voaVar, ho7 ho7Var, boolean z, asd asdVar, dm6<u1h> dm6Var) {
        super(voaVar, ho7Var, z, null, asdVar, dm6Var, null);
        this.B1 = ydgVar;
    }
}
