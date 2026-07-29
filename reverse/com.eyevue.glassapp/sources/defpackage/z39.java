package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class z39 implements ld5<y39> {
    public final c0d<iw1> a;
    public final c0d<mw1> b;
    public final c0d<Boolean> c;
    public final c0d<Boolean> d;

    public z39(c0d<iw1> c0dVar, c0d<mw1> c0dVar2, c0d<Boolean> c0dVar3, c0d<Boolean> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static z39 create(c0d<iw1> c0dVar, c0d<mw1> c0dVar2, c0d<Boolean> c0dVar3, c0d<Boolean> c0dVar4) {
        return new z39(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static y39 newInstance(iw1 iw1Var, mw1 mw1Var, boolean z, boolean z2) {
        return new y39(iw1Var, mw1Var, z, z2);
    }

    @Override // defpackage.c0d
    public y39 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get().booleanValue(), this.d.get().booleanValue());
    }
}
