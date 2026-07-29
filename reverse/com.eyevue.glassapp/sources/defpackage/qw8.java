package defpackage;

import android.view.View;
import android.widget.ListPopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public final class qw8 {
    private qw8() {
    }

    @Deprecated
    public static View.OnTouchListener createDragToOpenListener(Object obj, View view) {
        return createDragToOpenListener((ListPopupWindow) obj, view);
    }

    @l1b
    public static View.OnTouchListener createDragToOpenListener(@kya ListPopupWindow listPopupWindow, @kya View view) {
        return listPopupWindow.createDragToOpenListener(view);
    }
}
