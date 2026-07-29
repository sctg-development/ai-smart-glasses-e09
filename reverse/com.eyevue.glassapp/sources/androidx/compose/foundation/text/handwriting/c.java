package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.y;
import androidx.compose.ui.e;
import defpackage.dm6;
import defpackage.dza;
import defpackage.p9f;
import defpackage.unf;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,223:1\n148#2:224\n148#2:225\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingKt\n*L\n221#1:224\n222#1:225\n*E\n"})
public final class c {
    public static final float a = yf4.m5426constructorimpl(40);
    public static final float b = yf4.m5426constructorimpl(10);

    public static final float getHandwritingBoundsHorizontalOffset() {
        return b;
    }

    public static final float getHandwritingBoundsVerticalOffset() {
        return a;
    }

    @dza
    public static final e stylusHandwriting(@dza e eVar, boolean z, @dza dm6<Boolean> dm6Var) {
        return (z && unf.isStylusHandwritingSupported()) ? y.m428paddingVpY3zN4(eVar.then(new StylusHandwritingElementWithNegativePadding(dm6Var)), b, a) : eVar;
    }
}
