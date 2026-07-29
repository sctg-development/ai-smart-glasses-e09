package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@g17
@i48
public final class ocg<V> extends na6.a<V> {

    @tv1
    @jm8
    public lx8<V> F;

    @tv1
    @jm8
    public ScheduledFuture<?> H;

    public static final class b<V> implements Runnable {

        @tv1
        @jm8
        public ocg<V> a;

        public b(ocg<V> timeoutFuture) {
            this.a = timeoutFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            lx8<? extends V> lx8Var;
            ocg<V> ocgVar = this.a;
            if (ocgVar == null || (lx8Var = ocgVar.F) == null) {
                return;
            }
            this.a = null;
            if (lx8Var.isDone()) {
                ocgVar.setFuture(lx8Var);
                return;
            }
            try {
                ScheduledFuture scheduledFuture = ocgVar.H;
                ocgVar.H = null;
                String str = "Timed out";
                if (scheduledFuture != null) {
                    try {
                        long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (jAbs > 10) {
                            str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                        }
                    } catch (Throwable th) {
                        ocgVar.setException(new c(str));
                        throw th;
                    }
                }
                ocgVar.setException(new c(str + ": " + lx8Var));
                lx8Var.cancel(true);
            } catch (Throwable th2) {
                lx8Var.cancel(true);
                throw th2;
            }
        }
    }

    public static final class c extends TimeoutException {
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }

        private c(String message) {
            super(message);
        }
    }

    private ocg(lx8<V> delegate) {
        this.F = (lx8) bqc.checkNotNull(delegate);
    }

    public static <V> lx8<V> s(lx8<V> delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        ocg ocgVar = new ocg(delegate);
        b bVar = new b(ocgVar);
        ocgVar.H = scheduledExecutor.schedule(bVar, time, unit);
        delegate.addListener(bVar, sia.directExecutor());
        return ocgVar;
    }

    @Override // defpackage.q1
    public void k() {
        m(this.F);
        ScheduledFuture<?> scheduledFuture = this.H;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.F = null;
        this.H = null;
    }

    @Override // defpackage.q1
    @tv1
    public String n() {
        lx8<V> lx8Var = this.F;
        ScheduledFuture<?> scheduledFuture = this.H;
        if (lx8Var == null) {
            return null;
        }
        String str = "inputFuture=[" + lx8Var + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }
}
