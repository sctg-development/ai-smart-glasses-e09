package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class k1 implements fle {
    public static final uo8 b = new uo8(k1.class);
    public final fle a = new a();

    public class a extends q4 {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$doStart$0() {
            return k1.this.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doStart$1() throws Exception {
            try {
                k1.this.g();
                f();
                if (isRunning()) {
                    try {
                        k1.this.d();
                    } catch (Throwable th) {
                        sfc.b(th);
                        try {
                            k1.this.f();
                        } catch (Exception e) {
                            sfc.b(e);
                            k1.b.a().log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                        }
                        e(th);
                        return;
                    }
                }
                k1.this.f();
                g();
            } catch (Throwable th2) {
                sfc.b(th2);
                e(th2);
            }
        }

        @Override // defpackage.q4
        public final void c() {
            sia.e(k1.this.c(), new qqf() { // from class: i1
                @Override // defpackage.qqf
                public final Object get() {
                    return this.a.lambda$doStart$0();
                }
            }).execute(new Runnable() { // from class: j1
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.a.lambda$doStart$1();
                }
            });
        }

        @Override // defpackage.q4
        public void d() {
            k1.this.h();
        }

        @Override // defpackage.q4
        public String toString() {
            return k1.this.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$executor$0(Runnable runnable) {
        sia.c(e(), runnable).start();
    }

    @Override // defpackage.fle
    public final void addListener(fle.a listener, Executor executor) {
        this.a.addListener(listener, executor);
    }

    @Override // defpackage.fle
    public final void awaitRunning() {
        this.a.awaitRunning();
    }

    @Override // defpackage.fle
    public final void awaitTerminated() {
        this.a.awaitTerminated();
    }

    public Executor c() {
        return new Executor() { // from class: h1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.lambda$executor$0(runnable);
            }
        };
    }

    public abstract void d() throws Exception;

    public String e() {
        return getClass().getSimpleName();
    }

    public void f() throws Exception {
    }

    @Override // defpackage.fle
    public final Throwable failureCause() {
        return this.a.failureCause();
    }

    public void g() throws Exception {
    }

    public void h() {
    }

    @Override // defpackage.fle
    public final boolean isRunning() {
        return this.a.isRunning();
    }

    @Override // defpackage.fle
    @vn1
    public final fle startAsync() {
        this.a.startAsync();
        return this;
    }

    @Override // defpackage.fle
    public final fle.b state() {
        return this.a.state();
    }

    @Override // defpackage.fle
    @vn1
    public final fle stopAsync() {
        this.a.stopAsync();
        return this;
    }

    public String toString() {
        return e() + " [" + state() + "]";
    }

    @Override // defpackage.fle
    public final void awaitRunning(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.awaitRunning(timeout, unit);
    }

    @Override // defpackage.fle
    public final void awaitTerminated(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.awaitTerminated(timeout, unit);
    }
}
