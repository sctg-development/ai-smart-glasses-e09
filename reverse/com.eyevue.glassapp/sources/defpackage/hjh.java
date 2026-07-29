package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "ViewTreeViewModelKt")
public final class hjh {
    @qz3(level = uz3.HIDDEN, message = "Replaced by View.findViewTreeViewModelStoreOwner in ViewTreeViewModelStoreOwner", replaceWith = @bkd(expression = "View.findViewTreeViewModelStoreOwner", imports = {"androidx.lifecycle.ViewTreeViewModelStoreOwner"}))
    public static final /* synthetic */ uhh findViewTreeViewModelStoreOwner(View view) {
        t08.checkNotNullParameter(view, "view");
        return ijh.get(view);
    }
}
