package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "ViewKt")
public final class zgh {
    @qz3(level = uz3.HIDDEN, message = "Replaced by View.findViewTreeLifecycleOwner() from lifecycle module", replaceWith = @bkd(expression = "findViewTreeLifecycleOwner()", imports = {"androidx.lifecycle.findViewTreeLifecycleOwner"}))
    public static final /* synthetic */ js8 findViewTreeLifecycleOwner(View view) {
        t08.checkNotNullParameter(view, "view");
        return gjh.get(view);
    }
}
