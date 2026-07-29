package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class x39 implements ld5<w39> {
    public final c0d<iw1> a;
    public final c0d<mw1> b;
    public final c0d<Integer> c;
    public final c0d<Integer> d;
    public final c0d<Boolean> e;

    public x39(c0d<iw1> c0dVar, c0d<mw1> c0dVar2, c0d<Integer> c0dVar3, c0d<Integer> c0dVar4, c0d<Boolean> c0dVar5) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
    }

    public static x39 create(c0d<iw1> c0dVar, c0d<mw1> c0dVar2, c0d<Integer> c0dVar3, c0d<Integer> c0dVar4, c0d<Boolean> c0dVar5) {
        return new x39(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5);
    }

    public static w39 newInstance(iw1 iw1Var, mw1 mw1Var, int i, int i2, boolean z) {
        return new w39(iw1Var, mw1Var, i, i2, z);
    }

    @Override // defpackage.c0d
    public w39 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get().intValue(), this.d.get().intValue(), this.e.get().booleanValue());
    }
}
