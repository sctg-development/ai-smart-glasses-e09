package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class v2g {
    @dza
    public static final u2g createTextFieldKeyEventHandler() {
        return new fv();
    }

    /* JADX INFO: renamed from: isFromSoftKeyboard-ZmokQxo, reason: not valid java name */
    public static final boolean m4802isFromSoftKeyboardZmokQxo(@dza KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m4803isKeyCodeYhN2O0w(KeyEvent keyEvent, int i) {
        return xe8.m5194getNativeKeyCodeYVgTNJs(wd8.m5024getKeyZmokQxo(keyEvent)) == i;
    }
}
