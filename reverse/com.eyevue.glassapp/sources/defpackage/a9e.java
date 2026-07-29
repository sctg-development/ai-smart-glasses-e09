package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a9e {

    @p9f({"SMAP\nScrollIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollIntoViewRequester.kt\nandroidx/compose/foundation/relocation/ScrollIntoView__ScrollIntoViewRequesterKt$scrollIntoView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
    public static final class a extends ah8 implements dm6<ocd> {
        public final /* synthetic */ ocd a;
        public final /* synthetic */ ri8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ocd ocdVar, ri8 ri8Var) {
            super(0);
            this.a = ocdVar;
            this.b = ri8Var;
        }

        @Override // defpackage.dm6
        @k1b
        public final ocd invoke() {
            ocd ocdVar = this.a;
            if (ocdVar != null) {
                return ocdVar;
            }
            ri8 ri8Var = this.b;
            if (!ri8Var.isAttached()) {
                ri8Var = null;
            }
            if (ri8Var != null) {
                return c4f.m994toRectuvyYCjk(yu7.m5556toSizeozmzZPI(ri8Var.mo1626getSizeYbymL2g()));
            }
            return null;
        }
    }

    @k1b
    public static final Object scrollIntoView(@dza ww3 ww3Var, @k1b ocd ocdVar, @dza uy2<? super u1h> uy2Var) {
        Object objBringChildIntoView;
        if (!ww3Var.getNode().isAttached()) {
            return u1h.a;
        }
        ri8 ri8VarRequireLayoutCoordinates = xw3.requireLayoutCoordinates(ww3Var);
        tb1 tb1VarFindBringIntoViewParent = xb1.findBringIntoViewParent(ww3Var);
        return (tb1VarFindBringIntoViewParent != null && (objBringChildIntoView = tb1VarFindBringIntoViewParent.bringChildIntoView(ri8VarRequireLayoutCoordinates, new a(ocdVar, ri8VarRequireLayoutCoordinates), uy2Var)) == w08.getCOROUTINE_SUSPENDED()) ? objBringChildIntoView : u1h.a;
    }

    public static /* synthetic */ Object scrollIntoView$default(ww3 ww3Var, ocd ocdVar, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            ocdVar = null;
        }
        return z8e.scrollIntoView(ww3Var, ocdVar, uy2Var);
    }
}
