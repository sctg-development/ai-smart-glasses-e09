package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class t02 implements ld5<e6e> {
    public final c0d<ExecutorService> a;

    public t02(c0d<ExecutorService> c0dVar) {
        this.a = c0dVar;
    }

    public static t02 create(c0d<ExecutorService> c0dVar) {
        return new t02(c0dVar);
    }

    public static e6e provideBluetoothInteractionScheduler(ExecutorService executorService) {
        return (e6e) ypc.checkNotNullFromProvides(p02.d.i(executorService));
    }

    @Override // defpackage.c0d
    public e6e get() {
        return provideBluetoothInteractionScheduler(this.a.get());
    }
}
