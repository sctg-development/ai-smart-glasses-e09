package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Background"})
public final class ire implements jd5<hre> {
    public final b0d<ene> a;
    public final b0d<kme> b;
    public final b0d<hme> c;
    public final b0d<kbg> d;
    public final b0d<sg3<zle>> e;
    public final b0d<vuc> f;
    public final b0d<y03> g;

    public ire(b0d<ene> b0dVar, b0d<kme> b0dVar2, b0d<hme> b0dVar3, b0d<kbg> b0dVar4, b0d<sg3<zle>> b0dVar5, b0d<vuc> b0dVar6, b0d<y03> b0dVar7) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
        this.f = b0dVar6;
        this.g = b0dVar7;
    }

    public static ire create(b0d<ene> b0dVar, b0d<kme> b0dVar2, b0d<hme> b0dVar3, b0d<kbg> b0dVar4, b0d<sg3<zle>> b0dVar5, b0d<vuc> b0dVar6, b0d<y03> b0dVar7) {
        return new ire(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5, b0dVar6, b0dVar7);
    }

    public static hre newInstance(ene eneVar, kme kmeVar, hme hmeVar, kbg kbgVar, sg3<zle> sg3Var, vuc vucVar, y03 y03Var) {
        return new hre(eneVar, kmeVar, hmeVar, kbgVar, sg3Var, vucVar, y03Var);
    }

    @Override // defpackage.b0d
    public hre get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
