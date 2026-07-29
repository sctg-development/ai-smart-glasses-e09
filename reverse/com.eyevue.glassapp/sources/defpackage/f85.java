package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f85 implements e0g {

    public class a extends yff {
        public final /* synthetic */ yff a;

        public a(yff yffVar) throws Throwable {
            this.a = yffVar;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            f85.this.before();
            try {
                this.a.evaluate();
            } finally {
                f85.this.after();
            }
        }
    }

    private yff statement(yff yffVar) {
        return new a(yffVar);
    }

    public void after() {
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        return statement(yffVar);
    }

    public void before() throws Throwable {
    }
}
