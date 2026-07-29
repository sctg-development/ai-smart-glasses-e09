package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class h12 implements ld5<c4b<Boolean>> {
    public final c0d<Integer> a;
    public final c0d<q39> b;

    public h12(c0d<Integer> c0dVar, c0d<q39> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static h12 create(c0d<Integer> c0dVar, c0d<q39> c0dVar2) {
        return new h12(c0dVar, c0dVar2);
    }

    public static c4b<Boolean> provideLocationServicesOkObservable(int i, q39 q39Var) {
        return (c4b) ypc.checkNotNullFromProvides(p02.d.w(i, q39Var));
    }

    @Override // defpackage.c0d
    public c4b<Boolean> get() {
        return provideLocationServicesOkObservable(this.a.get().intValue(), this.b.get());
    }
}
