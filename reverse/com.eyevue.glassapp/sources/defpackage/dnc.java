package defpackage;

import android.view.View;
import android.widget.PopupMenu;

/* JADX INFO: loaded from: classes3.dex */
public final class dnc {
    private dnc() {
    }

    @l1b
    public static View.OnTouchListener getDragToOpenListener(@kya Object obj) {
        return ((PopupMenu) obj).getDragToOpenListener();
    }
}
