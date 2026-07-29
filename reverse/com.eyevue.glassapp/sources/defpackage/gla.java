package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class gla implements ld5<fla> {
    public final c0d<jwd> a;
    public final c0d<Integer> b;

    public gla(c0d<jwd> c0dVar, c0d<Integer> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static gla create(c0d<jwd> c0dVar, c0d<Integer> c0dVar2) {
        return new gla(c0dVar, c0dVar2);
    }

    public static fla newInstance(jwd jwdVar, int i) {
        return new fla(jwdVar, i);
    }

    @Override // defpackage.c0d
    public fla get() {
        return newInstance(this.a.get(), this.b.get().intValue());
    }
}
