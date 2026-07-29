package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class qgd implements jd5<mgd> {
    public final b0d<kbg> a;
    public final b0d<sn5> b;
    public final b0d<g40> c;
    public final b0d<l43> d;
    public final b0d<boe> e;

    public qgd(b0d<kbg> b0dVar, b0d<sn5> b0dVar2, b0d<g40> b0dVar3, b0d<l43> b0dVar4, b0d<boe> b0dVar5) {
        this.a = b0dVar;
        this.b = b0dVar2;
        this.c = b0dVar3;
        this.d = b0dVar4;
        this.e = b0dVar5;
    }

    public static qgd create(b0d<kbg> b0dVar, b0d<sn5> b0dVar2, b0d<g40> b0dVar3, b0d<l43> b0dVar4, b0d<boe> b0dVar5) {
        return new qgd(b0dVar, b0dVar2, b0dVar3, b0dVar4, b0dVar5);
    }

    public static mgd newInstance(kbg kbgVar, sn5 sn5Var, g40 g40Var, l43 l43Var, boe boeVar) {
        return new mgd(kbgVar, sn5Var, g40Var, l43Var, boeVar);
    }

    @Override // defpackage.b0d
    public mgd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
