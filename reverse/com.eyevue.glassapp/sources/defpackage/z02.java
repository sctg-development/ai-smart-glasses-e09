package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class z02 implements ld5<byte[]> {

    public static final class a {
        public static final z02 a = new z02();

        private a() {
        }
    }

    public static z02 create() {
        return a.a;
    }

    public static byte[] provideDisableNotificationValue() {
        return (byte[]) ypc.checkNotNullFromProvides(p02.d.o());
    }

    @Override // defpackage.c0d
    public byte[] get() {
        return provideDisableNotificationValue();
    }
}
