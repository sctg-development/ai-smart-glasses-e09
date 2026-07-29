package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class xe4 extends we4 implements qx8.a {

    public static class b implements ux8.b<qx8.b> {
        private b() {
        }

        @Override // ux8.b
        public qx8.b create(int i) {
            return new qx8.b(i);
        }
    }

    private xe4(qx8 qx8Var) {
        super(new px8(new b()));
        qx8Var.setCallback(this);
        setAssistExtend(qx8Var);
    }

    @Override // px8.b
    public final void blockEnd(rf4 rf4Var, int i, l41 l41Var) {
    }

    @Override // px8.b
    public final void infoReady(rf4 rf4Var, @kya kb1 kb1Var, boolean z, @kya px8.c cVar) {
    }

    @Override // px8.b
    public final void progress(rf4 rf4Var, long j) {
    }

    @Override // px8.b
    public final void progressBlock(rf4 rf4Var, int i, long j) {
    }

    @Override // px8.b
    public final void taskEnd(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc, @kya px8.c cVar) {
    }

    public xe4() {
        this(new qx8());
    }
}
