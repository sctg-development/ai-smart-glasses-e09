package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class nw1 implements ld5<mw1> {
    public final c0d<kw1> a;
    public final c0d<String[][]> b;

    public nw1(c0d<kw1> c0dVar, c0d<String[][]> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static nw1 create(c0d<kw1> c0dVar, c0d<String[][]> c0dVar2) {
        return new nw1(c0dVar, c0dVar2);
    }

    public static mw1 newInstance(kw1 kw1Var, String[][] strArr) {
        return new mw1(kw1Var, strArr);
    }

    @Override // defpackage.c0d
    public mw1 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
