package androidx.work;

import android.content.Context;
import androidx.annotation.Keep;
import defpackage.ayh;
import defpackage.kya;
import defpackage.lx8;
import defpackage.nrf;
import defpackage.yne;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Worker extends ListenableWorker {
    public yne<ListenableWorker.a> f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.f.set(Worker.this.doWork());
            } catch (Throwable th) {
                Worker.this.f.setException(th);
            }
        }
    }

    @Keep
    @nrf({"BanKeepAnnotation"})
    public Worker(@kya Context context, @kya WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @kya
    @ayh
    public abstract ListenableWorker.a doWork();

    @Override // androidx.work.ListenableWorker
    @kya
    public final lx8<ListenableWorker.a> startWork() {
        this.f = yne.create();
        getBackgroundExecutor().execute(new a());
        return this.f;
    }
}
