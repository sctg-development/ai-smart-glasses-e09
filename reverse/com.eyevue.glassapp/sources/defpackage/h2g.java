package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldCoreModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,627:1\n702#2:628\n148#3:629\n*S KotlinDebug\n*F\n+ 1 TextFieldCoreModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldCoreModifierKt\n*L\n587#1:628\n581#1:629\n*E\n"})
public final class h2g {
    public static final float a = yf4.m5426constructorimpl(2);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ocd getCursorRectInScroller(cz3 cz3Var, ocd ocdVar, boolean z, int i) {
        return ocd.copy$default(ocdVar, z ? i - ocdVar.getRight() : ocdVar.getLeft(), 0.0f, (z ? i - ocdVar.getRight() : ocdVar.getLeft()) + cz3Var.mo642roundToPx0680j_4(a), 0.0f, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSpecified(qc1 qc1Var) {
        return ((qc1Var instanceof p8f) && ((p8f) qc1Var).m3828getValue0d7_KjU() == 16) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float roundToNext(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return f;
        }
        return (float) (f > 0.0f ? Math.ceil(f) : Math.floor(f));
    }
}
