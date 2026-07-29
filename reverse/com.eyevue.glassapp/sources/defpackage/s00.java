package defpackage;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
@smd(33)
public final class s00 {

    @dza
    public static final s00 a = new s00();

    private s00() {
    }

    @lb8
    @la4
    @dza
    public static final OnBackInvokedCallback createBackCallback(@k1b final dm6<u1h> dm6Var) {
        return new OnBackInvokedCallback() { // from class: r00
            public final void onBackInvoked() {
                s00.createBackCallback$lambda$0(dm6Var);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createBackCallback$lambda$0(dm6 dm6Var) {
        if (dm6Var != null) {
            dm6Var.invoke();
        }
    }

    @lb8
    @la4
    public static final void maybeRegisterBackCallback(@dza View view, @k1b Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    @lb8
    @la4
    public static final void maybeUnregisterBackCallback(@dza View view, @k1b Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj);
    }
}
