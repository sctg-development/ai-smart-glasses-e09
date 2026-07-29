package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class wx3 extends zxh {
    public static final String c = u59.tagWithPrefix("DelegatingWkrFctry");
    public final List<zxh> b = new CopyOnWriteArrayList();

    @kya
    @mkh
    public List<zxh> a() {
        return this.b;
    }

    public final void addFactory(@kya zxh workerFactory) {
        this.b.add(workerFactory);
    }

    @Override // defpackage.zxh
    @l1b
    public final ListenableWorker createWorker(@kya Context appContext, @kya String workerClassName, @kya WorkerParameters workerParameters) {
        Iterator<zxh> it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ListenableWorker listenableWorkerCreateWorker = it.next().createWorker(appContext, workerClassName, workerParameters);
                if (listenableWorkerCreateWorker != null) {
                    return listenableWorkerCreateWorker;
                }
            } catch (Throwable th) {
                u59.get().error(c, String.format("Unable to instantiate a ListenableWorker (%s)", workerClassName), th);
                throw th;
            }
        }
        return null;
    }
}
