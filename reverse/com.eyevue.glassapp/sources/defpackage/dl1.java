package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class dl1 {
    public static final int b = 0;

    @dza
    public final c5g a;

    public dl1(@dza c5g c5gVar) {
        this.a = c5gVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl1)) {
            return false;
        }
        c5g c5gVar = this.a;
        dl1 dl1Var = (dl1) obj;
        return t08.areEqual(c5gVar.getText(), dl1Var.a.getText()) && c5gVar.getStyle().hasSameLayoutAffectingAttributes(dl1Var.a.getStyle()) && t08.areEqual(c5gVar.getPlaceholders(), dl1Var.a.getPlaceholders()) && c5gVar.getMaxLines() == dl1Var.a.getMaxLines() && c5gVar.getSoftWrap() == dl1Var.a.getSoftWrap() && w5g.m5003equalsimpl0(c5gVar.m998getOverflowgIe3tQ8(), dl1Var.a.m998getOverflowgIe3tQ8()) && t08.areEqual(c5gVar.getDensity(), dl1Var.a.getDensity()) && c5gVar.getLayoutDirection() == dl1Var.a.getLayoutDirection() && c5gVar.getFontFamilyResolver() == dl1Var.a.getFontFamilyResolver() && ku2.m2962getMaxWidthimpl(c5gVar.m997getConstraintsmsEJaDk()) == ku2.m2962getMaxWidthimpl(dl1Var.a.m997getConstraintsmsEJaDk()) && ku2.m2961getMaxHeightimpl(c5gVar.m997getConstraintsmsEJaDk()) == ku2.m2961getMaxHeightimpl(dl1Var.a.m997getConstraintsmsEJaDk());
    }

    @dza
    public final c5g getTextLayoutInput() {
        return this.a;
    }

    public int hashCode() {
        c5g c5gVar = this.a;
        return (((((((((((((((((((c5gVar.getText().hashCode() * 31) + c5gVar.getStyle().hashCodeLayoutAffectingAttributes$ui_text_release()) * 31) + c5gVar.getPlaceholders().hashCode()) * 31) + c5gVar.getMaxLines()) * 31) + Boolean.hashCode(c5gVar.getSoftWrap())) * 31) + w5g.m5004hashCodeimpl(c5gVar.m998getOverflowgIe3tQ8())) * 31) + c5gVar.getDensity().hashCode()) * 31) + c5gVar.getLayoutDirection().hashCode()) * 31) + c5gVar.getFontFamilyResolver().hashCode()) * 31) + Integer.hashCode(ku2.m2962getMaxWidthimpl(c5gVar.m997getConstraintsmsEJaDk()))) * 31) + Integer.hashCode(ku2.m2961getMaxHeightimpl(c5gVar.m997getConstraintsmsEJaDk()));
    }
}
