package defpackage;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "CloseableKt")
public final class g32 {
    @nxe(version = "1.1")
    @o1d
    public static final void closeFinally(@k1b Closeable closeable, @k1b Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                rz4.addSuppressed(th, th2);
            }
        }
    }

    @bq7
    private static final <T extends Closeable, R> R use(T t, gm6<? super T, ? extends R> gm6Var) throws IOException {
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            R rInvoke = gm6Var.invoke(t);
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                closeFinally(t, null);
            } else if (t != null) {
                t.close();
            }
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    closeFinally(t, th);
                } else if (t != null) {
                    try {
                        t.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }
}
