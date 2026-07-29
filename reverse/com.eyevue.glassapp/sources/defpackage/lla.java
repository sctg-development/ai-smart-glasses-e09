package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class lla implements ld5<kla> {
    public final c0d<vwd> a;
    public final c0d<Integer> b;

    public lla(c0d<vwd> c0dVar, c0d<Integer> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static lla create(c0d<vwd> c0dVar, c0d<Integer> c0dVar2) {
        return new lla(c0dVar, c0dVar2);
    }

    public static kla newInstance(vwd vwdVar, int i) {
        return new kla(vwdVar, i);
    }

    @Override // defpackage.c0d
    public kla get() {
        return newInstance(this.a.get(), this.b.get().intValue());
    }
}
