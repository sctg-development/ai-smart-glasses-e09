package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class q0d implements Runnable {
    public final cxh a;
    public final fpb b = new fpb();

    public q0d(cxh workManagerImpl) {
        this.a = workManagerImpl;
    }

    public zob getOperation() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.getWorkDatabase().workSpecDao().pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();
            this.b.setState(zob.a);
        } catch (Throwable th) {
            this.b.setState(new zob.b.a(th));
        }
    }
}
