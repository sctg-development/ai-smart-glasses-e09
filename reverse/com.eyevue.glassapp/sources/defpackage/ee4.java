package defpackage;

import android.os.SystemClock;
import com.blankj.utilcode.util.f;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ee4 extends msa implements Comparable<ee4> {
    public static final ExecutorService H = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload Block", false));
    public static final String L = "DownloadCall";
    public static final int M = 1;
    public volatile Thread C;

    @kya
    public final pf4 F;
    public final rf4 b;
    public final boolean c;

    @kya
    public final ArrayList<fe4> d;

    @l1b
    public volatile de4 e;
    public volatile boolean f;
    public volatile boolean m;

    private ee4(rf4 rf4Var, boolean z, @kya pf4 pf4Var) {
        this(rf4Var, z, new ArrayList(), pf4Var);
    }

    public static ee4 create(rf4 rf4Var, boolean z, @kya pf4 pf4Var) {
        return new ee4(rf4Var, z, pf4Var);
    }

    private void inspectTaskEnd(de4 de4Var, @kya pt4 pt4Var, @l1b Exception exc) {
        if (pt4Var == pt4.CANCELED) {
            throw new IllegalAccessError("can't recognize cancelled on here");
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                this.m = true;
                this.F.onTaskEnd(this.b.getId(), pt4Var, exc);
                if (pt4Var == pt4.COMPLETED) {
                    this.F.markFileClear(this.b.getId());
                    ajb.with().processFileStrategy().completeProcessStream(de4Var.a(), this.b);
                }
                ajb.with().callbackDispatcher().dispatch().taskEnd(this.b, pt4Var, exc);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void inspectTaskStart() {
        this.F.onTaskStart(this.b.getId());
        ajb.with().callbackDispatcher().dispatch().taskStart(this.b);
    }

    @Override // defpackage.msa
    public void a() {
        ajb.with().downloadDispatcher().finish(this);
        u8h.d(L, "call is finished " + this.b.getId());
    }

    @Override // defpackage.msa
    public void b(InterruptedException interruptedException) {
    }

    public void c(@kya kb1 kb1Var, @kya nb1 nb1Var, @kya spd spdVar) {
        u8h.assembleBlock(this.b, kb1Var, nb1Var.getInstanceLength(), nb1Var.isAcceptRange());
        ajb.with().callbackDispatcher().dispatch().downloadFromBeginning(this.b, kb1Var, spdVar);
    }

    public boolean cancel() {
        synchronized (this) {
            try {
                if (this.f) {
                    return false;
                }
                if (this.m) {
                    return false;
                }
                this.f = true;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ajb.with().downloadDispatcher().flyingCanceled(this);
                de4 de4Var = this.e;
                if (de4Var != null) {
                    de4Var.j();
                }
                Object[] array = this.d.toArray();
                if (array != null && array.length != 0) {
                    for (Object obj : array) {
                        if (obj instanceof fe4) {
                            ((fe4) obj).cancel();
                        }
                    }
                } else if (this.C != null) {
                    u8h.d(L, "interrupt thread with cancel operation because of chains are not running " + this.b.getId());
                    this.C.interrupt();
                }
                if (de4Var != null) {
                    de4Var.a().cancelAsync();
                }
                u8h.d(L, "cancel task " + this.b.getId() + " consume: " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public de4 d(@kya kb1 kb1Var) {
        return new de4(ajb.with().processFileStrategy().createProcessStream(this.b, kb1Var, this.F));
    }

    @kya
    public mb1 e(@kya kb1 kb1Var, long j) {
        return new mb1(this.b, kb1Var, j);
    }

    public boolean equalsTask(@kya rf4 rf4Var) {
        return this.b.equals(rf4Var);
    }

    @Override // defpackage.msa
    public void execute() throws InterruptedException {
        pt4 pt4Var;
        IOException iOExceptionB;
        boolean z;
        this.C = Thread.currentThread();
        ajb ajbVarWith = ajb.with();
        fvc fvcVarProcessFileStrategy = ajbVarWith.processFileStrategy();
        inspectTaskStart();
        int i = 0;
        do {
            if (this.b.getUrl().length() <= 0) {
                this.e = new de4.a(new IOException("unexpected url: " + this.b.getUrl()));
                break;
            }
            if (this.f) {
                break;
            }
            try {
                kb1 kb1VarCreateAndInsert = this.F.get(this.b.getId());
                if (kb1VarCreateAndInsert == null) {
                    kb1VarCreateAndInsert = this.F.createAndInsert(this.b);
                }
                h(kb1VarCreateAndInsert);
                if (this.f) {
                    break;
                }
                de4 de4VarD = d(kb1VarCreateAndInsert);
                this.e = de4VarD;
                nb1 nb1VarF = f(kb1VarCreateAndInsert);
                try {
                    nb1VarF.check();
                    de4VarD.i(this.b.getRedirectLocation());
                    fvcVarProcessFileStrategy.getFileLock().waitForRelease(this.b.getFile().getAbsolutePath());
                    ajb.with().downloadStrategy().inspectAnotherSameInfo(this.b, kb1VarCreateAndInsert, nb1VarF.getInstanceLength());
                    try {
                        if (nb1VarF.isResumable()) {
                            mb1 mb1VarE = e(kb1VarCreateAndInsert, nb1VarF.getInstanceLength());
                            mb1VarE.check();
                            if (mb1VarE.isDirty()) {
                                u8h.d(L, "breakpoint invalid: download from beginning because of local check is dirty " + this.b.getId() + f.z + mb1VarE);
                                fvcVarProcessFileStrategy.discardProcess(this.b);
                                c(kb1VarCreateAndInsert, nb1VarF, mb1VarE.getCauseOrThrow());
                            } else {
                                ajbVarWith.callbackDispatcher().dispatch().downloadFromBreakpoint(this.b, kb1VarCreateAndInsert);
                            }
                        } else {
                            u8h.d(L, "breakpoint invalid: download from beginning because of remote check not resumable " + this.b.getId() + f.z + nb1VarF);
                            fvcVarProcessFileStrategy.discardProcess(this.b);
                            c(kb1VarCreateAndInsert, nb1VarF, nb1VarF.getCauseOrThrow());
                        }
                        i(de4VarD, kb1VarCreateAndInsert);
                        if (this.f) {
                            break;
                        }
                        if (de4VarD.f()) {
                            int i2 = i + 1;
                            if (i < 1) {
                                this.F.remove(this.b.getId());
                                i = i2;
                                z = true;
                            } else {
                                i = i2;
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                    } catch (IOException e) {
                        de4VarD.setUnknownError(e);
                    }
                } catch (IOException e2) {
                    de4VarD.catchException(e2);
                }
            } catch (IOException e3) {
                this.e = new de4.a(e3);
            }
        } while (z);
        this.m = true;
        this.d.clear();
        de4 de4Var = this.e;
        if (this.f || de4Var == null) {
            return;
        }
        if (de4Var.g() || de4Var.h() || de4Var.f()) {
            pt4Var = pt4.ERROR;
            iOExceptionB = de4Var.b();
        } else {
            iOExceptionB = null;
            if (de4Var.e()) {
                pt4Var = pt4.FILE_BUSY;
            } else if (de4Var.isPreAllocateFailed()) {
                pt4Var = pt4.PRE_ALLOCATE_FAILED;
                iOExceptionB = de4Var.b();
            } else {
                pt4Var = pt4.COMPLETED;
            }
        }
        inspectTaskEnd(de4Var, pt4Var, iOExceptionB);
    }

    @kya
    public nb1 f(@kya kb1 kb1Var) {
        return new nb1(this.b, kb1Var);
    }

    public int g() {
        return this.b.getPriority();
    }

    @l1b
    public File getFile() {
        return this.b.getFile();
    }

    public void h(@kya kb1 kb1Var) {
        rf4.c.setBreakpointInfo(this.b, kb1Var);
    }

    public void i(de4 de4Var, kb1 kb1Var) throws InterruptedException {
        int blockCount = kb1Var.getBlockCount();
        ArrayList arrayList = new ArrayList(kb1Var.getBlockCount());
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < blockCount; i++) {
            l41 block = kb1Var.getBlock(i);
            if (!u8h.isCorrectFull(block.getCurrentOffset(), block.getContentLength())) {
                u8h.resetBlockIfDirty(block);
                fe4 fe4VarA = fe4.a(i, this.b, kb1Var, de4Var, this.F);
                arrayList.add(fe4VarA);
                arrayList2.add(Integer.valueOf(fe4VarA.getBlockIndex()));
            }
        }
        if (this.f) {
            return;
        }
        de4Var.a().setRequireStreamBlocks(arrayList2);
        j(arrayList);
    }

    public boolean isCanceled() {
        return this.f;
    }

    public boolean isFinishing() {
        return this.m;
    }

    public void j(List<fe4> list) throws InterruptedException {
        ArrayList<Future> arrayList = new ArrayList(list.size());
        try {
            Iterator<fe4> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(k(it.next()));
            }
            this.d.addAll(list);
            for (Future future : arrayList) {
                if (!future.isDone()) {
                    try {
                        future.get();
                    } catch (CancellationException | ExecutionException unused) {
                    }
                }
            }
            this.d.removeAll(list);
        } catch (Throwable th) {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Future) it2.next()).cancel(true);
                }
                throw th;
            } catch (Throwable th2) {
                this.d.removeAll(list);
                throw th2;
            }
        }
    }

    public Future<?> k(fe4 fe4Var) {
        return H.submit(fe4Var);
    }

    public ee4(rf4 rf4Var, boolean z, @kya ArrayList<fe4> arrayList, @kya pf4 pf4Var) {
        super("download call: " + rf4Var.getId());
        this.b = rf4Var;
        this.c = z;
        this.d = arrayList;
        this.F = pf4Var;
    }

    @Override // java.lang.Comparable
    @SuppressFBWarnings(justification = "This special case is just for task priority", value = {"Eq"})
    public int compareTo(@kya ee4 ee4Var) {
        return ee4Var.g() - g();
    }
}
