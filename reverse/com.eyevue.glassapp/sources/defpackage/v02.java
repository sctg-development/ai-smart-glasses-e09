package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class v02 implements ld5<e6e> {

    public static final class a {
        public static final v02 a = new v02();

        private a() {
        }
    }

    public static v02 create() {
        return a.a;
    }

    public static e6e provideComputationScheduler() {
        return (e6e) ypc.checkNotNullFromProvides(p02.d.k());
    }

    @Override // defpackage.c0d
    public e6e get() {
        return provideComputationScheduler();
    }
}
