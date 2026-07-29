package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class tch implements e0g {

    public class a extends yff {
        public final /* synthetic */ yff a;

        public a(yff yffVar) throws Throwable {
            this.a = yffVar;
        }

        @Override // defpackage.yff
        public void evaluate() throws Throwable {
            this.a.evaluate();
            tch.this.a();
        }
    }

    public void a() throws Throwable {
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        return new a(yffVar);
    }
}
