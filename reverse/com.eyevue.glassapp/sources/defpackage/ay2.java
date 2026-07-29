package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ay2 implements Runnable {
    public final ax2 a;

    public ay2(ax2 ax2Var) {
        this.a = ax2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ax2 ax2VarAttach = this.a.attach();
        try {
            runInContext();
        } finally {
            this.a.detach(ax2VarAttach);
        }
    }

    public abstract void runInContext();
}
