package defpackage;

import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class thf implements Runnable {
    public static final String d = u59.tagWithPrefix("StopWorkRunnable");
    public final cxh a;
    public final String b;
    public final boolean c;

    public thf(@kya cxh workManagerImpl, @kya String workSpecId, boolean stopInForeground) {
        this.a = workManagerImpl;
        this.b = workSpecId;
        this.c = stopInForeground;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zStopWork;
        WorkDatabase workDatabase = this.a.getWorkDatabase();
        ovc processor = this.a.getProcessor();
        sxh sxhVarWorkSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            boolean zIsEnqueuedInForeground = processor.isEnqueuedInForeground(this.b);
            if (this.c) {
                zStopWork = this.a.getProcessor().stopForegroundWork(this.b);
            } else {
                if (!zIsEnqueuedInForeground && sxhVarWorkSpecDao.getState(this.b) == wwh.a.RUNNING) {
                    sxhVarWorkSpecDao.setState(wwh.a.ENQUEUED, this.b);
                }
                zStopWork = this.a.getProcessor().stopWork(this.b);
            }
            u59.get().debug(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.b, Boolean.valueOf(zStopWork)), new Throwable[0]);
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
        }
    }
}
