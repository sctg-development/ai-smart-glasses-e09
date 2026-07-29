package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public class tfc {
    public static final tfc a = findPlatform();

    public static class a extends tfc {

        /* JADX INFO: renamed from: tfc$a$a, reason: collision with other inner class name */
        public static class ExecutorC0695a implements Executor {
            public final Handler a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.a.post(runnable);
            }
        }

        @Override // defpackage.tfc
        public Executor defaultCallbackExecutor() {
            return new ExecutorC0695a();
        }
    }

    private static tfc findPlatform() {
        try {
            Class.forName("android.os.Build");
            return new a();
        } catch (ClassNotFoundException unused) {
            return new tfc();
        }
    }

    public static tfc get() {
        tfc tfcVar = a;
        jg8.e(tfcVar.getClass().toString());
        return tfcVar;
    }

    public Executor defaultCallbackExecutor() {
        return Executors.newCachedThreadPool();
    }

    public void execute(Runnable runnable) {
        defaultCallbackExecutor().execute(runnable);
    }
}
