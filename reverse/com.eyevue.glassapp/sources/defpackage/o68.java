package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class o68 {

    public static class a<V> extends bg6<V> implements lx8<V> {
        public static final ThreadFactory e;
        public static final Executor f;
        public final Executor a;
        public final c05 b;
        public final AtomicBoolean c;
        public final Future<V> d;

        static {
            ThreadFactory threadFactoryBuild = new n8g().setDaemon(true).setNameFormat("ListenableFutureAdapter-thread-%d").build();
            e = threadFactoryBuild;
            f = Executors.newCachedThreadPool(threadFactoryBuild);
        }

        public a(Future<V> delegate) {
            this(delegate, f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addListener$0() {
            try {
                o1h.getUninterruptibly(this.d);
            } catch (Throwable unused) {
            }
            this.b.execute();
        }

        @Override // defpackage.bg6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Future<V> m() {
            return this.d;
        }

        @Override // defpackage.lx8
        public void addListener(Runnable listener, Executor exec) {
            this.b.add(listener, exec);
            if (this.c.compareAndSet(false, true)) {
                if (this.d.isDone()) {
                    this.b.execute();
                } else {
                    this.a.execute(new Runnable() { // from class: n68
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$addListener$0();
                        }
                    });
                }
            }
        }

        public a(Future<V> delegate, Executor adapterExecutor) {
            this.b = new c05();
            this.c = new AtomicBoolean(false);
            this.d = (Future) bqc.checkNotNull(delegate);
            this.a = (Executor) bqc.checkNotNull(adapterExecutor);
        }
    }

    private o68() {
    }

    public static <V> lx8<V> listenInPoolThread(Future<V> future) {
        return future instanceof lx8 ? (lx8) future : new a(future);
    }

    public static <V> lx8<V> listenInPoolThread(Future<V> future, Executor executor) {
        bqc.checkNotNull(executor);
        if (future instanceof lx8) {
            return (lx8) future;
        }
        return new a(future, executor);
    }
}
