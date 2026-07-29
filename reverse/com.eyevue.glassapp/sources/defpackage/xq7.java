package defpackage;

import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
public interface xq7 {
    void onConnectionClosed(@dza gcd gcdVar);

    void onEditCommands(@dza List<? extends go4> list);

    /* JADX INFO: renamed from: onImeAction-KlQnJC8 */
    void mo3909onImeActionKlQnJC8(int i);

    void onKeyEvent(@dza KeyEvent keyEvent);

    void onRequestCursorAnchorInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);
}
