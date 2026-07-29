package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes4.dex */
public class wp9 {
    public static final int[] a = {R.attr.theme, com.google.android.material.R.attr.theme};
    public static final int[] b = {com.google.android.material.R.attr.materialThemeOverlay};

    private wp9() {
    }

    @qnf
    private static int obtainAndroidThemeOverlayId(@kya Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    @qnf
    private static int obtainMaterialThemeOverlayId(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @kya
    public static Context wrap(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        int iObtainMaterialThemeOverlayId = obtainMaterialThemeOverlayId(context, attributeSet, i, i2);
        boolean z = (context instanceof cy2) && ((cy2) context).getThemeResId() == iObtainMaterialThemeOverlayId;
        if (iObtainMaterialThemeOverlayId == 0 || z) {
            return context;
        }
        cy2 cy2Var = new cy2(context, iObtainMaterialThemeOverlayId);
        int iObtainAndroidThemeOverlayId = obtainAndroidThemeOverlayId(context, attributeSet);
        if (iObtainAndroidThemeOverlayId != 0) {
            cy2Var.getTheme().applyStyle(iObtainAndroidThemeOverlayId, true);
        }
        return cy2Var;
    }
}
