package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface ao1 extends zya {

    public static final class a implements ao1 {

        @dza
        public final gm6<Throwable, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza gm6<? super Throwable, u1h> gm6Var) {
            this.a = gm6Var;
        }

        @Override // defpackage.ao1
        public void invoke(@k1b Throwable th) {
            this.a.invoke(th);
        }

        @dza
        public String toString() {
            return "CancelHandler.UserSupplied[" + aj3.getClassSimpleName(this.a) + '@' + aj3.getHexAddress(this) + g2.l;
        }
    }

    void invoke(@k1b Throwable th);
}
