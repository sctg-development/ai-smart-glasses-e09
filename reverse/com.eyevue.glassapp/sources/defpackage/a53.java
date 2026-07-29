package defpackage;

import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class a53 {

    @dza
    public static final a e = new a(null);
    public static boolean f;

    @dza
    @cb8
    public final w43 a;

    @dza
    @cb8
    public final w43 b;

    @dza
    @cb8
    public final w43 c;

    @dza
    @cb8
    public final w43 d;

    public static final class a {

        /* JADX INFO: renamed from: a53$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0002a extends eo6 implements dm6<Boolean> {
            public C0002a(Object obj) {
                super(0, obj, a.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).isBackgroundThread());
            }
        }

        public /* synthetic */ class b extends eo6 implements dm6<Boolean> {
            public b(Object obj) {
                super(0, obj, a.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).isBlockingThread());
            }
        }

        public /* synthetic */ class c extends eo6 implements dm6<Boolean> {
            public c(Object obj) {
                super(0, obj, a.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).isNotMainThread());
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String checkBackgroundThread$lambda$2() {
            return "Must be called on a background thread, was called on " + a53.e.getThreadName() + jo7.c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String checkBlockingThread$lambda$1() {
            return "Must be called on a blocking thread, was called on " + a53.e.getThreadName() + jo7.c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String checkNotMainThread$lambda$0() {
            return "Must not be called on a main thread, was called on " + a53.e.getThreadName() + jo7.c;
        }

        private final void checkThread(dm6<Boolean> dm6Var, dm6<String> dm6Var2) {
            if (dm6Var.invoke().booleanValue()) {
                return;
            }
            w59.getLogger().d(dm6Var2.invoke());
            getEnforcement();
        }

        @lb8
        public static /* synthetic */ void getEnforcement$annotations() {
        }

        private final String getThreadName() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isBackgroundThread() {
            String threadName = getThreadName();
            t08.checkNotNullExpressionValue(threadName, "<get-threadName>(...)");
            return zlf.contains$default((CharSequence) threadName, (CharSequence) "Firebase Background Thread #", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isBlockingThread() {
            String threadName = getThreadName();
            t08.checkNotNullExpressionValue(threadName, "<get-threadName>(...)");
            return zlf.contains$default((CharSequence) threadName, (CharSequence) "Firebase Blocking Thread #", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isNotMainThread() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        @lb8
        public final void checkBackgroundThread() {
            checkThread(new C0002a(this), new dm6() { // from class: x43
                @Override // defpackage.dm6
                public final Object invoke() {
                    return a53.a.checkBackgroundThread$lambda$2();
                }
            });
        }

        @lb8
        public final void checkBlockingThread() {
            checkThread(new b(this), new dm6() { // from class: z43
                @Override // defpackage.dm6
                public final Object invoke() {
                    return a53.a.checkBlockingThread$lambda$1();
                }
            });
        }

        @lb8
        public final void checkNotMainThread() {
            checkThread(new c(this), new dm6() { // from class: y43
                @Override // defpackage.dm6
                public final Object invoke() {
                    return a53.a.checkNotMainThread$lambda$0();
                }
            });
        }

        public final boolean getEnforcement() {
            return a53.f;
        }

        public final void setEnforcement(boolean z) {
            a53.f = z;
        }

        private a() {
        }
    }

    public a53(@dza ExecutorService executorService, @dza ExecutorService executorService2) {
        t08.checkNotNullParameter(executorService, "backgroundExecutorService");
        t08.checkNotNullParameter(executorService2, "blockingExecutorService");
        this.a = new w43(executorService);
        this.b = new w43(executorService);
        this.c = new w43(executorService);
        this.d = new w43(executorService2);
    }

    @lb8
    public static final void checkBackgroundThread() {
        e.checkBackgroundThread();
    }

    @lb8
    public static final void checkBlockingThread() {
        e.checkBlockingThread();
    }

    @lb8
    public static final void checkNotMainThread() {
        e.checkNotMainThread();
    }

    public static final boolean getEnforcement() {
        return e.getEnforcement();
    }

    public static final void setEnforcement(boolean z) {
        e.setEnforcement(z);
    }
}
