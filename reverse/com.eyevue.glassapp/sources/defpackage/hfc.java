package defpackage;

import android.text.Spannable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPlaceholderExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n33#2,6:94\n13579#3,2:100\n*S KotlinDebug\n*F\n+ 1 PlaceholderExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/PlaceholderExtensions_androidKt\n*L\n35#1:94,6\n48#1:100,2\n*E\n"})
public final class hfc {
    /* JADX INFO: renamed from: getSpanUnit--R2X_6o, reason: not valid java name */
    private static final int m2169getSpanUnitR2X_6o(long j) {
        long jM1255getTypeUIouoOA = d7g.m1255getTypeUIouoOA(j);
        f7g.a aVar = f7g.b;
        if (f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1778getSpUIouoOA())) {
            return 0;
        }
        return f7g.m1773equalsimpl0(jM1255getTypeUIouoOA, aVar.m1777getEmUIouoOA()) ? 1 : 2;
    }

    /* JADX INFO: renamed from: getSpanUnit--R2X_6o$annotations, reason: not valid java name */
    private static /* synthetic */ void m2170getSpanUnitR2X_6o$annotations(long j) {
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg, reason: not valid java name */
    private static final int m2171getSpanVerticalAligndo9XGg(int i) {
        lfc.a aVar = lfc.b;
        if (lfc.m3065equalsimpl0(i, aVar.m3069getAboveBaselineJ6kI3mc())) {
            return 0;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3075getTopJ6kI3mc())) {
            return 1;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3070getBottomJ6kI3mc())) {
            return 2;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3071getCenterJ6kI3mc())) {
            return 3;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3074getTextTopJ6kI3mc())) {
            return 4;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3072getTextBottomJ6kI3mc())) {
            return 5;
        }
        if (lfc.m3065equalsimpl0(i, aVar.m3073getTextCenterJ6kI3mc())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    /* JADX INFO: renamed from: getSpanVerticalAlign-do9X-Gg$annotations, reason: not valid java name */
    private static /* synthetic */ void m2172getSpanVerticalAligndo9XGg$annotations(int i) {
    }

    private static final void setPlaceholder(Spannable spannable, efc efcVar, int i, int i2, cz3 cz3Var) {
        for (Object obj : spannable.getSpans(i, i2, yq4.class)) {
            spannable.removeSpan((yq4) obj);
        }
        kaf.setSpan(spannable, new jfc(d7g.m1256getValueimpl(efcVar.m1680getWidthXSAIIZE()), m2169getSpanUnitR2X_6o(efcVar.m1680getWidthXSAIIZE()), d7g.m1256getValueimpl(efcVar.m1678getHeightXSAIIZE()), m2169getSpanUnitR2X_6o(efcVar.m1678getHeightXSAIIZE()), cz3Var.getFontScale() * cz3Var.getDensity(), m2171getSpanVerticalAligndo9XGg(efcVar.m1679getPlaceholderVerticalAlignJ6kI3mc())), i, i2);
    }

    public static final void setPlaceholders(@dza Spannable spannable, @dza List<iz.c<efc>> list, @dza cz3 cz3Var) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            iz.c<efc> cVar = list.get(i);
            setPlaceholder(spannable, cVar.component1(), cVar.component2(), cVar.component3(), cz3Var);
        }
    }
}
