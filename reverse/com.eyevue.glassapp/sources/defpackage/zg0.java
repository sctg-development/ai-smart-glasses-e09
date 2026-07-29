package defpackage;

import com.iflytek.aikit.core.AiHelper;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "AutoCloseableKt")
public final class zg0 {

    public static final class a implements AutoCloseable {
        public final /* synthetic */ dm6<u1h> a;

        public a(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.a.invoke();
        }
    }

    @bq7
    @nxe(version = AiHelper.i)
    private static final AutoCloseable AutoCloseable(dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "closeAction");
        return new a(dm6Var);
    }

    @nxe(version = AiHelper.i)
    public static /* synthetic */ void AutoCloseable$annotations() {
    }

    @nxe(version = "1.2")
    @o1d
    public static final void closeFinally(@k1b AutoCloseable autoCloseable, @k1b Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                rz4.addSuppressed(th, th2);
            }
        }
    }

    @bq7
    @nxe(version = "1.2")
    private static final <T extends AutoCloseable, R> R use(T t, gm6<? super T, ? extends R> gm6Var) throws Exception {
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            R rInvoke = gm6Var.invoke(t);
            wp7.finallyStart(1);
            closeFinally(t, null);
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                closeFinally(t, th);
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }
}
