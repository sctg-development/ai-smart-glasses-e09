package defpackage;

import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ref implements Runnable {
    public cxh a;
    public String b;
    public WorkerParameters.a c;

    public ref(cxh workManagerImpl, String workSpecId, WorkerParameters.a runtimeExtras) {
        this.a = workManagerImpl;
        this.b = workSpecId;
        this.c = runtimeExtras;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.getProcessor().startWork(this.b, this.c);
    }
}
