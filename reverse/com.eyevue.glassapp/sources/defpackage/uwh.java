package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class uwh implements Runnable {
    public static final String m = u59.tagWithPrefix("WorkForegroundRunnable");
    public final yne<Void> a = yne.create();
    public final Context b;
    public final rxh c;
    public final ListenableWorker d;
    public final me6 e;
    public final pyf f;

    public class a implements Runnable {
        public final /* synthetic */ yne a;

        public a(final yne val$foregroundFuture) {
            this.a = val$foregroundFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setFuture(uwh.this.d.getForegroundInfoAsync());
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ yne a;

        public b(final yne val$foregroundFuture) {
            this.a = val$foregroundFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                ke6 ke6Var = (ke6) this.a.get();
                if (ke6Var == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", uwh.this.c.c));
                }
                u59.get().debug(uwh.m, String.format("Updating notification for %s", uwh.this.c.c), new Throwable[0]);
                uwh.this.d.setRunInForeground(true);
                uwh uwhVar = uwh.this;
                uwhVar.a.setFuture(uwhVar.e.setForegroundAsync(uwhVar.b, uwhVar.d.getId(), ke6Var));
            } catch (Throwable th) {
                uwh.this.a.setException(th);
            }
        }
    }

    @nrf({"LambdaLast"})
    public uwh(@kya Context context, @kya rxh workSpec, @kya ListenableWorker worker, @kya me6 foregroundUpdater, @kya pyf taskExecutor) {
        this.b = context;
        this.c = workSpec;
        this.d = worker;
        this.e = foregroundUpdater;
        this.f = taskExecutor;
    }

    @kya
    public lx8<Void> getFuture() {
        return this.a;
    }

    @Override // java.lang.Runnable
    @nrf({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.c.q || we1.isAtLeastS()) {
            this.a.set(null);
            return;
        }
        yne yneVarCreate = yne.create();
        this.f.getMainThreadExecutor().execute(new a(yneVarCreate));
        yneVarCreate.addListener(new b(yneVarCreate), this.f.getMainThreadExecutor());
    }
}
