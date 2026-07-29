package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Background"})
public final class jo5 implements jd5<bo5> {
    public final b0d<jl5> a;
    public final b0d<ene> b;
    public final b0d<y03> c;
    public final b0d<cne> d;

    public jo5(b0d<jl5> b0dVar, b0d<ene> b0dVar2, b0d<y03> b0dVar3, b0d<cne> b0dVar4) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
    }

    public static jo5 create(b0d<jl5> b0dVar, b0d<ene> b0dVar2, b0d<y03> b0dVar3, b0d<cne> b0dVar4) {
        return new jo5(b0dVar, b0dVar2, b0dVar3, b0dVar4);
    }

    public static bo5 newInstance(jl5 jl5Var, ene eneVar, y03 y03Var, cne cneVar) {
        return new bo5(jl5Var, eneVar, y03Var, cneVar);
    }

    @Override // defpackage.b0d
    public bo5 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
