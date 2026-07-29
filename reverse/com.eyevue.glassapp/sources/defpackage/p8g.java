package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class p8g extends ax2.m {
    public static final Logger a = Logger.getLogger(p8g.class.getName());
    public static final ThreadLocal<ax2> b = new ThreadLocal<>();

    @Override // ax2.m
    public ax2 current() {
        ax2 ax2Var = b.get();
        return ax2Var == null ? ax2.f : ax2Var;
    }

    @Override // ax2.m
    public void detach(ax2 ax2Var, ax2 ax2Var2) {
        if (current() != ax2Var) {
            a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (ax2Var2 != ax2.f) {
            b.set(ax2Var2);
        } else {
            b.set(null);
        }
    }

    @Override // ax2.m
    public ax2 doAttach(ax2 ax2Var) {
        ax2 ax2VarCurrent = current();
        b.set(ax2Var);
        return ax2VarCurrent;
    }
}
