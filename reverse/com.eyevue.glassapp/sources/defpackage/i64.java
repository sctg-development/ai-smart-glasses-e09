package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class i64 implements Executor {

    @dza
    public static final i64 a = new i64();

    private i64() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(@dza Runnable runnable) {
        runnable.run();
    }
}
