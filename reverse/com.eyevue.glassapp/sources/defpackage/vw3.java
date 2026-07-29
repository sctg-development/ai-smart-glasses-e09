package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class vw3 {
    public static final String d = u59.tagWithPrefix("DelayedWorkTracker");
    public final ty6 a;
    public final gvd b;
    public final Map<String, Runnable> c = new HashMap();

    public class a implements Runnable {
        public final /* synthetic */ rxh a;

        public a(final rxh val$workSpec) {
            this.a = val$workSpec;
        }

        @Override // java.lang.Runnable
        public void run() {
            u59.get().debug(vw3.d, String.format("Scheduling work %s", this.a.a), new Throwable[0]);
            vw3.this.a.schedule(this.a);
        }
    }

    public vw3(@kya ty6 scheduler, @kya gvd runnableScheduler) {
        this.a = scheduler;
        this.b = runnableScheduler;
    }

    public void schedule(@kya final rxh workSpec) {
        Runnable runnableRemove = this.c.remove(workSpec.a);
        if (runnableRemove != null) {
            this.b.cancel(runnableRemove);
        }
        a aVar = new a(workSpec);
        this.c.put(workSpec.a, aVar);
        this.b.scheduleWithDelay(workSpec.calculateNextRunTime() - System.currentTimeMillis(), aVar);
    }

    public void unschedule(@kya String workSpecId) {
        Runnable runnableRemove = this.c.remove(workSpecId);
        if (runnableRemove != null) {
            this.b.cancel(runnableRemove);
        }
    }
}
