package defpackage;

import androidx.compose.foundation.layout.k;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,722:1\n33#2,4:723\n38#2:728\n33#2,6:730\n33#2,4:737\n38#2:742\n26#3:727\n26#3:729\n26#3:736\n26#3:741\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n*L\n431#1:723,4\n431#1:728\n456#1:730,6\n484#1:737,4\n484#1:742\n438#1:727\n441#1:729\n481#1:736\n492#1:741\n*E\n"})
public final class ttd {
    @k1b
    public static final k getCrossAxisAlignment(@k1b wtd wtdVar) {
        if (wtdVar != null) {
            return wtdVar.getCrossAxisAlignment();
        }
        return null;
    }

    public static final boolean getFill(@k1b wtd wtdVar) {
        if (wtdVar != null) {
            return wtdVar.getFill();
        }
        return true;
    }

    @k1b
    public static final wtd getRowColumnParentData(@dza l08 l08Var) {
        Object parentData = l08Var.getParentData();
        if (parentData instanceof wtd) {
            return (wtd) parentData;
        }
        return null;
    }

    public static final float getWeight(@k1b wtd wtdVar) {
        if (wtdVar != null) {
            return wtdVar.getWeight();
        }
        return 0.0f;
    }

    private static final int intrinsicCrossAxisSize(List<? extends l08> list, wm6<? super l08, ? super Integer, Integer> wm6Var, wm6<? super l08, ? super Integer, Integer> wm6Var2, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            l08 l08Var = list.get(i3);
            float weight = getWeight(getRowColumnParentData(l08Var));
            if (weight == 0.0f) {
                int iMin2 = Math.min(wm6Var.invoke(l08Var, Integer.MAX_VALUE).intValue(), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, wm6Var2.invoke(l08Var, Integer.valueOf(iMin2)).intValue());
            } else if (weight > 0.0f) {
                f += weight;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            l08 l08Var2 = list.get(i4);
            float weight2 = getWeight(getRowColumnParentData(l08Var2));
            if (weight2 > 0.0f) {
                iMax = Math.max(iMax, wm6Var2.invoke(l08Var2, Integer.valueOf(iRound != Integer.MAX_VALUE ? Math.round(iRound * weight2) : Integer.MAX_VALUE)).intValue());
            }
        }
        return iMax;
    }

    private static final int intrinsicMainAxisSize(List<? extends l08> list, wm6<? super l08, ? super Integer, Integer> wm6Var, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            l08 l08Var = list.get(i4);
            float weight = getWeight(getRowColumnParentData(l08Var));
            int iIntValue = wm6Var.invoke(l08Var, Integer.valueOf(i)).intValue();
            if (weight == 0.0f) {
                i3 += iIntValue;
            } else if (weight > 0.0f) {
                f += weight;
                iMax = Math.max(iMax, Math.round(iIntValue / weight));
            }
        }
        return Math.round(iMax * f) + i3 + ((list.size() - 1) * i2);
    }

    public static final boolean isRelative(@k1b wtd wtdVar) {
        k crossAxisAlignment = getCrossAxisAlignment(wtdVar);
        if (crossAxisAlignment != null) {
            return crossAxisAlignment.isRelative$foundation_layout_release();
        }
        return false;
    }

    @k1b
    public static final wtd getRowColumnParentData(@dza t tVar) {
        Object parentData = tVar.getParentData();
        if (parentData instanceof wtd) {
            return (wtd) parentData;
        }
        return null;
    }
}
