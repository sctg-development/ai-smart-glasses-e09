package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public interface tsd {
    @qz3(message = "Use PlatformTextInputModifierNode instead.")
    static /* synthetic */ void getTextInputService$annotations() {
    }

    @o55
    default void forceAccessibilityForTesting(boolean z) {
    }

    @dza
    cz3 getDensity();

    @dza
    wee getSemanticsOwner();

    @dza
    o4g getTextInputService();

    @o55
    default void measureAndLayoutForTest() {
    }

    /* JADX INFO: renamed from: sendKeyEvent-ZmokQxo */
    boolean mo719sendKeyEventZmokQxo(@dza KeyEvent keyEvent);

    @o55
    default void setAccessibilityEventBatchIntervalMillis(long j) {
    }
}
