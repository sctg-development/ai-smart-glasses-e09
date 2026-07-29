package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d({"com.google.firebase.annotations.concurrent.Background"})
public final class jme implements jd5<ime> {
    public final b0d<jl5> a;
    public final b0d<sn5> b;
    public final b0d<ene> c;
    public final b0d<rx4> d;
    public final b0d<y03> e;

    public jme(b0d<jl5> b0dVar, b0d<sn5> b0dVar2, b0d<ene> b0dVar3, b0d<rx4> b0dVar4, b0d<y03> b0dVar5) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
    }

    public static jme create(b0d<jl5> b0dVar, b0d<sn5> b0dVar2, b0d<ene> b0dVar3, b0d<rx4> b0dVar4, b0d<y03> b0dVar5) {
        return new jme(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5);
    }

    public static ime newInstance(jl5 jl5Var, sn5 sn5Var, ene eneVar, rx4 rx4Var, y03 y03Var) {
        return new ime(jl5Var, sn5Var, eneVar, rx4Var, y03Var);
    }

    @Override // defpackage.b0d
    public ime get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
