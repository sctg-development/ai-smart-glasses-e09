package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zxh {
    public static final String a = u59.tagWithPrefix("WorkerFactory");

    public class a extends zxh {
        @Override // defpackage.zxh
        @l1b
        public ListenableWorker createWorker(@kya Context appContext, @kya String workerClassName, @kya WorkerParameters workerParameters) {
            return null;
        }
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static zxh getDefaultWorkerFactory() {
        return new a();
    }

    @l1b
    public abstract ListenableWorker createWorker(@kya Context appContext, @kya String workerClassName, @kya WorkerParameters workerParameters);

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public final ListenableWorker createWorkerWithDefaultFallback(@kya Context appContext, @kya String workerClassName, @kya WorkerParameters workerParameters) {
        Class clsAsSubclass;
        ListenableWorker listenableWorkerCreateWorker = createWorker(appContext, workerClassName, workerParameters);
        if (listenableWorkerCreateWorker == null) {
            try {
                clsAsSubclass = Class.forName(workerClassName).asSubclass(ListenableWorker.class);
            } catch (Throwable th) {
                u59.get().error(a, "Invalid class: " + workerClassName, th);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    listenableWorkerCreateWorker = (ListenableWorker) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                } catch (Throwable th2) {
                    u59.get().error(a, "Could not instantiate " + workerClassName, th2);
                }
            }
        }
        if (listenableWorkerCreateWorker == null || !listenableWorkerCreateWorker.isUsed()) {
            return listenableWorkerCreateWorker;
        }
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), workerClassName));
    }
}
