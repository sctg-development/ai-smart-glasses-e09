package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class l12 implements ld5<p4e> {
    public final c0d<Integer> a;
    public final c0d<q4e> b;
    public final c0d<s4e> c;

    public l12(c0d<Integer> c0dVar, c0d<q4e> c0dVar2, c0d<s4e> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static l12 create(c0d<Integer> c0dVar, c0d<q4e> c0dVar2, c0d<s4e> c0dVar3) {
        return new l12(c0dVar, c0dVar2, c0dVar3);
    }

    public static p4e provideScanPreconditionVerifier(int i, c0d<q4e> c0dVar, c0d<s4e> c0dVar2) {
        return (p4e) ypc.checkNotNullFromProvides(p02.d.A(i, c0dVar, c0dVar2));
    }

    @Override // defpackage.c0d
    public p4e get() {
        return provideScanPreconditionVerifier(this.a.get().intValue(), this.b, this.c);
    }
}
