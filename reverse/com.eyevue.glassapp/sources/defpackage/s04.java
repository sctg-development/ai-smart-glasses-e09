package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d
@ee3
public final class s04 implements ld5<r04> {
    public final c0d<ds2> a;
    public final c0d<opb> b;

    public s04(c0d<ds2> c0dVar, c0d<opb> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static s04 create(c0d<ds2> c0dVar, c0d<opb> c0dVar2) {
        return new s04(c0dVar, c0dVar2);
    }

    public static r04 newInstance(ds2 ds2Var, opb opbVar) {
        return new r04(ds2Var, opbVar);
    }

    @Override // defpackage.c0d
    public r04 get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
