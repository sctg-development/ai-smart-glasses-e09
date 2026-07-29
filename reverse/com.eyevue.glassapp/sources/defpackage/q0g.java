package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class q0g implements e0g {

    public class a extends yff {
        public final /* synthetic */ j04 a;
        public final /* synthetic */ yff b;

        public a(j04 j04Var, yff yffVar) throws Exception {
            this.a = j04Var;
            this.b = yffVar;
        }

        @Override // defpackage.yff
        public void evaluate() throws Exception {
            ArrayList arrayList = new ArrayList();
            q0g.this.startingQuietly(this.a, arrayList);
            try {
                try {
                    this.b.evaluate();
                    q0g.this.succeededQuietly(this.a, arrayList);
                } catch (Throwable th) {
                    q0g.this.finishedQuietly(this.a, arrayList);
                    throw th;
                }
            } catch (b90 e) {
                arrayList.add(e);
                q0g.this.skippedQuietly(e, this.a, arrayList);
            } catch (Throwable th2) {
                arrayList.add(th2);
                q0g.this.failedQuietly(th2, this.a, arrayList);
            }
            q0g.this.finishedQuietly(this.a, arrayList);
            lna.assertEmpty(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void failedQuietly(Throwable th, j04 j04Var, List<Throwable> list) {
        try {
            f(th, j04Var);
        } catch (Throwable th2) {
            list.add(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishedQuietly(j04 j04Var, List<Throwable> list) {
        try {
            g(j04Var);
        } catch (Throwable th) {
            list.add(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skippedQuietly(b90 b90Var, j04 j04Var, List<Throwable> list) {
        try {
            if (b90Var instanceof c90) {
                i((c90) b90Var, j04Var);
            } else {
                h(b90Var, j04Var);
            }
        } catch (Throwable th) {
            list.add(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startingQuietly(j04 j04Var, List<Throwable> list) {
        try {
            j(j04Var);
        } catch (Throwable th) {
            list.add(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void succeededQuietly(j04 j04Var, List<Throwable> list) {
        try {
            k(j04Var);
        } catch (Throwable th) {
            list.add(th);
        }
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        return new a(j04Var, yffVar);
    }

    public void f(Throwable th, j04 j04Var) {
    }

    public void g(j04 j04Var) {
    }

    @Deprecated
    public void h(b90 b90Var, j04 j04Var) {
    }

    public void i(c90 c90Var, j04 j04Var) {
        h(c90Var, j04Var);
    }

    public void j(j04 j04Var) {
    }

    public void k(j04 j04Var) {
    }
}
