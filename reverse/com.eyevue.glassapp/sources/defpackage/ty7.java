package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d
@ee3
public final class ty7 implements ld5<sy7> {
    public final c0d<y4e> a;
    public final c0d<p28> b;

    public ty7(c0d<y4e> c0dVar, c0d<p28> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static ty7 create(c0d<y4e> c0dVar, c0d<p28> c0dVar2) {
        return new ty7(c0dVar, c0dVar2);
    }

    public static sy7 newInstance(y4e y4eVar, p28 p28Var) {
        return new sy7(y4eVar, p28Var);
    }

    @Override // defpackage.c0d
    public sy7 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
