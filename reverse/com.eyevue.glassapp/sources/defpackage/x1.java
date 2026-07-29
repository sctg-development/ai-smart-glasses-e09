package defpackage;

import com.blankj.utilcode.util.f;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class x1 implements fle {
    public final qqf<String> a;
    public final fle b;

    public final class b extends q4 {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doStart$0() throws Exception {
            try {
                x1.this.f();
                f();
            } catch (Throwable th) {
                sfc.b(th);
                e(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doStop$1() throws Exception {
            try {
                x1.this.e();
                g();
            } catch (Throwable th) {
                sfc.b(th);
                e(th);
            }
        }

        @Override // defpackage.q4
        public final void c() {
            sia.e(x1.this.c(), x1.this.a).execute(new Runnable() { // from class: z1
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.a.lambda$doStart$0();
                }
            });
        }

        @Override // defpackage.q4
        public final void d() {
            sia.e(x1.this.c(), x1.this.a).execute(new Runnable() { // from class: y1
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.a.lambda$doStop$1();
                }
            });
        }

        @Override // defpackage.q4
        public String toString() {
            return x1.this.toString();
        }
    }

    public final class c implements qqf<String> {
        private c() {
        }

        @Override // defpackage.qqf
        public String get() {
            return x1.this.d() + f.z + x1.this.state();
        }
    }

    public x1() {
        this.a = new c();
        this.b = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$executor$0(Runnable runnable) {
        sia.c(this.a.get(), runnable).start();
    }

    @Override // defpackage.fle
    public final void addListener(fle.a listener, Executor executor) {
        this.b.addListener(listener, executor);
    }

    @Override // defpackage.fle
    public final void awaitRunning() {
        this.b.awaitRunning();
    }

    @Override // defpackage.fle
    public final void awaitTerminated() {
        this.b.awaitTerminated();
    }

    public Executor c() {
        return new Executor() { // from class: w1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.lambda$executor$0(runnable);
            }
        };
    }

    public String d() {
        return getClass().getSimpleName();
    }

    public abstract void e() throws Exception;

    public abstract void f() throws Exception;

    @Override // defpackage.fle
    public final Throwable failureCause() {
        return this.b.failureCause();
    }

    @Override // defpackage.fle
    public final boolean isRunning() {
        return this.b.isRunning();
    }

    @Override // defpackage.fle
    @vn1
    public final fle startAsync() {
        this.b.startAsync();
        return this;
    }

    @Override // defpackage.fle
    public final fle.b state() {
        return this.b.state();
    }

    @Override // defpackage.fle
    @vn1
    public final fle stopAsync() {
        this.b.stopAsync();
        return this;
    }

    public String toString() {
        return d() + " [" + state() + "]";
    }

    @Override // defpackage.fle
    public final void awaitRunning(long timeout, TimeUnit unit) throws TimeoutException {
        this.b.awaitRunning(timeout, unit);
    }

    @Override // defpackage.fle
    public final void awaitTerminated(long timeout, TimeUnit unit) throws TimeoutException {
        this.b.awaitTerminated(timeout, unit);
    }
}
