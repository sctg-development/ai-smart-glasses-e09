package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,349:1\n26#2:350\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n*L\n304#1:350\n*E\n"})
public final class s1g {
    public static final int ceilToIntPx(float f) {
        return Math.round((float) Math.ceil(f));
    }

    @dza
    /* JADX INFO: renamed from: updateTextDelegate-rm0N8CA, reason: not valid java name */
    public static final q1g m4254updateTextDelegaterm0N8CA(@dza q1g q1gVar, @dza iz izVar, @dza s6g s6gVar, @dza cz3 cz3Var, @dza lc6.b bVar, boolean z, int i, int i2, int i3, @dza List<iz.c<efc>> list) {
        if (t08.areEqual(q1gVar.getText(), izVar) && t08.areEqual(q1gVar.getStyle(), s6gVar) && q1gVar.getSoftWrap() == z) {
            if (w5g.m5003equalsimpl0(q1gVar.m3904getOverflowgIe3tQ8(), i)) {
                if (q1gVar.getMaxLines() == i2) {
                    if (q1gVar.getMinLines() == i3 && t08.areEqual(q1gVar.getDensity(), cz3Var)) {
                        if (t08.areEqual(q1gVar.getPlaceholders(), list) && q1gVar.getFontFamilyResolver() == bVar) {
                            return q1gVar;
                        }
                    }
                }
            }
        }
        return new q1g(izVar, s6gVar, i2, i3, z, i, cz3Var, bVar, list, null);
    }
}
