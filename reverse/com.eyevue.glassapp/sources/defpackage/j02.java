package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class j02 {
    public static final long a = ViewConfiguration.getTapTimeout();

    public static final long getTapIndicationDelay() {
        return a;
    }

    /* JADX INFO: renamed from: isClick-ZmokQxo, reason: not valid java name */
    public static final boolean m2404isClickZmokQxo(@dza KeyEvent keyEvent) {
        return vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4843getKeyUpCS__XNY()) && m2405isEnterZmokQxo(keyEvent);
    }

    public static final boolean isComposeRootInScrollableContainer(@dza ww3 ww3Var) {
        return isInScrollableViewGroup(yw3.requireView(ww3Var));
    }

    /* JADX INFO: renamed from: isEnter-ZmokQxo, reason: not valid java name */
    private static final boolean m2405isEnterZmokQxo(KeyEvent keyEvent) {
        int iM5194getNativeKeyCodeYVgTNJs = xe8.m5194getNativeKeyCodeYVgTNJs(wd8.m5024getKeyZmokQxo(keyEvent));
        return iM5194getNativeKeyCodeYVgTNJs == 23 || iM5194getNativeKeyCodeYVgTNJs == 66 || iM5194getNativeKeyCodeYVgTNJs == 160;
    }

    private static final boolean isInScrollableViewGroup(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* JADX INFO: renamed from: isPress-ZmokQxo, reason: not valid java name */
    public static final boolean m2406isPressZmokQxo(@dza KeyEvent keyEvent) {
        return vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) && m2405isEnterZmokQxo(keyEvent);
    }
}
