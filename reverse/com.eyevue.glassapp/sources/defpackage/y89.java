package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class y89 implements ld5<x89> {
    public final c0d<ds2> a;
    public final c0d<fla> b;
    public final c0d<jwd> c;
    public final c0d<opb> d;

    public y89(c0d<ds2> c0dVar, c0d<fla> c0dVar2, c0d<jwd> c0dVar3, c0d<opb> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static y89 create(c0d<ds2> c0dVar, c0d<fla> c0dVar2, c0d<jwd> c0dVar3, c0d<opb> c0dVar4) {
        return new y89(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static x89 newInstance(ds2 ds2Var, Object obj, jwd jwdVar, opb opbVar) {
        return new x89(ds2Var, (fla) obj, jwdVar, opbVar);
    }

    @Override // defpackage.c0d
    public x89 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
