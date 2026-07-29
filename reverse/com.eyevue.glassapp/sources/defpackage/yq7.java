package defpackage;

import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface yq7 {
    void onConnectionClosed(@dza fcd fcdVar);

    void onEditCommands(@dza List<? extends go4> list);

    /* JADX INFO: renamed from: onImeAction-KlQnJC8 */
    void mo1725onImeActionKlQnJC8(int i);

    void onKeyEvent(@dza KeyEvent keyEvent);

    void onRequestCursorAnchorInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);
}
