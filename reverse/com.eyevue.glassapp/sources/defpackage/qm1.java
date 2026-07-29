package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qm1 {
    public static final String c = "CallbackDispatcher";
    public final ye4 a;
    public final Handler b;

    public class a implements Runnable {
        public final /* synthetic */ Collection a;
        public final /* synthetic */ Exception b;

        public a(Collection collection, Exception exc) {
            this.a = collection;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (rf4 rf4Var : this.a) {
                rf4Var.getListener().taskEnd(rf4Var, pt4.ERROR, this.b);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Collection a;
        public final /* synthetic */ Collection b;
        public final /* synthetic */ Collection c;

        public b(Collection collection, Collection collection2, Collection collection3) {
            this.a = collection;
            this.b = collection2;
            this.c = collection3;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (rf4 rf4Var : this.a) {
                rf4Var.getListener().taskEnd(rf4Var, pt4.COMPLETED, null);
            }
            for (rf4 rf4Var2 : this.b) {
                rf4Var2.getListener().taskEnd(rf4Var2, pt4.SAME_TASK_BUSY, null);
            }
            for (rf4 rf4Var3 : this.c) {
                rf4Var3.getListener().taskEnd(rf4Var3, pt4.FILE_BUSY, null);
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Collection a;

        public c(Collection collection) {
            this.a = collection;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (rf4 rf4Var : this.a) {
                rf4Var.getListener().taskEnd(rf4Var, pt4.CANCELED, null);
            }
        }
    }

    public static class d implements ye4 {

        @kya
        public final Handler a;

        public class a implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ long c;

            public a(rf4 rf4Var, int i, long j) {
                this.a = rf4Var;
                this.b = i;
                this.c = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().fetchEnd(this.a, this.b, this.c);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ pt4 b;
            public final /* synthetic */ Exception c;

            public b(rf4 rf4Var, pt4 pt4Var, Exception exc) {
                this.a = rf4Var;
                this.b = pt4Var;
                this.c = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().taskEnd(this.a, this.b, this.c);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ rf4 a;

            public c(rf4 rf4Var) {
                this.a = rf4Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().taskStart(this.a);
            }
        }

        /* JADX INFO: renamed from: qm1$d$d, reason: collision with other inner class name */
        public class RunnableC0616d implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ Map b;

            public RunnableC0616d(rf4 rf4Var, Map map) {
                this.a = rf4Var;
                this.b = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().connectTrialStart(this.a, this.b);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Map c;

            public e(rf4 rf4Var, int i, Map map) {
                this.a = rf4Var;
                this.b = i;
                this.c = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().connectTrialEnd(this.a, this.b, this.c);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ kb1 b;
            public final /* synthetic */ spd c;

            public f(rf4 rf4Var, kb1 kb1Var, spd spdVar) {
                this.a = rf4Var;
                this.b = kb1Var;
                this.c = spdVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().downloadFromBeginning(this.a, this.b, this.c);
            }
        }

        public class g implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ kb1 b;

            public g(rf4 rf4Var, kb1 kb1Var) {
                this.a = rf4Var;
                this.b = kb1Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().downloadFromBreakpoint(this.a, this.b);
            }
        }

        public class h implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Map c;

            public h(rf4 rf4Var, int i, Map map) {
                this.a = rf4Var;
                this.b = i;
                this.c = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().connectStart(this.a, this.b, this.c);
            }
        }

        public class i implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ Map d;

            public i(rf4 rf4Var, int i, int i2, Map map) {
                this.a = rf4Var;
                this.b = i;
                this.c = i2;
                this.d = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().connectEnd(this.a, this.b, this.c, this.d);
            }
        }

        public class j implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ long c;

            public j(rf4 rf4Var, int i, long j) {
                this.a = rf4Var;
                this.b = i;
                this.c = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().fetchStart(this.a, this.b, this.c);
            }
        }

        public class k implements Runnable {
            public final /* synthetic */ rf4 a;
            public final /* synthetic */ int b;
            public final /* synthetic */ long c;

            public k(rf4 rf4Var, int i, long j) {
                this.a = rf4Var;
                this.b = i;
                this.c = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.getListener().fetchProgress(this.a, this.b, this.c);
            }
        }

        public d(@kya Handler handler) {
            this.a = handler;
        }

        public void a(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
            ef4 monitor = ajb.with().getMonitor();
            if (monitor != null) {
                monitor.taskDownloadFromBeginning(rf4Var, kb1Var, spdVar);
            }
        }

        public void b(@kya rf4 rf4Var, @kya kb1 kb1Var) {
            ef4 monitor = ajb.with().getMonitor();
            if (monitor != null) {
                monitor.taskDownloadFromBreakpoint(rf4Var, kb1Var);
            }
        }

        public void c(rf4 rf4Var, pt4 pt4Var, @l1b Exception exc) {
            ef4 monitor = ajb.with().getMonitor();
            if (monitor != null) {
                monitor.taskEnd(rf4Var, pt4Var, exc);
            }
        }

        @Override // defpackage.ye4
        public void connectEnd(@kya rf4 rf4Var, int i2, int i3, @kya Map<String, List<String>> map) {
            u8h.d(qm1.c, "<----- finish connection task(" + rf4Var.getId() + ") block(" + i2 + ") code[" + i3 + "]" + map);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new i(rf4Var, i2, i3, map));
            } else {
                rf4Var.getListener().connectEnd(rf4Var, i2, i3, map);
            }
        }

        @Override // defpackage.ye4
        public void connectStart(@kya rf4 rf4Var, int i2, @kya Map<String, List<String>> map) {
            u8h.d(qm1.c, "-----> start connection task(" + rf4Var.getId() + ") block(" + i2 + ") " + map);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new h(rf4Var, i2, map));
            } else {
                rf4Var.getListener().connectStart(rf4Var, i2, map);
            }
        }

        @Override // defpackage.ye4
        public void connectTrialEnd(@kya rf4 rf4Var, int i2, @kya Map<String, List<String>> map) {
            u8h.d(qm1.c, "<----- finish trial task(" + rf4Var.getId() + ") code[" + i2 + "]" + map);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new e(rf4Var, i2, map));
            } else {
                rf4Var.getListener().connectTrialEnd(rf4Var, i2, map);
            }
        }

        @Override // defpackage.ye4
        public void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map) {
            u8h.d(qm1.c, "-----> start trial task(" + rf4Var.getId() + ") " + map);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new RunnableC0616d(rf4Var, map));
            } else {
                rf4Var.getListener().connectTrialStart(rf4Var, map);
            }
        }

        public void d(rf4 rf4Var) {
            ef4 monitor = ajb.with().getMonitor();
            if (monitor != null) {
                monitor.taskStart(rf4Var);
            }
        }

        @Override // defpackage.ye4
        public void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
            u8h.d(qm1.c, "downloadFromBeginning: " + rf4Var.getId());
            a(rf4Var, kb1Var, spdVar);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new f(rf4Var, kb1Var, spdVar));
            } else {
                rf4Var.getListener().downloadFromBeginning(rf4Var, kb1Var, spdVar);
            }
        }

        @Override // defpackage.ye4
        public void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var) {
            u8h.d(qm1.c, "downloadFromBreakpoint: " + rf4Var.getId());
            b(rf4Var, kb1Var);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new g(rf4Var, kb1Var));
            } else {
                rf4Var.getListener().downloadFromBreakpoint(rf4Var, kb1Var);
            }
        }

        @Override // defpackage.ye4
        public void fetchEnd(@kya rf4 rf4Var, int i2, long j2) {
            u8h.d(qm1.c, "fetchEnd: " + rf4Var.getId());
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new a(rf4Var, i2, j2));
            } else {
                rf4Var.getListener().fetchEnd(rf4Var, i2, j2);
            }
        }

        @Override // defpackage.ye4
        public void fetchProgress(@kya rf4 rf4Var, int i2, long j2) {
            if (rf4Var.getMinIntervalMillisCallbackProcess() > 0) {
                rf4.c.setLastCallbackProcessTs(rf4Var, SystemClock.uptimeMillis());
            }
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new k(rf4Var, i2, j2));
            } else {
                rf4Var.getListener().fetchProgress(rf4Var, i2, j2);
            }
        }

        @Override // defpackage.ye4
        public void fetchStart(@kya rf4 rf4Var, int i2, long j2) {
            u8h.d(qm1.c, "fetchStart: " + rf4Var.getId());
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new j(rf4Var, i2, j2));
            } else {
                rf4Var.getListener().fetchStart(rf4Var, i2, j2);
            }
        }

        @Override // defpackage.ye4
        public void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
            if (pt4Var == pt4.ERROR) {
                u8h.d(qm1.c, "taskEnd: " + rf4Var.getId() + com.blankj.utilcode.util.f.z + pt4Var + com.blankj.utilcode.util.f.z + exc);
            }
            c(rf4Var, pt4Var, exc);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new b(rf4Var, pt4Var, exc));
            } else {
                rf4Var.getListener().taskEnd(rf4Var, pt4Var, exc);
            }
        }

        @Override // defpackage.ye4
        public void taskStart(@kya rf4 rf4Var) {
            u8h.d(qm1.c, "taskStart: " + rf4Var.getId());
            d(rf4Var);
            if (rf4Var.isAutoCallbackToUIThread()) {
                this.a.post(new c(rf4Var));
            } else {
                rf4Var.getListener().taskStart(rf4Var);
            }
        }
    }

    public qm1(@kya Handler handler, @kya ye4 ye4Var) {
        this.b = handler;
        this.a = ye4Var;
    }

    public ye4 dispatch() {
        return this.a;
    }

    public void endTasks(@kya Collection<rf4> collection, @kya Collection<rf4> collection2, @kya Collection<rf4> collection3) {
        if (collection.size() == 0 && collection2.size() == 0 && collection3.size() == 0) {
            return;
        }
        u8h.d(c, "endTasks completed[" + collection.size() + "] sameTask[" + collection2.size() + "] fileBusy[" + collection3.size() + "]");
        if (collection.size() > 0) {
            Iterator<rf4> it = collection.iterator();
            while (it.hasNext()) {
                rf4 next = it.next();
                if (!next.isAutoCallbackToUIThread()) {
                    next.getListener().taskEnd(next, pt4.COMPLETED, null);
                    it.remove();
                }
            }
        }
        if (collection2.size() > 0) {
            Iterator<rf4> it2 = collection2.iterator();
            while (it2.hasNext()) {
                rf4 next2 = it2.next();
                if (!next2.isAutoCallbackToUIThread()) {
                    next2.getListener().taskEnd(next2, pt4.SAME_TASK_BUSY, null);
                    it2.remove();
                }
            }
        }
        if (collection3.size() > 0) {
            Iterator<rf4> it3 = collection3.iterator();
            while (it3.hasNext()) {
                rf4 next3 = it3.next();
                if (!next3.isAutoCallbackToUIThread()) {
                    next3.getListener().taskEnd(next3, pt4.FILE_BUSY, null);
                    it3.remove();
                }
            }
        }
        if (collection.size() == 0 && collection2.size() == 0 && collection3.size() == 0) {
            return;
        }
        this.b.post(new b(collection, collection2, collection3));
    }

    public void endTasksWithCanceled(@kya Collection<rf4> collection) {
        if (collection.size() <= 0) {
            return;
        }
        u8h.d(c, "endTasksWithCanceled canceled[" + collection.size() + "]");
        Iterator<rf4> it = collection.iterator();
        while (it.hasNext()) {
            rf4 next = it.next();
            if (!next.isAutoCallbackToUIThread()) {
                next.getListener().taskEnd(next, pt4.CANCELED, null);
                it.remove();
            }
        }
        this.b.post(new c(collection));
    }

    public void endTasksWithError(@kya Collection<rf4> collection, @kya Exception exc) {
        if (collection.size() <= 0) {
            return;
        }
        u8h.d(c, "endTasksWithError error[" + collection.size() + "] realCause: " + exc);
        Iterator<rf4> it = collection.iterator();
        while (it.hasNext()) {
            rf4 next = it.next();
            if (!next.isAutoCallbackToUIThread()) {
                next.getListener().taskEnd(next, pt4.ERROR, exc);
                it.remove();
            }
        }
        this.b.post(new a(collection, exc));
    }

    public boolean isFetchProcessMoment(rf4 rf4Var) {
        long minIntervalMillisCallbackProcess = rf4Var.getMinIntervalMillisCallbackProcess();
        return minIntervalMillisCallbackProcess <= 0 || SystemClock.uptimeMillis() - rf4.c.getLastCallbackProcessTs(rf4Var) >= minIntervalMillisCallbackProcess;
    }

    public qm1() {
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = handler;
        this.a = new d(handler);
    }
}
