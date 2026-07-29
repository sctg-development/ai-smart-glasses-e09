package defpackage;

import android.view.View;
import androidx.savedstate.a;

/* JADX INFO: loaded from: classes3.dex */
public final class ahh {
    @qz3(level = uz3.HIDDEN, message = "Replaced by View.findViewTreeSavedStateRegistryOwner() from savedstate module", replaceWith = @bkd(expression = "findViewTreeSavedStateRegistryOwner()", imports = {"androidx.savedstate.findViewTreeSavedStateRegistryOwner"}))
    public static final /* synthetic */ m3e findViewTreeSavedStateRegistryOwner(View view) {
        t08.checkNotNullParameter(view, "<this>");
        return a.get(view);
    }
}
