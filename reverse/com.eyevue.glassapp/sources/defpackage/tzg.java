package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public enum tzg implements Executor {
    INSTANCE;


    @nrf({"ThreadPoolCreation"})
    public static final Handler b = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        b.post(runnable);
    }
}
