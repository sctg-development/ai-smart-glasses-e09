package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public class vj7<V> implements lx8<V> {
    public static final lx8<?> b = new vj7(null);
    public static final uo8 c = new uo8(vj7.class);

    @hzb
    public final V a;

    public static final class a<V> extends q1.j<V> {

        @tv1
        public static final a<Object> F;

        static {
            F = q1.d ? null : new a<>();
        }

        public a() {
            cancel(false);
        }
    }

    public static final class b<V> extends q1.j<V> {
        public b(Throwable thrown) {
            setException(thrown);
        }
    }

    public vj7(@hzb V value) {
        this.a = value;
    }

    @Override // defpackage.lx8
    public void addListener(Runnable listener, Executor executor) {
        bqc.checkNotNull(listener, "Runnable was null.");
        bqc.checkNotNull(executor, "Executor was null.");
        try {
            executor.execute(listener);
        } catch (Exception e) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + listener + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    @hzb
    public V get() {
        return this.a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.a + "]]";
    }

    @Override // java.util.concurrent.Future
    @hzb
    public V get(long timeout, TimeUnit unit) throws ExecutionException {
        bqc.checkNotNull(unit);
        return get();
    }
}
