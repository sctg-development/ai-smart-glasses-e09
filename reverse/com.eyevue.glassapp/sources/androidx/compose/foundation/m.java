package androidx.compose.foundation;

import android.os.Build;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.ri8;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSystemGestureExclusion.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemGestureExclusion.android.kt\nandroidx/compose/foundation/SystemGestureExclusionKt\n*L\n1#1,111:1\n66#1:112\n66#1:113\n*S KotlinDebug\n*F\n+ 1 SystemGestureExclusion.android.kt\nandroidx/compose/foundation/SystemGestureExclusionKt\n*L\n42#1:112\n59#1:113\n*E\n"})
@fb8(name = "SystemGestureExclusionKt")
public final class m {
    @smd(29)
    private static final androidx.compose.ui.e excludeFromSystemGestureQ(gm6<? super ri8, ocd> gm6Var) {
        return new ExcludeFromSystemGestureElement(gm6Var);
    }

    @dza
    public static final androidx.compose.ui.e systemGestureExclusion(@dza androidx.compose.ui.e eVar) {
        return Build.VERSION.SDK_INT < 29 ? eVar : eVar.then(new ExcludeFromSystemGestureElement(null));
    }

    @dza
    public static final androidx.compose.ui.e systemGestureExclusion(@dza androidx.compose.ui.e eVar, @dza gm6<? super ri8, ocd> gm6Var) {
        return Build.VERSION.SDK_INT < 29 ? eVar : eVar.then(new ExcludeFromSystemGestureElement(gm6Var));
    }
}
