package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class bs2 implements ld5<mf7> {
    public final c0d<Boolean> a;
    public final c0d<n69> b;
    public final c0d<z9g> c;

    public bs2(c0d<Boolean> c0dVar, c0d<n69> c0dVar2, c0d<z9g> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static bs2 create(c0d<Boolean> c0dVar, c0d<n69> c0dVar2, c0d<z9g> c0dVar3) {
        return new bs2(c0dVar, c0dVar2, c0dVar3);
    }

    public static mf7 provideIllegalOperationHandler(boolean z, c0d<n69> c0dVar, c0d<z9g> c0dVar2) {
        return (mf7) ypc.checkNotNullFromProvides(wr2.o(z, c0dVar, c0dVar2));
    }

    @Override // defpackage.c0d
    public mf7 get() {
        return provideIllegalOperationHandler(this.a.get().booleanValue(), this.b, this.c);
    }
}
