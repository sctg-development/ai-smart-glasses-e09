package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class u45 extends yff {
    public final yff a;
    public final Class<? extends Throwable> b;

    public u45(yff yffVar, Class<? extends Throwable> cls) {
        this.a = yffVar;
        this.b = cls;
    }

    @Override // defpackage.yff
    public void evaluate() throws Exception {
        try {
            this.a.evaluate();
            throw new AssertionError("Expected exception: " + this.b.getName());
        } catch (b90 e) {
            throw e;
        } catch (Throwable th) {
            if (this.b.isAssignableFrom(th.getClass())) {
                return;
            }
            throw new Exception("Unexpected exception, expected<" + this.b.getName() + "> but was<" + th.getClass().getName() + ">", th);
        }
    }
}
