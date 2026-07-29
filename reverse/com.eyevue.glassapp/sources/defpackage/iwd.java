package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class iwd implements ld5<hwd> {
    public final c0d<p71> a;
    public final c0d<wvd> b;
    public final c0d<v12> c;
    public final c0d<c4b<uvd.b>> d;
    public final c0d<y4e> e;
    public final c0d<t39> f;
    public final c0d<b22> g;
    public final c0d<swd> h;
    public final c0d<f5e> i;
    public final c0d<p4e> j;
    public final c0d<im6<xwd, a5e>> k;
    public final c0d<e6e> l;
    public final c0d<p02.c> m;
    public final c0d<lm0> n;
    public final c0d<mw1> o;
    public final c0d<gw1> p;

    public iwd(c0d<p71> c0dVar, c0d<wvd> c0dVar2, c0d<v12> c0dVar3, c0d<c4b<uvd.b>> c0dVar4, c0d<y4e> c0dVar5, c0d<t39> c0dVar6, c0d<b22> c0dVar7, c0d<swd> c0dVar8, c0d<f5e> c0dVar9, c0d<p4e> c0dVar10, c0d<im6<xwd, a5e>> c0dVar11, c0d<e6e> c0dVar12, c0d<p02.c> c0dVar13, c0d<lm0> c0dVar14, c0d<mw1> c0dVar15, c0d<gw1> c0dVar16) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
        this.g = c0dVar7;
        this.h = c0dVar8;
        this.i = c0dVar9;
        this.j = c0dVar10;
        this.k = c0dVar11;
        this.l = c0dVar12;
        this.m = c0dVar13;
        this.n = c0dVar14;
        this.o = c0dVar15;
        this.p = c0dVar16;
    }

    public static iwd create(c0d<p71> c0dVar, c0d<wvd> c0dVar2, c0d<v12> c0dVar3, c0d<c4b<uvd.b>> c0dVar4, c0d<y4e> c0dVar5, c0d<t39> c0dVar6, c0d<b22> c0dVar7, c0d<swd> c0dVar8, c0d<f5e> c0dVar9, c0d<p4e> c0dVar10, c0d<im6<xwd, a5e>> c0dVar11, c0d<e6e> c0dVar12, c0d<p02.c> c0dVar13, c0d<lm0> c0dVar14, c0d<mw1> c0dVar15, c0d<gw1> c0dVar16) {
        return new iwd(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6, c0dVar7, c0dVar8, c0dVar9, c0dVar10, c0dVar11, c0dVar12, c0dVar13, c0dVar14, c0dVar15, c0dVar16);
    }

    public static hwd newInstance(p71 p71Var, wvd wvdVar, v12 v12Var, c4b<uvd.b> c4bVar, y4e y4eVar, t39 t39Var, lk8<b22> lk8Var, swd swdVar, f5e f5eVar, p4e p4eVar, im6<xwd, a5e> im6Var, e6e e6eVar, p02.c cVar, lm0 lm0Var, mw1 mw1Var, gw1 gw1Var) {
        return new hwd(p71Var, wvdVar, v12Var, c4bVar, y4eVar, t39Var, lk8Var, swdVar, f5eVar, p4eVar, im6Var, e6eVar, cVar, lm0Var, mw1Var, gw1Var);
    }

    @Override // defpackage.c0d
    public hwd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), hd4.lazy(this.g), this.h.get(), this.i.get(), this.j.get(), this.k.get(), this.l.get(), this.m.get(), this.n.get(), this.o.get(), this.p.get());
    }
}
