package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class w40 extends qyf {
    public static volatile w40 c;

    @kya
    public static final Executor d = new Executor() { // from class: u40
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            w40.lambda$static$0(runnable);
        }
    };

    @kya
    public static final Executor e = new Executor() { // from class: v40
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            w40.lambda$static$1(runnable);
        }
    };

    @kya
    public qyf a;

    @kya
    public final qyf b;

    private w40() {
        hu3 hu3Var = new hu3();
        this.b = hu3Var;
        this.a = hu3Var;
    }

    @kya
    public static Executor getIOThreadExecutor() {
        return e;
    }

    @kya
    public static w40 getInstance() {
        if (c != null) {
            return c;
        }
        synchronized (w40.class) {
            try {
                if (c == null) {
                    c = new w40();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @kya
    public static Executor getMainThreadExecutor() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Runnable runnable) {
        getInstance().postToMainThread(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(Runnable runnable) {
        getInstance().executeOnDiskIO(runnable);
    }

    @Override // defpackage.qyf
    public void executeOnDiskIO(@kya Runnable runnable) {
        this.a.executeOnDiskIO(runnable);
    }

    @Override // defpackage.qyf
    public boolean isMainThread() {
        return this.a.isMainThread();
    }

    @Override // defpackage.qyf
    public void postToMainThread(@kya Runnable runnable) {
        this.a.postToMainThread(runnable);
    }

    public void setDelegate(@l1b qyf qyfVar) {
        if (qyfVar == null) {
            qyfVar = this.b;
        }
        this.a = qyfVar;
    }
}
