package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.ClientScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class hw1 implements ld5<gw1> {
    public final c0d<kw1> a;
    public final c0d<String[][]> b;

    public hw1(c0d<kw1> c0dVar, c0d<String[][]> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static hw1 create(c0d<kw1> c0dVar, c0d<String[][]> c0dVar2) {
        return new hw1(c0dVar, c0dVar2);
    }

    public static gw1 newInstance(kw1 kw1Var, String[][] strArr) {
        return new gw1(kw1Var, strArr);
    }

    @Override // defpackage.c0d
    public gw1 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
