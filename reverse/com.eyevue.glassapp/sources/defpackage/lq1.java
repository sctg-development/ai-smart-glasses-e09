package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public class lq1 implements pq1 {
    private etd getCardBackground(oq1 oq1Var) {
        return (etd) oq1Var.getCardBackground();
    }

    @Override // defpackage.pq1
    public ColorStateList getBackgroundColor(oq1 oq1Var) {
        return getCardBackground(oq1Var).getColor();
    }

    @Override // defpackage.pq1
    public float getElevation(oq1 oq1Var) {
        return oq1Var.getCardView().getElevation();
    }

    @Override // defpackage.pq1
    public float getMaxElevation(oq1 oq1Var) {
        return getCardBackground(oq1Var).a();
    }

    @Override // defpackage.pq1
    public float getMinHeight(oq1 oq1Var) {
        return getRadius(oq1Var) * 2.0f;
    }

    @Override // defpackage.pq1
    public float getMinWidth(oq1 oq1Var) {
        return getRadius(oq1Var) * 2.0f;
    }

    @Override // defpackage.pq1
    public float getRadius(oq1 oq1Var) {
        return getCardBackground(oq1Var).getRadius();
    }

    @Override // defpackage.pq1
    public void initStatic() {
    }

    @Override // defpackage.pq1
    public void initialize(oq1 oq1Var, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        oq1Var.setCardBackground(new etd(colorStateList, f));
        View cardView = oq1Var.getCardView();
        cardView.setClipToOutline(true);
        cardView.setElevation(f2);
        setMaxElevation(oq1Var, f3);
    }

    @Override // defpackage.pq1
    public void onCompatPaddingChanged(oq1 oq1Var) {
        setMaxElevation(oq1Var, getMaxElevation(oq1Var));
    }

    @Override // defpackage.pq1
    public void onPreventCornerOverlapChanged(oq1 oq1Var) {
        setMaxElevation(oq1Var, getMaxElevation(oq1Var));
    }

    @Override // defpackage.pq1
    public void setBackgroundColor(oq1 oq1Var, @l1b ColorStateList colorStateList) {
        getCardBackground(oq1Var).setColor(colorStateList);
    }

    @Override // defpackage.pq1
    public void setElevation(oq1 oq1Var, float f) {
        oq1Var.getCardView().setElevation(f);
    }

    @Override // defpackage.pq1
    public void setMaxElevation(oq1 oq1Var, float f) {
        getCardBackground(oq1Var).b(f, oq1Var.getUseCompatPadding(), oq1Var.getPreventCornerOverlap());
        updatePadding(oq1Var);
    }

    @Override // defpackage.pq1
    public void setRadius(oq1 oq1Var, float f) {
        getCardBackground(oq1Var).c(f);
    }

    @Override // defpackage.pq1
    public void updatePadding(oq1 oq1Var) {
        if (!oq1Var.getUseCompatPadding()) {
            oq1Var.setShadowPadding(0, 0, 0, 0);
            return;
        }
        float maxElevation = getMaxElevation(oq1Var);
        float radius = getRadius(oq1Var);
        int iCeil = (int) Math.ceil(ftd.a(maxElevation, radius, oq1Var.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(ftd.b(maxElevation, radius, oq1Var.getPreventCornerOverlap()));
        oq1Var.setShadowPadding(iCeil, iCeil2, iCeil, iCeil2);
    }
}
