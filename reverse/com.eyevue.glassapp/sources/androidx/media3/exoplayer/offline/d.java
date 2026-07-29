package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.scheduler.Requirements;
import defpackage.be4;
import defpackage.df4;
import defpackage.f4h;
import defpackage.gk1;
import defpackage.hg3;
import defpackage.je4;
import defpackage.jf4;
import defpackage.jh3;
import defpackage.l1b;
import defpackage.nu7;
import defpackage.pmd;
import defpackage.q49;
import defpackage.r80;
import defpackage.se4;
import defpackage.uf4;
import defpackage.vv1;
import defpackage.x8h;
import defpackage.xyh;
import defpackage.zj1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class d {
    public static final int A = 5;
    public static final int B = 6;
    public static final int C = 7;
    public static final int D = 8;
    public static final int E = 9;
    public static final int F = 10;
    public static final int G = 11;
    public static final int H = 12;
    public static final int I = 13;
    public static final String J = "DownloadManager";
    public static final int q = 3;
    public static final int r = 5;
    public static final Requirements s = new Requirements(1);
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 3;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 3;
    public static final int z = 4;
    public final Context a;
    public final xyh b;
    public final Handler c;
    public final c d;
    public final pmd.c e;
    public final CopyOnWriteArraySet<InterfaceC0153d> f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public List<be4> o;
    public pmd p;

    public static final class b {
        public final be4 a;
        public final boolean b;
        public final List<be4> c;

        @l1b
        public final Exception d;

        public b(be4 be4Var, boolean z, List<be4> list, @l1b Exception exc) {
            this.a = be4Var;
            this.b = z;
            this.c = list;
            this.d = exc;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.offline.d$d, reason: collision with other inner class name */
    public interface InterfaceC0153d {
        default void onDownloadChanged(d dVar, be4 be4Var, @l1b Exception exc) {
        }

        default void onDownloadRemoved(d dVar, be4 be4Var) {
        }

        default void onDownloadsPausedChanged(d dVar, boolean z) {
        }

        default void onIdle(d dVar) {
        }

        default void onInitialized(d dVar) {
        }

        default void onRequirementsStateChanged(d dVar, Requirements requirements, int i) {
        }

        default void onWaitingForRequirementsChanged(d dVar, boolean z) {
        }
    }

    public static class e extends Thread implements androidx.media3.exoplayer.offline.e.a {

        @l1b
        public Exception C;
        public long F;
        public final DownloadRequest a;
        public final androidx.media3.exoplayer.offline.e b;
        public final jf4 c;
        public final boolean d;
        public final int e;

        @l1b
        public volatile c f;
        public volatile boolean m;

        private static int getRetryDelayMillis(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }

        public void cancel(boolean z) {
            if (z) {
                this.f = null;
            }
            if (this.m) {
                return;
            }
            this.m = true;
            this.b.cancel();
            interrupt();
        }

        @Override // androidx.media3.exoplayer.offline.e.a
        public void onProgress(long j, long j2, float f) {
            this.c.a = j2;
            this.c.b = f;
            if (j != this.F) {
                this.F = j;
                c cVar = this.f;
                if (cVar != null) {
                    cVar.obtainMessage(11, (int) (j >> 32), (int) j, this).sendToTarget();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.d) {
                    this.b.remove();
                } else {
                    long j = -1;
                    int i = 0;
                    while (!this.m) {
                        try {
                            this.b.download(this);
                            break;
                        } catch (IOException e) {
                            if (!this.m) {
                                long j2 = this.c.a;
                                if (j2 != j) {
                                    i = 0;
                                    j = j2;
                                }
                                i++;
                                if (i > this.e) {
                                    throw e;
                                }
                                Thread.sleep(getRetryDelayMillis(i));
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e2) {
                this.C = e2;
            }
            c cVar = this.f;
            if (cVar != null) {
                cVar.obtainMessage(10, this).sendToTarget();
            }
        }

        private e(DownloadRequest downloadRequest, androidx.media3.exoplayer.offline.e eVar, jf4 jf4Var, boolean z, int i, c cVar) {
            this.a = downloadRequest;
            this.b = eVar;
            this.c = jf4Var;
            this.d = z;
            this.e = i;
            this.f = cVar;
            this.F = -1L;
        }
    }

    public d(Context context, jh3 jh3Var, zj1 zj1Var, hg3.a aVar, Executor executor) {
        this(context, new androidx.media3.exoplayer.offline.a(jh3Var), new androidx.media3.exoplayer.offline.b(new gk1.d().setCache(zj1Var).setUpstreamDataSourceFactory(aVar), executor));
    }

    public static be4 c(be4 be4Var, DownloadRequest downloadRequest, int i, long j) {
        int i2;
        int i3 = be4Var.b;
        long j2 = (i3 == 5 || be4Var.isTerminalState()) ? j : be4Var.c;
        if (i3 == 5 || i3 == 7) {
            i2 = 7;
        } else {
            i2 = i != 0 ? 1 : 0;
        }
        return new be4(be4Var.a.copyWithMergedRequest(downloadRequest), i2, j2, j, -1L, i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMainMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            onInitialized((List) message.obj);
        } else if (i == 2) {
            onMessageProcessed(message.arg1, message.arg2);
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            onDownloadUpdate((b) message.obj);
        }
        return true;
    }

    private void notifyWaitingForRequirementsChanged() {
        Iterator<InterfaceC0153d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onWaitingForRequirementsChanged(this, this.n);
        }
    }

    private void onDownloadUpdate(b bVar) {
        this.o = Collections.unmodifiableList(bVar.c);
        be4 be4Var = bVar.a;
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        if (bVar.b) {
            Iterator<InterfaceC0153d> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onDownloadRemoved(this, be4Var);
            }
        } else {
            Iterator<InterfaceC0153d> it2 = this.f.iterator();
            while (it2.hasNext()) {
                it2.next().onDownloadChanged(this, be4Var, bVar.d);
            }
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void onInitialized(List<be4> list) {
        this.i = true;
        this.o = Collections.unmodifiableList(list);
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<InterfaceC0153d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onInitialized(this);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void onMessageProcessed(int i, int i2) {
        this.g -= i;
        this.h = i2;
        if (isIdle()) {
            Iterator<InterfaceC0153d> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().onIdle(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRequirementsStateChanged(pmd pmdVar, int i) {
        Requirements requirements = pmdVar.getRequirements();
        if (this.m != i) {
            this.m = i;
            this.g++;
            this.d.obtainMessage(3, i, 0).sendToTarget();
        }
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<InterfaceC0153d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onRequirementsStateChanged(this, requirements, i);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private void setDownloadsPaused(boolean z2) {
        if (this.j == z2) {
            return;
        }
        this.j = z2;
        this.g++;
        this.d.obtainMessage(2, z2 ? 1 : 0, 0).sendToTarget();
        boolean zUpdateWaitingForRequirements = updateWaitingForRequirements();
        Iterator<InterfaceC0153d> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().onDownloadsPausedChanged(this, z2);
        }
        if (zUpdateWaitingForRequirements) {
            notifyWaitingForRequirementsChanged();
        }
    }

    private boolean updateWaitingForRequirements() {
        boolean z2;
        if (!this.j && this.m != 0) {
            int i = 0;
            while (true) {
                if (i >= this.o.size()) {
                    z2 = false;
                    break;
                }
                if (this.o.get(i).b == 0) {
                    z2 = true;
                    break;
                }
                i++;
            }
        } else {
            z2 = false;
            break;
        }
        boolean z3 = this.n != z2;
        this.n = z2;
        return z3;
    }

    public void addDownload(DownloadRequest downloadRequest) {
        addDownload(downloadRequest, 0);
    }

    public void addListener(InterfaceC0153d interfaceC0153d) {
        r80.checkNotNull(interfaceC0153d);
        this.f.add(interfaceC0153d);
    }

    public Looper getApplicationLooper() {
        return this.c.getLooper();
    }

    public List<be4> getCurrentDownloads() {
        return this.o;
    }

    public se4 getDownloadIndex() {
        return this.b;
    }

    public boolean getDownloadsPaused() {
        return this.j;
    }

    public int getMaxParallelDownloads() {
        return this.k;
    }

    public int getMinRetryCount() {
        return this.l;
    }

    public int getNotMetRequirements() {
        return this.m;
    }

    public Requirements getRequirements() {
        return this.p.getRequirements();
    }

    public boolean isIdle() {
        return this.h == 0 && this.g == 0;
    }

    public boolean isInitialized() {
        return this.i;
    }

    public boolean isWaitingForRequirements() {
        return this.n;
    }

    public void pauseDownloads() {
        setDownloadsPaused(true);
    }

    public void release() {
        synchronized (this.d) {
            try {
                c cVar = this.d;
                if (cVar.a) {
                    return;
                }
                cVar.sendEmptyMessage(13);
                boolean z2 = false;
                while (true) {
                    c cVar2 = this.d;
                    if (cVar2.a) {
                        break;
                    }
                    try {
                        cVar2.wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                this.c.removeCallbacksAndMessages(null);
                this.p.stop();
                this.o = Collections.emptyList();
                this.g = 0;
                this.h = 0;
                this.i = false;
                this.m = 0;
                this.n = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAllDownloads() {
        this.g++;
        this.d.obtainMessage(9).sendToTarget();
    }

    public void removeDownload(String str) {
        this.g++;
        this.d.obtainMessage(8, str).sendToTarget();
    }

    public void removeListener(InterfaceC0153d interfaceC0153d) {
        this.f.remove(interfaceC0153d);
    }

    public void resumeDownloads() {
        setDownloadsPaused(false);
    }

    public void setMaxParallelDownloads(@nu7(from = 1) int i) {
        r80.checkArgument(i > 0);
        if (this.k == i) {
            return;
        }
        this.k = i;
        this.g++;
        this.d.obtainMessage(5, i, 0).sendToTarget();
    }

    public void setMinRetryCount(int i) {
        r80.checkArgument(i >= 0);
        if (this.l == i) {
            return;
        }
        this.l = i;
        this.g++;
        this.d.obtainMessage(6, i, 0).sendToTarget();
    }

    public void setRequirements(Requirements requirements) {
        if (requirements.equals(this.p.getRequirements())) {
            return;
        }
        this.p.stop();
        pmd pmdVar = new pmd(this.a, this.e, requirements);
        this.p = pmdVar;
        onRequirementsStateChanged(this.p, pmdVar.start());
    }

    public void setStopReason(@l1b String str, int i) {
        this.g++;
        this.d.obtainMessage(4, i, 0, str).sendToTarget();
    }

    public void addDownload(DownloadRequest downloadRequest, int i) {
        this.g++;
        this.d.obtainMessage(7, i, 0, downloadRequest).sendToTarget();
    }

    public d(Context context, xyh xyhVar, uf4 uf4Var) {
        this.a = context.getApplicationContext();
        this.b = xyhVar;
        this.k = 3;
        this.l = 5;
        this.j = true;
        this.o = Collections.emptyList();
        this.f = new CopyOnWriteArraySet<>();
        Handler handlerCreateHandlerForCurrentOrMainLooper = x8h.createHandlerForCurrentOrMainLooper(new Handler.Callback() { // from class: af4
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.a.handleMainMessage(message);
            }
        });
        this.c = handlerCreateHandlerForCurrentOrMainLooper;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadManager");
        handlerThread.start();
        c cVar = new c(handlerThread, xyhVar, uf4Var, handlerCreateHandlerForCurrentOrMainLooper, this.k, this.l, this.j);
        this.d = cVar;
        pmd.c cVar2 = new pmd.c() { // from class: bf4
            @Override // pmd.c
            public final void onRequirementsStateChanged(pmd pmdVar, int i) {
                this.a.onRequirementsStateChanged(pmdVar, i);
            }
        };
        this.e = cVar2;
        pmd pmdVar = new pmd(context, cVar2, s);
        this.p = pmdVar;
        int iStart = pmdVar.start();
        this.m = iStart;
        this.g = 1;
        cVar.obtainMessage(1, iStart, 0).sendToTarget();
    }

    public static final class c extends Handler {
        public static final int n = 5000;
        public boolean a;
        public final HandlerThread b;
        public final xyh c;
        public final uf4 d;
        public final Handler e;
        public final ArrayList<be4> f;
        public final HashMap<String, e> g;
        public int h;
        public boolean i;
        public int j;
        public int k;
        public int l;
        public boolean m;

        public c(HandlerThread handlerThread, xyh xyhVar, uf4 uf4Var, Handler handler, int i, int i2, boolean z) {
            super(handlerThread.getLooper());
            this.b = handlerThread;
            this.c = xyhVar;
            this.d = uf4Var;
            this.e = handler;
            this.j = i;
            this.k = i2;
            this.i = z;
            this.f = new ArrayList<>();
            this.g = new HashMap<>();
        }

        private void addDownload(DownloadRequest downloadRequest, int i) {
            be4 download = getDownload(downloadRequest.a, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (download != null) {
                putDownload(d.c(download, downloadRequest, i, jCurrentTimeMillis));
            } else {
                putDownload(new be4(downloadRequest, i == 0 ? 0 : 1, jCurrentTimeMillis, jCurrentTimeMillis, -1L, i, 0));
            }
            syncTasks();
        }

        private boolean canDownloadsRun() {
            return !this.i && this.h == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int compareStartTimes(be4 be4Var, be4 be4Var2) {
            return Long.compare(be4Var.c, be4Var2.c);
        }

        private static be4 copyDownloadWithState(be4 be4Var, int i, int i2) {
            return new be4(be4Var.a, i, be4Var.c, System.currentTimeMillis(), be4Var.e, i2, 0, be4Var.h);
        }

        @l1b
        private be4 getDownload(String str, boolean z) {
            int downloadIndex = getDownloadIndex(str);
            if (downloadIndex != -1) {
                return this.f.get(downloadIndex);
            }
            if (!z) {
                return null;
            }
            try {
                return this.c.getDownload(str);
            } catch (IOException e) {
                q49.e("DownloadManager", "Failed to load download: " + str, e);
                return null;
            }
        }

        private int getDownloadIndex(String str) {
            for (int i = 0; i < this.f.size(); i++) {
                if (this.f.get(i).a.a.equals(str)) {
                    return i;
                }
            }
            return -1;
        }

        private void initialize(int i) {
            this.h = i;
            je4 downloads = null;
            try {
                try {
                    this.c.setDownloadingStatesToQueued();
                    downloads = this.c.getDownloads(0, 1, 2, 5, 7);
                    while (downloads.moveToNext()) {
                        this.f.add(downloads.getDownload());
                    }
                } catch (IOException e) {
                    q49.e("DownloadManager", "Failed to load index.", e);
                    this.f.clear();
                }
                x8h.closeQuietly(downloads);
                this.e.obtainMessage(1, new ArrayList(this.f)).sendToTarget();
                syncTasks();
            } catch (Throwable th) {
                x8h.closeQuietly(downloads);
                throw th;
            }
        }

        private void onContentLengthChanged(e eVar, long j) {
            be4 be4Var = (be4) r80.checkNotNull(getDownload(eVar.a.a, false));
            if (j == be4Var.e || j == -1) {
                return;
            }
            putDownload(new be4(be4Var.a, be4Var.b, be4Var.c, System.currentTimeMillis(), j, be4Var.f, be4Var.g, be4Var.h));
        }

        private void onDownloadTaskStopped(be4 be4Var, @l1b Exception exc) {
            be4 be4Var2 = new be4(be4Var.a, exc == null ? 3 : 4, be4Var.c, System.currentTimeMillis(), be4Var.e, be4Var.f, exc == null ? 0 : 1, be4Var.h);
            this.f.remove(getDownloadIndex(be4Var2.a.a));
            try {
                this.c.putDownload(be4Var2);
            } catch (IOException e) {
                q49.e("DownloadManager", "Failed to update index.", e);
            }
            this.e.obtainMessage(3, new b(be4Var2, false, new ArrayList(this.f), exc)).sendToTarget();
        }

        private void onRemoveTaskStopped(be4 be4Var) {
            if (be4Var.b == 7) {
                int i = be4Var.f;
                putDownloadWithState(be4Var, i == 0 ? 0 : 1, i);
                syncTasks();
            } else {
                this.f.remove(getDownloadIndex(be4Var.a.a));
                try {
                    this.c.removeDownload(be4Var.a.a);
                } catch (IOException unused) {
                    q49.e("DownloadManager", "Failed to remove from database");
                }
                this.e.obtainMessage(3, new b(be4Var, true, new ArrayList(this.f), null)).sendToTarget();
            }
        }

        private void onTaskStopped(e eVar) {
            String str = eVar.a.a;
            this.g.remove(str);
            boolean z = eVar.d;
            if (z) {
                this.m = false;
            } else {
                int i = this.l - 1;
                this.l = i;
                if (i == 0) {
                    removeMessages(12);
                }
            }
            if (eVar.m) {
                syncTasks();
                return;
            }
            Exception exc = eVar.C;
            if (exc != null) {
                q49.e("DownloadManager", "Task failed: " + eVar.a + ", " + z, exc);
            }
            be4 be4Var = (be4) r80.checkNotNull(getDownload(str, false));
            int i2 = be4Var.b;
            if (i2 == 2) {
                r80.checkState(!z);
                onDownloadTaskStopped(be4Var, exc);
            } else {
                if (i2 != 5 && i2 != 7) {
                    throw new IllegalStateException();
                }
                r80.checkState(z);
                onRemoveTaskStopped(be4Var);
            }
            syncTasks();
        }

        private be4 putDownload(be4 be4Var) {
            int i = be4Var.b;
            r80.checkState((i == 3 || i == 4) ? false : true);
            int downloadIndex = getDownloadIndex(be4Var.a.a);
            if (downloadIndex == -1) {
                this.f.add(be4Var);
                Collections.sort(this.f, new df4());
            } else {
                boolean z = be4Var.c != this.f.get(downloadIndex).c;
                this.f.set(downloadIndex, be4Var);
                if (z) {
                    Collections.sort(this.f, new df4());
                }
            }
            try {
                this.c.putDownload(be4Var);
            } catch (IOException e) {
                q49.e("DownloadManager", "Failed to update index.", e);
            }
            this.e.obtainMessage(3, new b(be4Var, false, new ArrayList(this.f), null)).sendToTarget();
            return be4Var;
        }

        private be4 putDownloadWithState(be4 be4Var, int i, int i2) {
            r80.checkState((i == 3 || i == 4) ? false : true);
            return putDownload(copyDownloadWithState(be4Var, i, i2));
        }

        private void release() {
            Iterator<e> it = this.g.values().iterator();
            while (it.hasNext()) {
                it.next().cancel(true);
            }
            try {
                this.c.setDownloadingStatesToQueued();
            } catch (IOException e) {
                q49.e("DownloadManager", "Failed to update index.", e);
            }
            this.f.clear();
            this.b.quit();
            synchronized (this) {
                this.a = true;
                notifyAll();
            }
        }

        private void removeAllDownloads() {
            ArrayList arrayList = new ArrayList();
            try {
                je4 downloads = this.c.getDownloads(3, 4);
                while (downloads.moveToNext()) {
                    try {
                        arrayList.add(downloads.getDownload());
                    } catch (Throwable th) {
                        if (downloads != null) {
                            try {
                                downloads.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                downloads.close();
            } catch (IOException unused) {
                q49.e("DownloadManager", "Failed to load downloads.");
            }
            for (int i = 0; i < this.f.size(); i++) {
                ArrayList<be4> arrayList2 = this.f;
                arrayList2.set(i, copyDownloadWithState(arrayList2.get(i), 5, 0));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.f.add(copyDownloadWithState((be4) arrayList.get(i2), 5, 0));
            }
            Collections.sort(this.f, new df4());
            try {
                this.c.setStatesToRemoving();
            } catch (IOException e) {
                q49.e("DownloadManager", "Failed to update index.", e);
            }
            ArrayList arrayList3 = new ArrayList(this.f);
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                this.e.obtainMessage(3, new b(this.f.get(i3), false, arrayList3, null)).sendToTarget();
            }
            syncTasks();
        }

        private void removeDownload(String str) {
            be4 download = getDownload(str, true);
            if (download != null) {
                putDownloadWithState(download, 5, 0);
                syncTasks();
            } else {
                q49.e("DownloadManager", "Failed to remove nonexistent download: " + str);
            }
        }

        private void setDownloadsPaused(boolean z) {
            this.i = z;
            syncTasks();
        }

        private void setMaxParallelDownloads(int i) {
            this.j = i;
            syncTasks();
        }

        private void setMinRetryCount(int i) {
            this.k = i;
        }

        private void setNotMetRequirements(int i) {
            this.h = i;
            syncTasks();
        }

        private void setStopReason(@l1b String str, int i) {
            if (str == null) {
                for (int i2 = 0; i2 < this.f.size(); i2++) {
                    setStopReason(this.f.get(i2), i);
                }
                try {
                    this.c.setStopReason(i);
                } catch (IOException e) {
                    q49.e("DownloadManager", "Failed to set manual stop reason", e);
                }
            } else {
                be4 download = getDownload(str, false);
                if (download != null) {
                    setStopReason(download, i);
                } else {
                    try {
                        this.c.setStopReason(str, i);
                    } catch (IOException e2) {
                        q49.e("DownloadManager", "Failed to set manual stop reason: " + str, e2);
                    }
                }
            }
            syncTasks();
        }

        private void syncDownloadingDownload(e eVar, be4 be4Var, int i) {
            r80.checkState(!eVar.d);
            if (!canDownloadsRun() || i >= this.j) {
                putDownloadWithState(be4Var, 0, 0);
                eVar.cancel(false);
            }
        }

        @vv1
        @l1b
        private e syncQueuedDownload(@l1b e eVar, be4 be4Var) {
            if (eVar != null) {
                r80.checkState(!eVar.d);
                eVar.cancel(false);
                return eVar;
            }
            if (!canDownloadsRun() || this.l >= this.j) {
                return null;
            }
            be4 be4VarPutDownloadWithState = putDownloadWithState(be4Var, 2, 0);
            e eVar2 = new e(be4VarPutDownloadWithState.a, this.d.createDownloader(be4VarPutDownloadWithState.a), be4VarPutDownloadWithState.h, false, this.k, this);
            this.g.put(be4VarPutDownloadWithState.a.a, eVar2);
            int i = this.l;
            this.l = i + 1;
            if (i == 0) {
                sendEmptyMessageDelayed(12, 5000L);
            }
            eVar2.start();
            return eVar2;
        }

        private void syncRemovingDownload(@l1b e eVar, be4 be4Var) {
            if (eVar != null) {
                if (eVar.d) {
                    return;
                }
                eVar.cancel(false);
            } else {
                if (this.m) {
                    return;
                }
                e eVar2 = new e(be4Var.a, this.d.createDownloader(be4Var.a), be4Var.h, true, this.k, this);
                this.g.put(be4Var.a.a, eVar2);
                this.m = true;
                eVar2.start();
            }
        }

        private void syncStoppedDownload(@l1b e eVar) {
            if (eVar != null) {
                r80.checkState(!eVar.d);
                eVar.cancel(false);
            }
        }

        private void syncTasks() {
            int i = 0;
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                be4 be4Var = this.f.get(i2);
                e eVarSyncQueuedDownload = this.g.get(be4Var.a.a);
                int i3 = be4Var.b;
                if (i3 == 0) {
                    eVarSyncQueuedDownload = syncQueuedDownload(eVarSyncQueuedDownload, be4Var);
                } else if (i3 == 1) {
                    syncStoppedDownload(eVarSyncQueuedDownload);
                } else if (i3 == 2) {
                    r80.checkNotNull(eVarSyncQueuedDownload);
                    syncDownloadingDownload(eVarSyncQueuedDownload, be4Var, i);
                } else {
                    if (i3 != 5 && i3 != 7) {
                        throw new IllegalStateException();
                    }
                    syncRemovingDownload(eVarSyncQueuedDownload, be4Var);
                }
                if (eVarSyncQueuedDownload != null && !eVarSyncQueuedDownload.d) {
                    i++;
                }
            }
        }

        private void updateProgress() {
            for (int i = 0; i < this.f.size(); i++) {
                be4 be4Var = this.f.get(i);
                if (be4Var.b == 2) {
                    try {
                        this.c.putDownload(be4Var);
                    } catch (IOException e) {
                        q49.e("DownloadManager", "Failed to update index.", e);
                    }
                }
            }
            sendEmptyMessageDelayed(12, 5000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = 0;
            switch (message.what) {
                case 1:
                    initialize(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 2:
                    setDownloadsPaused(message.arg1 != 0);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 3:
                    setNotMetRequirements(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 4:
                    setStopReason((String) message.obj, message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 5:
                    setMaxParallelDownloads(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 6:
                    setMinRetryCount(message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 7:
                    addDownload((DownloadRequest) message.obj, message.arg1);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 8:
                    removeDownload((String) message.obj);
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 9:
                    removeAllDownloads();
                    i = 1;
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 10:
                    onTaskStopped((e) message.obj);
                    this.e.obtainMessage(2, i, this.g.size()).sendToTarget();
                    return;
                case 11:
                    onContentLengthChanged((e) message.obj, x8h.toLong(message.arg1, message.arg2));
                    return;
                case 12:
                    updateProgress();
                    return;
                case 13:
                    release();
                    return;
                default:
                    throw new IllegalStateException();
            }
        }

        private void setStopReason(be4 be4Var, int i) {
            if (i == 0) {
                if (be4Var.b == 1) {
                    putDownloadWithState(be4Var, 0, 0);
                }
            } else if (i != be4Var.f) {
                int i2 = be4Var.b;
                if (i2 == 0 || i2 == 2) {
                    i2 = 1;
                }
                putDownload(new be4(be4Var.a, i2, be4Var.c, System.currentTimeMillis(), be4Var.e, i, 0, be4Var.h));
            }
        }
    }
}
