package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,425:1\n42#2,7:426\n1#3:433\n305#4,6:434\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/ScopedGraphicsContext\n*L\n200#1:426,7\n218#1:434,6\n*E\n"})
public final class j8e implements ex6 {

    @k1b
    public ppa<gx6> a;

    @k1b
    public ex6 b;

    @Override // defpackage.ex6
    @dza
    public gx6 createGraphicsLayer() {
        ex6 ex6Var = this.b;
        if (!(ex6Var != null)) {
            op7.throwIllegalStateException("GraphicsContext not provided");
        }
        gx6 gx6VarCreateGraphicsLayer = ex6Var.createGraphicsLayer();
        ppa<gx6> ppaVar = this.a;
        if (ppaVar == null) {
            this.a = j3b.mutableObjectListOf(gx6VarCreateGraphicsLayer);
        } else {
            ppaVar.add(gx6VarCreateGraphicsLayer);
        }
        return gx6VarCreateGraphicsLayer;
    }

    @k1b
    public final ex6 getGraphicsContext() {
        return this.b;
    }

    @Override // defpackage.ex6
    public void releaseGraphicsLayer(@dza gx6 gx6Var) {
        ex6 ex6Var = this.b;
        if (ex6Var != null) {
            ex6Var.releaseGraphicsLayer(gx6Var);
        }
    }

    public final void releaseGraphicsLayers() {
        ppa<gx6> ppaVar = this.a;
        if (ppaVar != null) {
            Object[] objArr = ppaVar.a;
            int i = ppaVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                releaseGraphicsLayer((gx6) objArr[i2]);
            }
            ppaVar.clear();
        }
    }

    public final void setGraphicsContext(@k1b ex6 ex6Var) {
        releaseGraphicsLayers();
        this.b = ex6Var;
    }
}
