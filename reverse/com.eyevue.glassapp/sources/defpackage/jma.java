package defpackage;

import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.SparseArray;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes5.dex */
public class jma {
    public static final String y = "MultiPointOutputStream";
    public static final ExecutorService z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload file io", false));
    public final SparseArray<if4> a;
    public final SparseArray<AtomicLong> b;
    public final AtomicLong c;
    public final AtomicLong d;
    public boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final kb1 i;
    public final rf4 j;
    public final pf4 k;
    public final boolean l;
    public final boolean m;
    public volatile Future n;
    public volatile Thread o;
    public final SparseArray<Thread> p;

    @kya
    public final Runnable q;
    public String r;
    public IOException s;

    @kya
    public ArrayList<Integer> t;

    @SuppressFBWarnings({"IS2_INCONSISTENT_SYNC"})
    public List<Integer> u;
    public final c v;
    public c w;
    public volatile boolean x;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jma.this.p();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            jma.this.cancel();
        }
    }

    public static class c {
        public boolean a;
        public List<Integer> b = new ArrayList();
        public List<Integer> c = new ArrayList();

        public boolean a() {
            return this.a || this.c.size() > 0;
        }
    }

    public jma(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya pf4 pf4Var, @l1b Runnable runnable) {
        this.a = new SparseArray<>();
        this.b = new SparseArray<>();
        this.c = new AtomicLong();
        this.d = new AtomicLong();
        this.e = false;
        this.p = new SparseArray<>();
        this.v = new c();
        this.w = new c();
        this.x = true;
        this.j = rf4Var;
        this.f = rf4Var.getFlushBufferSize();
        this.g = rf4Var.getSyncBufferSize();
        this.h = rf4Var.getSyncBufferIntervalMills();
        this.i = kb1Var;
        this.k = pf4Var;
        this.l = ajb.with().outputStreamFactory().supportSeek();
        this.m = ajb.with().processFileStrategy().isPreAllocateLength(rf4Var);
        this.t = new ArrayList<>();
        if (runnable == null) {
            this.q = new a();
        } else {
            this.q = runnable;
        }
        File file = rf4Var.getFile();
        if (file != null) {
            this.r = file.getAbsolutePath();
        }
    }

    private void inspectValidPath() {
        if (this.r != null || this.j.getFile() == null) {
            return;
        }
        this.r = this.j.getFile().getAbsolutePath();
    }

    public synchronized void a(int i) throws IOException {
        if4 if4Var = this.a.get(i);
        if (if4Var != null) {
            if4Var.close();
            this.a.remove(i);
            u8h.d(y, "OutputStream close task[" + this.j.getId() + "] block[" + i + "]");
        }
    }

    public void b(boolean z2, int i) {
        if (this.n == null || this.n.isDone()) {
            return;
        }
        if (!z2) {
            this.p.put(i, Thread.currentThread());
        }
        if (this.o != null) {
            q(this.o);
        } else {
            while (!j()) {
                n(25L);
            }
            q(this.o);
        }
        if (!z2) {
            m();
            return;
        }
        q(this.o);
        try {
            this.n.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    public Future c() {
        return z.submit(this.q);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #5 {, blocks: (B:3:0x0001, B:7:0x0007, B:12:0x000e, B:17:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0034, B:26:0x0040, B:27:0x006d, B:43:0x00c7, B:44:0x00cd, B:46:0x00d3, B:47:0x00d9, B:50:0x00e2, B:51:0x010f, B:54:0x011e, B:55:0x0124, B:57:0x012a, B:58:0x0130, B:61:0x0139, B:62:0x0166, B:63:0x0173, B:14:0x0016, B:30:0x007c, B:32:0x0080, B:34:0x0088, B:37:0x00a0, B:41:0x00b5, B:42:0x00c6, B:36:0x009d), top: B:75:0x0001, inners: #0, #1, #3, #4 }] */
    public synchronized void cancel() {
        List<Integer> list = this.u;
        if (list == null) {
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        this.t.addAll(list);
        try {
            if (this.c.get() <= 0) {
                for (Integer num : this.u) {
                    try {
                        a(num.intValue());
                    } catch (IOException e) {
                        u8h.d(y, "OutputStream close failed task[" + this.j.getId() + "] block[" + num + "]" + e);
                    }
                }
                this.k.onTaskEnd(this.j.getId(), pt4.CANCELED, null);
                return;
            }
            if (this.n != null && !this.n.isDone()) {
                inspectValidPath();
                ajb.with().processFileStrategy().getFileLock().increaseLock(this.r);
                try {
                    b(true, -1);
                    ajb.with().processFileStrategy().getFileLock().decreaseLock(this.r);
                    while (r1.hasNext()) {
                        a(num.intValue());
                    }
                    this.k.onTaskEnd(this.j.getId(), pt4.CANCELED, null);
                    return;
                } catch (Throwable th) {
                    ajb.with().processFileStrategy().getFileLock().decreaseLock(this.r);
                    throw th;
                }
            }
            for (Integer num2 : this.u) {
                try {
                    a(num2.intValue());
                } catch (IOException e2) {
                    u8h.d(y, "OutputStream close failed task[" + this.j.getId() + "] block[" + num2 + "]" + e2);
                }
            }
            this.k.onTaskEnd(this.j.getId(), pt4.CANCELED, null);
            return;
        } catch (Throwable th2) {
            for (Integer num3 : this.u) {
                try {
                    a(num3.intValue());
                } catch (IOException e3) {
                    u8h.d(y, "OutputStream close failed task[" + this.j.getId() + "] block[" + num3 + "]" + e3);
                }
            }
            this.k.onTaskEnd(this.j.getId(), pt4.CANCELED, null);
            throw th2;
        }
        throw th;
    }

    public void cancelAsync() {
        z.execute(new b());
    }

    public void catchBlockConnectException(int i) {
        this.t.add(Integer.valueOf(i));
    }

    public void d() throws IOException {
        int size;
        long j;
        synchronized (this.b) {
            size = this.b.size();
        }
        SparseArray sparseArray = new SparseArray(size);
        int i = 0;
        while (true) {
            j = 0;
            if (i >= size) {
                break;
            }
            try {
                int iKeyAt = this.a.keyAt(i);
                long j2 = this.b.get(iKeyAt).get();
                if (j2 > 0) {
                    sparseArray.put(iKeyAt, Long.valueOf(j2));
                    this.a.get(iKeyAt).flushAndSync();
                }
                i++;
            } catch (IOException e) {
                u8h.w(y, "OutputStream flush and sync data to filesystem failed " + e);
                return;
            }
        }
        int size2 = sparseArray.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int iKeyAt2 = sparseArray.keyAt(i2);
            long jLongValue = ((Long) sparseArray.valueAt(i2)).longValue();
            this.k.onSyncToFilesystemSuccess(this.i, iKeyAt2, jLongValue);
            j += jLongValue;
            this.b.get(iKeyAt2).addAndGet(-jLongValue);
            u8h.d(y, "OutputStream sync success (" + this.j.getId() + ") block(" + iKeyAt2 + ")  syncLength(" + jLongValue + ") currentOffset(" + this.i.getBlock(iKeyAt2).getCurrentOffset() + wja.d);
        }
        this.c.addAndGet(-j);
        this.d.set(SystemClock.uptimeMillis());
    }

    public void done(int i) throws IOException {
        this.t.add(Integer.valueOf(i));
        try {
            IOException iOException = this.s;
            if (iOException != null) {
                throw iOException;
            }
            if (this.n != null && !this.n.isDone()) {
                AtomicLong atomicLong = this.b.get(i);
                if (atomicLong != null && atomicLong.get() > 0) {
                    h(this.v);
                    b(this.v.a, i);
                }
            } else if (this.n == null) {
                u8h.d(y, "OutputStream done but no need to ensure sync, because the sync job not run yet. task[" + this.j.getId() + "] block[" + i + "]");
            } else {
                u8h.d(y, "OutputStream done but no need to ensure sync, because the syncFuture.isDone[" + this.n.isDone() + "] task[" + this.j.getId() + "] block[" + i + "]");
            }
            a(i);
        } catch (Throwable th) {
            a(i);
            throw th;
        }
    }

    public long e() {
        return ((long) this.h) - (k() - this.d.get());
    }

    public void f() throws IOException {
        IOException iOException = this.s;
        if (iOException != null) {
            throw iOException;
        }
        if (this.n == null) {
            synchronized (this.q) {
                try {
                    if (this.n == null) {
                        this.n = c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void g(StatFs statFs, long j) throws goc {
        long freeSpaceBytes = u8h.getFreeSpaceBytes(statFs);
        if (freeSpaceBytes < j) {
            throw new goc(j, freeSpaceBytes);
        }
    }

    public void h(c cVar) {
        cVar.c.clear();
        int size = new HashSet((List) this.t.clone()).size();
        if (size != this.u.size()) {
            u8h.d(y, "task[" + this.j.getId() + "] current need fetching block count " + this.u.size() + " is not equal to no more stream block count " + size);
            cVar.a = false;
        } else {
            u8h.d(y, "task[" + this.j.getId() + "] current need fetching block count " + this.u.size() + " is equal to no more stream block count " + size);
            cVar.a = true;
        }
        SparseArray<if4> sparseArrayClone = this.a.clone();
        int size2 = sparseArrayClone.size();
        for (int i = 0; i < size2; i++) {
            int iKeyAt = sparseArrayClone.keyAt(i);
            if (this.t.contains(Integer.valueOf(iKeyAt)) && !cVar.b.contains(Integer.valueOf(iKeyAt))) {
                cVar.b.add(Integer.valueOf(iKeyAt));
                cVar.c.add(Integer.valueOf(iKeyAt));
            }
        }
    }

    public boolean i() {
        return this.c.get() < ((long) this.g);
    }

    public void inspectComplete(int i) throws IOException {
        l41 block = this.i.getBlock(i);
        if (u8h.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
            return;
        }
        throw new IOException("The current offset on block-info isn't update correct, " + block.getCurrentOffset() + " != " + block.getContentLength() + " on " + i);
    }

    public boolean j() {
        return this.o != null;
    }

    public long k() {
        return SystemClock.uptimeMillis();
    }

    public synchronized if4 l(int i) throws IOException {
        if4 if4Var;
        Uri uri;
        try {
            if4Var = this.a.get(i);
            if (if4Var == null) {
                boolean zIsUriFileScheme = u8h.isUriFileScheme(this.j.getUri());
                if (zIsUriFileScheme) {
                    File file = this.j.getFile();
                    if (file == null) {
                        throw new FileNotFoundException("Filename is not ready!");
                    }
                    File parentFile = this.j.getParentFile();
                    if (!parentFile.exists() && !parentFile.mkdirs()) {
                        throw new IOException("Create parent folder failed!");
                    }
                    if (file.createNewFile()) {
                        u8h.d(y, "Create new file: " + file.getName());
                    }
                    uri = Uri.fromFile(file);
                } else {
                    uri = this.j.getUri();
                }
                if4 if4VarCreate = ajb.with().outputStreamFactory().create(ajb.with().context(), uri, this.f);
                if (this.l) {
                    long rangeLeft = this.i.getBlock(i).getRangeLeft();
                    if (rangeLeft > 0) {
                        if4VarCreate.seek(rangeLeft);
                        u8h.d(y, "Create output stream write from (" + this.j.getId() + ") block(" + i + ") " + rangeLeft);
                    }
                }
                if (this.x) {
                    this.k.markFileDirty(this.j.getId());
                }
                if (!this.i.isChunked() && this.x && this.m) {
                    long totalLength = this.i.getTotalLength();
                    if (zIsUriFileScheme) {
                        File file2 = this.j.getFile();
                        long length = totalLength - file2.length();
                        if (length > 0) {
                            g(new StatFs(file2.getAbsolutePath()), length);
                            if4VarCreate.setLength(totalLength);
                        }
                    } else {
                        if4VarCreate.setLength(totalLength);
                    }
                }
                synchronized (this.b) {
                    this.a.put(i, if4VarCreate);
                    this.b.put(i, new AtomicLong());
                }
                this.x = false;
                if4Var = if4VarCreate;
            }
        } catch (Throwable th) {
            throw th;
        }
        return if4Var;
    }

    public void m() {
        LockSupport.park();
    }

    public void n(long j) {
        LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(j));
    }

    public void o() throws IOException {
        int i;
        u8h.d(y, "OutputStream start flush looper task[" + this.j.getId() + "] with syncBufferIntervalMills[" + this.h + "] syncBufferSize[" + this.g + "]");
        this.o = Thread.currentThread();
        long jE = (long) this.h;
        d();
        while (true) {
            n(jE);
            h(this.w);
            if (this.w.a()) {
                u8h.d(y, "runSync state change isNoMoreStream[" + this.w.a + "] newNoMoreStreamBlockList[" + this.w.c + "]");
                if (this.c.get() > 0) {
                    d();
                }
                for (Integer num : this.w.c) {
                    Thread thread = this.p.get(num.intValue());
                    this.p.remove(num.intValue());
                    if (thread != null) {
                        q(thread);
                    }
                }
                if (this.w.a) {
                    break;
                }
            } else {
                if (i()) {
                    i = this.h;
                } else {
                    jE = e();
                    if (jE <= 0) {
                        d();
                        i = this.h;
                    }
                }
                jE = i;
            }
        }
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            Thread threadValueAt = this.p.valueAt(i2);
            if (threadValueAt != null) {
                q(threadValueAt);
            }
        }
        this.p.clear();
        u8h.d(y, "OutputStream stop flush looper task[" + this.j.getId() + "]");
    }

    public void p() {
        try {
            o();
        } catch (IOException e) {
            this.s = e;
            u8h.w(y, "Sync to breakpoint-store for task[" + this.j.getId() + "] failed with cause: " + e);
        }
    }

    public void q(Thread thread) {
        LockSupport.unpark(thread);
    }

    public void setRequireStreamBlocks(List<Integer> list) {
        this.u = list;
    }

    public synchronized void write(int i, byte[] bArr, int i2) throws IOException {
        if (this.e) {
            return;
        }
        l(i).write(bArr, 0, i2);
        long j = i2;
        this.c.addAndGet(j);
        this.b.get(i).addAndGet(j);
        f();
    }

    public jma(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya pf4 pf4Var) {
        this(rf4Var, kb1Var, pf4Var, null);
    }
}
