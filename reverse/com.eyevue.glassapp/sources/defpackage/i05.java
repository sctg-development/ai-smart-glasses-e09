package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class i05 {

    public static class a implements Executor {
        public final Handler a;

        public a(@kya Handler handler) {
            this.a = (Handler) fqc.checkNotNull(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            if (this.a.post((Runnable) fqc.checkNotNull(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.a + " is shutting down");
        }
    }

    private i05() {
    }

    @kya
    public static Executor create(@kya Handler handler) {
        return new a(handler);
    }
}
