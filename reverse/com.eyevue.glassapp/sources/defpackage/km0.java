package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nBackgroundQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackgroundQueue.kt\ncom/google/firebase/firestore/util/BackgroundQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public final class km0 {

    @dza
    public static final a b = new a(null);
    public static final int c;

    @dza
    public static final Executor d;

    @dza
    public b a = new b.C0471b();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final int getMaxParallelism() {
            return km0.c;
        }

        private a() {
        }
    }

    public interface b {

        public static final class a implements b {

            @dza
            public static final a a = new a();

            private a() {
            }
        }

        /* JADX INFO: renamed from: km0$b$b, reason: collision with other inner class name */
        public static final class C0471b implements b {

            @dza
            public final Semaphore a = new Semaphore(0);
            public int b;

            @dza
            public final Semaphore getCompletedTasks() {
                return this.a;
            }

            public final int getTaskCount() {
                return this.b;
            }

            public final void setTaskCount(int i) {
                this.b = i;
            }
        }
    }

    static {
        int iCoerceAtLeast = y6d.coerceAtLeast(Runtime.getRuntime().availableProcessors(), 2);
        c = iCoerceAtLeast;
        d = r05.asExecutor(g84.getIO().limitedParallelism(iCoerceAtLeast, "firestore.BackgroundQueue"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$1(Runnable runnable, b bVar) {
        try {
            runnable.run();
        } finally {
            ((b.C0471b) bVar).getCompletedTasks().release();
        }
    }

    public final void drain() {
        b bVar = this.a;
        if (!(bVar instanceof b.C0471b)) {
            throw new IllegalStateException("drain() may not be called more than once");
        }
        this.a = b.a.a;
        b.C0471b c0471b = (b.C0471b) bVar;
        c0471b.getCompletedTasks().acquire(c0471b.getTaskCount());
    }

    public final void submit(@dza final Runnable runnable) {
        t08.checkNotNullParameter(runnable, "runnable");
        final b bVar = this.a;
        if (!(bVar instanceof b.C0471b)) {
            throw new IllegalStateException("submit() may not be called after drain()");
        }
        b.C0471b c0471b = (b.C0471b) bVar;
        c0471b.setTaskCount(c0471b.getTaskCount() + 1);
        d.execute(new Runnable() { // from class: jm0
            @Override // java.lang.Runnable
            public final void run() {
                km0.submit$lambda$1(runnable, bVar);
            }
        });
    }
}
