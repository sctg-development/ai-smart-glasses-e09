package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e("com.polidea.rxandroidble3.ClientScope")
public final class w02 implements ld5<ExecutorService> {

    public static final class a {
        public static final w02 a = new w02();

        private a() {
        }
    }

    public static w02 create() {
        return a.a;
    }

    public static ExecutorService provideConnectionQueueExecutorService() {
        return (ExecutorService) ypc.checkNotNullFromProvides(p02.d.l());
    }

    @Override // defpackage.c0d
    public ExecutorService get() {
        return provideConnectionQueueExecutorService();
    }
}
