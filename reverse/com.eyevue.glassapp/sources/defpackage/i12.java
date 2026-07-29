package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class i12 implements ld5<t39> {
    public final c0d<Integer> a;
    public final c0d<u39> b;
    public final c0d<w39> c;
    public final c0d<y39> d;

    public i12(c0d<Integer> c0dVar, c0d<u39> c0dVar2, c0d<w39> c0dVar3, c0d<y39> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static i12 create(c0d<Integer> c0dVar, c0d<u39> c0dVar2, c0d<w39> c0dVar3, c0d<y39> c0dVar4) {
        return new i12(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static t39 provideLocationServicesStatus(int i, c0d<u39> c0dVar, c0d<w39> c0dVar2, c0d<y39> c0dVar3) {
        return (t39) ypc.checkNotNullFromProvides(p02.d.x(i, c0dVar, c0dVar2, c0dVar3));
    }

    @Override // defpackage.c0d
    public t39 get() {
        return provideLocationServicesStatus(this.a.get().intValue(), this.b, this.c, this.d);
    }
}
