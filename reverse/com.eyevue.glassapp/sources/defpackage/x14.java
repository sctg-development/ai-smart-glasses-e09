package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.DeviceScope")
@m2d
@ee3
public final class x14 implements ld5<qs2> {
    public final c0d<ny0<jwd.d>> a;

    public x14(c0d<ny0<jwd.d>> c0dVar) {
        this.a = c0dVar;
    }

    public static x14 create(c0d<ny0<jwd.d>> c0dVar) {
        return new x14(c0dVar);
    }

    public static qs2 provideConnectionStateChangeListener(ny0<jwd.d> ny0Var) {
        return (qs2) ypc.checkNotNullFromProvides(v14.d(ny0Var));
    }

    @Override // defpackage.c0d
    public qs2 get() {
        return provideConnectionStateChangeListener(this.a.get());
    }
}
