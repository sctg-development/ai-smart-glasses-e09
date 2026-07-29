package defpackage;

import java.io.PrintStream;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class g0h {

    @nkh
    public static final class a implements Thread.UncaughtExceptionHandler {
        public static final uo8 b = new uo8(a.class);
        public final Runtime a;

        public a(Runtime runtime) {
            this.a = runtime;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread t, Throwable e) {
            try {
                b.a().log(Level.SEVERE, String.format(Locale.ROOT, "Caught an exception in %s.  Shutting down.", t), e);
            } catch (Throwable th) {
                try {
                    PrintStream printStream = System.err;
                    printStream.println(e.getMessage());
                    printStream.println(th.getMessage());
                } finally {
                    this.a.exit(1);
                }
            }
        }
    }

    private g0h() {
    }

    public static Thread.UncaughtExceptionHandler systemExit() {
        return new a(Runtime.getRuntime());
    }
}
