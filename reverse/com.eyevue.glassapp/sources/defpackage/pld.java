package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class pld {
    public hs0 a;
    public hs0 b;

    public void addTaskToChain(hs0 hs0Var) {
        if (this.a == null) {
            this.a = hs0Var;
        }
        hs0 hs0Var2 = this.b;
        if (hs0Var2 != null) {
            hs0Var2.a = hs0Var;
        }
        this.b = hs0Var;
    }

    public void runTask() {
        this.a.request();
    }
}
