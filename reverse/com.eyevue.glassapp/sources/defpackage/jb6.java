package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jb6 {
    public static final void invalidateFocusProperties(@dza ib6 ib6Var) {
        xw3.requireOwner(ib6Var).getFocusOwner().scheduleInvalidation(ib6Var);
    }
}
