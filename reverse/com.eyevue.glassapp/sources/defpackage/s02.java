package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e("com.polidea.rxandroidble3.ClientScope")
public final class s02 implements ld5<ExecutorService> {

    public static final class a {
        public static final s02 a = new s02();

        private a() {
        }
    }

    public static s02 create() {
        return a.a;
    }

    public static ExecutorService provideBluetoothInteractionExecutorService() {
        return (ExecutorService) ypc.checkNotNullFromProvides(p02.d.h());
    }

    @Override // defpackage.c0d
    public ExecutorService get() {
        return provideBluetoothInteractionExecutorService();
    }
}
