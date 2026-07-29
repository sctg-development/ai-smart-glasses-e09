package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class um1 {

    public static final class a<T> {
        public Object a;
        public d<T> b;
        public fnd<Void> c = fnd.create();
        public boolean d;

        private void setCompletedNormally() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public void a() {
            this.a = null;
            this.b = null;
            this.c.set(null);
        }

        public void addCancellationListener(@kya Runnable runnable, @kya Executor executor) {
            fnd<Void> fndVar = this.c;
            if (fndVar != null) {
                fndVar.addListener(runnable, executor);
            }
        }

        public void finalize() {
            fnd<Void> fndVar;
            d<T> dVar = this.b;
            if (dVar != null && !dVar.isDone()) {
                dVar.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
            if (this.d || (fndVar = this.c) == null) {
                return;
            }
            fndVar.set(null);
        }

        public boolean set(T t) {
            this.d = true;
            d<T> dVar = this.b;
            boolean z = dVar != null && dVar.b(t);
            if (z) {
                setCompletedNormally();
            }
            return z;
        }

        public boolean setCancelled() {
            this.d = true;
            d<T> dVar = this.b;
            boolean z = dVar != null && dVar.a(true);
            if (z) {
                setCompletedNormally();
            }
            return z;
        }

        public boolean setException(@kya Throwable th) {
            this.d = true;
            d<T> dVar = this.b;
            boolean z = dVar != null && dVar.c(th);
            if (z) {
                setCompletedNormally();
            }
            return z;
        }
    }

    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    public interface c<T> {
        @l1b
        Object attachCompleter(@kya a<T> aVar) throws Exception;
    }

    public static final class d<T> implements lx8<T> {
        public final WeakReference<a<T>> a;
        public final i4<T> b = new a();

        public class a extends i4<T> {
            public a() {
            }

            @Override // defpackage.i4
            public String h() {
                a<T> aVar = d.this.a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.a + "]";
            }
        }

        public d(a<T> aVar) {
            this.a = new WeakReference<>(aVar);
        }

        public boolean a(boolean z) {
            return this.b.cancel(z);
        }

        @Override // defpackage.lx8
        public void addListener(@kya Runnable runnable, @kya Executor executor) {
            this.b.addListener(runnable, executor);
        }

        public boolean b(T t) {
            return this.b.set(t);
        }

        public boolean c(Throwable th) {
            return this.b.setException(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            a<T> aVar = this.a.get();
            boolean zCancel = this.b.cancel(z);
            if (zCancel && aVar != null) {
                aVar.a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.b.isDone();
        }

        public String toString() {
            return this.b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j, @kya TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.b.get(j, timeUnit);
        }
    }

    private um1() {
    }

    @kya
    public static <T> lx8<T> getFuture(@kya c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.b = dVar;
        aVar.a = cVar.getClass();
        try {
            Object objAttachCompleter = cVar.attachCompleter(aVar);
            if (objAttachCompleter != null) {
                aVar.a = objAttachCompleter;
            }
        } catch (Exception e) {
            dVar.c(e);
        }
        return dVar;
    }
}
