package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOnBackPressedCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1855#2,2:116\n*S KotlinDebug\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n*L\n67#1:116,2\n*E\n"})
public abstract class rkb {

    @dza
    private final CopyOnWriteArrayList<jo1> cancellables = new CopyOnWriteArrayList<>();

    @k1b
    private dm6<u1h> enabledChangedCallback;
    private boolean isEnabled;

    public rkb(boolean z) {
        this.isEnabled = z;
    }

    @fb8(name = "addCancellable")
    public final void addCancellable(@dza jo1 jo1Var) {
        t08.checkNotNullParameter(jo1Var, "cancellable");
        this.cancellables.add(jo1Var);
    }

    @k1b
    public final dm6<u1h> getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    @be9
    public void handleOnBackCancelled() {
    }

    @be9
    public abstract void handleOnBackPressed();

    @be9
    public void handleOnBackProgressed(@dza tl0 tl0Var) {
        t08.checkNotNullParameter(tl0Var, "backEvent");
    }

    @be9
    public void handleOnBackStarted(@dza tl0 tl0Var) {
        t08.checkNotNullParameter(tl0Var, "backEvent");
    }

    @be9
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @be9
    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((jo1) it.next()).cancel();
        }
    }

    @fb8(name = "removeCancellable")
    public final void removeCancellable(@dza jo1 jo1Var) {
        t08.checkNotNullParameter(jo1Var, "cancellable");
        this.cancellables.remove(jo1Var);
    }

    @be9
    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        dm6<u1h> dm6Var = this.enabledChangedCallback;
        if (dm6Var != null) {
            dm6Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(@k1b dm6<u1h> dm6Var) {
        this.enabledChangedCallback = dm6Var;
    }
}
