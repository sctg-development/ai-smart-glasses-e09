package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d({"bleshadow.javax.inject.Named"})
@ee3
@h8e
public final class a12 implements ld5<byte[]> {

    public static final class a {
        public static final a12 a = new a12();

        private a() {
        }
    }

    public static a12 create() {
        return a.a;
    }

    public static byte[] provideEnableIndicationValue() {
        return (byte[]) ypc.checkNotNullFromProvides(p02.d.p());
    }

    @Override // defpackage.c0d
    public byte[] get() {
        return provideEnableIndicationValue();
    }
}
