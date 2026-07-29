package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class e12 implements ld5<p28> {
    public final c0d<Integer> a;
    public final c0d<q28> b;
    public final c0d<s28> c;

    public e12(c0d<Integer> c0dVar, c0d<q28> c0dVar2, c0d<s28> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static e12 create(c0d<Integer> c0dVar, c0d<q28> c0dVar2, c0d<s28> c0dVar3) {
        return new e12(c0dVar, c0dVar2, c0dVar3);
    }

    public static p28 provideIsConnectableChecker(int i, c0d<q28> c0dVar, c0d<s28> c0dVar2) {
        return (p28) ypc.checkNotNullFromProvides(p02.d.t(i, c0dVar, c0dVar2));
    }

    @Override // defpackage.c0d
    public p28 get() {
        return provideIsConnectableChecker(this.a.get().intValue(), this.b, this.c);
    }
}
