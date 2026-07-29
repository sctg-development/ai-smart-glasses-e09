package defpackage;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public class ul2 extends tl2 {
    public ul2(@dza View view) {
        super(view);
    }

    @Override // defpackage.tl2, defpackage.rl2
    public void sendKeyEvent(@dza KeyEvent keyEvent) {
        b().dispatchKeyEventFromInputMethod(a(), keyEvent);
    }
}
