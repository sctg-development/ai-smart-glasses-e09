package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@m2d
@ee3
@h8e("com.polidea.rxandroidble3.internal.DeviceScope")
public final class y14 implements ld5<ny0<jwd.d>> {

    public static final class a {
        public static final y14 a = new y14();

        private a() {
        }
    }

    public static y14 create() {
        return a.a;
    }

    public static ny0<jwd.d> provideConnectionStateRelay() {
        return (ny0) ypc.checkNotNullFromProvides(v14.e());
    }

    @Override // defpackage.c0d
    public ny0<jwd.d> get() {
        return provideConnectionStateRelay();
    }
}
