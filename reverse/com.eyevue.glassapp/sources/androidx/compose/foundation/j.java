package androidx.compose.foundation;

import android.os.Build;
import defpackage.dza;
import defpackage.gm6;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.ri8;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPreferKeepClear.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferKeepClear.android.kt\nandroidx/compose/foundation/PreferKeepClear_androidKt\n*L\n1#1,112:1\n67#1:113\n67#1:114\n*S KotlinDebug\n*F\n+ 1 PreferKeepClear.android.kt\nandroidx/compose/foundation/PreferKeepClear_androidKt\n*L\n41#1:113\n60#1:114\n*E\n"})
public final class j {
    @dza
    public static final androidx.compose.ui.e preferKeepClear(@dza androidx.compose.ui.e eVar) {
        return Build.VERSION.SDK_INT < 33 ? eVar : eVar.then(new PreferKeepClearElement(null));
    }

    @smd(33)
    private static final androidx.compose.ui.e preferKeepClearT(gm6<? super ri8, ocd> gm6Var) {
        return new PreferKeepClearElement(gm6Var);
    }

    @dza
    public static final androidx.compose.ui.e preferKeepClear(@dza androidx.compose.ui.e eVar, @dza gm6<? super ri8, ocd> gm6Var) {
        return Build.VERSION.SDK_INT < 33 ? eVar : eVar.then(new PreferKeepClearElement(gm6Var));
    }
}
