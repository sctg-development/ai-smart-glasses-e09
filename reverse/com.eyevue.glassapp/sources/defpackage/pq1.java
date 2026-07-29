package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes.dex */
public interface pq1 {
    ColorStateList getBackgroundColor(oq1 oq1Var);

    float getElevation(oq1 oq1Var);

    float getMaxElevation(oq1 oq1Var);

    float getMinHeight(oq1 oq1Var);

    float getMinWidth(oq1 oq1Var);

    float getRadius(oq1 oq1Var);

    void initStatic();

    void initialize(oq1 oq1Var, Context context, ColorStateList colorStateList, float f, float f2, float f3);

    void onCompatPaddingChanged(oq1 oq1Var);

    void onPreventCornerOverlapChanged(oq1 oq1Var);

    void setBackgroundColor(oq1 oq1Var, @l1b ColorStateList colorStateList);

    void setElevation(oq1 oq1Var, float f);

    void setMaxElevation(oq1 oq1Var, float f);

    void setRadius(oq1 oq1Var, float f);

    void updatePadding(oq1 oq1Var);
}
