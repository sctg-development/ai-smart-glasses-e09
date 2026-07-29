package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class b12 implements ld5<byte[]> {

    public static final class a {
        public static final b12 a = new b12();

        private a() {
        }
    }

    public static b12 create() {
        return a.a;
    }

    public static byte[] provideEnableNotificationValue() {
        return (byte[]) ypc.checkNotNullFromProvides(p02.d.q());
    }

    @Override // defpackage.c0d
    public byte[] get() {
        return provideEnableNotificationValue();
    }
}
