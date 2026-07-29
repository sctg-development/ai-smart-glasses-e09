package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class iad extends ex3 implements aha, sn2 {
    public static final int j1 = 8;

    @dza
    public had g1;

    @dza
    public final cad h1;

    @dza
    public final zga i1;

    public static final class a extends ah8 implements gm6<hg4, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(hg4 hg4Var) {
            invoke2(hg4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza hg4 hg4Var) {
            ng4.dragAndDropRequestPermission(iad.this, hg4Var);
        }
    }

    public iad(@dza had hadVar) {
        this.g1 = hadVar;
        wm4 wm4Var = new wm4(this);
        this.h1 = wm4Var;
        this.i1 = bha.modifierLocalMapOf(rtg.to(ead.getModifierLocalReceiveContent(), wm4Var));
        a(fad.ReceiveContentDragAndDropNode(wm4Var, new a()));
    }

    @Override // defpackage.aha
    @dza
    public zga getProvidedValues() {
        return this.i1;
    }

    @dza
    public final had getReceiveContentListener() {
        return this.g1;
    }

    public final void setReceiveContentListener(@dza had hadVar) {
        this.g1 = hadVar;
    }

    public final void updateNode(@dza had hadVar) {
        this.g1 = hadVar;
    }
}
