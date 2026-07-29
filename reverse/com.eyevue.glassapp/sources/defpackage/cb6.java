package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface cb6 {

    public static final class a {
    }

    static /* synthetic */ void clearFocus$default(cb6 cb6Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFocus");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        cb6Var.clearFocus(z);
    }

    void clearFocus(boolean z);

    /* JADX INFO: renamed from: moveFocus-3ESFkO8 */
    boolean mo480moveFocus3ESFkO8(int i);
}
