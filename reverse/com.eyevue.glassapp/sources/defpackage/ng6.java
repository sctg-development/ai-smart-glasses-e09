package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class ng6 extends vf6 implements ay8 {
    @Override // defpackage.vf6, defpackage.ch6
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract ay8 m();

    @Override // defpackage.vf6, java.util.concurrent.ExecutorService, defpackage.ay8
    public <T> lx8<T> submit(Callable<T> task) {
        return p().submit((Callable) task);
    }

    @Override // defpackage.vf6, java.util.concurrent.ExecutorService, defpackage.ay8
    public lx8<?> submit(Runnable task) {
        return p().submit(task);
    }

    @Override // defpackage.vf6, java.util.concurrent.ExecutorService, defpackage.ay8
    public <T> lx8<T> submit(Runnable task, @hzb T result) {
        return p().submit(task, (Object) result);
    }
}
