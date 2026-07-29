package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class y02 implements ld5<Integer> {

    public static final class a {
        public static final y02 a = new y02();

        private a() {
        }
    }

    public static y02 create() {
        return a.a;
    }

    public static int provideDeviceSdk() {
        return p02.d.n();
    }

    @Override // defpackage.c0d
    public Integer get() {
        return Integer.valueOf(provideDeviceSdk());
    }
}
