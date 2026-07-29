package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@nrf({"RestrictedApi"})
public class tx3<V> extends i4<V> implements ScheduledFuture<V> {
    public final ScheduledFuture<?> F;

    public class a implements b<V> {
        public a() {
        }

        @Override // tx3.b
        public void set(V v) {
            tx3.this.set(v);
        }

        @Override // tx3.b
        public void setException(Throwable th) {
            tx3.this.setException(th);
        }
    }

    public interface b<T> {
        void set(T t);

        void setException(Throwable th);
    }

    public interface c<T> {
        ScheduledFuture<?> addCompleter(b<T> bVar);
    }

    public tx3(c<V> cVar) {
        this.F = cVar.addCompleter(new a());
    }

    @Override // defpackage.i4
    public void a() {
        this.F.cancel(i());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.F.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    public int compareTo(Delayed delayed) {
        return this.F.compareTo(delayed);
    }
}
