package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class evd {

    public static final class a implements Runnable {
        public final /* synthetic */ dm6<u1h> a;

        public a(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @dza
    public static final Runnable Runnable(@dza dm6<u1h> dm6Var) {
        return new a(dm6Var);
    }
}
