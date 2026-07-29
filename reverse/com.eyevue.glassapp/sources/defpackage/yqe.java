package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class yqe {
    @nrf({"ApplySharedPref"})
    public static final void edit(@dza SharedPreferences sharedPreferences, boolean z, @dza gm6<? super SharedPreferences.Editor, u1h> gm6Var) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        gm6Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        gm6Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
