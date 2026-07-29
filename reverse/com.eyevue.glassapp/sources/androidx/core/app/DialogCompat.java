package androidx.core.app;

import android.app.Dialog;
import android.os.Build;
import android.view.View;
import defpackage.kya;
import defpackage.la4;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
public class DialogCompat {

    @smd(28)
    public static class Api28Impl {
        private Api28Impl() {
        }

        @la4
        public static <T> T requireViewById(Dialog dialog, int i) {
            return (T) dialog.requireViewById(i);
        }
    }

    private DialogCompat() {
    }

    @kya
    public static View requireViewById(@kya Dialog dialog, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (View) Api28Impl.requireViewById(dialog, i);
        }
        View viewFindViewById = dialog.findViewById(i);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Dialog");
    }
}
