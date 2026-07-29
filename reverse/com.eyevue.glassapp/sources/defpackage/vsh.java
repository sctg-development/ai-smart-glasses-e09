package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface vsh {
    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A$annotations, reason: not valid java name */
    static /* synthetic */ void m4947getKeyboardModifiersk7X9c1A$annotations() {
    }

    @o55
    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A, reason: not valid java name */
    default int mo4948getKeyboardModifiersk7X9c1A() {
        return wsh.b.getGlobalKeyboardModifiers$ui_release().getValue().m1704unboximpl();
    }

    boolean isWindowFocused();
}
