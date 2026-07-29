package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class r0g implements mea {

    public class a extends yff {
        public final /* synthetic */ ek6 a;
        public final /* synthetic */ yff b;

        public a(ek6 ek6Var, yff yffVar) throws Throwable {
            this.a = ek6Var;
            this.b = yffVar;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            r0g.this.starting(this.a);
            try {
                try {
                    try {
                        this.b.evaluate();
                        r0g.this.succeeded(this.a);
                        r0g.this.finished(this.a);
                    } catch (b90 e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    r0g.this.failed(th, this.a);
                    throw th;
                }
            } catch (Throwable th2) {
                r0g.this.finished(this.a);
                throw th2;
            }
        }
    }

    @Override // defpackage.mea
    public yff apply(yff yffVar, ek6 ek6Var, Object obj) {
        return new a(ek6Var, yffVar);
    }

    public void failed(Throwable th, ek6 ek6Var) {
    }

    public void finished(ek6 ek6Var) {
    }

    public void starting(ek6 ek6Var) {
    }

    public void succeeded(ek6 ek6Var) {
    }
}
