package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d
@ee3
public final class twd implements ld5<swd> {
    public final c0d<e14> a;
    public final c0d<d14.a> b;

    public twd(c0d<e14> c0dVar, c0d<d14.a> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static twd create(c0d<e14> c0dVar, c0d<d14.a> c0dVar2) {
        return new twd(c0dVar, c0dVar2);
    }

    public static swd newInstance(e14 e14Var, c0d<d14.a> c0dVar) {
        return new swd(e14Var, c0dVar);
    }

    @Override // defpackage.c0d
    public swd get() {
        return newInstance(this.a.get(), this.b);
    }
}
