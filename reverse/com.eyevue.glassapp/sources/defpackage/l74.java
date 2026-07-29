package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class l74 implements ld5<i74> {
    public final c0d<String> a;
    public final c0d<wvd> b;
    public final c0d<c4b<uvd.b>> c;

    public l74(c0d<String> c0dVar, c0d<wvd> c0dVar2, c0d<c4b<uvd.b>> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static l74 create(c0d<String> c0dVar, c0d<wvd> c0dVar2, c0d<c4b<uvd.b>> c0dVar3) {
        return new l74(c0dVar, c0dVar2, c0dVar3);
    }

    public static i74 newInstance(String str, wvd wvdVar, c4b<uvd.b> c4bVar) {
        return new i74(str, wvdVar, c4bVar);
    }

    @Override // defpackage.c0d
    public i74 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
