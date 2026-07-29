package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class wwd implements ld5<vwd> {
    public final c0d<e6e> a;
    public final c0d<l71> b;
    public final c0d<i74> c;
    public final c0d<usa> d;

    public wwd(c0d<e6e> c0dVar, c0d<l71> c0dVar2, c0d<i74> c0dVar3, c0d<usa> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static wwd create(c0d<e6e> c0dVar, c0d<l71> c0dVar2, c0d<i74> c0dVar3, c0d<usa> c0dVar4) {
        return new wwd(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static vwd newInstance(e6e e6eVar, l71 l71Var, Object obj, Object obj2) {
        return new vwd(e6eVar, l71Var, (i74) obj, (usa) obj2);
    }

    @Override // defpackage.c0d
    public vwd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
