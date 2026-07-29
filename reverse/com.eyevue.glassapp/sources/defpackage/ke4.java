package defpackage;

import android.os.SystemClock;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class ke4 {
    public static final String j = "DownloadDispatcher";

    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})
    public int a;
    public final List<ee4> b;
    public final List<ee4> c;
    public final List<ee4> d;
    public final List<ee4> e;
    public final AtomicInteger f;

    @l1b
    public volatile ExecutorService g;
    public final AtomicInteger h;

    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})
    public pf4 i;

    public ke4() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    private synchronized void cancelLocked(oe7[] oe7VarArr) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        u8h.d(j, "start cancel bunch task manually: " + oe7VarArr.length);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (oe7 oe7Var : oe7VarArr) {
                filterCanceledCalls(oe7Var, arrayList, arrayList2);
            }
            handleCanceledCalls(arrayList, arrayList2);
            u8h.d(j, "finish cancel bunch task manually: " + oe7VarArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
        } catch (Throwable th) {
            handleCanceledCalls(arrayList, arrayList2);
            u8h.d(j, "finish cancel bunch task manually: " + oe7VarArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
            throw th;
        }
    }

    private synchronized void enqueueIgnorePriority(rf4 rf4Var) {
        try {
            ee4 ee4VarCreate = ee4.create(rf4Var, true, this.i);
            if (runningAsyncSize() < this.a) {
                this.c.add(ee4VarCreate);
                b().execute(ee4VarCreate);
            } else {
                this.b.add(ee4VarCreate);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void enqueueLocked(rf4[] rf4VarArr) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            u8h.d(j, "start enqueueLocked for bunch task: " + rf4VarArr.length);
            ArrayList<rf4> arrayList = new ArrayList();
            Collections.addAll(arrayList, rf4VarArr);
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            int size = this.b.size();
            try {
                ajb.with().downloadStrategy().inspectNetworkAvailable();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (rf4 rf4Var : arrayList) {
                    if (!d(rf4Var, arrayList2) && !inspectForConflict(rf4Var, arrayList3, arrayList4)) {
                        enqueueIgnorePriority(rf4Var);
                    }
                }
                ajb.with().callbackDispatcher().endTasks(arrayList2, arrayList3, arrayList4);
            } catch (UnknownHostException e) {
                ajb.with().callbackDispatcher().endTasksWithError(new ArrayList(arrayList), e);
            }
            if (size != this.b.size()) {
                Collections.sort(this.b);
            }
            u8h.d(j, "end enqueueLocked for bunch task: " + rf4VarArr.length + " consume " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void filterCanceledCalls(@kya oe7 oe7Var, @kya List<ee4> list, @kya List<ee4> list2) {
        try {
            Iterator<ee4> it = this.b.iterator();
            while (it.hasNext()) {
                ee4 next = it.next();
                rf4 rf4Var = next.b;
                if (rf4Var != oe7Var && rf4Var.getId() != oe7Var.getId()) {
                }
                if (!next.isCanceled() && !next.isFinishing()) {
                    it.remove();
                    list.add(next);
                    return;
                }
                return;
            }
            for (ee4 ee4Var : this.c) {
                rf4 rf4Var2 = ee4Var.b;
                if (rf4Var2 == oe7Var || rf4Var2.getId() == oe7Var.getId()) {
                    list.add(ee4Var);
                    list2.add(ee4Var);
                    return;
                }
            }
            for (ee4 ee4Var2 : this.d) {
                rf4 rf4Var3 = ee4Var2.b;
                if (rf4Var3 == oe7Var || rf4Var3.getId() == oe7Var.getId()) {
                    list.add(ee4Var2);
                    list2.add(ee4Var2);
                    return;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void handleCanceledCalls(@kya List<ee4> list, @kya List<ee4> list2) {
        try {
            u8h.d(j, "handle cancel calls, cancel calls: " + list2.size());
            if (!list2.isEmpty()) {
                for (ee4 ee4Var : list2) {
                    if (!ee4Var.cancel()) {
                        list.remove(ee4Var);
                    }
                }
            }
            u8h.d(j, "handle cancel calls, callback cancel event: " + list.size());
            if (!list.isEmpty()) {
                if (list.size() <= 1) {
                    ajb.with().callbackDispatcher().dispatch().taskEnd(list.get(0).b, pt4.CANCELED, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ee4> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().b);
                    }
                    ajb.with().callbackDispatcher().endTasksWithCanceled(arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean inspectForConflict(@kya rf4 rf4Var) {
        return inspectForConflict(rf4Var, null, null);
    }

    private synchronized void processCalls() {
        try {
            if (this.h.get() > 0) {
                return;
            }
            if (runningAsyncSize() >= this.a) {
                return;
            }
            if (this.b.isEmpty()) {
                return;
            }
            Iterator<ee4> it = this.b.iterator();
            while (it.hasNext()) {
                ee4 next = it.next();
                it.remove();
                rf4 rf4Var = next.b;
                if (isFileConflictAfterRun(rf4Var)) {
                    ajb.with().callbackDispatcher().dispatch().taskEnd(rf4Var, pt4.FILE_BUSY, null);
                } else {
                    this.c.add(next);
                    b().execute(next);
                    if (runningAsyncSize() >= this.a) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int runningAsyncSize() {
        return this.c.size() - this.f.get();
    }

    public static void setMaxParallelRunningCount(int i) {
        ke4 ke4VarDownloadDispatcher = ajb.with().downloadDispatcher();
        if (ke4VarDownloadDispatcher.getClass() == ke4.class) {
            ke4VarDownloadDispatcher.a = Math.max(1, i);
            return;
        }
        throw new IllegalStateException("The current dispatcher is " + ke4VarDownloadDispatcher + " not DownloadDispatcher exactly!");
    }

    public synchronized boolean a(oe7 oe7Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        u8h.d(j, "cancel manually: " + oe7Var.getId());
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        try {
            filterCanceledCalls(oe7Var, arrayList, arrayList2);
            handleCanceledCalls(arrayList, arrayList2);
        } catch (Throwable th) {
            handleCanceledCalls(arrayList, arrayList2);
            throw th;
        }
        return arrayList.size() > 0 || arrayList2.size() > 0;
    }

    public synchronized ExecutorService b() {
        try {
            if (this.g == null) {
                this.g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload Download", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.g;
    }

    public boolean c(@kya rf4 rf4Var) {
        return d(rf4Var, null);
    }

    public void cancel(oe7[] oe7VarArr) {
        this.h.incrementAndGet();
        cancelLocked(oe7VarArr);
        this.h.decrementAndGet();
        processCalls();
    }

    public void cancelAll() {
        this.h.incrementAndGet();
        ArrayList arrayList = new ArrayList();
        Iterator<ee4> it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b);
        }
        Iterator<ee4> it2 = this.c.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().b);
        }
        Iterator<ee4> it3 = this.d.iterator();
        while (it3.hasNext()) {
            arrayList.add(it3.next().b);
        }
        if (!arrayList.isEmpty()) {
            cancelLocked((oe7[]) arrayList.toArray(new rf4[arrayList.size()]));
        }
        this.h.decrementAndGet();
    }

    public boolean d(@kya rf4 rf4Var, @l1b Collection<rf4> collection) {
        if (!rf4Var.isPassIfAlreadyCompleted() || !ohf.isCompleted(rf4Var)) {
            return false;
        }
        if (rf4Var.getFilename() == null && !ajb.with().downloadStrategy().validFilenameFromStore(rf4Var)) {
            return false;
        }
        ajb.with().downloadStrategy().validInfoOnCompleted(rf4Var, this.i);
        if (collection != null) {
            collection.add(rf4Var);
            return true;
        }
        ajb.with().callbackDispatcher().dispatch().taskEnd(rf4Var, pt4.COMPLETED, null);
        return true;
    }

    public boolean e(@kya rf4 rf4Var, @kya Collection<ee4> collection, @l1b Collection<rf4> collection2, @l1b Collection<rf4> collection3) {
        qm1 qm1VarCallbackDispatcher = ajb.with().callbackDispatcher();
        Iterator<ee4> it = collection.iterator();
        while (it.hasNext()) {
            ee4 next = it.next();
            if (!next.isCanceled()) {
                if (next.equalsTask(rf4Var)) {
                    if (!next.isFinishing()) {
                        if (collection2 != null) {
                            collection2.add(rf4Var);
                        } else {
                            qm1VarCallbackDispatcher.dispatch().taskEnd(rf4Var, pt4.SAME_TASK_BUSY, null);
                        }
                        return true;
                    }
                    u8h.d(j, "task: " + rf4Var.getId() + " is finishing, move it to finishing list");
                    this.e.add(next);
                    it.remove();
                    return false;
                }
                File file = next.getFile();
                File file2 = rf4Var.getFile();
                if (file != null && file2 != null && file.equals(file2)) {
                    if (collection3 != null) {
                        collection3.add(rf4Var);
                    } else {
                        qm1VarCallbackDispatcher.dispatch().taskEnd(rf4Var, pt4.FILE_BUSY, null);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void enqueue(rf4[] rf4VarArr) {
        this.h.incrementAndGet();
        enqueueLocked(rf4VarArr);
        this.h.decrementAndGet();
    }

    public void execute(rf4 rf4Var) {
        u8h.d(j, "execute: " + rf4Var);
        synchronized (this) {
            try {
                if (c(rf4Var)) {
                    return;
                }
                if (inspectForConflict(rf4Var)) {
                    return;
                }
                ee4 ee4VarCreate = ee4.create(rf4Var, false, this.i);
                this.d.add(ee4VarCreate);
                f(ee4VarCreate);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(ee4 ee4Var) {
        ee4Var.run();
    }

    @l1b
    public synchronized rf4 findSameTask(rf4 rf4Var) {
        u8h.d(j, "findSameTask: " + rf4Var.getId());
        for (ee4 ee4Var : this.b) {
            if (!ee4Var.isCanceled() && ee4Var.equalsTask(rf4Var)) {
                return ee4Var.b;
            }
        }
        for (ee4 ee4Var2 : this.c) {
            if (!ee4Var2.isCanceled() && ee4Var2.equalsTask(rf4Var)) {
                return ee4Var2.b;
            }
        }
        for (ee4 ee4Var3 : this.d) {
            if (!ee4Var3.isCanceled() && ee4Var3.equalsTask(rf4Var)) {
                return ee4Var3.b;
            }
        }
        return null;
    }

    public synchronized void finish(ee4 ee4Var) {
        List<ee4> list;
        try {
            boolean z = ee4Var.c;
            if (this.e.contains(ee4Var)) {
                list = this.e;
            } else {
                list = z ? this.c : this.d;
            }
            if (!list.remove(ee4Var)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            if (z && ee4Var.isCanceled()) {
                this.f.decrementAndGet();
            }
            if (z) {
                processCalls();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flyingCanceled(ee4 ee4Var) {
        u8h.d(j, "flying canceled: " + ee4Var.b.getId());
        if (ee4Var.c) {
            this.f.incrementAndGet();
        }
    }

    public synchronized boolean isFileConflictAfterRun(@kya rf4 rf4Var) {
        rf4 rf4Var2;
        File file;
        rf4 rf4Var3;
        File file2;
        u8h.d(j, "is file conflict after run: " + rf4Var.getId());
        File file3 = rf4Var.getFile();
        if (file3 == null) {
            return false;
        }
        for (ee4 ee4Var : this.d) {
            if (!ee4Var.isCanceled() && (rf4Var3 = ee4Var.b) != rf4Var && (file2 = rf4Var3.getFile()) != null && file3.equals(file2)) {
                return true;
            }
        }
        for (ee4 ee4Var2 : this.c) {
            if (!ee4Var2.isCanceled() && (rf4Var2 = ee4Var2.b) != rf4Var && (file = rf4Var2.getFile()) != null && file3.equals(file)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isPending(rf4 rf4Var) {
        u8h.d(j, "isPending: " + rf4Var.getId());
        for (ee4 ee4Var : this.b) {
            if (!ee4Var.isCanceled() && ee4Var.equalsTask(rf4Var)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean isRunning(rf4 rf4Var) {
        u8h.d(j, "isRunning: " + rf4Var.getId());
        for (ee4 ee4Var : this.d) {
            if (!ee4Var.isCanceled() && ee4Var.equalsTask(rf4Var)) {
                return true;
            }
        }
        for (ee4 ee4Var2 : this.c) {
            if (!ee4Var2.isCanceled() && ee4Var2.equalsTask(rf4Var)) {
                return true;
            }
        }
        return false;
    }

    public void setDownloadStore(@kya pf4 pf4Var) {
        this.i = pf4Var;
    }

    public ke4(List<ee4> list, List<ee4> list2, List<ee4> list3, List<ee4> list4) {
        this.a = 5;
        this.f = new AtomicInteger();
        this.h = new AtomicInteger();
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = list4;
    }

    private boolean inspectForConflict(@kya rf4 rf4Var, @l1b Collection<rf4> collection, @l1b Collection<rf4> collection2) {
        return e(rf4Var, this.b, collection, collection2) || e(rf4Var, this.c, collection, collection2) || e(rf4Var, this.d, collection, collection2);
    }

    public void enqueue(rf4 rf4Var) {
        this.h.incrementAndGet();
        enqueueLocked(rf4Var);
        this.h.decrementAndGet();
    }

    public boolean cancel(oe7 oe7Var) {
        this.h.incrementAndGet();
        boolean zA = a(oe7Var);
        this.h.decrementAndGet();
        processCalls();
        return zA;
    }

    public boolean cancel(int i) {
        this.h.incrementAndGet();
        boolean zA = a(rf4.mockTaskForCompare(i));
        this.h.decrementAndGet();
        processCalls();
        return zA;
    }

    private synchronized void enqueueLocked(rf4 rf4Var) {
        u8h.d(j, "enqueueLocked for single task: " + rf4Var);
        if (c(rf4Var)) {
            return;
        }
        if (inspectForConflict(rf4Var)) {
            return;
        }
        int size = this.b.size();
        enqueueIgnorePriority(rf4Var);
        if (size != this.b.size()) {
            Collections.sort(this.b);
        }
    }
}
