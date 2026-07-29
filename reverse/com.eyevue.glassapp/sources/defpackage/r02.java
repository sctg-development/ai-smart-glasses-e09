package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e("com.polidea.rxandroidble3.ClientScope")
public final class r02 implements ld5<e6e> {

    public static final class a {
        public static final r02 a = new r02();

        private a() {
        }
    }

    public static r02 create() {
        return a.a;
    }

    public static e6e provideBluetoothCallbacksScheduler() {
        return (e6e) ypc.checkNotNullFromProvides(p02.d.g());
    }

    @Override // defpackage.c0d
    public e6e get() {
        return provideBluetoothCallbacksScheduler();
    }
}
