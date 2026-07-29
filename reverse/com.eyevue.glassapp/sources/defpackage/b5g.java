package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b5g {
    /* JADX INFO: renamed from: canReuse-7_7YC6M, reason: not valid java name */
    public static final boolean m872canReuse7_7YC6M(@dza d5g d5gVar, @dza iz izVar, @dza s6g s6gVar, @dza List<iz.c<efc>> list, int i, boolean z, int i2, @dza cz3 cz3Var, @dza ti8 ti8Var, @dza lc6.b bVar, long j) {
        c5g layoutInput = d5gVar.getLayoutInput();
        if (d5gVar.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() || !t08.areEqual(layoutInput.getText(), izVar) || !layoutInput.getStyle().hasSameLayoutAffectingAttributes(s6gVar) || !t08.areEqual(layoutInput.getPlaceholders(), list) || layoutInput.getMaxLines() != i || layoutInput.getSoftWrap() != z || !w5g.m5003equalsimpl0(layoutInput.m998getOverflowgIe3tQ8(), i2) || !t08.areEqual(layoutInput.getDensity(), cz3Var) || layoutInput.getLayoutDirection() != ti8Var || !t08.areEqual(layoutInput.getFontFamilyResolver(), bVar) || ku2.m2964getMinWidthimpl(j) != ku2.m2964getMinWidthimpl(layoutInput.m997getConstraintsmsEJaDk())) {
            return false;
        }
        if (z || w5g.m5003equalsimpl0(i2, w5g.b.m5011getEllipsisgIe3tQ8())) {
            return ku2.m2962getMaxWidthimpl(j) == ku2.m2962getMaxWidthimpl(layoutInput.m997getConstraintsmsEJaDk()) && ku2.m2961getMaxHeightimpl(j) == ku2.m2961getMaxHeightimpl(layoutInput.m997getConstraintsmsEJaDk());
        }
        return true;
    }
}
