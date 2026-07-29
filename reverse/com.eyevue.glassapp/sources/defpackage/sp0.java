package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class sp0 implements uq3 {
    public final String a = "BaseLifecycle";
    public xm2 b;

    public void addNetDisposable(p84 p84Var) {
        if (this.b == null) {
            this.b = new xm2();
        }
        this.b.add(p84Var);
    }

    public void dispose() {
        xm2 xm2Var = this.b;
        if (xm2Var != null) {
            xm2Var.dispose();
            this.b.clear();
        }
    }

    @Override // defpackage.uq3
    public void onCreate(@kya js8 js8Var) {
    }

    @Override // defpackage.uq3
    public void onDestroy(@kya js8 js8Var) {
        js8Var.getClass();
        dispose();
    }

    @Override // defpackage.uq3
    public void onPause(@kya js8 js8Var) {
    }

    @Override // defpackage.uq3
    public void onResume(@kya js8 js8Var) {
    }

    @Override // defpackage.uq3
    public void onStart(@kya js8 js8Var) {
    }

    @Override // defpackage.uq3
    public void onStop(@kya js8 js8Var) {
    }
}
