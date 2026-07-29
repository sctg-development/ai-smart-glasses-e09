package defpackage;

import android.os.AsyncTask;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class q05 {
    public static final int a = 4;
    public static final Executor b = TaskExecutors.MAIN_THREAD;
    public static final Executor c = new j63();
    public static final Executor d = new q9g(4, AsyncTask.THREAD_POOL_EXECUTOR);

    private q05() {
    }
}
