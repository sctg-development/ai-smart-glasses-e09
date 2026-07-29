package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class dxh implements pyf {
    public final she a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Executor c = new a();

    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable command) {
            dxh.this.postToMainThread(command);
        }
    }

    public dxh(@kya Executor backgroundExecutor) {
        this.a = new she(backgroundExecutor);
    }

    @Override // defpackage.pyf
    public void executeOnBackgroundThread(Runnable runnable) {
        this.a.execute(runnable);
    }

    @Override // defpackage.pyf
    @kya
    public she getBackgroundExecutor() {
        return this.a;
    }

    @Override // defpackage.pyf
    public Executor getMainThreadExecutor() {
        return this.c;
    }

    @Override // defpackage.pyf
    public void postToMainThread(Runnable runnable) {
        this.b.post(runnable);
    }
}
