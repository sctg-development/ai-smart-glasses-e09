package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class m12 implements ld5<f5e> {
    public final c0d<Integer> a;
    public final c0d<g5e> b;
    public final c0d<i5e> c;
    public final c0d<k5e> d;

    public m12(c0d<Integer> c0dVar, c0d<g5e> c0dVar2, c0d<i5e> c0dVar3, c0d<k5e> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static m12 create(c0d<Integer> c0dVar, c0d<g5e> c0dVar2, c0d<i5e> c0dVar3, c0d<k5e> c0dVar4) {
        return new m12(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static f5e provideScanSetupProvider(int i, c0d<g5e> c0dVar, c0d<i5e> c0dVar2, c0d<k5e> c0dVar3) {
        return (f5e) ypc.checkNotNullFromProvides(p02.d.C(i, c0dVar, c0dVar2, c0dVar3));
    }

    @Override // defpackage.c0d
    public f5e get() {
        return provideScanSetupProvider(this.a.get().intValue(), this.b, this.c, this.d);
    }
}
